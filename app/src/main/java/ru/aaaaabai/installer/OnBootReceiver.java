package ru.aaaaabai.installer;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.widget.Toast;
import com.widgets.Widget3;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import javaroot.utils.C1647;
import javaroot.utils.C1695;
import javaroot.utils.C1754;
import javaroot.utils.C1756;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: loaded from: classes.dex */
public class OnBootReceiver extends BroadcastReceiver {
    public static String[] bootlist = {"empty"};
    public static Context contextB = null;
    public static int notifyIndex = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        C3069.m8102("load LP");
        contextB = context;
        C3069.m8098(context);
        new Thread(new Runnable() { // from class: ru.aaaaabai.installer.OnBootReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                String string = C3069.m8088().getString("uninstall_after_reboot", "");
                if (string != null && !string.equals("")) {
                    for (String str : string.split(",")) {
                        C3069.m8102("emd for integrate update to /system:" + str);
                        new C2604("").m7366("pm uninstall -k " + str);
                    }
                    C3069.m8088().edit().putString("uninstall_after_reboot", "").commit();
                }
                if (C3069.m8088().getBoolean("firmware_changed_magisk_module_deleted", false)) {
                    C2604.m7286(253, "Lucky Patcher - " + C2604.m7144(R.string.notify_android_patch_on_boot), C2604.m7144(R.string.notify_android_patch_on_boot), C2604.m7144(R.string.info_about_deleted_magisk_module_after_change_firmware_notify));
                }
                if (C3069.f9268 && !C3069.m8088().getBoolean("disable_removing_magisk_module_after_change_firmware", false)) {
                    if (C2604.m7241(C1756.class, "" + C2604.m7023()).contains("firmware updated: need clear magisk module android patches") && C3069.f9244 == null) {
                        C3069.m8088().edit().putBoolean("firmware_changed_magisk_module_deleted", true).commit();
                        C2604.m7241(C1647.class, "");
                        C2604.m7220();
                    }
                }
                int i = C3069.m8088().getInt("Install_location", 3);
                if (i != 3) {
                    if (!C3069.f9268) {
                        C2604.m7258("pm setInstallLocation " + i, "skipOut");
                        C2604.m7258("pm set-install-location " + i, "skipOut");
                        return;
                    }
                    new C2604("").m7366("pm setInstallLocation " + i, "skipOut");
                    new C2604("").m7366("pm set-install-location " + i, "skipOut");
                }
            }
        }).start();
        if (C3069.f9268) {
            if (intent.getAction().equals("android.intent.action.UMS_DISCONNECTED") || intent.getAction().equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                C3069.m8102("load LP");
                new Thread(new Runnable() { // from class: ru.aaaaabai.installer.OnBootReceiver.2
                    @Override // java.lang.Runnable
                    public void run() {
                        FileInputStream fileInputStream;
                        BufferedReader bufferedReader;
                        File file = new File(context.getDir("binder", 0) + "/bind.txt");
                        if (!file.exists() || file.length() <= 0) {
                            return;
                        }
                        C3069.m8102("LuckyPatcher binder start!");
                        try {
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            fileInputStream = new FileInputStream(file);
                            bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                        } catch (FileNotFoundException unused) {
                            C3069.m8102("Not found bind.txt");
                        } catch (IOException e) {
                            C3069.m8102("" + e);
                        }
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = line.split(";");
                            if (strArrSplit.length == 2) {
                                C2604.m7314("mount", "-o bind '" + strArrSplit[0] + "' '" + strArrSplit[1] + "'", strArrSplit[0], strArrSplit[1]);
                            }
                            C3069.f9278 = false;
                        }
                        Intent intent2 = new Intent(context, (Class<?>) Widget3.class);
                        intent2.setAction(Widget3.f4829);
                        context.sendBroadcast(intent2);
                        fileInputStream.close();
                        C3069.f9278 = false;
                    }
                }).start();
                C3069.f9278 = true;
            }
            if (intent.getAction().equals("android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE")) {
                C3069.m8102("LuckyPatcher: ACTION_EXTERNAL_APPLICATIONS_AVAILABLE");
                if (C3069.m8088().getBoolean("OnBootService", false)) {
                    C3069.m8088().edit().putBoolean("OnBootService", false).commit();
                    C3069.f9278 = true;
                    new Intent(C3069.m8089(), (Class<?>) PatchService.class);
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            context.startForegroundService(new Intent(context, (Class<?>) PatchService.class));
                        } else {
                            context.startService(new Intent(context, (Class<?>) PatchService.class));
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            final Handler handler = new Handler();
            if (intent.getAction().equals("android.intent.action.BOOT_COMPLETED")) {
                C3069.m8088().edit().putBoolean("OnBootService", true).commit();
                AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
                Intent intent2 = new Intent(context, (Class<?>) OnAlarmReceiver.class);
                intent2.setAction(OnAlarmReceiver.ACTION_WIDGET_RECEIVER);
                alarmManager.set(2, 300000L, PendingIntent.getBroadcast(context, 0, intent2, 33554432));
                new Thread(new Runnable() { // from class: ru.aaaaabai.installer.OnBootReceiver.3
                    @Override // java.lang.Runnable
                    public void run() {
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        if (C2604.m7015(C3069.f9235 + "/ClearDalvik.on")) {
                            C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                            try {
                                C3069.m8102(new C2604("").m7366(C3069.f9269 + C1754.class.getName() + " " + C2604.m7058(OnBootReceiver.contextB.getApplicationContext())));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            handler.post(new Runnable() { // from class: ru.aaaaabai.installer.OnBootReceiver.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(OnBootReceiver.contextB.getApplicationContext(), "LuckyPatcher: clear dalvik-cache failed. Please clear dalvik-cache manual.", 1).show();
                                }
                            });
                            C3069.m8102(C2604.m7058(OnBootReceiver.contextB.getApplicationContext()) + "/reboot");
                            C2604.m7220();
                        }
                        if (C2604.m7055().equals("ART")) {
                            return;
                        }
                        if (C3069.m8088().getBoolean("trigger_for_good_android_patch_on_boot", false)) {
                            C2604.m7302();
                        }
                        C3069.m8088().edit().putBoolean("trigger_for_good_android_patch_on_boot", true).commit();
                        String string = C3069.m8088().getString("patch_dalvik_on_boot_patterns", "");
                        if (string.equals("")) {
                            return;
                        }
                        if (!string.contains("patch1") || C2604.m7341() || C2604.m7343()) {
                            str = "";
                        } else {
                            str = "_patch1_";
                        }
                        if (string.contains("patch2") && !C2604.m7344()) {
                            str = str + "_patch2_";
                        }
                        if (str.equals("")) {
                            str2 = "";
                        } else {
                            C3069.f9303 = true;
                            C3069.f9306 = false;
                            C3069.m8102("patch only dalvik cache mode on boot");
                            String absolutePath = C2604.m7069("/system/framework/core.jar").getAbsolutePath();
                            if (absolutePath == null) {
                                C3069.m8102("dalvik cache for core.jar not found");
                            }
                            String absolutePath2 = C2604.m7069("/system/framework/services.jar").getAbsolutePath();
                            if (absolutePath2 == null) {
                                C3069.m8102("dalvik cache for services.jar not found");
                            }
                            if (absolutePath == null || absolutePath2 == null || absolutePath.equals("") || absolutePath2.equals("")) {
                                str2 = "";
                                C3069.m8102("dalvik cache patch on boot skip");
                            } else {
                                C2604 c2604 = new C2604("");
                                StringBuilder sb = new StringBuilder();
                                str2 = "";
                                sb.append(C3069.f9269);
                                sb.append(C1695.class.getName());
                                sb.append(" ");
                                sb.append(str);
                                sb.append(" ");
                                sb.append(absolutePath);
                                sb.append(" ");
                                sb.append(absolutePath2);
                                sb.append(" OnlyDalvik");
                                String strM7366 = c2604.m7366(sb.toString());
                                C3069.f9233 = strM7366;
                                C3069.m8102(strM7366);
                                new C2604("w").m7365(4000L);
                                if (C3069.f9233.contains("SU Java-Code Running!")) {
                                    if (string.contains("patch1") && !C2604.m7341() && !C2604.m7343()) {
                                        C2604.m7301("patch1");
                                    }
                                    if (string.contains("patch2") && !C2604.m7344()) {
                                        C2604.m7301("patch2");
                                    }
                                    if (C2604.m7341() || C2604.m7343() || C2604.m7344()) {
                                        C2604.m7286(254, "Lucky Patcher - " + C2604.m7144(R.string.notify_android_patch_on_boot), C2604.m7144(R.string.notify_android_patch_on_boot), C2604.m7144(R.string.notify_android_patch_on_boot_mes_core_jar));
                                    }
                                }
                            }
                        }
                        if (!string.contains("patch3") || C2604.m7329()) {
                            str3 = str2;
                            str4 = str3;
                        } else {
                            str3 = "_patch3_";
                            str4 = str2;
                        }
                        if (str3.equals(str4)) {
                            return;
                        }
                        C3069.f9303 = true;
                        C3069.f9306 = false;
                        C3069.m8102("patch only dalvik cache mode on boot");
                        String absolutePath3 = C2604.m7069("/system/framework/core.jar").getAbsolutePath();
                        if (absolutePath3 == null) {
                            C3069.m8102("dalvik cache for core.jar not found");
                        }
                        String absolutePath4 = C2604.m7069("/system/framework/services.jar").getAbsolutePath();
                        if (absolutePath4 == null) {
                            C3069.m8102("dalvik cache for services.jar not found");
                        }
                        if (absolutePath3 == null || absolutePath4 == null || absolutePath3.equals(str4) || absolutePath4.equals(str4)) {
                            C3069.m8102("dalvik cache patch on boot skip");
                            return;
                        }
                        String strM73662 = new C2604(str4).m7366(C3069.f9269 + C1695.class.getName() + " " + str3 + " " + absolutePath3 + " " + absolutePath4 + " OnlyDalvik");
                        C3069.f9233 = strM73662;
                        C3069.m8102(strM73662);
                        if (C3069.f9233.contains("SU Java-Code Running!")) {
                            new C2604("w").m7365(4000L);
                            if (string.contains("patch3") && !C2604.m7329()) {
                                C2604.m7301("patch3");
                                return;
                            }
                            C2604.m7286(255, "Lucky Patcher - " + C2604.m7144(R.string.notify_android_patch_on_boot), C2604.m7144(R.string.notify_android_patch_on_boot), C2604.m7144(R.string.notify_android_patch_on_boot_mes_services_jar));
                        }
                    }
                }).start();
            }
        }
        String action = intent.getAction();
        if (action != null) {
            if (!action.equals("android.intent.action.BOOT_COMPLETED")) {
                action.equals("android.intent.action.MY_PACKAGE_REPLACED");
            }
            if (intent.getAction().equals("android.intent.action.MY_PACKAGE_REPLACED")) {
                C3069.m8102("Start updated LP (boot).");
                Intent intent3 = new Intent("android.intent.action.MAIN");
                intent3.setComponent(new ComponentName(C3069.m8089().getPackageName(), MainActivity.class.getName()));
                intent3.setFlags(270532608);
                intent3.addCategory("android.intent.category.LAUNCHER");
                try {
                    context.startActivity(intent3);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
