package com.baldev.patterns.proxy.protection;

public class SecurityContext {

    // Thread-local storage for current user's role
    private static final ThreadLocal<String> currentUserRole = new ThreadLocal<>();

    // Set role for current thread (e.g., during login/request start)
    public static void setCurrentUserRole(String role) {
        currentUserRole.set(role);
    }

    // Get role for current thread
    public static String getCurrentUserRole() {
        return currentUserRole.get();
    }

    // Clear after request is done (VERY important to avoid leaks)
    public static void clear() {
        currentUserRole.remove();
    }
}
