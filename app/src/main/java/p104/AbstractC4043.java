package p104;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ˆˆ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4043 implements Parcelable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Parcelable f10886;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final AbstractC4043 f10885 = new C4044();
    public static final Parcelable.Creator<AbstractC4043> CREATOR = new C4045();

    /* JADX INFO: renamed from: ˆˆ.ʻ$ʻ, reason: contains not printable characters */
    static class C4044 extends AbstractC4043 {
        C4044() {
            super((C4044) null);
        }
    }

    /* JADX INFO: renamed from: ˆˆ.ʻ$ʼ, reason: contains not printable characters */
    static class C4045 implements Parcelable.ClassLoaderCreator<AbstractC4043> {
        C4045() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC4043 createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC4043 createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC4043.f10885;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC4043[] newArray(int i) {
            return new AbstractC4043[i];
        }
    }

    /* synthetic */ AbstractC4043(C4044 c4044) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f10886, i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final Parcelable m8868() {
        return this.f10886;
    }

    private AbstractC4043() {
        this.f10886 = null;
    }

    protected AbstractC4043(Parcelable parcelable) {
        if (parcelable != null) {
            this.f10886 = parcelable == f10885 ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    protected AbstractC4043(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f10886 = parcelable == null ? f10885 : parcelable;
    }
}
