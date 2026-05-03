package com.widgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Handler;
import android.widget.RemoteViews;
import android.widget.Toast;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class Widget2 extends AppWidgetProvider {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4814 = "ActionReceiverWidgetAppDisabler";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f4815 = "ActionReceiverWidgetAppDisablerUpdate";

    /* JADX INFO: renamed from: com.widgets.Widget2$ʻ, reason: contains not printable characters */
    class RunnableC1572 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Context f4816;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f4817;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ AppWidgetManager f4818;

        RunnableC1572(Context context, int i, AppWidgetManager appWidgetManager) {
            this.f4816 = context;
            this.f4817 = i;
            this.f4818 = appWidgetManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C3069.f9268) {
                RemoteViews remoteViews = new RemoteViews(this.f4816.getPackageName(), R.layout.app_disabler_widget);
                remoteViews.setOnClickPendingIntent(R.id.button, PendingIntent.getBroadcast(this.f4816, this.f4817, new Intent(this.f4816, (Class<?>) Widget2.class), 33554432));
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
                remoteViews.setTextViewText(R.id.appwidget_text, "you need root access");
                try {
                    AppWidgetManager.getInstance(this.f4816).updateAppWidget(this.f4817, remoteViews);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            String strM5454 = WidgetConfigureActivity2.m5454(this.f4816, this.f4817);
            WidgetConfigureActivity2.m5453(this.f4816, this.f4817);
            try {
                PackageManager packageManager = this.f4816.getPackageManager();
                RemoteViews remoteViews2 = new RemoteViews(this.f4816.getPackageName(), R.layout.app_disabler_widget);
                remoteViews2.setTextViewText(R.id.appwidget_text, packageManager.getApplicationLabel(packageManager.getApplicationInfo(strM5454, ItemType.CLASS_DATA_ITEM)));
                if (packageManager.getPackageInfo(strM5454, ItemType.CLASS_DATA_ITEM).applicationInfo.enabled) {
                    remoteViews2.setTextColor(R.id.appwidget_text, Color.parseColor("#00FF00"));
                    remoteViews2.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_on);
                } else {
                    remoteViews2.setTextColor(R.id.appwidget_text, Color.parseColor("#FF0000"));
                    remoteViews2.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                }
                Intent intent = new Intent(this.f4816, (Class<?>) Widget2.class);
                intent.setAction(Widget2.f4814);
                intent.putExtra("appWidgetId", this.f4817);
                intent.putExtra("msg", strM5454);
                remoteViews2.setOnClickPendingIntent(R.id.button, PendingIntent.getBroadcast(this.f4816, this.f4817, intent, 33554432));
                try {
                    this.f4818.updateAppWidget(this.f4817, remoteViews2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (PackageManager.NameNotFoundException unused) {
                RemoteViews remoteViews3 = new RemoteViews(this.f4816.getPackageName(), R.layout.app_disabler_widget);
                remoteViews3.setOnClickPendingIntent(R.id.button, PendingIntent.getBroadcast(this.f4816, this.f4817, new Intent(this.f4816, (Class<?>) Widget2.class), 33554432));
                remoteViews3.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                remoteViews3.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
                remoteViews3.setTextViewText(R.id.appwidget_text, C2604.m7144(R.string.app_disabler_widget_pkg_not_found));
                try {
                    this.f4818.updateAppWidget(this.f4817, remoteViews3);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.widgets.Widget2$ʼ, reason: contains not printable characters */
    class RunnableC1573 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Context f4819;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Intent f4820;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Handler f4821;

        /* JADX INFO: renamed from: com.widgets.Widget2$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC1574 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f4823;

            RunnableC1574(String str) {
                this.f4823 = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(RunnableC1573.this.f4819, "OFF " + this.f4823, 0).show();
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(RunnableC1573.this.f4819);
                int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(RunnableC1573.this.f4819, (Class<?>) Widget2.class));
                RunnableC1573 runnableC1573 = RunnableC1573.this;
                Widget2.this.onUpdate(runnableC1573.f4819, appWidgetManager, appWidgetIds);
            }
        }

        /* JADX INFO: renamed from: com.widgets.Widget2$ʼ$ʼ, reason: contains not printable characters */
        class RunnableC1575 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ String f4825;

            RunnableC1575(String str) {
                this.f4825 = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(RunnableC1573.this.f4819, "ON " + this.f4825, 0).show();
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(RunnableC1573.this.f4819);
                int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(RunnableC1573.this.f4819, (Class<?>) Widget2.class));
                RunnableC1573 runnableC1573 = RunnableC1573.this;
                Widget2.this.onUpdate(runnableC1573.f4819, appWidgetManager, appWidgetIds);
            }
        }

        /* JADX INFO: renamed from: com.widgets.Widget2$ʼ$ʽ, reason: contains not printable characters */
        class RunnableC1576 implements Runnable {
            RunnableC1576() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(RunnableC1573.this.f4819);
                int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(RunnableC1573.this.f4819, (Class<?>) Widget2.class));
                RunnableC1573 runnableC1573 = RunnableC1573.this;
                Widget2.this.onUpdate(runnableC1573.f4819, appWidgetManager, appWidgetIds);
            }
        }

        RunnableC1573(Context context, Intent intent, Handler handler) {
            this.f4819 = context;
            this.f4820 = intent;
            this.f4821 = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PackageManager packageManager = this.f4819.getPackageManager();
                int intExtra = this.f4820.getIntExtra("appWidgetId", -1);
                if (intExtra == -1 || WidgetConfigureActivity2.m5454(this.f4819, intExtra).equals("NOT_SAVED_APP_DISABLER")) {
                    return;
                }
                String strM5454 = WidgetConfigureActivity2.m5454(this.f4819, intExtra);
                boolean zM5453 = WidgetConfigureActivity2.m5453(this.f4819, intExtra);
                RemoteViews remoteViews = new RemoteViews(this.f4819.getPackageName(), R.layout.app_disabler_widget);
                if (packageManager.getPackageInfo(strM5454, ItemType.CLASS_DATA_ITEM).applicationInfo.enabled) {
                    new C2604("").m7366("pm disable " + strM5454);
                    remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                    remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#FF0000"));
                    this.f4821.post(new RunnableC1574(strM5454));
                    return;
                }
                new C2604("").m7366("pm enable " + strM5454);
                if (zM5453) {
                    C2604.m7289(strM5454);
                }
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#00FF00"));
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_on);
                this.f4821.post(new RunnableC1575(strM5454));
            } catch (Exception e) {
                e.printStackTrace();
                RemoteViews remoteViews2 = new RemoteViews(this.f4819.getPackageName(), R.layout.app_disabler_widget);
                remoteViews2.setBoolean(R.id.toggleButton_off, "setEnabled", false);
                remoteViews2.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                remoteViews2.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
                remoteViews2.setTextViewText(R.id.appwidget_text, C2604.m7144(R.string.app_disabler_widget_pkg_not_found));
                this.f4821.post(new RunnableC1576());
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m5447(Context context, AppWidgetManager appWidgetManager, int i) {
        C3069.m8098(context);
        Thread thread = new Thread(new RunnableC1572(context, i, appWidgetManager));
        thread.setPriority(10);
        thread.start();
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        for (int i : iArr) {
            WidgetConfigureActivity2.m5452(context, i);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (f4814.equals(action)) {
            C3069.m8098(context);
            Thread thread = new Thread(new RunnableC1573(context, intent, new Handler()));
            thread.setPriority(10);
            thread.start();
        }
        if (f4815.equals(action)) {
            try {
                C3069.f9295 = true;
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                onUpdate(context, appWidgetManager, appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) Widget2.class)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        super.onReceive(context, intent);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i : iArr) {
            m5447(context, appWidgetManager, i);
        }
    }
}
