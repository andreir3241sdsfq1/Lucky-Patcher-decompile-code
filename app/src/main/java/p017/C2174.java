package p017;

import p012.InterfaceC2087;

/* JADX INFO: renamed from: ʻᐧ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2174 extends AbstractC2169 implements InterfaceC2087 {
    public C2174(int i) {
        super(i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2174 m5836(InterfaceC2087 interfaceC2087) {
        return interfaceC2087 instanceof C2174 ? (C2174) interfaceC2087 : new C2174(interfaceC2087.getCodeAddress());
    }

    @Override // p012.InterfaceC2082
    public int getDebugItemType() {
        return 7;
    }
}
