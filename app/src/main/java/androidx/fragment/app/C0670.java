package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractC0649;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class C0670 implements Parcelable {
    public static final Parcelable.Creator<C0670> CREATOR = new C0671();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    ArrayList<C0681> f2369;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    ArrayList<String> f2370;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    C0592[] f2371;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f2372;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    String f2373;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    ArrayList<String> f2374;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    ArrayList<Bundle> f2375;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    ArrayList<AbstractC0649.C0661> f2376;

    /* JADX INFO: renamed from: androidx.fragment.app.ᐧ$ʻ, reason: contains not printable characters */
    class C0671 implements Parcelable.Creator<C0670> {
        C0671() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0670 createFromParcel(Parcel parcel) {
            return new C0670(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0670[] newArray(int i) {
            return new C0670[i];
        }
    }

    public C0670() {
        this.f2373 = null;
        this.f2374 = new ArrayList<>();
        this.f2375 = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f2369);
        parcel.writeStringList(this.f2370);
        parcel.writeTypedArray(this.f2371, i);
        parcel.writeInt(this.f2372);
        parcel.writeString(this.f2373);
        parcel.writeStringList(this.f2374);
        parcel.writeTypedList(this.f2375);
        parcel.writeTypedList(this.f2376);
    }

    public C0670(Parcel parcel) {
        this.f2373 = null;
        this.f2374 = new ArrayList<>();
        this.f2375 = new ArrayList<>();
        this.f2369 = parcel.createTypedArrayList(C0681.CREATOR);
        this.f2370 = parcel.createStringArrayList();
        this.f2371 = (C0592[]) parcel.createTypedArray(C0592.CREATOR);
        this.f2372 = parcel.readInt();
        this.f2373 = parcel.readString();
        this.f2374 = parcel.createStringArrayList();
        this.f2375 = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f2376 = parcel.createTypedArrayList(AbstractC0649.C0661.CREATOR);
    }
}
