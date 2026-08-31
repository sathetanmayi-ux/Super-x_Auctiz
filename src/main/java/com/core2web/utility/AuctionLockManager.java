package com.core2web.utility;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class AuctionLockManager {

    private static final Map<String, Object> LOCKS =
            new ConcurrentHashMap<>();

    private AuctionLockManager() {
    }

    public static Object getLock(
            String auctionId) {

        return LOCKS.computeIfAbsent(
                auctionId,
                id -> new Object()
        );
    }
}