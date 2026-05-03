package ru.aaaaabai.installer;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.widget.Toast;
import androidx.core.app.C0510;
import com.widgets.Widget2;
import com.widgets.Widget3;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import javaroot.utils.C1754;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;
import p038.C2692;
import p085.C3027;
import p085.C3069;
import p085.C3591;

/* JADX INFO: loaded from: classes.dex */
public class PatchService extends Service {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static int notifyIndex = 50;
    public Context context = null;
    final Handler handler = new Handler();
    private Thread t;

    private void startMyOwnForeground() {
        NotificationChannel notificationChannel = new NotificationChannel("com.lucky.patcher", "Lucky Patcher Background Service", 0);
        notificationChannel.setLightColor(-16776961);
        notificationChannel.setLockscreenVisibility(0);
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannel);
        startForeground(2, new C0510.C0513(this, "com.lucky.patcher").m1539(true).m1541(R.drawable.ic_angel).m1538("Lucky Patcher is running in background").m1540(1).m1535("service").m1533());
    }

    public void dexoptcopy() {
        File file = new File(C3069.f9235 + "/dexopt-wrapper");
        if (file.exists() && file.length() == C2604.m7118(R.raw.dexopt)) {
            StringBuilder sb = new StringBuilder();
            sb.append("chmod 777 ");
            sb.append(new File(C2604.m7058(getApplicationContext()) + "/dexopt-wrapper"));
            C2604.m7242(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("chown 0.0 ");
            sb2.append(new File(C2604.m7058(getApplicationContext()) + "/dexopt-wrapper"));
            C2604.m7242(sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("chmod 0:0 ");
            sb3.append(new File(C2604.m7058(getApplicationContext()) + "/dexopt-wrapper"));
            C2604.m7242(sb3.toString());
            return;
        }
        try {
            C2604.m7120(R.raw.dexopt, new File(C3069.f9235 + "/dexopt-wrapper"));
        } catch (Exception unused) {
        }
        try {
            C2604.m7153(new File(C2604.m7058(getApplicationContext()) + "/dexopt-wrapper"), 511);
        } catch (Exception e) {
            C3069.m8102(e);
            e.printStackTrace();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("chmod 777 ");
        sb4.append(new File(C2604.m7058(getApplicationContext()) + "/dexopt-wrapper"));
        C2604.m7242(sb4.toString());
        StringBuilder sb5 = new StringBuilder();
        sb5.append("chown 0.0 ");
        sb5.append(new File(C2604.m7058(getApplicationContext()) + "/dexopt-wrapper"));
        C2604.m7242(sb5.toString());
        StringBuilder sb6 = new StringBuilder();
        sb6.append("chmod 0:0 ");
        sb6.append(new File(C2604.m7058(getApplicationContext()) + "/dexopt-wrapper"));
        C2604.m7242(sb6.toString());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        C3069.m8102("LuckyPatcher: Create service");
        C3069.f9278 = true;
        if (Build.VERSION.SDK_INT >= 26) {
            startMyOwnForeground();
        } else {
            startForeground(1, new Notification());
        }
        C3069.m8098(this);
        this.context = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C3069.m8102("Killing Service!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        C3069.f9278 = true;
        this.t = new Thread(new Runnable() { // from class: ru.aaaaabai.installer.PatchService.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2604.m7015(C3069.f9235 + "/ClearDalvik.on")) {
                    C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                    try {
                        C3069.m8102(new C2604("").m7366(C3069.f9269 + C1754.class.getName() + " " + C2604.m7058(PatchService.this.getApplicationContext())));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    PatchService.this.handler.post(new Runnable() { // from class: ru.aaaaabai.installer.PatchService.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(PatchService.this.getApplicationContext(), "LuckyPatcher: clear dalvik-cache failed. Please clear dalvik-cache manual.", 1).show();
                        }
                    });
                    C3069.m8102(C2604.m7058(PatchService.this.getApplicationContext()) + "/reboot");
                    C2604.m7220();
                }
                String str = PatchService.this.getApplicationInfo().sourceDir;
                PackageManager packageManager = PatchService.this.getPackageManager();
                try {
                    File[] fileArrListFiles = PatchService.this.getApplicationContext().getDir("bootlist", 0).listFiles();
                    C3069.m8102("LuckyPatcher (count patches to boot): " + fileArrListFiles.length);
                    if (fileArrListFiles.length > 0) {
                        PatchService.this.dexoptcopy();
                    }
                    for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                        if (!fileArrListFiles[i3].getName().equals("bootlist")) {
                            try {
                                C3069.m8102("LuckyPatcher (Apply Patch on Boot): " + fileArrListFiles[i3].getName() + " index:" + i3);
                                String str2 = "empty";
                                try {
                                    str2 = packageManager.getPackageInfo(fileArrListFiles[i3].getName(), ItemType.CLASS_DATA_ITEM).applicationInfo.sourceDir;
                                } catch (Exception e2) {
                                    C3069.m8102("LuckyPatcher (Boot - PackageManager): " + e2);
                                }
                                C3069.m8102("LuckyPatcher (AppDir to patch): " + str2);
                                try {
                                    C2692 c2692 = new C2692();
                                    c2692.f7305 = true;
                                    c2692.f7338 = false;
                                    c2692.f7281 = true;
                                    C3591 c3591 = new C3591(fileArrListFiles[i3].getName(), 0, false);
                                    c2692.f7278 = fileArrListFiles[i3];
                                    C3069.m8113(c3591, c2692);
                                    C3069.m8102("LuckyPatcher (BootResult):\n");
                                    C2604.m7286(PatchService.notifyIndex, "Lucky Patcher - " + C2604.m7144(R.string.notify_patch_on_boot), C2604.m7144(R.string.notify_patch_on_boot), fileArrListFiles[i3].getName() + " " + C2604.m7144(R.string.notify_patched));
                                    PatchService.notifyIndex = PatchService.notifyIndex + 1;
                                } catch (Exception e3) {
                                    try {
                                        C3069.m8102("LuckyPatcher (BootPatchError3): " + e3);
                                    } catch (Exception e4) {
                                        C3069.m8102("LuckyPatcher (noBootError2): " + e4);
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                                C3069.m8102("LuckyPatcher (noBootError3): " + th);
                            }
                        }
                    }
                } catch (Exception e5) {
                    C3069.m8102("LuckyPatcher OnBootError: " + e5);
                    e5.printStackTrace();
                }
                File file = new File(PatchService.this.getDir("binder", 0) + "/bind.txt");
                if (file.exists() && file.length() > 0) {
                    C3069.m8102("LuckyPatcher binder start!");
                    try {
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        FileInputStream fileInputStream = new FileInputStream(file);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                        String str3 = "";
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = line.split(";");
                            if (strArrSplit.length == 2) {
                                C2604.m7314("mount", "-o bind '" + strArrSplit[0] + "' '" + strArrSplit[1] + "'", strArrSplit[0], strArrSplit[1]);
                                if (C2604.m7339(new C3027(strArrSplit[0], strArrSplit[1]))) {
                                    C3069.m8102("LuckyPatcher: show notify");
                                    str3 = str3 + PatchService.this.getString(R.string.notify_directory_binder_from) + " " + strArrSplit[0] + " " + PatchService.this.getString(R.string.notify_directory_binder_to) + " " + strArrSplit[1] + "\n";
                                }
                            }
                        }
                        C2604.m7286(PatchService.notifyIndex, "Lucky Patcher - " + PatchService.this.getString(R.string.notify_directory_binder), PatchService.this.getString(R.string.notify_directory_binder), str3);
                        PatchService.notifyIndex = PatchService.notifyIndex + 1;
                        try {
                            int[] appWidgetIds = AppWidgetManager.getInstance(PatchService.this.context).getAppWidgetIds(new ComponentName(PatchService.this.context, (Class<?>) Widget3.class));
                            if (appWidgetIds != null) {
                                C3069.m8102("Binders " + appWidgetIds.length);
                                if (appWidgetIds.length > 0) {
                                    C3069.f9296 = true;
                                    PatchService.this.handler.post(new Runnable() { // from class: ru.aaaaabai.installer.PatchService.1.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            C3069.f9296 = true;
                                            Intent intent2 = new Intent(PatchService.this.context, (Class<?>) Widget3.class);
                                            intent2.setAction(Widget3.f4829);
                                            PatchService.this.sendBroadcast(intent2);
                                        }
                                    });
                                }
                            }
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                        fileInputStream.close();
                    } catch (FileNotFoundException unused) {
                        C3069.m8102("Not found bind.txt");
                    } catch (IOException e7) {
                        C3069.m8102("" + e7);
                    }
                }
                try {
                    int[] appWidgetIds2 = AppWidgetManager.getInstance(PatchService.this.context).getAppWidgetIds(new ComponentName(PatchService.this.context, (Class<?>) Widget2.class));
                    if (appWidgetIds2 != null) {
                        C3069.m8102("AppDisablers " + appWidgetIds2.length);
                        if (appWidgetIds2.length > 0) {
                            C3069.f9295 = true;
                            PatchService.this.handler.post(new Runnable() { // from class: ru.aaaaabai.installer.PatchService.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    C3069.f9295 = true;
                                    Intent intent2 = new Intent(PatchService.this.getApplicationContext(), (Class<?>) Widget2.class);
                                    intent2.setAction(Widget2.f4815);
                                    PatchService.this.sendBroadcast(intent2);
                                }
                            });
                        }
                    }
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                C3069.f9278 = false;
                C3069.m8088().edit().putBoolean("trigger_for_good_android_patch_on_boot", false).commit();
                PatchService.this.stopSelf();
            }
        });
        C3069.m8102("LuckyPatcher: Start thread patch!");
        this.t.setPriority(10);
        this.t.start();
        return 2;
    }
}
