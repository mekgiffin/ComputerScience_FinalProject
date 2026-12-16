package org.example.util;

public class Util {
    /**
     * transfer every word in a string to title case
     * @param str the string being transformed
     * @return the title cased string
     */
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        String result = "";
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result += words[i].substring(0,1).toUpperCase() + words[i].substring(1).toLowerCase();
            }
            if ( i < words.length -1) {
                result += " ";
            }
        }
        return result;
    }
}
