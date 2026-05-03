package p045;

import p047.C2768;

/* JADX INFO: renamed from: ʼᵎ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2759 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m7475(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m7476(String str) {
        if (C2768.m7496()) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <T> T m7477(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null reference");
    }
}
