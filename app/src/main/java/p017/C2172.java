package p017;

import p012.InterfaceC2084;

/* JADX INFO: renamed from: ʻᐧ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2172 extends AbstractC2169 implements InterfaceC2084 {
    public C2172(int i) {
        super(i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2172 m5834(InterfaceC2084 interfaceC2084) {
        return interfaceC2084 instanceof C2172 ? (C2172) interfaceC2084 : new C2172(interfaceC2084.getCodeAddress());
    }

    @Override // p012.InterfaceC2082
    public int getDebugItemType() {
        return 8;
    }
}
