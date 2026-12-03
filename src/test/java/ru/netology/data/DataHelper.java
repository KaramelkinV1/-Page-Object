package ru.netology.data;

import lombok.Value;

import java.util.Random;

public class DataHelper {
    private DataHelper() {
    }

    @Value
    public static class AuthInfo {
        String login;
        String password;
    }

    public static AuthInfo getAuthInfo() {
        return new AuthInfo("vasya", "qwerty123");
    }

    @Value
    public static class VerificationCode {
        String code;
    }

    public static VerificationCode getVerificationCode() {
        return new VerificationCode("12345");
    }

    @Value
    public static class CardInfo {
        String cardNumber;
        String last4;
    }

    public static CardInfo getFirstCard() {
        return new CardInfo("5559 0000 0000 0001", "0001");
    }

    public static CardInfo getSecondCard() {
        return new CardInfo("5559 0000 0000 0002", "0002");
    }

    // случайная сумма от 1 до баланса включительно
    public static int generateValidAmount(int balance) {
        int max = Math.max(balance, 1);
        return new Random().nextInt(max) + 1;
    }

    // сумма, превышающая баланс
    public static int generateInvalidAmount(int balance) {
        return Math.abs(balance) + new Random().nextInt(10_000) + 1;
    }
}