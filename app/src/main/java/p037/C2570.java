package p037;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import java.io.File;
import p085.C3069;
import p086.C3651;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʼˎ.ʻʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2570 extends BroadcastReceiver {

    /* JADX INFO: renamed from: ʼˎ.ʻʻ$ʻ, reason: contains not printable characters */
    class RunnableC2571 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Intent f7025;

        /* JADX INFO: renamed from: ʼˎ.ʻʻ$ʻ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC2572 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC2572() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                try {
                    C2604.m7289(RunnableC2571.this.f7025.getStringExtra("com.ui.extra.PACKAGE_NAME"));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        RunnableC2571(Intent intent) {
            this.f7025 = intent;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[Catch: NameNotFoundException -> 0x0041, TryCatch #0 {NameNotFoundException -> 0x0041, blocks: (B:2:0x0000, B:4:0x000a, B:6:0x0012, B:8:0x0027, B:10:0x002d, B:14:0x008f, B:13:0x0043), top: B:18:0x0000 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r8 = this;
                android.content.Intent r0 = r8.f7025     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.String r1 = "com.ui.extra.file_name_for_install"
                java.lang.String r0 = r0.getStringExtra(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                if (r0 == 0) goto L43
                java.lang.String r1 = ""
                boolean r1 = r0.equals(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                if (r1 != 0) goto L43
                java.io.File r1 = new java.io.File     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r1.<init>(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.String r0 = r1.getName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.String r0 = r0.toLowerCase()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.String r2 = ".xapk"
                boolean r0 = r0.endsWith(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                if (r0 == 0) goto L43
                boolean r0 = p037.C2604.m7245(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                if (r0 != 0) goto L43
                ru.aaaaabai.installer.MainActivity r0 = p085.C3069.f9244     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r1 = 2131821782(0x7f1104d6, float:1.9276317E38)
                java.lang.String r1 = p037.C2604.m7144(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r2 = 2131820967(0x7f1101a7, float:1.9274664E38)
                java.lang.String r2 = p037.C2604.m7144(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                p037.C2604.m7280(r0, r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                goto L8f
            L41:
                r0 = move-exception
                goto L9f
            L43:
                r0 = 2131821803(0x7f1104eb, float:1.927636E38)
                java.lang.String r1 = p037.C2604.m7144(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                android.content.pm.PackageManager r0 = p085.C3069.m8092()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                android.content.Intent r2 = r8.f7025     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.String r3 = "com.ui.extra.PACKAGE_NAME"
                java.lang.String r2 = r2.getStringExtra(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r3 = 8192(0x2000, float:1.14794E-41)
                android.content.pm.PackageInfo r0 = r0.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                android.content.pm.ApplicationInfo r0 = r0.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                android.content.pm.PackageManager r2 = p085.C3069.m8092()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.CharSequence r0 = r0.loadLabel(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.String r0 = r0.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r2 = 1
                java.lang.String[] r2 = new java.lang.String[r2]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r3 = 0
                r2[r3] = r0     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r0 = 2131821293(0x7f1102ed, float:1.9275325E38)
                java.lang.String r2 = p037.C2604.m7147(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r0 = 2131821309(0x7f1102fd, float:1.9275358E38)
                java.lang.String r3 = p037.C2604.m7144(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                ʼˎ.ʻʻ$ʻ$ʻ r4 = new ʼˎ.ʻʻ$ʻ$ʻ     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r4.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r0 = 2131821485(0x7f1103ad, float:1.9275715E38)
                java.lang.String r5 = p037.C2604.m7144(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r6 = 0
                r7 = 0
                p037.C2604.m7273(r1, r2, r3, r4, r5, r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
            L8f:
                java.io.File r0 = new java.io.File     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                java.lang.String r1 = p037.C2604.m7142()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                r0.<init>(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                p037.C2604.m7206(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                p086.C3651.m8354()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L41
                goto La2
            L9f:
                r0.printStackTrace()
            La2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p037.C2570.RunnableC2571.run():void");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C3069.m8102("EXTRA_INSTALLATION_STATUS:" + intent.getIntExtra("com.ui.extra.INSTALLATION_STATUS", -1));
        int intExtra = intent.getIntExtra("activity_result_code", -999);
        int intExtra2 = intent.getIntExtra("com.ui.extra.INSTALLATION_STATUS", -1);
        if (intExtra2 == 0) {
            if (intExtra != -999) {
                C3069.m8104(intExtra, -1, new Intent());
            }
            new Thread(new RunnableC2571(intent)).start();
        } else {
            if (intExtra2 == 1) {
                C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.installer_slit_install_in_progress), "", 2, 3, true);
                return;
            }
            if (intExtra2 != 2) {
                return;
            }
            if (intExtra != -999) {
                C3069.f9230.mo1807(intExtra, 1, new Intent());
            }
            C2604.m7280(C3069.f9244, C2604.m7144(R.string.error), intent.getStringExtra("com.ui.extra.ERROR_DESCRIPTION"));
            C3651.m8354();
            C2604.m7206(new File(C2604.m7142()));
        }
    }
}
