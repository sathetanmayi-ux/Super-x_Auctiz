package com.core2web.session;

public final class BuyerSession {
    private static String uid, name, email;

    private BuyerSession() {
    }

    public static void start(String u, String n, String e) {
        uid = u;
        name = n;
        email = e;
    }

    public static String getUid() {
        return uid;
    }

    public static String getDisplayName() {
        return name == null ? "Buyer" : name;
    }

    public static String getEmail() {
        return email == null ? "" : email;
    }

    public static void clear() {
        uid = name = email = null;
    }
}
