package p008;

import com.google.common.collect.AbstractC1447;
import java.util.List;
import p005.C1956;
import p009.AbstractC2047;
import p140.AbstractC4484;

/* JADX INFO: renamed from: ʻˉ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2025 extends AbstractC4484 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6260;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6261;

    /* JADX INFO: renamed from: ʻˉ.ʼ$ʻ, reason: contains not printable characters */
    class C2026 extends AbstractC2047<String> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6262;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6263;

        C2026(int i, int i2) {
            this.f6262 = i;
            this.f6263 = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6263;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String mo5762(int i) {
            C1956 c1956 = C2025.this.f6260;
            return c1956.m5747(c1956.m5688(this.f6262 + (i * 2)));
        }
    }

    public C2025(C1956 c1956, int i) {
        this.f6260 = c1956;
        this.f6261 = c1956.m5744(i);
    }

    @Override // p015.InterfaceC2147
    public List<String> getParameterTypes() {
        int iM5686 = this.f6260.m5686(this.f6261 + 8);
        if (iM5686 <= 0) {
            return AbstractC1447.m5208();
        }
        return new C2026(iM5686 + 4, this.f6260.m5686(iM5686));
    }

    @Override // p015.InterfaceC2147
    public String getReturnType() {
        C1956 c1956 = this.f6260;
        return c1956.m5747(c1956.m5686(this.f6261 + 4));
    }
}
