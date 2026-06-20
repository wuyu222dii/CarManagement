package com.wfit.carmanagement.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilsTest {

    @Test
    void encodeAndMatchWithBcrypt() {
        String raw = "111111";
        String encoded = PasswordUtils.encode(raw);
        assertTrue(encoded.startsWith("$2"));
        assertTrue(PasswordUtils.matches(raw, encoded));
        assertFalse(PasswordUtils.matches("wrong", encoded));
    }

    @Test
    void matchesLegacyMd5() {
        String md5 = Utils.getMD5Hash("111111");
        assertTrue(PasswordUtils.matches("111111", md5));
    }

    @Test
    void upgradeIfLegacyReturnsBcryptForMd5() {
        String md5 = Utils.getMD5Hash("111111");
        String upgraded = PasswordUtils.upgradeIfLegacy("111111", md5);
        assertTrue(upgraded.startsWith("$2"));
        assertTrue(PasswordUtils.matches("111111", upgraded));
    }

    @Test
    void upgradeIfLegacyKeepsBcrypt() {
        String encoded = PasswordUtils.encode("secret");
        assertEquals(encoded, PasswordUtils.upgradeIfLegacy("secret", encoded));
    }
}
