package p003;

import p012.InterfaceC2082;

/* JADX INFO: renamed from: ʻʽ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1881 implements InterfaceC2082 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C1891 f5934;

    @Override // p012.InterfaceC2082
    public int getCodeAddress() {
        C1891 c1891 = this.f5934;
        if (c1891 != null) {
            return c1891.m5618();
        }
        throw new IllegalStateException("Cannot get the address of a BuilderDebugItem that isn't associated with a method.");
    }
}
