package p017;

import p012.InterfaceC2085;

/* JADX INFO: renamed from: ʻᐧ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2173 extends AbstractC2169 implements InterfaceC2085 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6357;

    public C2173(int i, int i2) {
        super(i);
        this.f6357 = i2;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2173 m5835(InterfaceC2085 interfaceC2085) {
        return interfaceC2085 instanceof C2173 ? (C2173) interfaceC2085 : new C2173(interfaceC2085.getCodeAddress(), interfaceC2085.getLineNumber());
    }

    @Override // p012.InterfaceC2082
    public int getDebugItemType() {
        return 10;
    }

    @Override // p012.InterfaceC2085
    public int getLineNumber() {
        return this.f6357;
    }
}
