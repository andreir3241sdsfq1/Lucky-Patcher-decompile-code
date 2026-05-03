package com.android.vending.licensing;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.android.vending.licensing.InterfaceC0946;
import com.android.vending.licensing.InterfaceC0949;

/* JADX INFO: loaded from: classes.dex */
public interface ILicensingService extends IInterface {

    /* JADX INFO: renamed from: com.android.vending.licensing.ILicensingService$ʻ, reason: contains not printable characters */
    public static abstract class AbstractBinderC0943 extends Binder implements ILicensingService {

        /* JADX INFO: renamed from: com.android.vending.licensing.ILicensingService$ʻ$ʻ, reason: contains not printable characters */
        private static class C0944 implements ILicensingService {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private IBinder f3244;

            C0944(IBinder iBinder) {
                this.f3244 = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f3244;
            }

            @Override // com.android.vending.licensing.ILicensingService
            /* JADX INFO: renamed from: ʼ */
            public void mo3559(long j, String str, InterfaceC0946 interfaceC0946) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.vending.licensing.ILicensingService");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(interfaceC0946);
                    this.f3244.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.vending.licensing.ILicensingService
            /* JADX INFO: renamed from: ˊ */
            public void mo3560(String str, InterfaceC0949 interfaceC0949, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.vending.licensing.ILicensingService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(interfaceC0949);
                    C0945.m3565(parcelObtain, bundle, 0);
                    this.f3244.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0943() {
            attachInterface(this, "com.android.vending.licensing.ILicensingService");
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public static ILicensingService m3561(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.licensing.ILicensingService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILicensingService)) ? new C0944(iBinder) : (ILicensingService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.vending.licensing.ILicensingService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.vending.licensing.ILicensingService");
                return true;
            }
            if (i == 1) {
                mo3559(parcel.readLong(), parcel.readString(), InterfaceC0946.AbstractBinderC0947.m3567(parcel.readStrongBinder()));
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                mo3560(parcel.readString(), InterfaceC0949.AbstractBinderC0950.m3569(parcel.readStrongBinder()), (Bundle) C0945.m3564(parcel, Bundle.CREATOR));
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.vending.licensing.ILicensingService$ʼ, reason: contains not printable characters */
    public static class C0945 {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static <T> T m3564(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static <T extends Parcelable> void m3565(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void mo3559(long j, String str, InterfaceC0946 interfaceC0946) throws RemoteException;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void mo3560(String str, InterfaceC0949 interfaceC0949, Bundle bundle) throws RemoteException;
}
