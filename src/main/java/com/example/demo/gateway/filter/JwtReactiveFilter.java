//package com.example.demo.gateway.filter;
//
//import java.nio.charset.StandardCharsets;
//import java.security.Key;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.ReactiveSecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import reactor.core.publisher.Mono;
//
//@Component
//public class JwtReactiveFilter implements WebFilter {
//  private final Key key;
//  public JwtReactiveFilter(@Value("${security.jwt.secret}") String secret) {
//    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//  }
//  @Override
//  public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//    String auth = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
//    if (auth != null && auth.startsWith("Bearer ")) {
//      String token = auth.substring(7);
//      try {
//        Claims claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
//        String username = claims.getSubject();
//        @SuppressWarnings("unchecked")
//        List<String> roles = (List<String>) claims.get("roles");
//        var authorities = roles.stream().map(SimpleGrantedAuthority::new).toList();
//        var authentication = new UsernamePasswordAuthenticationToken(username, token, authorities);
//        return chain.filter(exchange).contextWrite(ReactiveSecurityContextHolder.withAuthentication(authentication));
//      } catch (JwtException e) {
//        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//        return exchange.getResponse().setComplete();
//      }
//    }
//    return chain.filter(exchange);
//  }
//}
