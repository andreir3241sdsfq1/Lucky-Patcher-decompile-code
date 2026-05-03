package p050;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: ʼﹶ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2774 implements IInterface {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final IBinder f7693;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final String f7694 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    protected C2774(IBinder iBinder, String str) {
        this.f7693 = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7693;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    protected final Parcel m7502() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f7694);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    protected final Parcel m7503(int i, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f7693.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }
}
