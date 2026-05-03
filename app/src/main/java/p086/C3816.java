package p086;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;
import p038.C2692;
import p085.C3006;
import p085.C3069;
import p085.C3591;
import ru.aaaaabai.installer.MainActivity;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3816 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Dialog f10493 = null;

    /* JADX INFO: renamed from: ʾˉ.ʿ$ʻ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3817 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10494;

        /* JADX INFO: renamed from: ʾˉ.ʿ$ʻ$ʻ, reason: contains not printable characters */
        class RunnableC3818 implements Runnable {
            RunnableC3818() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2604.m7198(C3069.m8089().getPackageManager().getPackageInfo(DialogInterfaceOnClickListenerC3817.this.f10494.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.processName);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
                C2604.m7289(DialogInterfaceOnClickListenerC3817.this.f10494.f10070);
            }
        }

        DialogInterfaceOnClickListenerC3817(C3591 c3591) {
            this.f10494 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                Intent launchIntentForPackage = C3069.m8092().getLaunchIntentForPackage(this.f10494.f10070);
                if (C3069.f9268) {
                    new Thread(new RunnableC3818()).start();
                } else {
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(launchIntentForPackage);
                    }
                }
            } catch (Exception unused) {
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.error_launch), 1).show();
            }
            C3816.this.m8371();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8371() {
        Dialog dialog = this.f10493;
        if (dialog != null) {
            dialog.dismiss();
            this.f10493 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Dialog m8372() {
        C3069.m8102("Integrate Dalvik Code Dialog create.");
        C3591 c3591 = C3069.f9238;
        C3069 c3069 = C3069.f9230;
        if (c3069 == null || c3069.mo1909() == null) {
            m8371();
        }
        LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.patchdialog, null);
        TextView textView = (TextView) ((LinearLayout) linearLayout.findViewById(R.id.patchbodyscroll).findViewById(R.id.dialogbodypatch)).findViewById(R.id.patchdesc);
        try {
            C2692 c2692 = new C2692();
            c2692.f7313 = true;
            c2692.f7338 = false;
            C3069.m8106(textView, C3069.f9233, c2692);
            textView.setText(C2604.m7054(C2604.m7144(R.string.integrate_dalvik_code_dialog_good_message), "#00FF00", ""));
            textView.setTextAppearance(C3069.f9230.mo1909(), C3069.m8094());
        } catch (Exception e) {
            e.printStackTrace();
        }
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        c3006.m8036(R.drawable.ic_angel);
        c3006.m8021(C2604.m7144(R.string.integrate_dalvik_code_dialog_title));
        return c3006.m8026(true).m8009(C2604.m7144(R.string.ok), null).m8041(R.string.launchbutton, new DialogInterfaceOnClickListenerC3817(c3591)).m8019(linearLayout).m8006();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8373() {
        if (this.f10493 == null) {
            this.f10493 = m8372();
        }
        Dialog dialog = this.f10493;
        if (dialog != null) {
            dialog.show();
        }
    }
}
