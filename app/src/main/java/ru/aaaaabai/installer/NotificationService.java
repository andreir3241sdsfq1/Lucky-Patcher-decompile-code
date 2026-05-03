package ru.aaaaabai.installer;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.C0510;
import p085.C3069;

/* JADX INFO: loaded from: classes.dex */
public class NotificationService extends Service {
    public Context context = null;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        C3069.m8102("LuckyPatcher: Notify service create.");
        startForeground(50, new C0510.C0513(this).m1533());
        this.context = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C3069.m8102("Killing Notify Service!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        C3069.f9278 = true;
        C3069.m8102("LuckyPatcher: Start notify service!");
        return 2;
    }
}
