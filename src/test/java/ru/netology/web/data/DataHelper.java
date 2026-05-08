package ru.netology.web.data;

import lombok.Value;

public class DataHelper {
    private DataHelper() {
    }

    @Value
    public static class AuthInfo {
        private String login;
        private String password;
    }

    public static AuthInfo getAuthInfo() {
        return new AuthInfo("vasya", "qwerty123");
    }


    @Value
    public static class VerificationCode {
        private String code;
    }

    public static VerificationCode getVerificationCode() {
        return new VerificationCode("12345");
    }

    public static cardInfo getFirstCardInfo() {
        return new cardInfo("5559 0000 0000 0001", "92df3f1c-a033-48e6-8390-206f6b1f56c0");
    }

    public static cardInfo getSecondCardInfo() {
        return new cardInfo("5559 0000 0000 0002", "0f3f5c2a-249e-4c3d-8287-09f7a039391d");
    }

    public static int generateValidAmount(int balance){
        return Math.abs(balance) / 10;
    }

    public static int generateInvalidAmount(int balance){
        return Math.abs(balance) + 1;
    }

    @Value
    public static class cardInfo {
        String number;
        String testId;
    }
}

