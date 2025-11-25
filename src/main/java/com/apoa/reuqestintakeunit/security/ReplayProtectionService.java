package com.apoa.reuqestintakeunit.security;

import java.security.MessageDigest;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ReplayProtectionService {

    private static final Set<String> HASH_CACHE = ConcurrentHashMap.newKeySet();

    public static boolean isReplay(String content) {
        String hash = sha256(content);
        return !HASH_CACHE.add(hash);
    }

    private static String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Hashing failed");
        }
    }
}
