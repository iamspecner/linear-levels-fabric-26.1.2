package com.iamspecner.linearlevels;

public class LinearLevelsConfig {

    public static boolean modEnabled = true;

    public static int xpPerLevel = 10;

    private static LinearLevelsConfig INSTANCE;

    public static LinearLevelsConfig get() {
        if (INSTANCE == null) {
            INSTANCE = new LinearLevelsConfig();
        }
        return INSTANCE;
    }
}