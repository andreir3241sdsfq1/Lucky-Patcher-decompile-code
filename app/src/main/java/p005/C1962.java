package p005;

import java.util.Set;
import p009.AbstractC2032;
import p009.AbstractC2052;
import p011.InterfaceC2074;
import p011.InterfaceC2076;
import p016.InterfaceC2158;
import p140.AbstractC4483;

/* JADX INFO: renamed from: ʻʿ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1962 extends AbstractC4483 implements InterfaceC2076 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6175;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final InterfaceC2074 f6176;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f6177;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final InterfaceC2158 f6178;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final int f6179;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final int f6180;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f6181;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int f6182;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f6183;

    public C1962(C1974 c1974, C1946 c1946, int i, AbstractC2052 abstractC2052, AbstractC2032.InterfaceC2036 interfaceC2036) {
        this.f6175 = (C1956) c1974.f6094;
        this.f6176 = c1946;
        this.f6181 = c1974.m5690();
        int iM5696 = c1974.m5696() + i;
        this.f6180 = iM5696;
        this.f6177 = c1974.m5703();
        this.f6179 = interfaceC2036.seekTo(iM5696);
        this.f6182 = abstractC2052.mo5813();
        this.f6178 = abstractC2052.mo5812();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int m5753() {
        if (this.f6183 == 0) {
            this.f6183 = this.f6175.m5737(this.f6180);
        }
        return this.f6183;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m5754(C1974 c1974, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            c1974.m5708();
            c1974.m5708();
        }
    }

    @Override // p011.InterfaceC2076
    public int getAccessFlags() {
        return this.f6177;
    }

    @Override // p011.InterfaceC2076
    public Set<? extends C1942> getAnnotations() {
        return AbstractC2032.m5790(this.f6175, this.f6179);
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getDefiningClass() {
        return this.f6176.getType();
    }

    @Override // p011.InterfaceC2076
    public InterfaceC2158 getInitialValue() {
        return this.f6178;
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getName() {
        C1956 c1956 = this.f6175;
        return c1956.m5745(c1956.m5686(m5753() + 4));
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getType() {
        C1956 c1956 = this.f6175;
        return c1956.m5747(c1956.m5688(m5753() + 2));
    }

    public C1962(C1974 c1974, C1946 c1946, int i, AbstractC2032.InterfaceC2036 interfaceC2036) {
        this.f6175 = (C1956) c1974.f6094;
        this.f6176 = c1946;
        this.f6181 = c1974.m5690();
        int iM5696 = c1974.m5696() + i;
        this.f6180 = iM5696;
        this.f6177 = c1974.m5703();
        this.f6179 = interfaceC2036.seekTo(iM5696);
        this.f6182 = 0;
        this.f6178 = null;
    }
}
