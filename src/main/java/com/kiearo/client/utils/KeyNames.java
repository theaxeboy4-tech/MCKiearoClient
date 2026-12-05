package com.kiearo.client.utils;

public class KeyNames {
    public static String name(int k) {
        if (k <= 0) return "NONE";
        if ((k >= 65 && k <= 90) || (k >= 48 && k <= 57)) return String.valueOf((char) k);
        if (k >= 290 && k <= 301) return "F" + (k - 289);
        if (k >= 320 && k <= 329) return "NUM" + (k - 320);
        switch (k) {
            case 32: return "SPACE";
            case 256: return "ESC";
            case 257: return "ENTER";
            case 258: return "TAB";
            case 259: return "BACKSPACE";
            case 260: return "INSERT";
            case 261: return "DELETE";
            case 262: return "RIGHT";
            case 263: return "LEFT";
            case 264: return "DOWN";
            case 265: return "UP";
            case 266: return "PGUP";
            case 267: return "PGDN";
            case 268: return "HOME";
            case 269: return "END";
            case 280: return "CAPS";
            case 340: return "LSHIFT";
            case 341: return "LCTRL";
            case 342: return "LALT";
            case 344: return "RSHIFT";
            case 345: return "RCTRL";
            case 346: return "RALT";
            case 44: return ",";
            case 46: return ".";
            case 47: return "/";
            case 59: return ";";
            case 91: return "[";
            case 93: return "]";
            default: return "KEY" + k;
        }
    }
}
