package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1055 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static String m4154(long j) {
        return m4155(j, Locale.getDefault());
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static String m4155(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C1095.m4252(locale).format(new Date(j)) : C1095.m4256(locale).format(new Date(j));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static String m4156(Context context, long j) {
        return DateUtils.formatDateTime(context, j - ((long) TimeZone.getDefault().getOffset(j)), 36);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static String m4157(long j) {
        return m4158(j, Locale.getDefault());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static String m4158(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C1095.m4263(locale).format(new Date(j)) : C1095.m4256(locale).format(new Date(j));
    }
}
