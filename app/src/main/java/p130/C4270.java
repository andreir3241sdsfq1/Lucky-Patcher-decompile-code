package p130;

import android.os.IBinder;

/* JADX INFO: renamed from: ᵎᵎ.ʻˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4270 implements InterfaceC4275 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final IBinder f11733;

    C4270(IBinder iBinder) {
        this.f11733 = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C4270) && ((C4270) obj).f11733.equals(this.f11733);
    }

    public int hashCode() {
        return this.f11733.hashCode();
    }
}
