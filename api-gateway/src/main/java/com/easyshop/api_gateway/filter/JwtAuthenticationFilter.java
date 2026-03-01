package com.easyshop.api_gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.function.Consumer;

@Component
public class JwtAuthenticationFilter   implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        ServerHttpRequest request = (ServerHttpRequest) exchange.getRequest();
        String path = request.getURI().getPath().toString();
        String method = request.getMethod().toString();

        //public end point
        if (path.contains("/auth/login") || path.contains("/auth/register")) {
            return chain.filter(exchange); // Let it pass
        }

        //checking if token is present or not
        String authHeader = request.getHeaders().getFirst("Authorization");
        if(authHeader == null || !authHeader.startsWith("Bearer ")){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }


        final String SECRET_KEY = "EASYSHOP-HEMANTH-BEHARA-SECRECTKE";
        String token = authHeader.substring(7);

        Claims claims = Jwts.parserBuilder().
                setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody();

        String userId = claims.get("user_id", String.class);
        String role   = claims.get("role", String.class);

        ServerHttpRequest modifiedRequest = (ServerHttpRequest) exchange.getRequest().mutate().header("User-ID",userId).build();

        ServerWebExchange modifiedExchange = exchange.mutate().request((Consumer<org.springframework.http.server.reactive.ServerHttpRequest.Builder>) modifiedRequest).build();

        return chain.filter(modifiedExchange);

    }

    @Override
    public int getOrder() {
        // Run after logging filter but before other filters
        return Ordered.HIGHEST_PRECEDENCE + 10;
    }
}

