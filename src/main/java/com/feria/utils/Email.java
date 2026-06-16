package com.feria.utils;

import java.util.regex.Pattern;

public record Email(String email) {
    public static final String REGEX_EMAIL ="^[A-Za-z0-9+_.-]{2,}@(.+)$";
    public static final Pattern PATTERN = Pattern.compile(REGEX_EMAIL);

    public Email {
        if(email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email vacio es invalido");
        }
        if(!PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Email no valido");
        }
    }
}
