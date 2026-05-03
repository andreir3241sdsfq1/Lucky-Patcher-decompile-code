package ru.aaaaabai.installer;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import com.google.android.finsky.billing.iab.InAppBillingService;
import com.google.android.finsky.services.LicensingService;
import com.widgets.Widget2;
import com.widgets.Widget4;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p036.InterfaceC2566;
import p037.C2604;
import p085.C3032;
import p085.C3069;
import p085.C3591;

/* JADX INFO: loaded from: classes.dex */
public class PackageChangeReceiver extends BroadcastReceiver {
    static ServiceConnection mServiceConn;
    InterfaceC2566 mService;
    Handler handler = null;
    boolean mSetupDone = false;
    boolean hackedBilling = false;

    public void addNewPkgToApp(Intent intent) {
        C3069 c3069;
        try {
            if (!C3069.m8088().getBoolean("manual_path", false) || getPackageName(intent).equals(C3069.m8089().getPackageName())) {
                return;
            }
            C3069.f9285 = C3069.m8088().getInt("days_on_up", 1);
            final C3591 c3591 = new C3591(getPackageName(intent), C3069.f9285, true);
            if (C3069.f9234 == null) {
                C3069.f9234 = new C3032(C3069.m8089());
            }
            C3069.f9234.m8054(c3591);
            if (!C3069.f9279 || C3069.f9237 == null || (c3069 = C3069.f9230) == null || c3069.m1895() == null) {
                return;
            }
            C3069.f9230.m1895().runOnUiThread(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.7
                @Override // java.lang.Runnable
                public void run() {
                    if (C3069.f9237.m8273(c3591.f10070)) {
                        C3069.f9237.m8285(c3591.f10070);
                        C3069.f9237.m8284();
                    } else {
                        C3069.f9237.m8272(c3591);
                    }
                    C3069.f9237.notifyDataSetChanged();
                    C3069.f9237.m8284();
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
            C3069.m8102("Item dont create. And dont add to database.");
        }
    }

    public String backup(String str) throws Throwable {
        String string;
        if (!testSD()) {
            return "";
        }
        if (C2604.m7189(str)) {
            String strM6993 = C2604.m6993(str);
            if (new File(strM6993).exists()) {
                this.handler.post(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(C3069.m8089(), C2604.m7144(R.string.backup_done) + " " + C3069.f9236 + "/Backup/", 1).show();
                    }
                });
                return strM6993;
            }
            this.handler.post(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.4
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.warning) + ":" + C2604.m7144(R.string.error_backup_apk), 1).show();
                }
            });
            return "";
        }
        new File(C3069.f9236 + "/Backup/").mkdirs();
        try {
            if (C3069.m8088().getInt("apkname", 0) != 0) {
                string = C3069.f9236 + "/Backup/" + str + ".ver." + C2604.m6984(C2604.m7107(str)) + ".build." + C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).versionCode + ".apk";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(C3069.f9236);
                sb.append("/Backup/");
                sb.append(C2604.m6984(C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.loadLabel(C3069.m8092()).toString() + ".ver." + C2604.m7107(str)));
                sb.append(".build.");
                sb.append(C3069.m8092().getPackageInfo(str, 0).versionCode);
                sb.append(".apk");
                string = sb.toString();
            }
            if (new File(string).exists()) {
                new File(string).delete();
            }
            try {
                C2604.m6986(new File(C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir), new File(string));
            } catch (Exception e) {
                C2604.m6988(C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir, string, false, false);
                e.printStackTrace();
            }
            if (!new File(string).exists()) {
                new C2604("").m7366("dd if=" + C3069.m8092().getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir + " of=" + string);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("chmod 777 ");
                sb2.append(string);
                C2604.m7242(sb2.toString());
            }
            if (new File(string).exists()) {
                this.handler.post(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.5
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(C3069.m8089(), C2604.m7144(R.string.backup_done) + " " + C3069.f9236 + "/Backup/", 1).show();
                    }
                });
                return string;
            }
            this.handler.post(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.6
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.warning) + ":" + C2604.m7144(R.string.error_backup_apk), 1).show();
                }
            });
            return "";
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    public void connectToBilling() {
        if (this.mSetupDone) {
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            try {
                if (mServiceConn != null) {
                    C3069.m8089().unbindService(mServiceConn);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mSetupDone = false;
            C3069.m8089().bindService(intent, mServiceConn, 1);
        }
        mServiceConn = new ServiceConnection() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                C3069.m8102("Billing service try to connect.");
                if (componentName.getPackageName().equals(PkgName.getPkgName())) {
                    C3069.m8102("Billing service connected.");
                    try {
                        C3069.m8089().unbindService(PackageChangeReceiver.mServiceConn);
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                C3069.m8102("Firmware not support hacked billing");
                if (C3069.f9268) {
                    new Thread(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.2.3
                        @Override // java.lang.Runnable
                        public void run() {
                        }
                    }).start();
                } else {
                    C2604.m7287(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_inapp_emulation), new View.OnClickListener() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.2.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:com.android.vending"));
                            intent2.setFlags(131072);
                            intent2.setFlags(268435456);
                            C3069.m8089().startActivity(intent2);
                            ((WindowManager) C3069.m8089().getSystemService("window")).removeView(view.getRootView());
                        }
                    }, new View.OnClickListener() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.2.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            ((WindowManager) C3069.m8089().getSystemService("window")).removeView(view.getRootView());
                        }
                    });
                    C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), (Class<?>) InAppBillingService.class), 2, 1);
                }
                Intent intent2 = new Intent(C3069.m8089(), (Class<?>) Widget4.class);
                intent2.setAction(Widget4.f4842);
                C3069.m8089().sendBroadcast(intent2);
                try {
                    C3069.m8089().unbindService(PackageChangeReceiver.mServiceConn);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                C3069.m8102("Billing service disconnected.");
                PackageChangeReceiver packageChangeReceiver = PackageChangeReceiver.this;
                packageChangeReceiver.mSetupDone = false;
                packageChangeReceiver.mService = null;
            }
        };
        Intent intent2 = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        if (!C3069.m8092().queryIntentServices(intent2, 0).isEmpty()) {
            C3069.m8089().bindService(intent2, mServiceConn, 1);
            return;
        }
        C3069.m8102("Billing service unavailable on device.");
        if (C3069.f9268) {
            C2604.m7201(true);
            C3069.m8089().bindService(intent2, mServiceConn, 1);
            Intent intent3 = new Intent(C3069.m8089(), (Class<?>) Widget4.class);
            intent3.setAction(Widget4.f4842);
            C3069.m8089().sendBroadcast(intent3);
        }
    }

    String getPackageName(Intent intent) {
        Uri data = intent.getData();
        if (data != null) {
            return data.getSchemeSpecificPart();
        }
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        this.handler = new Handler();
        new Thread(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                Class cls;
                Class<LicensingService> cls2;
                String str;
                C3069 c3069;
                String[] stringArrayExtra;
                String[] stringArrayExtra2;
                C3069.m8102(intent.getAction());
                if (intent.getAction().equals("android.intent.action.PACKAGE_CHANGED")) {
                    Intent intent2 = new Intent(context, (Class<?>) Widget2.class);
                    intent2.setAction(Widget2.f4815);
                    context.sendBroadcast(intent2);
                    C3069.m8098(context);
                    try {
                        C3069.m8102(intent.getData().toString());
                        PackageChangeReceiver.this.addNewPkgToApp(intent);
                        if (PackageChangeReceiver.this.getPackageName(intent).equals(PkgName.getPkgName()) && (stringArrayExtra2 = intent.getStringArrayExtra("android.intent.extra.changed_component_name_list")) != null && stringArrayExtra2.length > 0 && C3069.f9230 != null) {
                            C3069.m8102("update adapt " + stringArrayExtra2[0]);
                            if (stringArrayExtra2[0].contains(MainActivity.class.getName())) {
                                try {
                                    if (C3069.f9268) {
                                        Intent intent3 = new Intent("android.intent.action.MAIN");
                                        intent3.addCategory("android.intent.category.HOME");
                                        intent3.addCategory("android.intent.category.DEFAULT");
                                        Iterator<ResolveInfo> it = C3069.m8092().queryIntentActivities(intent3, 0).iterator();
                                        while (it.hasNext()) {
                                            ActivityInfo activityInfo = it.next().activityInfo;
                                            if (activityInfo != null) {
                                                final String str2 = activityInfo.processName;
                                                final String str3 = activityInfo.packageName;
                                                new Thread(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.1.1
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        C2604.m7198(str2);
                                                        C2604.m7198(str3);
                                                    }
                                                }).start();
                                            }
                                        }
                                    }
                                    String str4 = C3069.f9219;
                                    C3069.m8114(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.1.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            C3069.m8111(11);
                                        }
                                    });
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        if (PackageChangeReceiver.this.getPackageName(intent).equals(C3069.m8089().getPackageName()) && (stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_component_name_list")) != null && stringArrayExtra.length > 0) {
                            for (String str5 : stringArrayExtra) {
                                if (str5.equals("com.google.android.finsky.billing.iab.MarketBillingService") || str5.equals("com.google.android.finsky.billing.iab.InAppBillingService")) {
                                    C3069.m8102(str5);
                                    Intent intent4 = new Intent(C3069.m8089(), (Class<?>) Widget4.class);
                                    intent4.setPackage(C3069.m8089().getPackageName());
                                    intent4.setAction(Widget4.f4842);
                                    C3069.m8089().sendBroadcast(intent4);
                                    new Thread(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.1.3
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (C3069.f9268) {
                                                C2604.m7201(true);
                                            }
                                        }
                                    }).start();
                                }
                            }
                        }
                    } catch (RuntimeException e2) {
                        e2.printStackTrace();
                    }
                }
                Class<LicensingService> cls3 = LicensingService.class;
                String str6 = "com.android.vending";
                if (intent.getAction().equals("android.intent.action.PACKAGE_REPLACED")) {
                    Intent intent5 = new Intent(context, (Class<?>) Widget2.class);
                    intent5.setAction(Widget2.f4815);
                    context.sendBroadcast(intent5);
                    C3069.m8098(context);
                    C3069.m8102("intent pkg " + PackageChangeReceiver.this.getPackageName(intent));
                    PackageChangeReceiver.this.addNewPkgToApp(intent);
                    if (PackageChangeReceiver.this.getPackageName(intent).equals(C3069.m8089().getPackageName())) {
                        C3069.m8102("Start updated LP.");
                        Intent intent6 = new Intent("android.intent.action.MAIN");
                        intent6.setComponent(new ComponentName(C3069.m8089().getPackageName(), MainActivity.class.getName()));
                        intent6.setFlags(270532608);
                        intent6.addCategory("android.intent.category.LAUNCHER");
                        try {
                            context.startActivity(intent6);
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    try {
                        C3069.m8102(intent.getData().toString());
                        String packageName = PackageChangeReceiver.this.getPackageName(intent);
                        C3069.m8088().edit().putBoolean(packageName, false).commit();
                        if (packageName.contains("com.android.vending") || packageName.contains(context.getPackageName())) {
                            if (C3069.m8092().getComponentEnabledSetting(new ComponentName(context, cls3)) == 2) {
                                C2604.m7203(true);
                            }
                            if (C3069.m8092().getComponentEnabledSetting(new ComponentName(context, (Class<?>) InAppBillingService.class)) == 2) {
                                C2604.m7201(true);
                            }
                        }
                    } catch (RuntimeException e4) {
                        e4.printStackTrace();
                    }
                }
                if (intent.getAction().equals("android.intent.action.PACKAGE_ADDED")) {
                    Intent intent7 = new Intent(context, (Class<?>) Widget2.class);
                    intent7.setAction(Widget2.f4815);
                    context.sendBroadcast(intent7);
                    C3069.m8098(context);
                    PackageChangeReceiver.this.addNewPkgToApp(intent);
                    try {
                        try {
                            String packageName2 = PackageChangeReceiver.this.getPackageName(intent);
                            C3069.m8088().edit().putBoolean(packageName2, false).commit();
                            if (C3069.m8088().getBoolean("switch_auto_backup_apk", false)) {
                                C3069.m8102("Backup app on update");
                                if (!C3069.m8088().getBoolean("switch_auto_backup_apk_only_gp", false)) {
                                    PackageChangeReceiver.this.backup(packageName2);
                                }
                            }
                            if (C3069.m8088().getBoolean("switch_auto_backup_apk_only_gp", false)) {
                                C3069.m8102("Backup app on update");
                                try {
                                    if (C3069.m8089().getPackageManager().getInstallerPackageName(packageName2).equals("com.android.vending")) {
                                        PackageChangeReceiver.this.backup(packageName2);
                                    }
                                } catch (Exception unused) {
                                }
                            }
                            if (C3069.f9298 == null) {
                                C3069.f9298 = PackageChangeReceiver.this.handler;
                            }
                            C3069.f9285 = C3069.m8088().getInt("days_on_up", 1);
                            C3591 c3591 = new C3591(PackageChangeReceiver.this.getPackageName(intent), C3069.f9285, false);
                            String str7 = "";
                            try {
                                str7 = C3069.m8089().getPackageManager().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                            } catch (PackageManager.NameNotFoundException e5) {
                                e5.printStackTrace();
                            }
                            if (c3591.f10085 && str7.startsWith("/data") && C3069.m8088().getBoolean("switch_auto_integrate_update", false) && C3069.f9268 && !packageName2.equals("com.google.android.gms") && !packageName2.equals("com.google.android.gsf")) {
                                C3069.m8102("Integrate update to system on update app");
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(c3591);
                                C3069.m8101(arrayList, false, true, false);
                            }
                            if (!c3591.f10085 && str7.startsWith("/data/") && C3069.m8088().getBoolean("switch_auto_move_to_sd", false) && C3069.f9268) {
                                C2604.m7164(str7, "com.android.vending", false, true);
                            }
                            if (!c3591.f10085 && str7.startsWith("/mnt/") && C3069.m8088().getBoolean("switch_auto_move_to_internal", false) && C3069.f9268) {
                                C2604.m7164(str7, "com.android.vending", true, false);
                            }
                            if (packageName2.contains("com.android.vending")) {
                                if (C3069.m8092().getComponentEnabledSetting(new ComponentName(context, cls3)) == 2) {
                                    C2604.m7203(true);
                                }
                                if (C3069.m8092().getComponentEnabledSetting(new ComponentName(context, (Class<?>) InAppBillingService.class)) == 2) {
                                    C2604.m7201(true);
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e6) {
                            e6.printStackTrace();
                        }
                    } catch (RuntimeException e7) {
                        e7.printStackTrace();
                    }
                }
                if (intent.getAction().equals("android.intent.action.PACKAGE_REMOVED")) {
                    Intent intent8 = new Intent(context, (Class<?>) Widget2.class);
                    intent8.setAction(Widget2.f4815);
                    context.sendBroadcast(intent8);
                    C3069.m8102("delete trigger " + intent.getBooleanExtra("android.intent.extra.REPLACING", false));
                    String packageName3 = PackageChangeReceiver.this.getPackageName(intent);
                    if (C3069.m8088().getBoolean("restore_cache_and_data_for_" + packageName3, false)) {
                        C3069.m8102("Restore cache and data...");
                        ArrayList<File> arrayListM7139 = C2604.m7139();
                        String str8 = "/Android/data/" + packageName3;
                        String str9 = "/Android/obb/" + packageName3;
                        String str10 = "/Android/data/!lpbackup" + packageName3;
                        StringBuilder sb = new StringBuilder();
                        cls = InAppBillingService.class;
                        sb.append("/Android/obb/!lpbackup");
                        sb.append(packageName3);
                        String string = sb.toString();
                        if (arrayListM7139 != null && arrayListM7139.size() > 0) {
                            Iterator<File> it2 = arrayListM7139.iterator();
                            while (it2.hasNext()) {
                                File next = it2.next();
                                Iterator<File> it3 = it2;
                                Class<LicensingService> cls4 = cls3;
                                StringBuilder sb2 = new StringBuilder();
                                String str11 = str6;
                                sb2.append(next.getAbsolutePath());
                                sb2.append(str8);
                                File file = new File(sb2.toString());
                                StringBuilder sb3 = new StringBuilder();
                                String str12 = str8;
                                sb3.append(next.getAbsolutePath());
                                sb3.append(str9);
                                File file2 = new File(sb3.toString());
                                StringBuilder sb4 = new StringBuilder();
                                String str13 = str9;
                                sb4.append(next.getAbsolutePath());
                                sb4.append(str10);
                                File file3 = new File(sb4.toString());
                                File file4 = new File(next.getAbsolutePath() + string);
                                if (file3.exists()) {
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                    file3.renameTo(file);
                                }
                                if (file4.exists()) {
                                    if (file2.exists()) {
                                        file2.delete();
                                    }
                                    file4.renameTo(file2);
                                }
                                it2 = it3;
                                cls3 = cls4;
                                str6 = str11;
                                str8 = str12;
                                str9 = str13;
                            }
                        }
                        cls2 = cls3;
                        str = str6;
                        C3069.m8088().edit().remove("restore_cache_and_data_for_" + packageName3).commit();
                    } else {
                        cls = InAppBillingService.class;
                        cls2 = cls3;
                        str = "com.android.vending";
                    }
                    if (!intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                        C3069.m8098(context);
                        try {
                            C3069.m8088().edit().remove(packageName3).commit();
                            if (C3069.f9268) {
                                if (C3069.f9284 >= 21) {
                                    if (new File("/data/app/" + packageName3 + "-1/arm").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-1");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-2/arm").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-2");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-3/arm").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-3");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-4/arm").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-4");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-1/x86").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-1");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-2/x86").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-2");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-3/x86").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-3");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-4/x86").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-4");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-1/x86_64").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-1");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-2/x86_64").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-2");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-3/x86_64").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-3");
                                    }
                                    if (new File("/data/app/" + packageName3 + "-4/x86_64").exists()) {
                                        C2604.m7242("rm -rf /data/app/" + packageName3 + "-4");
                                    }
                                }
                                if (new File("/data/app/" + packageName3 + "-1.odex").exists()) {
                                    C2604.m7242("rm /data/app/" + packageName3 + "-1.odex");
                                }
                                if (new File("/data/app/" + packageName3 + "-2.odex").exists()) {
                                    C2604.m7242("rm /data/app/" + packageName3 + "-2.odex");
                                }
                                if (new File("/data/app/" + packageName3 + ".odex").exists()) {
                                    C2604.m7242("rm /data/app/" + packageName3 + ".odex");
                                }
                            }
                            if (packageName3.contains(str)) {
                                if (C3069.m8092().getComponentEnabledSetting(new ComponentName(context, cls2)) == 2) {
                                    C2604.m7203(true);
                                }
                                if (C3069.m8092().getComponentEnabledSetting(new ComponentName(context, (Class<?>) cls)) == 2) {
                                    C2604.m7201(true);
                                }
                            }
                            final String packageName4 = PackageChangeReceiver.this.getPackageName(intent);
                            if (C3069.f9234 == null) {
                                C3069.f9234 = new C3032(C3069.m8089());
                            }
                            C3069.f9234.m8052(packageName4);
                            if (!PackageChangeReceiver.this.getPackageName(intent).equals(C3069.m8089().getPackageName()) && C3069.f9279 && C3069.f9237 != null && (c3069 = C3069.f9230) != null && c3069.m1895() != null) {
                                C3069.f9230.m1895().runOnUiThread(new Runnable() { // from class: ru.aaaaabai.installer.PackageChangeReceiver.1.4
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (C3069.f9237.m8273(packageName4)) {
                                            try {
                                                C3069.m8092().getPackageInfo(packageName4, ItemType.CLASS_DATA_ITEM);
                                            } catch (PackageManager.NameNotFoundException unused2) {
                                                C3069.f9237.m8282(packageName4);
                                            }
                                        }
                                        C3069.f9237.notifyDataSetChanged();
                                        C3069.f9237.m8284();
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
                if (C3069.f9278 || C3069.f9279) {
                    return;
                }
                C3069.m8102("LP - exit.");
            }
        }).start();
    }

    public boolean testSD() {
        if (C3069.f9236.startsWith(C3069.m8089().getDir("sdcard", 0).getAbsolutePath())) {
            C3069.m8102("LuckyPatcher (sdcard to internal memory): " + C3069.f9236);
            return false;
        }
        if (!new File(C3069.f9236).exists()) {
            new File(C3069.f9236).mkdirs();
        }
        if (!new File(C3069.f9236).exists()) {
            C3069.m8102("LuckyPatcher (sdcard directory not found and not created): " + C3069.f9236);
            return false;
        }
        new File(C3069.f9236 + "/tmp.txt").delete();
        C3069.m8102("LuckyPatcher (sdcard test create file): " + C3069.f9236);
        if (new File(C3069.f9236 + "/tmp.txt").createNewFile()) {
            C3069.m8102("LuckyPatcher (sdcard test create file true): " + C3069.f9236);
            new File(C3069.f9236 + "/tmp.txt").delete();
            return true;
        }
        return false;
    }
}
