package com.services;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.services.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1536 extends IInterface {

    /* JADX INFO: renamed from: com.services.ʻ$ʻ, reason: contains not printable characters */
    public static abstract class AbstractBinderC1537 extends Binder implements InterfaceC1536 {

        /* JADX INFO: renamed from: com.services.ʻ$ʻ$ʻ, reason: contains not printable characters */
        private static class C1538 implements InterfaceC1536 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private IBinder f4809;

            C1538(IBinder iBinder) {
                this.f4809 = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4809;
            }

            @Override // com.services.InterfaceC1536
            /* JADX INFO: renamed from: ᐧ */
            public boolean mo5411() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.services.ITestServiceInterface");
                    this.f4809.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC1537() {
            attachInterface(this, "com.services.ITestServiceInterface");
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public static InterfaceC1536 m5412(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.services.ITestServiceInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1536)) ? new C1538(iBinder) : (InterfaceC1536) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.services.ITestServiceInterface");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.services.ITestServiceInterface");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            boolean zMo5411 = mo5411();
            parcel2.writeNoException();
            parcel2.writeInt(zMo5411 ? 1 : 0);
            return true;
        }
    }

    /* JADX INFO: renamed from: ᐧ */
    boolean mo5411() throws RemoteException;
}
