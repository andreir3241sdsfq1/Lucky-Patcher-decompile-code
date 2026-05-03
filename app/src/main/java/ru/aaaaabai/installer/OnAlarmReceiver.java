package ru.aaaaabai.installer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import p085.C3069;

/* JADX INFO: loaded from: classes.dex */
public class OnAlarmReceiver extends BroadcastReceiver {
    public static String ACTION_WIDGET_RECEIVER = "ActionOnTimeLucky";

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        new Thread(new Runnable() { // from class: ru.aaaaabai.installer.OnAlarmReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                C3069.m8102(intent.getAction());
                if (intent.getAction().equals(OnAlarmReceiver.ACTION_WIDGET_RECEIVER)) {
                    C3069.m8088().edit().putBoolean("trigger_for_good_android_patch_on_boot", false).commit();
                    if (C3069.f9268 && C3069.m8088().getBoolean("OnBootService", false)) {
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
            }
        }).start();
    }
}
