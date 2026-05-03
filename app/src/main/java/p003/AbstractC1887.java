package p003;

import p013.InterfaceC2103;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʽ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1887 extends AbstractC1885 implements InterfaceC2103 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    C1891 f5940;

    protected AbstractC1887(EnumC4442 enumC4442) {
        super(enumC4442);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C1891 m5607() {
        C1891 c1891 = this.f5940;
        if (c1891 != null) {
            return c1891;
        }
        throw new IllegalStateException("The referrer has not been set yet");
    }
}
