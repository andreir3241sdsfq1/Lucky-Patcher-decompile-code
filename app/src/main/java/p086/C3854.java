package p086;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.AbstractC0649;
import p037.C2604;
import p085.C3069;
import p085.C3599;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3854 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static C3599 f10560;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    String f10561 = "";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    String f10562 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    AbstractC0649 f10563 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    Dialog f10564 = null;

    /* JADX INFO: renamed from: ʾˉ.ˏ$ʻ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3855 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3855() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (C3069.f9268) {
                C2604.m7017();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˏ$ʼ, reason: contains not printable characters */
    class RunnableC3856 implements Runnable {
        RunnableC3856() {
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
    public static C3854 m8392() {
        return new C3854();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8393() {
        Dialog dialog = this.f10564;
        if (dialog != null) {
            dialog.dismiss();
            this.f10564 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m8394() {
        Dialog dialog = this.f10564;
        return dialog != null && dialog.isShowing();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public Dialog m8395() {
        f10560 = new C3599(C3069.f9230.mo1909(), false);
        if (this.f10561.equals("")) {
            this.f10561 = C2604.m7144(R.string.download);
        }
        f10560.m8296(this.f10561);
        f10560.m8291(true);
        f10560.m8297(new DialogInterfaceOnCancelListenerC3855());
        return f10560.m8287();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m8396(boolean z) {
        Dialog dialog = this.f10564;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m8397(String str) {
        this.f10561 = str;
        if (f10560 == null) {
            m8395();
        }
        f10560.m8296(this.f10561);
        C3069.f9230.mo1909().runOnUiThread(new RunnableC3856());
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m8398() {
        if (this.f10564 == null) {
            this.f10564 = m8395();
        }
        Dialog dialog = this.f10564;
        if (dialog != null) {
            dialog.show();
        }
    }
}
