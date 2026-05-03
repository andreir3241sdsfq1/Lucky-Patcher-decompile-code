package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.material.snackbar.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1188 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static C1188 f4107;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object f4108 = new Object();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Handler f4109 = new Handler(Looper.getMainLooper(), new C1189());

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C1191 f4110;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C1191 f4111;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.ʿ$ʻ, reason: contains not printable characters */
    class C1189 implements Handler.Callback {
        C1189() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C1188.this.m4591((C1191) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.ʿ$ʼ, reason: contains not printable characters */
    interface InterfaceC1190 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m4594(int i);
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.ʿ$ʽ, reason: contains not printable characters */
    private static class C1191 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final WeakReference<InterfaceC1190> f4113;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f4114;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f4115;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean m4595(InterfaceC1190 interfaceC1190) {
            return interfaceC1190 != null && this.f4113.get() == interfaceC1190;
        }
    }

    private C1188() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean m4587(C1191 c1191, int i) {
        InterfaceC1190 interfaceC1190 = c1191.f4113.get();
        if (interfaceC1190 == null) {
            return false;
        }
        this.f4109.removeCallbacksAndMessages(c1191);
        interfaceC1190.m4594(i);
        return true;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static C1188 m4588() {
        if (f4107 == null) {
            f4107 = new C1188();
        }
        return f4107;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean m4589(InterfaceC1190 interfaceC1190) {
        C1191 c1191 = this.f4110;
        return c1191 != null && c1191.m4595(interfaceC1190);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m4590(C1191 c1191) {
        int i = c1191.f4114;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.f4109.removeCallbacksAndMessages(c1191);
        Handler handler = this.f4109;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c1191), i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m4591(C1191 c1191) {
        synchronized (this.f4108) {
            try {
                if (this.f4110 == c1191 || this.f4111 == c1191) {
                    m4587(c1191, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m4592(InterfaceC1190 interfaceC1190) {
        synchronized (this.f4108) {
            try {
                if (m4589(interfaceC1190)) {
                    C1191 c1191 = this.f4110;
                    if (!c1191.f4115) {
                        c1191.f4115 = true;
                        this.f4109.removeCallbacksAndMessages(c1191);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m4593(InterfaceC1190 interfaceC1190) {
        synchronized (this.f4108) {
            try {
                if (m4589(interfaceC1190)) {
                    C1191 c1191 = this.f4110;
                    if (c1191.f4115) {
                        c1191.f4115 = false;
                        m4590(c1191);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
