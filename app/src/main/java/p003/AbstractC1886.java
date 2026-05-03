package p003;

import p013.InterfaceC2098;
import p027.C2332;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʽ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1886 extends AbstractC1885 implements InterfaceC2098 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final C1889 f5939;

    public AbstractC1886(EnumC4442 enumC4442, C1889 c1889) {
        super(enumC4442);
        this.f5939 = c1889;
    }

    @Override // p013.InterfaceC2098
    public int getCodeOffset() {
        int iM5606 = m5606();
        if (getCodeUnits() == 1) {
            if (iM5606 < -128 || iM5606 > 127) {
                throw new C2332("Invalid instruction offset: %d. Offset must be in [-128, 127]", Integer.valueOf(iM5606));
            }
        } else if (getCodeUnits() == 2 && (iM5606 < -32768 || iM5606 > 32767)) {
            throw new C2332("Invalid instruction offset: %d. Offset must be in [-32768, 32767]", Integer.valueOf(iM5606));
        }
        return iM5606;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C1889 m5605() {
        return this.f5939;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int m5606() {
        return this.f5939.m5608() - m5604().m5618();
    }
}
