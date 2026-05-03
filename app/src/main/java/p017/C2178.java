package p017;

import p011.InterfaceC2081;
import p012.InterfaceC2090;
import p015.InterfaceC2150;
import p015.InterfaceC2151;
import p023.C2288;
import p140.AbstractC4486;
import p140.AbstractC4487;

/* JADX INFO: renamed from: ʻᐧ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2178 extends AbstractC2169 implements InterfaceC2090, InterfaceC2081 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6365;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final String f6366;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final String f6367;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected final String f6368;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private InterfaceC2150 f6369;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private InterfaceC2151 f6370;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private InterfaceC2150 f6371;

    /* JADX INFO: renamed from: ʻᐧ.ˉ$ʻ, reason: contains not printable characters */
    class C2179 extends AbstractC4486 {
        C2179() {
        }

        @Override // p015.InterfaceC2150
        public String getString() {
            return C2178.this.f6366;
        }
    }

    /* JADX INFO: renamed from: ʻᐧ.ˉ$ʼ, reason: contains not printable characters */
    class C2180 extends AbstractC4487 {
        C2180() {
        }

        @Override // p015.InterfaceC2151, p011.InterfaceC2074
        public String getType() {
            return C2178.this.f6367;
        }
    }

    /* JADX INFO: renamed from: ʻᐧ.ˉ$ʽ, reason: contains not printable characters */
    class C2181 extends AbstractC4486 {
        C2181() {
        }

        @Override // p015.InterfaceC2150
        public String getString() {
            return C2178.this.f6368;
        }
    }

    public C2178(int i, int i2, String str, String str2, String str3) {
        super(i);
        this.f6365 = i2;
        this.f6366 = str;
        this.f6367 = str2;
        this.f6368 = str3;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2178 m5839(InterfaceC2090 interfaceC2090) {
        return interfaceC2090 instanceof C2178 ? (C2178) interfaceC2090 : new C2178(interfaceC2090.getCodeAddress(), interfaceC2090.getRegister(), interfaceC2090.getName(), interfaceC2090.getType(), interfaceC2090.getSignature());
    }

    @Override // p012.InterfaceC2082
    public int getDebugItemType() {
        return 3;
    }

    @Override // p012.InterfaceC2086
    public String getName() {
        return this.f6366;
    }

    @Override // p012.InterfaceC2090
    public InterfaceC2150 getNameReference() {
        InterfaceC2150 interfaceC2150 = this.f6369;
        if (interfaceC2150 != null) {
            return interfaceC2150;
        }
        if (this.f6366 == null) {
            return null;
        }
        return new C2179();
    }

    @Override // p012.InterfaceC2090
    public int getRegister() {
        return this.f6365;
    }

    @Override // p012.InterfaceC2086
    public String getSignature() {
        return this.f6368;
    }

    @Override // p012.InterfaceC2090
    public InterfaceC2150 getSignatureReference() {
        InterfaceC2150 interfaceC2150 = this.f6371;
        if (interfaceC2150 != null) {
            return interfaceC2150;
        }
        if (this.f6368 == null) {
            return null;
        }
        return new C2181();
    }

    @Override // p012.InterfaceC2086
    public String getType() {
        return this.f6367;
    }

    @Override // p012.InterfaceC2090
    public InterfaceC2151 getTypeReference() {
        InterfaceC2151 interfaceC2151 = this.f6370;
        if (interfaceC2151 != null) {
            return interfaceC2151;
        }
        if (this.f6367 == null) {
            return null;
        }
        return new C2180();
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6369 = c2288.m6154(this.f6366);
        this.f6371 = c2288.m6154(this.f6368);
        this.f6370 = c2288.m6155(this.f6367);
    }
}
