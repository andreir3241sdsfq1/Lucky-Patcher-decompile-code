package p003;

/* JADX INFO: renamed from: ʻʽ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1889 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C1891 f5944;

    C1889() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m5608() {
        return m5609().m5618();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C1891 m5609() {
        C1891 c1891 = this.f5944;
        if (c1891 != null) {
            return c1891;
        }
        throw new IllegalStateException("Cannot get the location of a label that hasn't been placed yet.");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean m5610() {
        return this.f5944 != null;
    }

    C1889(C1891 c1891) {
        this.f5944 = c1891;
    }
}
