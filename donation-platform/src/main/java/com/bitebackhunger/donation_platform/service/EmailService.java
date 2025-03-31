package com.bitebackhunger.donation_platform.service;

public interface EmailService {
    void sendPaymentConfirmationEmail(String to, String name, double amount);
} 