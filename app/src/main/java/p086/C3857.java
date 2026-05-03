package p086;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.AbstractC0649;
import androidx.fragment.app.ActivityC0618;
import p037.C2604;
import p085.C3069;
import p085.C3599;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3857 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static C3599 f10567;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean f10568 = false;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    String f10569 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    String f10570 = "";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    AbstractC0649 f10571 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    ActivityC0618 f10572 = null;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    Dialog f10573 = null;

    /* JADX INFO: renamed from: ʾˉ.ˑ$ʻ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3858 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3858() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (C3069.f9268) {
                C2604.m7017();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˑ$ʼ, reason: contains not printable characters */
    class RunnableC3859 implements Runnable {
        RunnableC3859() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m1907().m2110();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˑ$ʽ, reason: contains not printable characters */
    class RunnableC3860 implements Runnable {
        RunnableC3860() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m1907().m2110();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˑ$ʾ, reason: contains not printable characters */
    class RunnableC3861 implements Runnable {
        RunnableC3861() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m1907().m2110();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˑ$ʿ, reason: contains not printable characters */
    class RunnableC3862 implements Runnable {
        RunnableC3862() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m1907().m2110();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˑ$ˆ, reason: contains not printable characters */
    class RunnableC3863 implements Runnable {
        RunnableC3863() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m1907().m2110();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˑ$ˈ, reason: contains not printable characters */
    class RunnableC3864 implements Runnable {
        RunnableC3864() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m1907().m2110();
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C3857 m8399() {
        return new C3857();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8400() {
        Dialog dialog = this.f10573;
        if (dialog != null) {
            dialog.dismiss();
            this.f10573 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m8401() {
        C3599 c3599 = f10567;
        return c3599 != null && c3599.m8289();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public Dialog m8402() {
        C3599 c3599 = new C3599(C3069.f9230.mo1909(), this.f10568);
        f10567 = c3599;
        c3599.m8294();
        if (this.f10570.equals("")) {
            this.f10570 = C2604.m7144(R.string.download);
        }
        f10567.m8300(this.f10570);
        if (this.f10569.equals("")) {
            this.f10569 = C2604.m7144(R.string.wait);
        }
        f10567.m8296(this.f10569);
        f10567.m8293(R.drawable.ic_wait);
        f10567.m8291(false);
        f10567.m8297(new DialogInterfaceOnCancelListenerC3858());
        return f10567.m8287();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m8403(boolean z) {
        Dialog dialog = this.f10573;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m8404(boolean z, Activity activity) {
        if (f10567 == null) {
            m8402();
        }
        if (z) {
            f10567.m8299("");
        } else {
            f10567.m8299("%1d/%2d");
        }
        if (z) {
            f10567.m8292();
        } else {
            f10567.m8294();
        }
        try {
            if (!C2604.m7207()) {
                String str = C3069.f9219;
                C3069.m8114(new RunnableC3860());
            } else {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m1907().m2110();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m8405(int i) {
        if (f10567 == null) {
            m8402();
        }
        f10567.m8295(i);
        try {
            if (C2604.m7207()) {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m1907().m2110();
                }
            } else {
                String str = C3069.f9219;
                C3069.m8114(new RunnableC3861());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8406(String str) {
        this.f10569 = str;
        if (f10567 == null) {
            m8402();
        }
        f10567.m8296(this.f10569);
        try {
            if (C2604.m7207()) {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m1907().m2110();
                }
            } else {
                String str2 = C3069.f9219;
                C3069.m8114(new RunnableC3859());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m8407(int i) {
        if (f10567 == null) {
            m8402();
        }
        f10567.m8298(i);
        try {
            if (C2604.m7207()) {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m1907().m2110();
                }
            } else {
                String str = C3069.f9219;
                C3069.m8114(new RunnableC3863());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m8408(String str) {
        if (f10567 == null) {
            m8402();
        }
        f10567.m8299(str);
        try {
            if (C2604.m7207()) {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m1907().m2110();
                }
            } else {
                String str2 = C3069.f9219;
                C3069.m8114(new RunnableC3862());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m8409(String str) {
        this.f10570 = str;
        if (f10567 == null) {
            m8402();
        }
        C3599 c3599 = f10567;
        if (c3599 != null) {
            c3599.m8300(this.f10570);
            try {
                if (C2604.m7207()) {
                    C3069 c3069 = C3069.f9230;
                    if (c3069 != null) {
                        c3069.m1907().m2110();
                    }
                } else {
                    String str2 = C3069.f9219;
                    C3069.m8114(new RunnableC3864());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m8410() {
        if (this.f10573 == null || this.f10568) {
            this.f10573 = m8402();
        }
        Dialog dialog = this.f10573;
        if (dialog != null) {
            dialog.show();
        }
    }
}
