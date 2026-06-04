package org.example.bai03.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai03.service.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestParam Long userId, @RequestParam String deviceId) {
        refreshTokenService.logoutDevice(userId, deviceId);
        return ResponseEntity.ok(
                "Logout thiết bị thành công"
        );
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<?> logoutAllDevices(@RequestParam Long userId) {
        refreshTokenService.logoutAllDevices(userId);
        return ResponseEntity.ok(
                "Đã logout tất cả thiết bị"
        );
    }
}