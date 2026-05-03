package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import org.jf.dexlib2.Opcode;

/* JADX INFO: renamed from: androidx.fragment.app.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class C0681 implements Parcelable {
    public static final Parcelable.Creator<C0681> CREATOR = new C0682();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final String f2397;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final String f2398;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final boolean f2399;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final int f2400;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final int f2401;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final String f2402;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final boolean f2403;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final boolean f2404;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean f2405;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final Bundle f2406;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final boolean f2407;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final int f2408;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    Bundle f2409;

    /* JADX INFO: renamed from: androidx.fragment.app.ᵔ$ʻ, reason: contains not printable characters */
    class C0682 implements Parcelable.Creator<C0681> {
        C0682() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0681 createFromParcel(Parcel parcel) {
            return new C0681(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0681[] newArray(int i) {
            return new C0681[i];
        }
    }

    C0681(Fragment fragment) {
        this.f2397 = fragment.getClass().getName();
        this.f2398 = fragment.f2115;
        this.f2399 = fragment.f2131;
        this.f2400 = fragment.f2149;
        this.f2401 = fragment.f2151;
        this.f2402 = fragment.f2152;
        this.f2403 = fragment.f2101;
        this.f2404 = fragment.f2129;
        this.f2405 = fragment.f2138;
        this.f2406 = fragment.f2117;
        this.f2407 = fragment.f2136;
        this.f2408 = fragment.f2140.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(Opcode.VOLATILE_FIELD_ACCESSOR);
        sb.append("FragmentState{");
        sb.append(this.f2397);
        sb.append(" (");
        sb.append(this.f2398);
        sb.append(")}:");
        if (this.f2399) {
            sb.append(" fromLayout");
        }
        if (this.f2401 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f2401));
        }
        String str = this.f2402;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f2402);
        }
        if (this.f2403) {
            sb.append(" retainInstance");
        }
        if (this.f2404) {
            sb.append(" removing");
        }
        if (this.f2405) {
            sb.append(" detached");
        }
        if (this.f2407) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2397);
        parcel.writeString(this.f2398);
        parcel.writeInt(this.f2399 ? 1 : 0);
        parcel.writeInt(this.f2400);
        parcel.writeInt(this.f2401);
        parcel.writeString(this.f2402);
        parcel.writeInt(this.f2403 ? 1 : 0);
        parcel.writeInt(this.f2404 ? 1 : 0);
        parcel.writeInt(this.f2405 ? 1 : 0);
        parcel.writeBundle(this.f2406);
        parcel.writeInt(this.f2407 ? 1 : 0);
        parcel.writeBundle(this.f2409);
        parcel.writeInt(this.f2408);
    }

    C0681(Parcel parcel) {
        this.f2397 = parcel.readString();
        this.f2398 = parcel.readString();
        this.f2399 = parcel.readInt() != 0;
        this.f2400 = parcel.readInt();
        this.f2401 = parcel.readInt();
        this.f2402 = parcel.readString();
        this.f2403 = parcel.readInt() != 0;
        this.f2404 = parcel.readInt() != 0;
        this.f2405 = parcel.readInt() != 0;
        this.f2406 = parcel.readBundle();
        this.f2407 = parcel.readInt() != 0;
        this.f2409 = parcel.readBundle();
        this.f2408 = parcel.readInt();
    }
}
