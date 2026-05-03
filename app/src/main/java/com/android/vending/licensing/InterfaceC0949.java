package com.android.vending.licensing;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.android.vending.licensing.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0949 extends IInterface {

    /* JADX INFO: renamed from: com.android.vending.licensing.ʼ$ʻ, reason: contains not printable characters */
    public static abstract class AbstractBinderC0950 extends Binder implements InterfaceC0949 {

        /* JADX INFO: renamed from: com.android.vending.licensing.ʼ$ʻ$ʻ, reason: contains not printable characters */
        private static class C0951 implements InterfaceC0949 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private IBinder f3246;

            C0951(IBinder iBinder) {
                this.f3246 = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f3246;
            }

            @Override // com.android.vending.licensing.InterfaceC0949
            /* JADX INFO: renamed from: ˎ */
            public void mo3568(int i, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.vending.licensing.ILicenseV2ResultListener");
                    parcelObtain.writeInt(i);
                    C0952.m3573(parcelObtain, bundle, 0);
                    this.f3246.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0950() {
            attachInterface(this, "com.android.vending.licensing.ILicenseV2ResultListener");
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public static InterfaceC0949 m3569(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.licensing.ILicenseV2ResultListener");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0949)) ? new C0951(iBinder) : (InterfaceC0949) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.vending.licensing.ILicenseV2ResultListener");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.vending.licensing.ILicenseV2ResultListener");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            mo3568(parcel.readInt(), (Bundle) C0952.m3572(parcel, Bundle.CREATOR));
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.vending.licensing.ʼ$ʼ, reason: contains not printable characters */
    public static class C0952 {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static <T> T m3572(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static <T extends Parcelable> void m3573(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void mo3568(int i, Bundle bundle) throws RemoteException;
}
