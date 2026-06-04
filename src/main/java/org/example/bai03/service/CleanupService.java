package org.example.bai03.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CleanupService {

    private final RefreshTokenService
            refreshTokenService;

    public void runCleanup() {

        refreshTokenService
                .cleanupExpiredTokens();
    }
}