package p043;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: ʼᐧ.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractBinderC2753 extends AbstractBinderC2751 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final WeakReference<byte[]> f7673 = new WeakReference<>(null);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private WeakReference<byte[]> f7674;

    AbstractBinderC2753(byte[] bArr) {
        super(bArr);
        this.f7674 = f7673;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    protected abstract byte[] mo7474();

    @Override // p043.AbstractBinderC2751
    /* JADX INFO: renamed from: ﾞﾞ */
    final byte[] mo7473() {
        byte[] bArrMo7474;
        synchronized (this) {
            try {
                bArrMo7474 = this.f7674.get();
                if (bArrMo7474 == null) {
                    bArrMo7474 = mo7474();
                    this.f7674 = new WeakReference<>(bArrMo7474);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrMo7474;
    }
}
