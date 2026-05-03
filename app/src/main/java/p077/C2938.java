package p077;

/* JADX INFO: renamed from: ʽﾞ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2938 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String m7884(int i, int i2, String str) {
        if (i < 0) {
            return C2956.m7924("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return C2956.m7924("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static String m7885(int i, int i2, String str) {
        if (i < 0) {
            return C2956.m7924("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return C2956.m7924("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static String m7886(int i, int i2, int i3) {
        return (i < 0 || i > i3) ? m7885(i, i3, "start index") : (i2 < 0 || i2 > i3) ? m7885(i2, i3, "end index") : C2956.m7924("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m7887(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m7888(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m7889(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalArgumentException(C2956.m7924(str, Integer.valueOf(i)));
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static void m7890(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalArgumentException(C2956.m7924(str, Long.valueOf(j)));
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static void m7891(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(C2956.m7924(str, obj));
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m7892(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalArgumentException(C2956.m7924(str, obj, obj2));
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static int m7893(int i, int i2) {
        return m7894(i, i2, "index");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static int m7894(int i, int i2, String str) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(m7884(i, i2, str));
        }
        return i;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static <T> T m7895(T t) {
        t.getClass();
        return t;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static <T> T m7896(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static int m7897(int i, int i2) {
        return m7898(i, i2, "index");
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static int m7898(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(m7885(i, i2, str));
        }
        return i;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static void m7899(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(m7886(i, i2, i3));
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static void m7900(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static void m7901(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static void m7902(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(C2956.m7924(str, obj));
        }
    }
}
