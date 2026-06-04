package org.example.bai03.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.bai03.entity.RefreshToken;
import org.example.bai03.entity.User;
import org.example.bai03.repository.RefreshTokenRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshToken createRefreshToken(User user) {

        String deviceId =
                UUID.randomUUID().toString();

        RefreshToken refreshToken =
                RefreshToken.builder()
                        .token(
                                UUID.randomUUID().toString()
                        )
                        .deviceId(deviceId)
                        .expiryDate(
                                Instant.now()
                                        .plus(
                                                7,
                                                ChronoUnit.DAYS
                                        )
                        )
                        .user(user)
                        .build();

        return repository.save(refreshToken);
    }

    @Transactional
    public void logoutDevice(
            Long userId,
            String deviceId
    ) {

        repository.deleteByUserIdAndDeviceId(
                userId,
                deviceId
        );
    }

    @Transactional
    public void logoutAllDevices(Long userId) {

        repository.deleteByUserId(userId);
    }

    @Transactional
    public void cleanupExpiredTokens() {

        repository.deleteByExpiryDateBefore(
                Instant.now()
        );

        System.out.println(
                "Đã cleanup token hết hạn"
        );
    }
}