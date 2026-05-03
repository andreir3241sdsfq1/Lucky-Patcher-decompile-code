package p010;

import java.util.Set;
import p002.AbstractC1865;
import p005.C1944;
import p005.C1956;
import p005.C1974;
import p009.AbstractC2060;
import p016.InterfaceC2152;

/* JADX INFO: renamed from: ʻˋ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2062 extends AbstractC1865 implements InterfaceC2152 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6332;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final String f6333;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6334;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f6335;

    /* JADX INFO: renamed from: ʻˋ.ʻ$ʻ, reason: contains not printable characters */
    class C2063 extends AbstractC2060<C1944> {
        C2063(C1956 c1956, int i, int i2) {
            super(c1956, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p009.AbstractC2060
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1944 mo5709(C1974 c1974, int i) {
            return new C1944(c1974);
        }
    }

    public C2062(C1974 c1974) {
        C1956 c1956 = (C1956) c1974.f6094;
        this.f6332 = c1956;
        this.f6333 = c1956.m5747(c1974.m5703());
        int iM5703 = c1974.m5703();
        this.f6334 = iM5703;
        this.f6335 = c1974.m5690();
        m5818(c1974, iM5703);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m5818(C1974 c1974, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            c1974.m5708();
            AbstractC2066.m5825(c1974);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m5819(C1974 c1974) {
        c1974.m5708();
        m5818(c1974, c1974.m5703());
    }

    @Override // p016.InterfaceC2152
    public Set<? extends C1944> getElements() {
        return new C2063(this.f6332, this.f6335, this.f6334);
    }

    @Override // p016.InterfaceC2152
    public String getType() {
        return this.f6333;
    }
}
