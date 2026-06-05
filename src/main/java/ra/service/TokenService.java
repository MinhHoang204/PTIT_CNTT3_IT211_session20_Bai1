package ra.service;

import ra.entity.Employee;
import ra.entity.Role;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class TokenService {
    public String generateAccessToken(Employee employee) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(
                "roles",
                employee.getRoles()
                        .stream()
                        .map(Role::getName)
                        .toList()
        );

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(employee.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 15 * 60 * 1000
                        )
                )
                .signWith(secretKey)
                .compact();
    }

    public String generateRefreshToken(Employee employee){
        return Jwts.builder()
                .setSubject(employee.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 7L * 24 * 60 * 60 * 1000
                        )
                )
                .signWith(secretKey)
                .compact();
    }
}