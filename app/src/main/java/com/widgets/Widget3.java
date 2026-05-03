package com.widgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.widget.RemoteViews;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Iterator;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3027;
import p085.C3069;
import ru.aaaaabai.installer.BinderActivity;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class Widget3 extends AppWidgetProvider {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4828 = "ActionReceiverWidgetBinder";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f4829 = "ActionReceiverWidgetBinderUpdate";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static Widget3 f4830;

    /* JADX INFO: renamed from: com.widgets.Widget3$ʻ, reason: contains not printable characters */
    class RunnableC1577 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Context f4831;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f4832;

        RunnableC1577(Context context, int i) {
            this.f4831 = context;
            this.f4832 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            RemoteViews remoteViews = new RemoteViews(this.f4831.getPackageName(), R.layout.binder_widget);
            Intent intent = new Intent(this.f4831, (Class<?>) Widget3.class);
            intent.setAction(Widget3.f4828);
            intent.putExtra("appWidgetId", this.f4832);
            remoteViews.setOnClickPendingIntent(R.id.button, PendingIntent.getBroadcast(this.f4831, this.f4832, intent, 33554432));
            remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
            remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
            remoteViews.setTextViewText(R.id.appwidget_text, "wait");
            try {
                AppWidgetManager.getInstance(this.f4831).updateAppWidget(this.f4832, remoteViews);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!C3069.f9268) {
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
                remoteViews.setTextViewText(R.id.appwidget_text, "you need root access");
                try {
                    AppWidgetManager.getInstance(this.f4831).updateAppWidget(this.f4832, remoteViews);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            String strM5450 = WidgetConfigureActivity1.m5450(this.f4831, this.f4832);
            C3069.m8102(strM5450);
            C3027 c3027 = new C3027(strM5450.replaceAll("~chelpus_disabled~", ""));
            String str2 = c3027.f9113;
            if (str2 == null || str2.equals("") || (str = c3027.f9112) == null || str.equals("")) {
                return;
            }
            String[] strArrSplit = c3027.f9113.split(InternalZipConstants.ZIP_FILE_SEPARATOR);
            remoteViews.setTextViewText(R.id.appwidget_text, strArrSplit[strArrSplit.length - 1]);
            if (C2604.m7339(c3027)) {
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#00FF00"));
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_on);
            } else {
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#FF0000"));
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
            }
            boolean z = false;
            for (C3027 c30272 : BinderActivity.getBindes(this.f4831)) {
                if (c30272.f9112.replaceAll("~chelpus_disabled~", "").equals(c3027.f9112.replaceAll("~chelpus_disabled~", "")) && c30272.f9113.replaceAll("~chelpus_disabled~", "").equals(c3027.f9113.replaceAll("~chelpus_disabled~", ""))) {
                    c30272.f9113 = c30272.f9113.replaceAll("~chelpus_disabled~", "");
                    c30272.f9112 = c30272.f9112.replaceAll("~chelpus_disabled~", "");
                    z = true;
                }
            }
            if (!z) {
                if (C3069.f9268) {
                    C2604.m7242("umount -f '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                    C2604.m7242("umount -l '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                } else {
                    C2604.m7258("umount '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                }
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
                remoteViews.setTextViewText(R.id.appwidget_text, "unknown bind");
                try {
                    AppWidgetManager.getInstance(this.f4831).updateAppWidget(this.f4832, remoteViews);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            try {
                AppWidgetManager.getInstance(this.f4831).updateAppWidget(this.f4832, remoteViews);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.widgets.Widget3$ʼ, reason: contains not printable characters */
    class RunnableC1578 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Intent f4833;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Context f4834;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Handler f4835;

        /* JADX INFO: renamed from: com.widgets.Widget3$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC1579 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ C3027 f4837;

            RunnableC1579(C3027 c3027) {
                this.f4837 = c3027;
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(RunnableC1578.this.f4834, "ON " + this.f4837.f9113.replaceAll("~chelpus_disabled~", ""), 0).show();
            }
        }

        /* JADX INFO: renamed from: com.widgets.Widget3$ʼ$ʼ, reason: contains not printable characters */
        class RunnableC1580 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ C3027 f4839;

            RunnableC1580(C3027 c3027) {
                this.f4839 = c3027;
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(RunnableC1578.this.f4834, "OFF " + this.f4839.f9113.replaceAll("~chelpus_disabled~", ""), 0).show();
            }
        }

        RunnableC1578(Intent intent, Context context, Handler handler) {
            this.f4833 = intent;
            this.f4834 = context;
            this.f4835 = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            C3069.f9271 = true;
            C2604.m7017();
            int intExtra = this.f4833.getIntExtra("appWidgetId", -1);
            if (intExtra == -1 || WidgetConfigureActivity1.m5450(this.f4834, intExtra).equals("NOT_SAVED_BIND")) {
                return;
            }
            C3027 c3027 = new C3027(WidgetConfigureActivity1.m5450(this.f4834, intExtra));
            RemoteViews remoteViews = new RemoteViews(this.f4834.getPackageName(), R.layout.binder_widget);
            c3027.f9113 = c3027.f9113.replaceAll("~chelpus_disabled~", "");
            c3027.f9112 = c3027.f9112.replaceAll("~chelpus_disabled~", "");
            if (C2604.m7339(c3027)) {
                c3027.f9113 = c3027.f9113.replaceAll("~chelpus_disabled~", "");
                c3027.f9112 = c3027.f9112.replaceAll("~chelpus_disabled~", "");
                ArrayList<C3027> bindes = BinderActivity.getBindes(this.f4834);
                Iterator<C3027> it = bindes.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    C3027 next = it.next();
                    Iterator<C3027> it2 = it;
                    int i2 = intExtra;
                    if (next.f9112.replaceAll("~chelpus_disabled~", "").equals(c3027.f9112.replaceAll("~chelpus_disabled~", "")) && next.f9113.replaceAll("~chelpus_disabled~", "").equals(c3027.f9113.replaceAll("~chelpus_disabled~", ""))) {
                        next.f9113 = "~chelpus_disabled~" + next.f9113.replaceAll("~chelpus_disabled~", "");
                        next.f9112 = next.f9112;
                        z = true;
                    }
                    it = it2;
                    intExtra = i2;
                }
                i = intExtra;
                if (z) {
                    BinderActivity.savetoFile(bindes, this.f4834);
                    if (C3069.f9268) {
                        C2604.m7242("umount -f '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                        C2604.m7242("umount -l '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                    } else {
                        C2604.m7258("umount '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                    }
                } else {
                    if (C3069.f9268) {
                        C2604.m7242("umount -f '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                        C2604.m7242("umount -l '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                    } else {
                        C2604.m7258("umount '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                    }
                    remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                    remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
                }
            } else {
                ArrayList<C3027> bindes2 = BinderActivity.getBindes(this.f4834);
                boolean z2 = false;
                for (C3027 c30272 : bindes2) {
                    if (c30272.f9112.replaceAll("~chelpus_disabled~", "").equals(c3027.f9112.replaceAll("~chelpus_disabled~", "")) && c30272.f9113.replaceAll("~chelpus_disabled~", "").equals(c3027.f9113.replaceAll("~chelpus_disabled~", ""))) {
                        c30272.f9113 = c30272.f9113.replaceAll("~chelpus_disabled~", "");
                        c30272.f9112 = c30272.f9112.replaceAll("~chelpus_disabled~", "");
                        WidgetConfigureActivity1.m5451(this.f4834, intExtra, c30272.toString());
                        z2 = true;
                    }
                }
                if (!z2) {
                    if (C3069.f9268) {
                        C2604.m7242("umount -f '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                        C2604.m7242("umount -l '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                    } else {
                        C2604.m7258("umount '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'");
                    }
                    remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                    remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#AAAAAA"));
                }
                BinderActivity.savetoFile(bindes2, this.f4834);
                C2604.m7314("mount", "-o bind '" + c3027.f9112.replaceAll("~chelpus_disabled~", "") + "' '" + c3027.f9113.replaceAll("~chelpus_disabled~", "") + "'", c3027.f9112.replaceAll("~chelpus_disabled~", ""), c3027.f9113.replaceAll("~chelpus_disabled~", ""));
                i = intExtra;
            }
            if (C2604.m7339(c3027)) {
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#00FF00"));
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_on);
                this.f4835.post(new RunnableC1579(c3027));
            } else {
                remoteViews.setTextColor(R.id.appwidget_text, Color.parseColor("#FF0000"));
                remoteViews.setInt(R.id.toggleButton_off, "setBackgroundResource", R.drawable.switch_off);
                this.f4835.post(new RunnableC1580(c3027));
            }
            new ComponentName(this.f4834, (Class<?>) Widget3.class);
            AppWidgetManager.getInstance(this.f4834).updateAppWidget(i, remoteViews);
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.f4834);
            Widget3.f4830.onUpdate(this.f4834, appWidgetManager, appWidgetManager.getAppWidgetIds(new ComponentName(this.f4834, (Class<?>) Widget3.class)));
            C3069.f9271 = false;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m5448(Context context, AppWidgetManager appWidgetManager, int i) {
        C3069.m8098(context);
        Thread thread = new Thread(new RunnableC1577(context, i));
        thread.setPriority(10);
        thread.start();
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        for (int i : iArr) {
            WidgetConfigureActivity1.m5449(context, i);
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
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (f4828.equals(action)) {
            C3069.m8098(context);
            if (!WidgetConfigureActivity1.m5450(context, intent.getIntExtra("appWidgetId", -1)).equals("NOT_SAVED_BIND")) {
                f4830 = this;
            }
            try {
                Thread thread = new Thread(new RunnableC1578(intent, context, new Handler()));
                thread.setPriority(10);
                if (!C3069.f9271) {
                    thread.start();
                }
            } catch (NullPointerException e) {
                e.printStackTrace();
            }
        }
        if (f4829.equals(action)) {
            C3069.f9296 = true;
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            onUpdate(context, appWidgetManager, appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) Widget3.class)));
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i : iArr) {
            m5448(context, appWidgetManager, i);
        }
    }
}
