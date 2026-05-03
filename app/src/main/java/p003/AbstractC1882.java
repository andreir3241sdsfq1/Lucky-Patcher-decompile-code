package p003;

import p015.InterfaceC2151;
import p124.AbstractC4194;

/* JADX INFO: renamed from: ʻʽ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1882 extends AbstractC4194 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final C1889 f5935;

    /* JADX INFO: renamed from: ʻʽ.ʼ$ʻ, reason: contains not printable characters */
    class C1883 extends AbstractC1882 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2151 f5936;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1883(C1889 c1889, InterfaceC2151 interfaceC2151) {
            super(c1889, null);
            this.f5936 = interfaceC2151;
        }

        @Override // p011.InterfaceC2075
        public String getExceptionType() {
            return this.f5936.getType();
        }

        @Override // p124.AbstractC4194, p011.InterfaceC2075
        public InterfaceC2151 getExceptionTypeReference() {
            return this.f5936;
        }

        @Override // p011.InterfaceC2075
        public int getHandlerCodeAddress() {
            return this.f5935.m5608();
        }
    }

    /* JADX INFO: renamed from: ʻʽ.ʼ$ʼ, reason: contains not printable characters */
    class C1884 extends AbstractC1882 {
        C1884(C1889 c1889) {
            super(c1889, null);
        }

        @Override // p011.InterfaceC2075
        public String getExceptionType() {
            return null;
        }

        @Override // p011.InterfaceC2075
        public int getHandlerCodeAddress() {
            return this.f5935.m5608();
        }
    }

    /* synthetic */ AbstractC1882(C1889 c1889, C1883 c1883) {
        this(c1889);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static AbstractC1882 m5601(C1889 c1889) {
        return new C1884(c1889);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static AbstractC1882 m5602(InterfaceC2151 interfaceC2151, C1889 c1889) {
        return interfaceC2151 == null ? m5601(c1889) : new C1883(c1889, interfaceC2151);
    }

    private AbstractC1882(C1889 c1889) {
        this.f5935 = c1889;
    }
}
