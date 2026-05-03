package p051;

import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: ʼﾞ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2784 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final ClassLoader f7697 = C2784.class.getClassLoader();

    private C2784() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m7512(Parcel parcel, IInterface iInterface) {
        if (iInterface == null) {
            parcel.writeStrongBinder(null);
        } else {
            parcel.writeStrongBinder(iInterface.asBinder());
        }
    }
}
