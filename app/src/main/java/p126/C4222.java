package p126;

import android.os.Build;

/* JADX INFO: renamed from: ᐧᐧ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4222 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f11544;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private InterfaceC4223 f11545;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Object f11546;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f11547;

    /* JADX INFO: renamed from: ᐧᐧ.ʾ$ʻ, reason: contains not printable characters */
    public interface InterfaceC4223 {
        /* JADX INFO: renamed from: ʻ */
        void mo1971();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m9498() {
        while (this.f11547) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9499() {
        synchronized (this) {
            try {
                if (this.f11544) {
                    return;
                }
                this.f11544 = true;
                this.f11547 = true;
                InterfaceC4223 interfaceC4223 = this.f11545;
                Object obj = this.f11546;
                if (interfaceC4223 != null) {
                    try {
                        interfaceC4223.mo1971();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f11547 = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null && Build.VERSION.SDK_INT >= 16) {
                    C4220.m9496(obj).cancel();
                }
                synchronized (this) {
                    this.f11547 = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m9500() {
        boolean z;
        synchronized (this) {
            z = this.f11544;
        }
        return z;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m9501(InterfaceC4223 interfaceC4223) {
        synchronized (this) {
            try {
                m9498();
                if (this.f11545 == interfaceC4223) {
                    return;
                }
                this.f11545 = interfaceC4223;
                if (this.f11544 && interfaceC4223 != null) {
                    interfaceC4223.mo1971();
                }
            } finally {
            }
        }
    }
}
