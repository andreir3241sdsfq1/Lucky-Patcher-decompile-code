package p017;

import p011.InterfaceC2081;
import p012.InterfaceC2089;
import p015.InterfaceC2150;
import p023.C2288;
import p140.AbstractC4486;

/* JADX INFO: renamed from: ʻᐧ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2176 extends AbstractC2169 implements InterfaceC2089, InterfaceC2081 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final String f6362;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private InterfaceC2150 f6363;

    /* JADX INFO: renamed from: ʻᐧ.ˈ$ʻ, reason: contains not printable characters */
    class C2177 extends AbstractC4486 {
        C2177() {
        }

        @Override // p015.InterfaceC2150
        public String getString() {
            return C2176.this.f6362;
        }
    }

    public C2176(int i, String str) {
        super(i);
        this.f6362 = str;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2176 m5838(InterfaceC2089 interfaceC2089) {
        return interfaceC2089 instanceof C2176 ? (C2176) interfaceC2089 : new C2176(interfaceC2089.getCodeAddress(), interfaceC2089.getSourceFile());
    }

    @Override // p012.InterfaceC2082
    public int getDebugItemType() {
        return 9;
    }

    @Override // p012.InterfaceC2089
    public String getSourceFile() {
        return this.f6362;
    }

    @Override // p012.InterfaceC2089
    public InterfaceC2150 getSourceFileReference() {
        InterfaceC2150 interfaceC2150 = this.f6363;
        if (interfaceC2150 != null) {
            return interfaceC2150;
        }
        if (this.f6362 == null) {
            return null;
        }
        return new C2177();
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6363 = c2288.m6154(this.f6362);
    }
}
