package p005;

import java.util.Set;
import p009.AbstractC2060;
import p124.AbstractC4190;

/* JADX INFO: renamed from: ʻʿ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1942 extends AbstractC4190 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final C1956 f6096;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f6097;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final int f6098;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f6099;

    /* JADX INFO: renamed from: ʻʿ.ʽ$ʻ, reason: contains not printable characters */
    class C1943 extends AbstractC2060<C1944> {
        C1943(C1956 c1956, int i, int i2) {
            super(c1956, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p009.AbstractC2060
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1944 mo5709(C1974 c1974, int i) {
            return new C1944(c1974);
        }
    }

    public C1942(C1956 c1956, int i) {
        this.f6096 = c1956;
        C1974 c1974M5749 = c1956.m5749(i);
        this.f6097 = c1974M5749.m5705();
        this.f6098 = c1974M5749.m5703();
        this.f6099 = c1974M5749.m5690();
    }

    @Override // p011.InterfaceC2072
    public Set<? extends C1944> getElements() {
        C1974 c1974M5749 = this.f6096.m5749(this.f6099);
        return new C1943(this.f6096, c1974M5749.m5690(), c1974M5749.m5703());
    }

    @Override // p011.InterfaceC2072
    public String getType() {
        return this.f6096.m5747(this.f6098);
    }

    @Override // p011.InterfaceC2072
    public int getVisibility() {
        return this.f6097;
    }
}
