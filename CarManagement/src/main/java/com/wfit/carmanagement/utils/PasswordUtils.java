package com.wfit.carmanagement.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public final class PasswordUtils {

    private static final PasswordEncoder ENCODER = new BCryptPasswordEncoder();

    private PasswordUtils() {
    }

    public static String encode(String rawPassword) {
        return ENCODER.encode(rawPassword);
    }

    /**
     * 校验密码：优先 BCrypt；兼容历史 MD5 密文
     */
    public static boolean matches(String rawPassword, String storedHash) {
        if (rawPassword == null || storedHash == null) {
            return false;
        }
        if (storedHash.startsWith("$2a$") || storedHash.startsWith("$2b$") || storedHash.startsWith("$2y$")) {
            return ENCODER.matches(rawPassword, storedHash);
        }
        return storedHash.equals(Utils.getMD5Hash(rawPassword));
    }

    /**
     * 登录成功后若仍为 MD5，升级为 BCrypt
     */
    public static String upgradeIfLegacy(String rawPassword, String storedHash) {
        if (storedHash != null && !storedHash.startsWith("$2")) {
            return encode(rawPassword);
        }
        return storedHash;
    }
}
