package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1091 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final C1091 f3805 = new C1091(null, null);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Long f3806;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final TimeZone f3807;

    private C1091(Long l, TimeZone timeZone) {
        this.f3806 = l;
        this.f3807 = timeZone;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static C1091 m4245() {
        return f3805;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Calendar m4246() {
        return m4247(this.f3807);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Calendar m4247(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.f3806;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
