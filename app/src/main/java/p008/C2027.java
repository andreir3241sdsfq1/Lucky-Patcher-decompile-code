package p008;

import com.google.common.collect.AbstractC1447;
import java.util.List;
import p005.C1956;
import p009.AbstractC2047;
import p140.AbstractC4485;

/* JADX INFO: renamed from: ʻˉ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2027 extends AbstractC4485 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6265;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int f6266;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f6267;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f6268;

    /* JADX INFO: renamed from: ʻˉ.ʽ$ʻ, reason: contains not printable characters */
    class C2028 extends AbstractC2047<String> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6269;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6270;

        C2028(int i, int i2) {
            this.f6269 = i;
            this.f6270 = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6270;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String mo5762(int i) {
            C1956 c1956 = C2027.this.f6265;
            return c1956.m5747(c1956.m5688(this.f6269 + (i * 2)));
        }
    }

    public C2027(C1956 c1956, int i) {
        this.f6265 = c1956;
        this.f6267 = c1956.m5739(i);
        this.f6266 = i;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int m5787() {
        if (this.f6268 == 0) {
            C1956 c1956 = this.f6265;
            this.f6268 = c1956.m5744(c1956.m5688(this.f6267 + 2));
        }
        return this.f6268;
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getDefiningClass() {
        C1956 c1956 = this.f6265;
        return c1956.m5747(c1956.m5688(this.f6267));
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getName() {
        C1956 c1956 = this.f6265;
        return c1956.m5745(c1956.m5686(this.f6267 + 4));
    }

    @Override // p015.InterfaceC2148
    public List<String> getParameterTypes() {
        int iM5686 = this.f6265.m5686(m5787() + 8);
        if (iM5686 <= 0) {
            return AbstractC1447.m5208();
        }
        return new C2028(iM5686 + 4, this.f6265.m5686(iM5686));
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getReturnType() {
        int iM5787 = m5787();
        C1956 c1956 = this.f6265;
        return c1956.m5747(c1956.m5686(iM5787 + 4));
    }
}
