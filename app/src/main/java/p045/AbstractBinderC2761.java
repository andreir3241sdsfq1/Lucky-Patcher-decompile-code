package p045;

import android.os.Parcel;
import android.os.RemoteException;
import p049.InterfaceC2771;
import p051.BinderC2783;
import p051.C2784;

/* JADX INFO: renamed from: ʼᵎ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2761 extends BinderC2783 implements InterfaceC2760 {
    public AbstractBinderC2761() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // p051.BinderC2783
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    protected final boolean mo7478(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            InterfaceC2771 interfaceC2771Mo7472 = mo7472();
            parcel2.writeNoException();
            C2784.m7512(parcel2, interfaceC2771Mo7472);
        } else {
            if (i != 2) {
                return false;
            }
            int iMo7471 = mo7471();
            parcel2.writeNoException();
            parcel2.writeInt(iMo7471);
        }
        return true;
    }
}
