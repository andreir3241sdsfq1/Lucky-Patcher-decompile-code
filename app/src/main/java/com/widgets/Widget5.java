package com.widgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Handler;
import android.widget.RemoteViews;
import android.widget.Toast;
import com.google.android.finsky.billing.iab.InAppBillingService;
import javaroot.utils.C1643;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class Widget5 extends AppWidgetProvider {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f4843 = "ActionReceiverProxyGPWidget";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String f4844 = "ActionReceiverWidgetProxyGPUpdate";

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Context f4845 = null;

    /* JADX INFO: renamed from: com.widgets.Widget5$ʻ, reason: contains not printable characters */
    class RunnableC1581 implements Runnable {
        RunnableC1581() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (String str : C2604.m7131()) {
                try {
                    C2604.m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.widgets.Widget5$ʼ, reason: contains not printable characters */
    class RunnableC1582 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f4847;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f4848;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Handler f4849;

        /* JADX INFO: renamed from: com.widgets.Widget5$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC1583 implements Runnable {
            RunnableC1583() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    RemoteViews remoteViews = new RemoteViews(C3069.m8089().getPackageName(), R.layout.widget_proxy_gp);
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(C3069.m8089());
                    int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(C3069.m8089(), (Class<?>) Widget5.class));
                    appWidgetManager.updateAppWidget(appWidgetIds, remoteViews);
                    Widget5.this.onUpdate(C3069.m8089(), appWidgetManager, appWidgetIds);
                    Toast.makeText(Widget5.this.f4845, "Proxy Google Play - Turn Off.", 0).show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        RunnableC1582(String str, String str2, Handler handler) {
            this.f4847 = str;
            this.f4848 = str2;
            this.f4849 = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                new C2604("").m7366(C3069.f9269 + C1643.class.getName() + " " + this.f4847 + " " + C3069.f9235 + " " + this.f4848 + " recovery");
                C2604.m7201(true);
                C2604.m7203(true);
                C2604.m7198("com.android.vending");
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f4849.post(new RunnableC1583());
        }
    }

    /* JADX INFO: renamed from: com.widgets.Widget5$ʽ, reason: contains not printable characters */
    class RunnableC1584 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f4852;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f4853;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Handler f4854;

        /* JADX INFO: renamed from: com.widgets.Widget5$ʽ$ʻ, reason: contains not printable characters */
        class RunnableC1585 implements Runnable {
            RunnableC1585() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    RemoteViews remoteViews = new RemoteViews(C3069.m8089().getPackageName(), R.layout.widget_proxy_gp);
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(C3069.m8089());
                    int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(C3069.m8089(), (Class<?>) Widget5.class));
                    appWidgetManager.updateAppWidget(appWidgetIds, remoteViews);
                    Widget5.this.onUpdate(C3069.m8089(), appWidgetManager, appWidgetIds);
                    Toast.makeText(Widget5.this.f4845, "Proxy Google Play - Turn On.", 0).show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        RunnableC1584(String str, String str2, Handler handler) {
            this.f4852 = str;
            this.f4853 = str2;
            this.f4854 = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2604.m7198("com.android.vending");
            new C2604("").m7366(C3069.f9269 + C1643.class.getName() + " " + this.f4852 + " " + C3069.f9235 + " " + this.f4853 + " proxy");
            C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), (Class<?>) InAppBillingService.class), 2, 1);
            C3069.m8092().setComponentEnabledSetting(new ComponentName(C3069.m8089(), (Class<?>) InAppBillingService.class), 1, 1);
            C2604.m7201(true);
            C2604.m7203(true);
            C2604.m7198("com.android.vending");
            this.f4854.post(new RunnableC1585());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ec  */
    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r12, android.content.Intent r13) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.widgets.Widget5.onReceive(android.content.Context, android.content.Intent):void");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        PackageInfo packageInfo;
        this.f4845 = context;
        C3069.f9309 = Boolean.FALSE;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_proxy_gp);
        Intent intent = new Intent(context, (Class<?>) Widget5.class);
        intent.setAction(f4843);
        intent.putExtra("msg", "Hello Habrahabr");
        remoteViews.setOnClickPendingIntent(R.id.widget_button_proxyGP, PendingIntent.getBroadcast(context, 0, intent, 33554432));
        remoteViews.setTextViewText(R.id.widget_button_proxyGP, "Proxy GP");
        remoteViews.setViewVisibility(R.id.progressBar_widget_proxyGP, 8);
        try {
            packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", ItemType.CLASS_DATA_ITEM);
        } catch (PackageManager.NameNotFoundException unused) {
            Toast.makeText(context, "Google Play not installed.", 0).show();
            packageInfo = null;
        }
        if (packageInfo == null || !C2604.m7049()) {
            remoteViews.setTextColor(R.id.widget_button_proxyGP, Color.parseColor("#FF0000"));
        } else {
            remoteViews.setTextColor(R.id.widget_button_proxyGP, Color.parseColor("#00FF00"));
        }
        appWidgetManager.updateAppWidget(iArr, remoteViews);
    }
}
