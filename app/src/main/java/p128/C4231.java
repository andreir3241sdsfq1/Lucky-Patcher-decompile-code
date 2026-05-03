package p128;

import android.graphics.Typeface;
import android.os.Handler;
import p128.C4239;
import p128.C4245;

/* JADX INFO: renamed from: ᴵᴵ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4231 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C4245.C4248 f11571;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Handler f11572;

    /* JADX INFO: renamed from: ᴵᴵ.ʻ$ʻ, reason: contains not printable characters */
    class RunnableC4232 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C4245.C4248 f11573;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Typeface f11574;

        RunnableC4232(C4245.C4248 c4248, Typeface typeface) {
            this.f11573 = c4248;
            this.f11574 = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11573.mo9547(this.f11574);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ʻ$ʼ, reason: contains not printable characters */
    class RunnableC4233 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C4245.C4248 f11576;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f11577;

        RunnableC4233(C4245.C4248 c4248, int i) {
            this.f11576 = c4248;
            this.f11577 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11576.mo9546(this.f11577);
        }
    }

    C4231(C4245.C4248 c4248, Handler handler) {
        this.f11571 = c4248;
        this.f11572 = handler;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m9507(int i) {
        this.f11572.post(new RunnableC4233(this.f11571, i));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m9508(Typeface typeface) {
        this.f11572.post(new RunnableC4232(this.f11571, typeface));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m9509(C4239.C4244 c4244) {
        if (c4244.m9535()) {
            m9508(c4244.f11600);
        } else {
            m9507(c4244.f11601);
        }
    }
}
