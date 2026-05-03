package p043;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p045.AbstractBinderC2761;
import p045.C2759;
import p045.InterfaceC2760;
import p049.BinderC2773;
import p049.InterfaceC2771;

/* JADX INFO: renamed from: ʼᐧ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractBinderC2751 extends AbstractBinderC2761 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f7671;

    protected AbstractBinderC2751(byte[] bArr) {
        C2759.m7475(bArr.length == 25);
        this.f7671 = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    protected static byte[] m7470(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public boolean equals(Object obj) {
        InterfaceC2771 interfaceC2771Mo7472;
        if (obj != null && (obj instanceof InterfaceC2760)) {
            try {
                InterfaceC2760 interfaceC2760 = (InterfaceC2760) obj;
                if (interfaceC2760.mo7471() == hashCode() && (interfaceC2771Mo7472 = interfaceC2760.mo7472()) != null) {
                    return Arrays.equals(mo7473(), (byte[]) BinderC2773.m7501(interfaceC2771Mo7472));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f7671;
    }

    @Override // p045.InterfaceC2760
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final int mo7471() {
        return hashCode();
    }

    @Override // p045.InterfaceC2760
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public final InterfaceC2771 mo7472() {
        return BinderC2773.m7500(mo7473());
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    abstract byte[] mo7473();
}
