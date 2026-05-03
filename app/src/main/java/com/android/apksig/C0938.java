package com.android.apksig;

/* JADX INFO: renamed from: com.android.apksig.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0938 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static /* synthetic */ AssertionError m3554(String str, Throwable th) {
        try {
            return (AssertionError) AssertionError.class.getDeclaredConstructor(String.class, Throwable.class).newInstance(str, th);
        } catch (Exception unused) {
            return new AssertionError(str);
        }
    }
}
