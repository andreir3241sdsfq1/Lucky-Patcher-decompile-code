package p086;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.AbstractC0649;
import p037.C2604;
import p085.C3069;
import p085.C3599;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3851 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static C3599 f10553;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    String f10554 = "";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    String f10555 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    AbstractC0649 f10556 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    Dialog f10557 = null;

    /* JADX INFO: renamed from: ʾˉ.ˎ$ʻ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3852 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3852() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (C3069.f9268) {
                C2604.m7017();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˎ$ʼ, reason: contains not printable characters */
    class RunnableC3853 implements Runnable {
        RunnableC3853() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.f9230.m1907().m2110();
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C3851 m8386() {
        return new C3851();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8387() {
        Dialog dialog = this.f10557;
        if (dialog != null) {
            dialog.dismiss();
            this.f10557 = null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Dialog m8388() {
        f10553 = new C3599(C3069.f9230.mo1909(), false);
        if (this.f10555.equals("")) {
            this.f10555 = C2604.m7144(R.string.wait);
        }
        f10553.m8300(this.f10555);
        if (this.f10554.equals("")) {
            this.f10554 = C2604.m7144(R.string.loadpkg);
        }
        f10553.m8296(this.f10554);
        f10553.m8291(true);
        f10553.m8297(new DialogInterfaceOnCancelListenerC3852());
        return f10553.m8287();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m8389(boolean z) {
        Dialog dialog = this.f10557;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m8390(String str) {
        if (f10553 == null) {
            m8388();
        }
        this.f10554 = str;
        f10553.m8296(str);
        C3069.f9230.mo1909().runOnUiThread(new RunnableC3853());
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m8391() {
        if (this.f10557 == null) {
            this.f10557 = m8388();
        }
        Dialog dialog = this.f10557;
        if (dialog != null) {
            dialog.show();
        }
    }
}
