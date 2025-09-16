package com.example.jwt.Services;

import com.example.jwt.Enity.RefreshToken;
import com.example.jwt.Enity.User;
import com.example.jwt.Repository.RefreshTokenRepository;
import com.example.jwt.Repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    @Value("${jwt.refresh.expiration}")
    private Long refreshTokenDurationSec;

    private final String SECRET = "techworld1234567890techworld1234567890techworld12345";
    private final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes()); // convert string to secret key
    }

    private final RefreshTokenRepository refreshTokenRepository;

    private final UserRepository userRepository;

    public RefreshToken createRefreshToken(Integer userId) {
        RefreshToken refreshToken = new RefreshToken();

        User user = userRepository.findById(userId).orElse(null);

        String refreshTokenValue = Jwts.builder()
                .setSubject(user.getId().toString())
                .setIssuedAt(new Date())
                .setExpiration(Date.from(Instant.now().plusSeconds(refreshTokenDurationSec)))
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();

        refreshToken.setUser(user);
        refreshToken.setToken(refreshTokenValue);
        refreshToken.setExpiryDate(Instant.now().plusSeconds(refreshTokenDurationSec));

        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token expired. Please login again.");
        }
        return token;
    }

    @Transactional
    public void deleteByUserId(Integer userId) {
        User user = userRepository.findById(userId).orElse(null);
        refreshTokenRepository.deleteByUser(user);
    }

}
