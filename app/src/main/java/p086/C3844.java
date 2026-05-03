package p086;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import p085.C3006;
import p085.C3069;

/* JADX INFO: renamed from: ʾˉ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3844 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Dialog f10546 = null;

    /* JADX INFO: renamed from: ʾˉ.ˊ$ʻ, reason: contains not printable characters */
    class C3845 implements AdapterView.OnItemClickListener {
        C3845() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            try {
                String str = C3069.f9219;
                C3069.m8111(7);
                C3069.f9230.m8210(((Integer) C3069.f9249.getItem(i)).intValue());
            } catch (Exception e) {
                C3069.m8102("LuckyPatcher (ContextMenu): Error open! " + e);
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˊ$ʼ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3846 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3846() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C3069.f9267 = "";
            C3069.m8102("");
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8380() {
        Dialog dialog = this.f10546;
        if (dialog != null) {
            dialog.dismiss();
            this.f10546 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Dialog m8381() {
        try {
            C3069.m8102("Menu Dialog create.");
            C3069 c3069 = C3069.f9230;
            if (c3069 == null || c3069.mo1909() == null) {
                m8380();
            }
            C3006 c3006 = new C3006(C3069.f9230.mo1909());
            ArrayAdapter arrayAdapter = C3069.f9249;
            if (arrayAdapter != null) {
                arrayAdapter.setNotifyOnChange(true);
                c3006.m8023(C3069.f9249, new C3845());
            }
            c3006.m8032(new DialogInterfaceOnCancelListenerC3846());
            return c3006.m8006();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8382() {
        if (this.f10546 == null) {
            this.f10546 = m8381();
        }
        Dialog dialog = this.f10546;
        if (dialog != null) {
            dialog.show();
        }
    }
}
