package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1081 implements Comparable<C1081>, Parcelable {
    public static final Parcelable.Creator<C1081> CREATOR = new C1082();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Calendar f3781;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final int f3782;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final int f3783;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final int f3784;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final int f3785;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final long f3786;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private String f3787;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.י$ʻ, reason: contains not printable characters */
    static class C1082 implements Parcelable.Creator<C1081> {
        C1082() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1081 createFromParcel(Parcel parcel) {
            return C1081.m4211(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1081[] newArray(int i) {
            return new C1081[i];
        }
    }

    private C1081(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM4254 = C1095.m4254(calendar);
        this.f3781 = calendarM4254;
        this.f3782 = calendarM4254.get(2);
        this.f3783 = calendarM4254.get(1);
        this.f3784 = calendarM4254.getMaximum(7);
        this.f3785 = calendarM4254.getActualMaximum(5);
        this.f3786 = calendarM4254.getTimeInMillis();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static C1081 m4211(int i, int i2) {
        Calendar calendarM4261 = C1095.m4261();
        calendarM4261.set(1, i);
        calendarM4261.set(2, i2);
        return new C1081(calendarM4261);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    static C1081 m4212(long j) {
        Calendar calendarM4261 = C1095.m4261();
        calendarM4261.setTimeInMillis(j);
        return new C1081(calendarM4261);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    static C1081 m4213() {
        return new C1081(C1095.m4259());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1081)) {
            return false;
        }
        C1081 c1081 = (C1081) obj;
        return this.f3782 == c1081.f3782 && this.f3783 == c1081.f3783;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3782), Integer.valueOf(this.f3783)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3783);
        parcel.writeInt(this.f3782);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(C1081 c1081) {
        return this.f3781.compareTo(c1081.f3781);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    int m4215() {
        int firstDayOfWeek = this.f3781.get(7) - this.f3781.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f3784 : firstDayOfWeek;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    long m4216(int i) {
        Calendar calendarM4254 = C1095.m4254(this.f3781);
        calendarM4254.set(5, i);
        return calendarM4254.getTimeInMillis();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    int m4217(long j) {
        Calendar calendarM4254 = C1095.m4254(this.f3781);
        calendarM4254.setTimeInMillis(j);
        return calendarM4254.get(5);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    String m4218(Context context) {
        if (this.f3787 == null) {
            this.f3787 = C1055.m4156(context, this.f3781.getTimeInMillis());
        }
        return this.f3787;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    long m4219() {
        return this.f3781.getTimeInMillis();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    C1081 m4220(int i) {
        Calendar calendarM4254 = C1095.m4254(this.f3781);
        calendarM4254.add(2, i);
        return new C1081(calendarM4254);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    int m4221(C1081 c1081) {
        if (this.f3781 instanceof GregorianCalendar) {
            return ((c1081.f3783 - this.f3783) * 12) + (c1081.f3782 - this.f3782);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }
}
