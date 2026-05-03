package p050;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: ʼﹶ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2778 extends BinderC2775 implements InterfaceC2779 {
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public static InterfaceC2779 m7509(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC2779 ? (InterfaceC2779) iInterfaceQueryLocalInterface : new C2777(iBinder);
    }
}
