package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.activity.result.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C0012 implements Parcelable {
    public static final Parcelable.Creator<C0012> CREATOR = new C0013();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f52;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Intent f53;

    /* JADX INFO: renamed from: androidx.activity.result.ʻ$ʻ, reason: contains not printable characters */
    class C0013 implements Parcelable.Creator<C0012> {
        C0013() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0012 createFromParcel(Parcel parcel) {
            return new C0012(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0012[] newArray(int i) {
            return new C0012[i];
        }
    }

    public C0012(int i, Intent intent) {
        this.f52 = i;
        this.f53 = intent;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static String m23(int i) {
        return i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m23(this.f52) + ", data=" + this.f53 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f52);
        parcel.writeInt(this.f53 == null ? 0 : 1);
        Intent intent = this.f53;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Intent m24() {
        return this.f53;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m25() {
        return this.f52;
    }

    C0012(Parcel parcel) {
        this.f52 = parcel.readInt();
        this.f53 = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
