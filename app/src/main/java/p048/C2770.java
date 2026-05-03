package p048;

import android.content.Context;

/* JADX INFO: renamed from: ʼⁱ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2770 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static C2770 f7690 = new C2770();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C2769 f7691 = null;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C2769 m7498(Context context) {
        return f7690.m7499(context);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final synchronized C2769 m7499(Context context) {
        try {
            if (this.f7691 == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f7691 = new C2769(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7691;
    }
}
