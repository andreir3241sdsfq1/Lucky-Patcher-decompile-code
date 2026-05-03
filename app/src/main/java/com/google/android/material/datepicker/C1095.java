package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1095 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static AtomicReference<C1091> f3808 = new AtomicReference<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static long m4251(long j) {
        Calendar calendarM4261 = m4261();
        calendarM4261.setTimeInMillis(j);
        return m4254(calendarM4261).getTimeInMillis();
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static DateFormat m4252(Locale locale) {
        return m4253("MMMEd", locale);
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static DateFormat m4253(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m4260());
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static Calendar m4254(Calendar calendar) {
        Calendar calendarM4262 = m4262(calendar);
        Calendar calendarM4261 = m4261();
        calendarM4261.set(calendarM4262.get(1), calendarM4262.get(2), calendarM4262.get(5));
        return calendarM4261;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static java.text.DateFormat m4255(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(m4258());
        return dateInstance;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static java.text.DateFormat m4256(Locale locale) {
        return m4255(0, locale);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static C1091 m4257() {
        C1091 c1091 = f3808.get();
        return c1091 == null ? C1091.m4245() : c1091;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static TimeZone m4258() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static Calendar m4259() {
        Calendar calendarM4246 = m4257().m4246();
        calendarM4246.set(11, 0);
        calendarM4246.set(12, 0);
        calendarM4246.set(13, 0);
        calendarM4246.set(14, 0);
        calendarM4246.setTimeZone(m4258());
        return calendarM4246;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static android.icu.util.TimeZone m4260() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static Calendar m4261() {
        return m4262(null);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static Calendar m4262(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m4258());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    static DateFormat m4263(Locale locale) {
        return m4253("yMMMEd", locale);
    }
}
