package p005;

import java.util.List;
import p009.AbstractC2056;
import p124.AbstractC4198;

/* JADX INFO: renamed from: ʻʿ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1970 extends AbstractC4198<AbstractC1961> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6211;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6212;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6213;

    /* JADX INFO: renamed from: ʻʿ.ˏ$ʻ, reason: contains not printable characters */
    class C1971 extends AbstractC2056<C1973> {
        C1971(C1956 c1956, int i, int i2) {
            super(c1956, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p009.AbstractC2056
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1973 mo5768(C1974 c1974, int i) {
            return new C1973(c1974);
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˏ$ʼ, reason: contains not printable characters */
    class C1972 extends AbstractC2056<AbstractC1961> {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f6215;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1972(C1956 c1956, int i, int i2, int i3) {
            super(c1956, i, i2);
            this.f6215 = i3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p009.AbstractC2056
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC1961 mo5768(C1974 c1974, int i) {
            return i == this.f6215 + (-1) ? new C1945(c1974) : new C1973(c1974);
        }
    }

    public C1970(C1956 c1956, int i, int i2) {
        this.f6211 = c1956;
        this.f6212 = i;
        this.f6213 = i2;
    }

    @Override // p011.InterfaceC2080
    public int getCodeUnitCount() {
        return this.f6211.m5688(this.f6212 + 4);
    }

    @Override // p011.InterfaceC2080
    public List<? extends AbstractC1961> getExceptionHandlers() {
        C1956 c1956 = this.f6211;
        C1974 c1974M5749 = c1956.m5749(this.f6213 + c1956.m5688(this.f6212 + 6));
        int iM5702 = c1974M5749.m5702();
        if (iM5702 > 0) {
            return new C1971(this.f6211, c1974M5749.m5690(), iM5702);
        }
        int i = (iM5702 * (-1)) + 1;
        return new C1972(this.f6211, c1974M5749.m5690(), i, i);
    }

    @Override // p011.InterfaceC2080
    public int getStartCodeAddress() {
        return this.f6211.m5686(this.f6212);
    }
}
