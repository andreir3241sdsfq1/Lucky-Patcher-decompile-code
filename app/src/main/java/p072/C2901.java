package p072;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p104.AbstractC4043;
import p115.C4142;

/* JADX INFO: renamed from: ʽᵔ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2901 extends AbstractC4043 {
    public static final Parcelable.Creator<C2901> CREATOR = new C2902();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final C4142<String, Bundle> f8957;

    /* JADX INFO: renamed from: ʽᵔ.ʻ$ʻ, reason: contains not printable characters */
    static class C2902 implements Parcelable.ClassLoaderCreator<C2901> {
        C2902() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2901 createFromParcel(Parcel parcel) {
            return new C2901(parcel, null, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2901 createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new C2901(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2901[] newArray(int i) {
            return new C2901[i];
        }
    }

    /* synthetic */ C2901(Parcel parcel, ClassLoader classLoader, C2902 c2902) {
        this(parcel, classLoader);
    }

    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f8957 + "}";
    }

    @Override // p104.AbstractC4043, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        int size = this.f8957.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = this.f8957.m9165(i2);
            bundleArr[i2] = this.f8957.m9169(i2);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public C2901(Parcelable parcelable) {
        super(parcelable);
        this.f8957 = new C4142<>();
    }

    private C2901(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i = parcel.readInt();
        String[] strArr = new String[i];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f8957 = new C4142<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.f8957.put(strArr[i2], bundleArr[i2]);
        }
    }
}
