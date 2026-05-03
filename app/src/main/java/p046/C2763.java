package p046;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import java.util.Collections;
import java.util.List;
import p047.C2764;

/* JADX INFO: renamed from: ʼᵔ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2763 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final Object f7680 = new Object();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static volatile C2763 f7681;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final List<String> f7682;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final List<String> f7683;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final List<String> f7684;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final List<String> f7685;

    private C2763() {
        List<String> list = Collections.EMPTY_LIST;
        this.f7682 = list;
        this.f7683 = list;
        this.f7684 = list;
        this.f7685 = list;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2763 m7481() {
        if (f7681 == null) {
            synchronized (f7680) {
                try {
                    if (f7681 == null) {
                        f7681 = new C2763();
                    }
                } finally {
                }
            }
        }
        return f7681;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m7482(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return m7484(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    @SuppressLint({"UntrackedBindService"})
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m7483(Context context, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final boolean m7484(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ComponentName component = intent.getComponent();
        if (!(component == null ? false : C2764.m7485(context, component.getPackageName()))) {
            return context.bindService(intent, serviceConnection, i);
        }
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    }
}
