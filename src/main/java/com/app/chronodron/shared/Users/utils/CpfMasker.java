package com.app.chronodron.shared.Users.utils;

public final class CpfMasker {

    private CpfMasker() {
    }

    public static String mask(String cpf) {
        if (cpf == null) {
            return "inválido";
        }

        String digits = cpf.replaceAll("\\D", "");
        return digits.length() >= 2
                ? "***" + digits.substring(digits.length() - 2)
                : "inválido";
    }

}
