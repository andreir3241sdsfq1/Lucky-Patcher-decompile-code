package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p055.C2820;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1047 implements Parcelable {
    public static final Parcelable.Creator<C1047> CREATOR = new C1048();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C1081 f3687;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C1081 f3688;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final InterfaceC1050 f3689;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C1081 f3690;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f3691;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int f3692;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ʻ$ʻ, reason: contains not printable characters */
    static class C1048 implements Parcelable.Creator<C1047> {
        C1048() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1047 createFromParcel(Parcel parcel) {
            return new C1047((C1081) parcel.readParcelable(C1081.class.getClassLoader()), (C1081) parcel.readParcelable(C1081.class.getClassLoader()), (InterfaceC1050) parcel.readParcelable(InterfaceC1050.class.getClassLoader()), (C1081) parcel.readParcelable(C1081.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1047[] newArray(int i) {
            return new C1047[i];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ʻ$ʼ, reason: contains not printable characters */
    public static final class C1049 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        static final long f3693 = C1095.m4251(C1081.m4211(1900, 0).f3786);

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        static final long f3694 = C1095.m4251(C1081.m4211(2100, 11).f3786);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private long f3695;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private long f3696;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private Long f3697;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private InterfaceC1050 f3698;

        C1049(C1047 c1047) {
            this.f3695 = f3693;
            this.f3696 = f3694;
            this.f3698 = C1056.m4159(Long.MIN_VALUE);
            this.f3695 = c1047.f3687.f3786;
            this.f3696 = c1047.f3688.f3786;
            this.f3697 = Long.valueOf(c1047.f3690.f3786);
            this.f3698 = c1047.f3689;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C1047 m4139() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f3698);
            C1081 c1081M4212 = C1081.m4212(this.f3695);
            C1081 c1081M42122 = C1081.m4212(this.f3696);
            InterfaceC1050 interfaceC1050 = (InterfaceC1050) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l = this.f3697;
            return new C1047(c1081M4212, c1081M42122, interfaceC1050, l == null ? null : C1081.m4212(l.longValue()), null);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C1049 m4140(long j) {
            this.f3697 = Long.valueOf(j);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ʻ$ʽ, reason: contains not printable characters */
    public interface InterfaceC1050 extends Parcelable {
        boolean isValid(long j);
    }

    /* synthetic */ C1047(C1081 c1081, C1081 c10812, InterfaceC1050 interfaceC1050, C1081 c10813, C1048 c1048) {
        this(c1081, c10812, interfaceC1050, c10813);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1047)) {
            return false;
        }
        C1047 c1047 = (C1047) obj;
        return this.f3687.equals(c1047.f3687) && this.f3688.equals(c1047.f3688) && C2820.m7544(this.f3690, c1047.f3690) && this.f3689.equals(c1047.f3689);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3687, this.f3688, this.f3690, this.f3689});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f3687, 0);
        parcel.writeParcelable(this.f3688, 0);
        parcel.writeParcelable(this.f3690, 0);
        parcel.writeParcelable(this.f3689, 0);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    C1081 m4130(C1081 c1081) {
        return c1081.compareTo(this.f3687) < 0 ? this.f3687 : c1081.compareTo(this.f3688) > 0 ? this.f3688 : c1081;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public InterfaceC1050 m4131() {
        return this.f3689;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    C1081 m4132() {
        return this.f3688;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    int m4133() {
        return this.f3692;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    C1081 m4134() {
        return this.f3690;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    C1081 m4135() {
        return this.f3687;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    int m4136() {
        return this.f3691;
    }

    private C1047(C1081 c1081, C1081 c10812, InterfaceC1050 interfaceC1050, C1081 c10813) {
        this.f3687 = c1081;
        this.f3688 = c10812;
        this.f3690 = c10813;
        this.f3689 = interfaceC1050;
        if (c10813 != null && c1081.compareTo(c10813) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c10813 != null && c10813.compareTo(c10812) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f3692 = c1081.m4221(c10812) + 1;
        this.f3691 = (c10812.f3783 - c1081.f3783) + 1;
    }
}
