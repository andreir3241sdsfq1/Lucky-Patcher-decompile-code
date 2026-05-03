package p043;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: ʼᐧ.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C2750 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Object f7669 = new Object();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Context f7670;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static synchronized void m7469(Context context) {
        if (f7670 != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f7670 = context.getApplicationContext();
        }
    }
}
