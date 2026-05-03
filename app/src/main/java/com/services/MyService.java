package com.services;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.util.Log;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.EnumC2569;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class MyService extends Service {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Context f4806;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String m5404(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, ItemType.CLASS_DATA_ITEM)).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String m5405(Intent intent) {
        return intent.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private String m5406(Intent intent) {
        int intExtra = intent.getIntExtra("android.content.pm.extra.STATUS", -999);
        String stringExtra = intent.getStringExtra("android.content.pm.extra.OTHER_PACKAGE_NAME");
        String stringExtra2 = intent.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
        EnumC2569 enumC2569 = EnumC2569.UNKNOWN;
        int intExtra2 = intent.getIntExtra("android.content.pm.extra.LEGACY_STATUS", enumC2569.m6909());
        if (intExtra == -322) {
            return this.f4806.getString(R.string.installer_error_lidl_rom);
        }
        EnumC2569 enumC2569M5409 = m5409(intExtra2, stringExtra2);
        return enumC2569M5409 != enumC2569 ? enumC2569M5409.m6907(this.f4806) : m5410(intExtra, stringExtra);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m5407(int i, String str, int i2) {
        Intent intent = new Intent("com.ui.action.INSTALLATION_STATUS_NOTIFICATION");
        intent.putExtra("activity_result_code", i2);
        intent.putExtra("com.ui.extra.INSTALLATION_STATUS", 2);
        intent.putExtra("com.ui.extra.SESSION_ID", i);
        intent.putExtra("com.ui.extra.ERROR_DESCRIPTION", str);
        sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m5408(int i, int i2, String str, String str2, int i3) {
        Intent intent = new Intent("com.ui.action.INSTALLATION_STATUS_NOTIFICATION");
        intent.putExtra("activity_result_code", i3);
        intent.putExtra("com.ui.extra.INSTALLATION_STATUS", i2);
        intent.putExtra("com.ui.extra.SESSION_ID", i);
        if (str2 != null && !str2.equals("")) {
            intent.putExtra("com.ui.extra.file_name_for_install", str2);
        }
        if (str != null) {
            intent.putExtra("com.ui.extra.PACKAGE_NAME", str);
        }
        sendBroadcast(intent);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.f4806 = this;
        int intExtra = intent.getIntExtra("android.content.pm.extra.STATUS", -999);
        int intExtra2 = intent.getIntExtra("activity_result_code", -999);
        int i3 = intExtra2 != 0 ? intExtra2 : -999;
        String stringExtra = intent.getStringExtra("com.ui.extra.file_name_for_install");
        C3069.m8102("file_name_for_install:" + stringExtra);
        if (intExtra == -1) {
            Log.d("RootlessInstallService", "Requesting user confirmation for installation");
            m5408(intent.getIntExtra("android.content.pm.extra.SESSION_ID", -1), 1, intent.getStringExtra("android.content.pm.extra.PACKAGE_NAME"), stringExtra, i3);
            Intent intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.INTENT");
            intent2.addFlags(268435456);
            try {
                startActivity(intent2);
            } catch (Exception unused) {
                m5407(intent.getIntExtra("android.content.pm.extra.SESSION_ID", -1), getString(R.string.installer_error_lidl_rom), i3);
            }
        } else if (intExtra != 0) {
            Log.d("RootlessInstallService", "Installation failed");
            m5407(intent.getIntExtra("android.content.pm.extra.SESSION_ID", -1), m5406(intent) + ":\n\n" + m5405(intent), i3);
        } else {
            Log.d("RootlessInstallService", "Installation succeed");
            m5408(intent.getIntExtra("android.content.pm.extra.SESSION_ID", -1), 0, intent.getStringExtra("android.content.pm.extra.PACKAGE_NAME"), stringExtra, i3);
        }
        stopSelf();
        return 2;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public EnumC2569 m5409(int i, String str) {
        for (EnumC2569 enumC2569 : EnumC2569.values()) {
            if (enumC2569.m6909() == i || (str != null && str.startsWith(enumC2569.m6908()))) {
                return enumC2569;
            }
        }
        return EnumC2569.UNKNOWN;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String m5410(int i, String str) {
        String strM5404;
        switch (i) {
            case 2:
                String string = this.f4806.getString(R.string.installer_error_blocked_device);
                if (str != null && (strM5404 = m5404(getApplicationContext(), str)) != null) {
                    string = strM5404;
                }
                return this.f4806.getString(R.string.installer_error_blocked, string);
            case 3:
                return this.f4806.getString(R.string.installer_error_aborted);
            case 4:
                return this.f4806.getString(R.string.installer_error_bad_apks);
            case 5:
                return this.f4806.getString(R.string.installer_error_conflict);
            case 6:
                return this.f4806.getString(R.string.installer_error_storage);
            case 7:
                return this.f4806.getString(R.string.installer_error_incompatible);
            default:
                return this.f4806.getString(R.string.installer_error_generic);
        }
    }
}
