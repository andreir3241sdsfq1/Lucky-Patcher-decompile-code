package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractC0695;
import androidx.lifecycle.AbstractC0729;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class C0592 implements Parcelable {
    public static final Parcelable.Creator<C0592> CREATOR = new C0593();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final int[] f2188;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final ArrayList<String> f2189;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final int[] f2190;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final int[] f2191;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final int f2192;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final String f2193;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final int f2194;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final int f2195;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final CharSequence f2196;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final int f2197;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final CharSequence f2198;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final ArrayList<String> f2199;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    final ArrayList<String> f2200;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    final boolean f2201;

    /* JADX INFO: renamed from: androidx.fragment.app.ʼ$ʻ, reason: contains not printable characters */
    class C0593 implements Parcelable.Creator<C0592> {
        C0593() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0592 createFromParcel(Parcel parcel) {
            return new C0592(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0592[] newArray(int i) {
            return new C0592[i];
        }
    }

    public C0592(C0590 c0590) {
        int size = c0590.f2445.size();
        this.f2188 = new int[size * 5];
        if (!c0590.f2451) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f2189 = new ArrayList<>(size);
        this.f2190 = new int[size];
        this.f2191 = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC0695.C0696 c0696 = c0590.f2445.get(i2);
            int i3 = i + 1;
            this.f2188[i] = c0696.f2462;
            ArrayList<String> arrayList = this.f2189;
            Fragment fragment = c0696.f2463;
            arrayList.add(fragment != null ? fragment.f2115 : null);
            int[] iArr = this.f2188;
            iArr[i3] = c0696.f2464;
            iArr[i + 2] = c0696.f2465;
            int i4 = i + 4;
            iArr[i + 3] = c0696.f2466;
            i += 5;
            iArr[i4] = c0696.f2467;
            this.f2190[i2] = c0696.f2468.ordinal();
            this.f2191[i2] = c0696.f2469.ordinal();
        }
        this.f2192 = c0590.f2450;
        this.f2193 = c0590.f2453;
        this.f2194 = c0590.f2187;
        this.f2195 = c0590.f2454;
        this.f2196 = c0590.f2455;
        this.f2197 = c0590.f2456;
        this.f2198 = c0590.f2457;
        this.f2199 = c0590.f2458;
        this.f2200 = c0590.f2459;
        this.f2201 = c0590.f2460;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f2188);
        parcel.writeStringList(this.f2189);
        parcel.writeIntArray(this.f2190);
        parcel.writeIntArray(this.f2191);
        parcel.writeInt(this.f2192);
        parcel.writeString(this.f2193);
        parcel.writeInt(this.f2194);
        parcel.writeInt(this.f2195);
        TextUtils.writeToParcel(this.f2196, parcel, 0);
        parcel.writeInt(this.f2197);
        TextUtils.writeToParcel(this.f2198, parcel, 0);
        parcel.writeStringList(this.f2199);
        parcel.writeStringList(this.f2200);
        parcel.writeInt(this.f2201 ? 1 : 0);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public C0590 m1960(AbstractC0649 abstractC0649) {
        C0590 c0590 = new C0590(abstractC0649);
        int i = 0;
        int i2 = 0;
        while (i < this.f2188.length) {
            AbstractC0695.C0696 c0696 = new AbstractC0695.C0696();
            int i3 = i + 1;
            c0696.f2462 = this.f2188[i];
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Instantiate " + c0590 + " op #" + i2 + " base fragment #" + this.f2188[i3]);
            }
            String str = this.f2189.get(i2);
            if (str != null) {
                c0696.f2463 = abstractC0649.m2111(str);
            } else {
                c0696.f2463 = null;
            }
            c0696.f2468 = AbstractC0729.EnumC0732.values()[this.f2190[i2]];
            c0696.f2469 = AbstractC0729.EnumC0732.values()[this.f2191[i2]];
            int[] iArr = this.f2188;
            int i4 = iArr[i3];
            c0696.f2464 = i4;
            int i5 = iArr[i + 2];
            c0696.f2465 = i5;
            int i6 = i + 4;
            int i7 = iArr[i + 3];
            c0696.f2466 = i7;
            i += 5;
            int i8 = iArr[i6];
            c0696.f2467 = i8;
            c0590.f2446 = i4;
            c0590.f2447 = i5;
            c0590.f2448 = i7;
            c0590.f2449 = i8;
            c0590.m2313(c0696);
            i2++;
        }
        c0590.f2450 = this.f2192;
        c0590.f2453 = this.f2193;
        c0590.f2187 = this.f2194;
        c0590.f2451 = true;
        c0590.f2454 = this.f2195;
        c0590.f2455 = this.f2196;
        c0590.f2456 = this.f2197;
        c0590.f2457 = this.f2198;
        c0590.f2458 = this.f2199;
        c0590.f2459 = this.f2200;
        c0590.f2460 = this.f2201;
        c0590.m1947(1);
        return c0590;
    }

    public C0592(Parcel parcel) {
        this.f2188 = parcel.createIntArray();
        this.f2189 = parcel.createStringArrayList();
        this.f2190 = parcel.createIntArray();
        this.f2191 = parcel.createIntArray();
        this.f2192 = parcel.readInt();
        this.f2193 = parcel.readString();
        this.f2194 = parcel.readInt();
        this.f2195 = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f2196 = (CharSequence) creator.createFromParcel(parcel);
        this.f2197 = parcel.readInt();
        this.f2198 = (CharSequence) creator.createFromParcel(parcel);
        this.f2199 = parcel.createStringArrayList();
        this.f2200 = parcel.createStringArrayList();
        this.f2201 = parcel.readInt() != 0;
    }
}
