package com.example.project;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Tài khoản lưu cục bộ (demo, chưa có server). Mật khẩu được băm PBKDF2 + salt ngẫu nhiên. */
public final class AuthStore {
    private static final String PREFS = "auth";
    private static final String KEY_CURRENT = "current_email";
    private static final int ITERATIONS = 60_000;

    private AuthStore() {}

    private static SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    private static String key(String email, String field) {
        return "u_" + email.trim().toLowerCase() + "_" + field;
    }

    public static boolean exists(Context c, String email) {
        return sp(c).contains(key(email, "pw"));
    }

    public static boolean register(Context c, String name, String email, String password) {
        if (exists(c, email)) return false;
        sp(c).edit().putString(key(email, "name"), name)
                .putString(key(email, "pw"), hash(password, newSalt())).apply();
        return true;
    }

    public static boolean login(Context c, String email, String password) {
        String stored = sp(c).getString(key(email, "pw"), null);
        if (stored == null || !verify(password, stored)) return false;
        sp(c).edit().putString(KEY_CURRENT, email.trim().toLowerCase()).apply();
        return true;
    }

    public static boolean resetPassword(Context c, String email, String newPassword) {
        if (!exists(c, email)) return false;
        sp(c).edit().putString(key(email, "pw"), hash(newPassword, newSalt())).apply();
        return true;
    }

    public static boolean isLoggedIn(Context c) { return currentEmail(c) != null; }

    public static String currentEmail(Context c) { return sp(c).getString(KEY_CURRENT, null); }

    public static String currentName(Context c) {
        String e = currentEmail(c);
        return e == null ? null : sp(c).getString(key(e, "name"), e);
    }

    public static void logout(Context c) { sp(c).edit().remove(KEY_CURRENT).apply(); }

    private static byte[] newSalt() {
        byte[] s = new byte[16];
        new SecureRandom().nextBytes(s);
        return s;
    }

    private static byte[] pbkdf2(String password, byte[] salt) {
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1")
                    .generateSecret(new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, 256))
                    .getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String hash(String password, byte[] salt) {
        return Base64.encodeToString(salt, Base64.NO_WRAP) + ":"
                + Base64.encodeToString(pbkdf2(password, salt), Base64.NO_WRAP);
    }

    private static boolean verify(String password, String stored) {
        String[] parts = stored.split(":");
        if (parts.length != 2) return false;
        byte[] salt = Base64.decode(parts[0], Base64.NO_WRAP);
        byte[] expected = Base64.decode(parts[1], Base64.NO_WRAP);
        return MessageDigest.isEqual(expected, pbkdf2(password, salt));
    }
}
