package p055;

import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: renamed from: ʽʽ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2825 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m7549(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m7550(int i, int i2, int i3, String str) {
        if (i < i2) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        if (i <= i3) {
            return i;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m7551(int i) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m7552(int i, int i2) {
        if ((i & i2) == i) {
            return i;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i) + ", but only 0x" + Integer.toHexString(i2) + " are allowed");
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <T> T m7553(T t) {
        t.getClass();
        return t;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static <T> T m7554(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static <T extends CharSequence> T m7555(T t, Object obj) {
        if (TextUtils.isEmpty(t)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return t;
    }
}
