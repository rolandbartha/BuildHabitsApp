package net.rolandbrt.buildhabits.utils;

import java.text.DecimalFormat;

public class Util {
    public static final DecimalFormat df = new DecimalFormat("#.#");
    public static final String STORAGE_NAME = "storage";

    public static String serializeBooleanArray(boolean[] array) {
        StringBuilder sb = new StringBuilder();
        for (boolean b : array) sb.append(b ? '1' : '0');
        return sb.toString();
    }

    public static boolean[] deserializeBooleanArray(String str) {
        boolean[] array = new boolean[str.length()];
        for (int i = 0; i < str.length(); i++)
            array[i] = str.charAt(i) == '1';
        return array;
    }
}
