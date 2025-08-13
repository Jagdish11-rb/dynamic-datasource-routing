package com.test.dynamic_datasoure_manager;

public class BankContext {
    private static final ThreadLocal<String> currentBank = new ThreadLocal<>();

    public static void setBankCode(String bankCode) {
        currentBank.set(bankCode);
    }

    public static String getBankCode() {
        return currentBank.get();
    }

    public static void clear() {
        currentBank.remove();
    }
}
