package p050;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: ʼﹶ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2777 extends C2774 implements InterfaceC2779 {
    C2777(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // p050.InterfaceC2779
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final String mo7506() throws RemoteException {
        Parcel parcelM7503 = m7503(1, m7502());
        String string = parcelM7503.readString();
        parcelM7503.recycle();
        return string;
    }

    @Override // p050.InterfaceC2779
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final boolean mo7507() throws RemoteException {
        Parcel parcelM7503 = m7503(6, m7502());
        boolean zM7505 = C2776.m7505(parcelM7503);
        parcelM7503.recycle();
        return zM7505;
    }

    @Override // p050.InterfaceC2779
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public final boolean mo7508(boolean z) throws RemoteException {
        Parcel parcelM7502 = m7502();
        C2776.m7504(parcelM7502, true);
        Parcel parcelM7503 = m7503(2, parcelM7502);
        boolean zM7505 = C2776.m7505(parcelM7503);
        parcelM7503.recycle();
        return zM7505;
    }
}
