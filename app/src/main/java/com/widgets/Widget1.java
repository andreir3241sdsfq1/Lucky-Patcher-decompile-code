package com.widgets;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.RemoteViews;
import p037.C2604;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: loaded from: classes.dex */
public class Widget1 extends AppWidgetProvider {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.appwidget.AppWidgetManager] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.StringBuilder] */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m5446(Context context, AppWidgetManager appWidgetManager, int i) {
        ?? r4;
        ?? r1;
        String str;
        String str2;
        boolean z;
        String str3;
        boolean z2;
        int length;
        int length2;
        context.getString(R.string.appwidget_text);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.android_patch_widget);
        ?? M7341 = C2604.m7341();
        if (C2604.m7343()) {
            r4 = 1;
            r1 = M7341 + 1;
        } else {
            r4 = M7341;
            r1 = M7341;
        }
        if (r1 > 0) {
            str = C2604.m7144(R.string.contextcorepatch1) + "\n(" + r1 + "/2 patched)";
        } else {
            str = C2604.m7144(R.string.contextcorepatch1) + "\n(not patched)";
        }
        if (C2604.m7344()) {
            str2 = str + "\n" + C2604.m7144(R.string.contextcorepatch2) + "\n(patched)";
            z = true;
        } else {
            str2 = str + "\n" + C2604.m7144(R.string.contextcorepatch2) + "\n(not patched)";
            z = false;
        }
        if (C2604.m7329()) {
            str3 = str2 + "\n" + C2604.m7144(R.string.contextcorepatch3) + "\n(patched)";
            z2 = true;
        } else {
            str3 = str2 + "\n" + C2604.m7144(R.string.contextcorepatch3) + "\n(not patched)";
            z2 = false;
        }
        SpannableString spannableString = new SpannableString(str3);
        if (r4 != 0) {
            length = C2604.m7144(R.string.contextcorepatch1).length() + (" (" + r1 + "/2 patched)").length();
            spannableString.setSpan(new ForegroundColorSpan(-16711936), C2604.m7144(R.string.contextcorepatch1).length(), length, 0);
        } else {
            length = C2604.m7144(R.string.contextcorepatch1).length() + 14;
            spannableString.setSpan(new ForegroundColorSpan(-65536), C2604.m7144(R.string.contextcorepatch1).length(), length, 0);
        }
        if (z) {
            length2 = C2604.m7144(R.string.contextcorepatch2).length() + length + 11;
            spannableString.setSpan(new ForegroundColorSpan(-16711936), C2604.m7144(R.string.contextcorepatch2).length() + length + 1, length2, 0);
        } else {
            length2 = C2604.m7144(R.string.contextcorepatch2).length() + 1 + length + 14;
            spannableString.setSpan(new ForegroundColorSpan(-65536), C2604.m7144(R.string.contextcorepatch2).length() + 1 + length, length2, 0);
        }
        if (z2) {
            spannableString.setSpan(new ForegroundColorSpan(-16711936), length2 + C2604.m7144(R.string.contextcorepatch3).length() + 1, C2604.m7144(R.string.contextcorepatch3).length() + length2 + 11, 0);
        } else {
            int length3 = C2604.m7144(R.string.contextcorepatch3).length() + length2 + 15;
            C3069.m8102(Integer.valueOf(length));
            C3069.m8102(Integer.valueOf(length2));
            C3069.m8102(Integer.valueOf(str3.length()));
            spannableString.setSpan(new ForegroundColorSpan(-65536), length2 + C2604.m7144(R.string.contextcorepatch3).length() + 1, length3, 0);
        }
        remoteViews.setTextViewText(R.id.appwidget_text, spannableString);
        appWidgetManager.updateAppWidget(i, remoteViews);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        new RemoteViews(context.getPackageName(), R.layout.android_patch_widget);
        int length = iArr.length;
        for (int i : iArr) {
            m5446(context, appWidgetManager, i);
        }
    }
}
