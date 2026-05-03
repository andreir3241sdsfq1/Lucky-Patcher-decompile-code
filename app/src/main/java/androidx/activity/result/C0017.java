package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.activity.result.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C0017 implements Parcelable {
    public static final Parcelable.Creator<C0017> CREATOR = new C0018();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final IntentSender f54;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Intent f55;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f56;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f57;

    /* JADX INFO: renamed from: androidx.activity.result.ʿ$ʻ, reason: contains not printable characters */
    class C0018 implements Parcelable.Creator<C0017> {
        C0018() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0017 createFromParcel(Parcel parcel) {
            return new C0017(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0017[] newArray(int i) {
            return new C0017[i];
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ʿ$ʼ, reason: contains not printable characters */
    public static final class C0019 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private IntentSender f58;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Intent f59;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private int f60;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private int f61;

        public C0019(IntentSender intentSender) {
            this.f58 = intentSender;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C0017 m36() {
            return new C0017(this.f58, this.f59, this.f60, this.f61);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C0019 m37(Intent intent) {
            this.f59 = intent;
            return this;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C0019 m38(int i, int i2) {
            this.f61 = i;
            this.f60 = i2;
            return this;
        }
    }

    C0017(IntentSender intentSender, Intent intent, int i, int i2) {
        this.f54 = intentSender;
        this.f55 = intent;
        this.f56 = i;
        this.f57 = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f54, i);
        parcel.writeParcelable(this.f55, i);
        parcel.writeInt(this.f56);
        parcel.writeInt(this.f57);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Intent m30() {
        return this.f55;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m31() {
        return this.f56;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public int m32() {
        return this.f57;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public IntentSender m33() {
        return this.f54;
    }

    C0017(Parcel parcel) {
        this.f54 = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f55 = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f56 = parcel.readInt();
        this.f57 = parcel.readInt();
    }
}
