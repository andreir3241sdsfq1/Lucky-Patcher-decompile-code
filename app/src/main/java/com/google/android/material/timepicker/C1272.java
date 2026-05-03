package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.timepicker.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1272 implements Parcelable {
    public static final Parcelable.Creator<C1272> CREATOR = new C1273();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C1269 f4363;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C1269 f4364;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final int f4365;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f4366;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int f4367;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f4368;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f4369;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ʾ$ʻ, reason: contains not printable characters */
    static class C1273 implements Parcelable.Creator<C1272> {
        C1273() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1272 createFromParcel(Parcel parcel) {
            return new C1272(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1272[] newArray(int i) {
            return new C1272[i];
        }
    }

    public C1272() {
        this(0);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String m4847(Resources resources, CharSequence charSequence) {
        return m4848(resources, charSequence, "%02d");
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static String m4848(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int m4849(int i) {
        return i >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1272)) {
            return false;
        }
        C1272 c1272 = (C1272) obj;
        return this.f4366 == c1272.f4366 && this.f4367 == c1272.f4367 && this.f4365 == c1272.f4365 && this.f4368 == c1272.f4368;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4365), Integer.valueOf(this.f4366), Integer.valueOf(this.f4367), Integer.valueOf(this.f4368)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4366);
        parcel.writeInt(this.f4367);
        parcel.writeInt(this.f4368);
        parcel.writeInt(this.f4365);
    }

    public C1272(int i) {
        this(0, 0, 10, i);
    }

    public C1272(int i, int i2, int i3, int i4) {
        this.f4366 = i;
        this.f4367 = i2;
        this.f4368 = i3;
        this.f4365 = i4;
        this.f4369 = m4849(i);
        this.f4363 = new C1269(59);
        this.f4364 = new C1269(i4 == 1 ? 24 : 12);
    }

    protected C1272(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
