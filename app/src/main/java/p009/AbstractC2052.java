package p009;

import p005.C1956;
import p005.C1974;
import p010.AbstractC2066;
import p016.InterfaceC2158;

/* JADX INFO: renamed from: ʻˊ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2052 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final AbstractC2052 f6312 = new C2053();

    /* JADX INFO: renamed from: ʻˊ.ˆ$ʻ, reason: contains not printable characters */
    class C2053 extends AbstractC2052 {
        C2053() {
        }

        @Override // p009.AbstractC2052
        /* JADX INFO: renamed from: ʻ */
        public InterfaceC2158 mo5812() {
            return null;
        }

        @Override // p009.AbstractC2052
        /* JADX INFO: renamed from: ʼ */
        public int mo5813() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʻˊ.ˆ$ʼ, reason: contains not printable characters */
    private static class C2054 extends AbstractC2052 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final C1974 f6313;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f6314;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private int f6315 = 0;

        public C2054(C1956 c1956, int i) {
            C1974 c1974M5749 = c1956.m5749(i);
            this.f6313 = c1974M5749;
            this.f6314 = c1974M5749.m5703();
        }

        @Override // p009.AbstractC2052
        /* JADX INFO: renamed from: ʻ */
        public InterfaceC2158 mo5812() {
            int i = this.f6315;
            if (i >= this.f6314) {
                return null;
            }
            this.f6315 = i + 1;
            return AbstractC2066.m5824(this.f6313);
        }

        @Override // p009.AbstractC2052
        /* JADX INFO: renamed from: ʼ */
        public int mo5813() {
            return this.f6313.m5690();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static AbstractC2052 m5811(C1956 c1956, int i) {
        return i == 0 ? f6312 : new C2054(c1956, i);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public abstract InterfaceC2158 mo5812();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract int mo5813();
}
