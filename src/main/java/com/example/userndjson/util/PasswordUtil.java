
package com.example.userndjson.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    public static String hash(String rawPassword, int cost) {
        int workFactor = cost > 0 ? cost : 12; // default 12
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt(workFactor));
    }

    public static boolean verify(String rawPassword, String hash) {
        if (rawPassword == null || hash == null) return false;
        return BCrypt.checkpw(rawPassword, hash);
    }
}
