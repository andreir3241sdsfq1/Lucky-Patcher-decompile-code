package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.C1047;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1056 implements C1047.InterfaceC1050 {
    public static final Parcelable.Creator<C1056> CREATOR = new C1057();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final long f3713;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˈ$ʻ, reason: contains not printable characters */
    static class C1057 implements Parcelable.Creator<C1056> {
        C1057() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1056 createFromParcel(Parcel parcel) {
            return new C1056(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1056[] newArray(int i) {
            return new C1056[i];
        }
    }

    /* synthetic */ C1056(long j, C1057 c1057) {
        this(j);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C1056 m4159(long j) {
        return new C1056(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1056) && this.f3713 == ((C1056) obj).f3713;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3713)});
    }

    @Override // com.google.android.material.datepicker.C1047.InterfaceC1050
    public boolean isValid(long j) {
        return j >= this.f3713;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f3713);
    }

    private C1056(long j) {
        this.f3713 = j;
    }
}
