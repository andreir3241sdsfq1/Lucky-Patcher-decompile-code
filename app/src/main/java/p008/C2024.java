package p008;

import p005.C1956;
import p140.AbstractC4483;

/* JADX INFO: renamed from: ʻˉ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2024 extends AbstractC4483 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6258;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final int f6259;

    public C2024(C1956 c1956, int i) {
        this.f6258 = c1956;
        this.f6259 = c1956.m5737(i);
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getDefiningClass() {
        C1956 c1956 = this.f6258;
        return c1956.m5747(c1956.m5688(this.f6259));
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getName() {
        C1956 c1956 = this.f6258;
        return c1956.m5745(c1956.m5686(this.f6259 + 4));
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getType() {
        C1956 c1956 = this.f6258;
        return c1956.m5747(c1956.m5688(this.f6259 + 2));
    }
}
