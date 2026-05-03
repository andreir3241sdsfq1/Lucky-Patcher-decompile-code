package p086;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import p085.C3006;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3847 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Dialog f10549 = null;

    /* JADX INFO: renamed from: ʾˉ.ˋ$ʻ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3848 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3848() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
            C3069.f9230.m8210(R.string.set_switchers_def);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˋ$ʼ, reason: contains not printable characters */
    class C3849 implements AdapterView.OnItemClickListener {
        C3849() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            try {
                C3069.f9230.m8210(((Integer) C3069.f9249.getItem(i)).intValue());
                C3069.f9249.notifyDataSetChanged();
            } catch (Exception e) {
                C3069.m8102("LuckyPatcher (ContextMenu): Error open! " + e);
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˋ$ʽ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3850 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3850() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C3069.f9267 = "";
            C3069.m8102("");
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8383() {
        Dialog dialog = this.f10549;
        if (dialog != null) {
            dialog.dismiss();
            this.f10549 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Dialog m8384() {
        try {
            C3069.m8102("Menu Dialog create.");
            C3069 c3069 = C3069.f9230;
            if (c3069 == null || c3069.mo1909() == null) {
                m8383();
            }
            C3006 c3006 = new C3006(C3069.f9230.mo1909());
            c3006.m8011(R.string.set_switchers_def, new DialogInterfaceOnClickListenerC3848());
            ArrayAdapter arrayAdapter = C3069.f9249;
            if (arrayAdapter != null) {
                arrayAdapter.setNotifyOnChange(true);
                c3006.m8024(true);
                c3006.m8023(C3069.f9249, new C3849());
            }
            c3006.m8032(new DialogInterfaceOnCancelListenerC3850());
            return c3006.m8006();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8385() {
        if (this.f10549 == null) {
            this.f10549 = m8384();
        }
        Dialog dialog = this.f10549;
        if (dialog != null) {
            dialog.show();
        }
    }
}
