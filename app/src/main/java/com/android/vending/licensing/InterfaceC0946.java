package com.android.vending.licensing;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.android.vending.licensing.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0946 extends IInterface {

    /* JADX INFO: renamed from: com.android.vending.licensing.ʻ$ʻ, reason: contains not printable characters */
    public static abstract class AbstractBinderC0947 extends Binder implements InterfaceC0946 {

        /* JADX INFO: renamed from: com.android.vending.licensing.ʻ$ʻ$ʻ, reason: contains not printable characters */
        private static class C0948 implements InterfaceC0946 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private IBinder f3245;

            C0948(IBinder iBinder) {
                this.f3245 = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f3245;
            }

            @Override // com.android.vending.licensing.InterfaceC0946
            /* JADX INFO: renamed from: ˑ */
            public void mo3566(int i, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.vending.licensing.ILicenseResultListener");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f3245.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0947() {
            attachInterface(this, "com.android.vending.licensing.ILicenseResultListener");
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public static InterfaceC0946 m3567(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.licensing.ILicenseResultListener");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0946)) ? new C0948(iBinder) : (InterfaceC0946) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.vending.licensing.ILicenseResultListener");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.vending.licensing.ILicenseResultListener");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            mo3566(parcel.readInt(), parcel.readString(), parcel.readString());
            return true;
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    void mo3566(int i, String str, String str2) throws RemoteException;
}
