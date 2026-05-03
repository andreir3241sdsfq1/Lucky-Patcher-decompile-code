package p128;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: ᴵᴵ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4234 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static Handler m9510() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
