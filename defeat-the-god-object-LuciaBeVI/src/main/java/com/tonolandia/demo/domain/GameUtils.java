package com.tonolandia.demo.domain;

public class GameUtils {
    public static int calculateDamage(String type, String mode) {
        return switch (type) {
            case "GUERRERO" -> 12;
            case "MAGO" -> 8;
            default -> 5;
        };
    }
}