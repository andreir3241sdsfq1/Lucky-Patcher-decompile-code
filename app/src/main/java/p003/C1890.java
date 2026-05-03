package p003;

import java.util.HashMap;
import p011.InterfaceC2078;

/* JADX INFO: renamed from: ʻʽ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1890 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final HashMap<String, C1889> f5945 = new HashMap<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C1896 f5946;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C1891 f5947;

    public C1890(int i) {
        C1896 c1896 = new C1896(i);
        this.f5946 = c1896;
        this.f5947 = c1896.f5962.get(0);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m5611(AbstractC1885 abstractC1885) {
        this.f5946.m5672(abstractC1885);
        this.f5947 = this.f5946.f5962.get(r2.size() - 1);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public InterfaceC2078 m5612() {
        return this.f5946;
    }
}
