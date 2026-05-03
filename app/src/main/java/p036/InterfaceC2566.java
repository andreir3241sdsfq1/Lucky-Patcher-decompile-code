package p036;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: renamed from: ʼˋ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2566 extends IInterface {
    /* JADX INFO: renamed from: ʽ */
    Bundle mo3575(int i, String str, String str2, String str3, String str4) throws RemoteException;

    /* JADX INFO: renamed from: ʾ */
    Bundle mo3576(int i, String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: ʿ */
    Bundle mo3577(int i, String str, String str2, String str3, String str4, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: ˆ */
    int mo3578(int i, String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: ˉ */
    int mo3579(int i, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: ˏ */
    Bundle mo3580(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: י */
    Bundle mo3581(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: ٴ */
    Bundle mo3582(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: ᴵ */
    int mo3583(int i, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: ᵎ */
    int mo3584(int i, String str, String str2) throws RemoteException;

    /* JADX INFO: renamed from: ᵔ */
    Bundle mo3585(int i, String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: ᵢ */
    Bundle mo3586(int i, String str, List<String> list, String str2, String str3, String str4) throws RemoteException;

    /* JADX INFO: renamed from: ⁱ */
    Bundle mo3587(int i, String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: ﹳ */
    Bundle mo3588(int i, String str, String str2, Bundle bundle, Bundle bundle2) throws RemoteException;

    /* JADX INFO: renamed from: ﹶ */
    Bundle mo3589(int i, String str, String str2, String str3) throws RemoteException;

    /* JADX INFO: renamed from: ʼˋ.ʻ$ʻ, reason: contains not printable characters */
    public static abstract class AbstractBinderC2567 extends Binder implements InterfaceC2566 {

        /* JADX INFO: renamed from: ʼˋ.ʻ$ʻ$ʻ, reason: contains not printable characters */
        private static class C2568 implements InterfaceC2566 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private IBinder f6970;

            C2568(IBinder iBinder) {
                this.f6970 = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f6970;
            }

            @Override // p036.InterfaceC2566
            /* JADX INFO: renamed from: ˉ */
            public int mo3579(int i, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.vending.billing.IInAppBillingService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f6970.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC2567() {
            attachInterface(this, "com.android.vending.billing.IInAppBillingService");
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public static InterfaceC2566 m6905(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2566)) ? new C2568(iBinder) : (InterfaceC2566) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 801) {
                parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                Bundle bundleMo3582 = mo3582(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (bundleMo3582 != null) {
                    parcel2.writeInt(1);
                    bundleMo3582.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.vending.billing.IInAppBillingService");
                return true;
            }
            if (i == 901) {
                parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                Bundle bundleMo3588 = mo3588(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (bundleMo3588 != null) {
                    parcel2.writeInt(1);
                    bundleMo3588.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i == 902) {
                parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                Bundle bundleMo3576 = mo3576(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (bundleMo3576 != null) {
                    parcel2.writeInt(1);
                    bundleMo3576.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    int iMo3579 = mo3579(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo3579);
                    return true;
                case 2:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3585 = mo3585(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo3585 != null) {
                        parcel2.writeInt(1);
                        bundleMo3585.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 3:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3575 = mo3575(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    if (bundleMo3575 != null) {
                        parcel2.writeInt(1);
                        bundleMo3575.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 4:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3589 = mo3589(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    if (bundleMo3589 != null) {
                        parcel2.writeInt(1);
                        bundleMo3589.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 5:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    int iMo3583 = mo3583(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo3583);
                    return true;
                case 6:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    int iMo3584 = mo3584(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo3584);
                    return true;
                case 7:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3586 = mo3586(parcel.readInt(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    if (bundleMo3586 != null) {
                        parcel2.writeInt(1);
                        bundleMo3586.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 8:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3577 = mo3577(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo3577 != null) {
                        parcel2.writeInt(1);
                        bundleMo3577.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 9:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3581 = mo3581(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo3581 != null) {
                        parcel2.writeInt(1);
                        bundleMo3581.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 10:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    int iMo3578 = mo3578(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo3578);
                    return true;
                case 11:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3580 = mo3580(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo3580 != null) {
                        parcel2.writeInt(1);
                        bundleMo3580.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 12:
                    parcel.enforceInterface("com.android.vending.billing.IInAppBillingService");
                    Bundle bundleMo3587 = mo3587(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleMo3587 != null) {
                        parcel2.writeInt(1);
                        bundleMo3587.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
