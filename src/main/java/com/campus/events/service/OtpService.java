package com.campus.events.service;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {
    // Store OTPs temporarily in memory. In production, use Redis with expiration.
    private final Map<String, String> otpStorage = new ConcurrentHashMap<>();

    public void generateAndSendOtp(String email) {
        // Generate a 6-digit OTP
        String otp = String.format("%06d", new Random().nextInt(999999));
        otpStorage.put(email, otp);

        // Simulate sending email by printing to the console
        System.out.println("\n\n=================================================");
        System.out.println("📧 SIMULATED EMAIL SENT TO: " + email);
        System.out.println("🔐 YOUR OTP IS: " + otp);
        System.out.println("=================================================\n\n");
    }

    public boolean validateOtp(String email, String otp) {
        if (email == null || otp == null) {
            return false;
        }
        String storedOtp = otpStorage.get(email);
        if (storedOtp != null && storedOtp.equals(otp)) {
            otpStorage.remove(email); // Invalidate after successful use
            return true;
        }
        return false;
    }
}
