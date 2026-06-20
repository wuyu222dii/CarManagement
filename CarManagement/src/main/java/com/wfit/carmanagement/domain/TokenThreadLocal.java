package com.wfit.carmanagement.domain;

public class TokenThreadLocal {

    private static final ThreadLocal<Long> userId = new ThreadLocal<>();
    private static final ThreadLocal<String> role = new ThreadLocal<>();

    public static Long getUserId() {
        return userId.get();
    }

    public static void setUserId(Long id) {
        userId.set(id);
    }

    public static String getRole() {
        return role.get();
    }

    public static void setRole(String userRole) {
        role.set(userRole);
    }

    public static void clear() {
        userId.remove();
        role.remove();
    }
}
