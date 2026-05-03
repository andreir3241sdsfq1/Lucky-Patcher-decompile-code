package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import p115.C4129;

/* JADX INFO: renamed from: androidx.versionedparcelable.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0912 extends AbstractC0911 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final SparseIntArray f3225;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final Parcel f3226;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int f3227;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f3228;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final String f3229;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f3230;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f3231;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f3232;

    C0912(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C4129(), new C4129(), new C4129());
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ʻ */
    public void mo3492() {
        int i = this.f3230;
        if (i >= 0) {
            int i2 = this.f3225.get(i);
            int iDataPosition = this.f3226.dataPosition();
            this.f3226.setDataPosition(i2);
            this.f3226.writeInt(iDataPosition - i2);
            this.f3226.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ʻʻ */
    protected void mo3493(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f3226, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ʼ */
    protected AbstractC0911 mo3494() {
        Parcel parcel = this.f3226;
        int iDataPosition = parcel.dataPosition();
        int i = this.f3231;
        if (i == this.f3227) {
            i = this.f3228;
        }
        return new C0912(parcel, iDataPosition, i, this.f3229 + "  ", this.f3222, this.f3223, this.f3224);
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ʼʼ */
    public void mo3495(int i) {
        this.f3226.writeInt(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ʾʾ */
    public void mo3497(Parcelable parcelable) {
        this.f3226.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ˆˆ */
    public void mo3500(String str) {
        this.f3226.writeString(str);
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ˈ */
    public boolean mo3501() {
        return this.f3226.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ˊ */
    public byte[] mo3505() {
        int i = this.f3226.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.f3226.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ˎ */
    protected CharSequence mo3509() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f3226);
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ˑ */
    public boolean mo3511(int i) {
        while (this.f3231 < this.f3228) {
            int i2 = this.f3232;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f3226.setDataPosition(this.f3231);
            int i3 = this.f3226.readInt();
            this.f3232 = this.f3226.readInt();
            this.f3231 += i3;
        }
        return this.f3232 == i;
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ـ */
    public int mo3513() {
        return this.f3226.readInt();
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ᐧ */
    public <T extends Parcelable> T mo3516() {
        return (T) this.f3226.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ᐧᐧ */
    public void mo3517(byte[] bArr) {
        if (bArr == null) {
            this.f3226.writeInt(-1);
        } else {
            this.f3226.writeInt(bArr.length);
            this.f3226.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ᵎ */
    public String mo3520() {
        return this.f3226.readString();
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ﹳ */
    public void mo3524(int i) {
        mo3492();
        this.f3230 = i;
        this.f3225.put(i, this.f3226.dataPosition());
        mo3495(0);
        mo3495(i);
    }

    @Override // androidx.versionedparcelable.AbstractC0911
    /* JADX INFO: renamed from: ﾞ */
    public void mo3526(boolean z) {
        this.f3226.writeInt(z ? 1 : 0);
    }

    private C0912(Parcel parcel, int i, int i2, String str, C4129<String, Method> c4129, C4129<String, Method> c41292, C4129<String, Class> c41293) {
        super(c4129, c41292, c41293);
        this.f3225 = new SparseIntArray();
        this.f3230 = -1;
        this.f3232 = -1;
        this.f3226 = parcel;
        this.f3227 = i;
        this.f3228 = i2;
        this.f3231 = i;
        this.f3229 = str;
    }
}
