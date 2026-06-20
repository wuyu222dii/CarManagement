package com.wfit.carmanagement.domain;

public class TokenThreadLocal {
    private static final ThreadLocal<Long> userId = new ThreadLocal<>();

    public static Long getUserId() {
        return userId.get();
    }

    public static void setUserId(Long userId) {
        TokenThreadLocal.userId.set(userId);
    }

    public static void removeUserId() {
        userId.remove();
    }
}
