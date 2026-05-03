package p009;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.AbstractC1478;
import java.util.List;
import java.util.Set;
import p005.C1942;
import p005.C1956;

/* JADX INFO: renamed from: ʻˊ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2032 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final AbstractC2032 f6276 = new C2033();

    /* JADX INFO: renamed from: ʻˊ.ʻ$ʻ, reason: contains not printable characters */
    class C2033 extends AbstractC2032 {
        C2033() {
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʼ */
        public Set<? extends C1942> mo5793() {
            return AbstractC1478.m5280();
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʽ */
        public InterfaceC2036 mo5794() {
            return InterfaceC2036.f6283;
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC2036 mo5795() {
            return InterfaceC2036.f6283;
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʿ */
        public InterfaceC2036 mo5796() {
            return InterfaceC2036.f6283;
        }
    }

    /* JADX INFO: renamed from: ʻˊ.ʻ$ʼ, reason: contains not printable characters */
    class C2034 extends AbstractC2048<C1942> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C1956 f6277;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6278;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f6279;

        C2034(C1956 c1956, int i, int i2) {
            this.f6277 = c1956;
            this.f6278 = i;
            this.f6279 = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f6279;
        }

        @Override // p009.AbstractC2048
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1942 mo5750(int i) {
            return new C1942(this.f6277, this.f6277.m5686(this.f6278 + 4 + (i * 4)));
        }
    }

    /* JADX INFO: renamed from: ʻˊ.ʻ$ʽ, reason: contains not printable characters */
    class C2035 extends AbstractC2047<Set<? extends C1942>> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C1956 f6280;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6281;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f6282;

        C2035(C1956 c1956, int i, int i2) {
            this.f6280 = c1956;
            this.f6281 = i;
            this.f6282 = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6282;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Set<? extends C1942> mo5762(int i) {
            return AbstractC2032.m5790(this.f6280, this.f6280.m5686(this.f6281 + 4 + (i * 4)));
        }
    }

    /* JADX INFO: renamed from: ʻˊ.ʻ$ʾ, reason: contains not printable characters */
    public interface InterfaceC2036 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final InterfaceC2036 f6283 = new C2037();

        /* JADX INFO: renamed from: ʻˊ.ʻ$ʾ$ʻ, reason: contains not printable characters */
        class C2037 implements InterfaceC2036 {
            C2037() {
            }

            @Override // p009.AbstractC2032.InterfaceC2036
            public int seekTo(int i) {
                return 0;
            }
        }

        int seekTo(int i);
    }

    /* JADX INFO: renamed from: ʻˊ.ʻ$ʿ, reason: contains not printable characters */
    private static class C2038 extends AbstractC2032 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final C1956 f6284;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f6285;

        /* JADX INFO: renamed from: ʻˊ.ʻ$ʿ$ʻ, reason: contains not printable characters */
        private class C2039 implements InterfaceC2036 {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private final int f6286;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private final int f6287;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            private int f6288 = 0;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            private int f6289;

            public C2039(int i, int i2) {
                this.f6286 = i;
                this.f6287 = i2;
                this.f6289 = C2038.this.f6284.m5686(i);
            }

            @Override // p009.AbstractC2032.InterfaceC2036
            public int seekTo(int i) {
                int i2;
                while (true) {
                    i2 = this.f6289;
                    if (i2 >= i) {
                        break;
                    }
                    int i3 = this.f6288;
                    if (i3 + 1 >= this.f6287) {
                        break;
                    }
                    int i4 = i3 + 1;
                    this.f6288 = i4;
                    this.f6289 = C2038.this.f6284.m5686(this.f6286 + (i4 * 8));
                }
                if (i2 == i) {
                    return C2038.this.f6284.m5686(this.f6286 + (this.f6288 * 8) + 4);
                }
                return 0;
            }
        }

        public C2038(C1956 c1956, int i) {
            this.f6284 = c1956;
            this.f6285 = i;
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʼ */
        public Set<? extends C1942> mo5793() {
            C1956 c1956 = this.f6284;
            return AbstractC2032.m5790(c1956, c1956.m5686(this.f6285));
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʽ */
        public InterfaceC2036 mo5794() {
            int iM5799 = m5799();
            return iM5799 == 0 ? InterfaceC2036.f6283 : new C2039(this.f6285 + 16, iM5799);
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC2036 mo5795() {
            int iM5800 = m5800();
            if (iM5800 == 0) {
                return InterfaceC2036.f6283;
            }
            return new C2039(this.f6285 + 16 + (m5799() * 8), iM5800);
        }

        @Override // p009.AbstractC2032
        /* JADX INFO: renamed from: ʿ */
        public InterfaceC2036 mo5796() {
            int iM5801 = m5801();
            if (iM5801 == 0) {
                return InterfaceC2036.f6283;
            }
            return new C2039(this.f6285 + 16 + (m5799() * 8) + (m5800() * 8), iM5801);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public int m5799() {
            return this.f6284.m5686(this.f6285 + 4);
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public int m5800() {
            return this.f6284.m5686(this.f6285 + 8);
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public int m5801() {
            return this.f6284.m5686(this.f6285 + 12);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Set<? extends C1942> m5790(C1956 c1956, int i) {
        return i != 0 ? new C2034(c1956, i, c1956.m5686(i)) : AbstractC1478.m5280();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static List<Set<? extends C1942>> m5791(C1956 c1956, int i) {
        return i > 0 ? new C2035(c1956, i, c1956.m5686(i)) : AbstractC1447.m5208();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static AbstractC2032 m5792(C1956 c1956, int i) {
        return i == 0 ? f6276 : new C2038(c1956, i);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract Set<? extends C1942> mo5793();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public abstract InterfaceC2036 mo5794();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public abstract InterfaceC2036 mo5795();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public abstract InterfaceC2036 mo5796();
}
