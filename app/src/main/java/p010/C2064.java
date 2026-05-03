package p010;

import java.util.List;
import p002.AbstractC1866;
import p005.C1956;
import p005.C1974;
import p009.AbstractC2056;
import p016.InterfaceC2153;
import p016.InterfaceC2158;

/* JADX INFO: renamed from: ʻˋ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2064 extends AbstractC1866 implements InterfaceC2153 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6337;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6338;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6339;

    /* JADX INFO: renamed from: ʻˋ.ʼ$ʻ, reason: contains not printable characters */
    class C2065 extends AbstractC2056<InterfaceC2158> {
        C2065(C1956 c1956, int i, int i2) {
            super(c1956, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p009.AbstractC2056
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC2158 mo5768(C1974 c1974, int i) {
            return AbstractC2066.m5824(c1974);
        }
    }

    public C2064(C1974 c1974) {
        this.f6337 = (C1956) c1974.f6094;
        int iM5703 = c1974.m5703();
        this.f6338 = iM5703;
        this.f6339 = c1974.m5690();
        m5821(c1974, iM5703);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m5821(C1974 c1974, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC2066.m5825(c1974);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m5822(C1974 c1974) {
        m5821(c1974, c1974.m5703());
    }

    @Override // p016.InterfaceC2153
    public List<? extends InterfaceC2158> getValue() {
        return new C2065(this.f6337, this.f6339, this.f6338);
    }
}
