package com.feria.utils;

import java.util.regex.Pattern;

public record Telefono(String numbers) {
    public static final String REGEX_NUMBER ="^\\d{8,15}$";
    public static final Pattern PATTERN = Pattern.compile(REGEX_NUMBER);

    public Telefono {
        if(numbers == null ||  numbers.isBlank()) {
            throw new IllegalArgumentException("Numero vacio es invalido");
        }
        if(!PATTERN.matcher(numbers).matches()) {
            throw new IllegalArgumentException("Numero no valido");
        }
    }
}