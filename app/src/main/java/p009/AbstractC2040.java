package p009;

import com.google.common.collect.AbstractC1478;
import java.util.Arrays;
import java.util.Iterator;
import p005.C1956;
import p005.C1963;
import p005.C1966;
import p005.C1974;
import p012.InterfaceC2082;
import p012.InterfaceC2086;
import p138.EnumC4440;

/* JADX INFO: renamed from: ʻˊ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2040 implements Iterable<InterfaceC2082> {

    /* JADX INFO: renamed from: ʻˊ.ʼ$ʻ, reason: contains not printable characters */
    private static class C2041 extends AbstractC2040 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private static final InterfaceC2086 f6291 = new C2042();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final C1956 f6292;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f6293;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final C1966 f6294;

        /* JADX INFO: renamed from: ʻˊ.ʼ$ʻ$ʻ, reason: contains not printable characters */
        class C2042 implements InterfaceC2086 {
            C2042() {
            }

            @Override // p012.InterfaceC2086
            public String getName() {
                return null;
            }

            @Override // p012.InterfaceC2086
            public String getSignature() {
                return null;
            }

            @Override // p012.InterfaceC2086
            public String getType() {
                return null;
            }
        }

        /* JADX INFO: renamed from: ʻˊ.ʼ$ʻ$ʼ, reason: contains not printable characters */
        class C2043 implements InterfaceC2086 {
            C2043() {
            }

            @Override // p012.InterfaceC2086
            public String getName() {
                return "this";
            }

            @Override // p012.InterfaceC2086
            public String getSignature() {
                return null;
            }

            @Override // p012.InterfaceC2086
            public String getType() {
                return C2041.this.f6294.f6201.getDefiningClass();
            }
        }

        /* JADX INFO: renamed from: ʻˊ.ʼ$ʻ$ʽ, reason: contains not printable characters */
        class C2044 extends AbstractC2059<InterfaceC2082> {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private int f6296;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private int f6297;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            final /* synthetic */ int f6298;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            final /* synthetic */ InterfaceC2086[] f6299;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C2044(C1956 c1956, int i, int i2, InterfaceC2086[] interfaceC2086Arr) {
                super(c1956, i);
                this.f6298 = i2;
                this.f6299 = interfaceC2086Arr;
                this.f6296 = 0;
                this.f6297 = i2;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
            @Override // p009.AbstractC2059
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public p012.InterfaceC2082 mo5727(p005.C1974 r15) {
                /*
                    Method dump skipped, instruction units count: 346
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p009.AbstractC2040.C2041.C2044.mo5727(ʻʿ.י):ʻˏ.ʻ");
            }
        }

        /* JADX INFO: renamed from: ʻˊ.ʼ$ʻ$ʾ, reason: contains not printable characters */
        class C2045 extends AbstractC2055<String> {
            C2045(C1974 c1974, int i) {
                super(c1974, i);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // p009.AbstractC2055
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public String mo5808(C1974 c1974, int i) {
                return C2041.this.f6292.m5742(c1974.m5703() - 1);
            }
        }

        public C2041(C1956 c1956, int i, C1966 c1966) {
            this.f6292 = c1956;
            this.f6293 = i;
            this.f6294 = c1966;
        }

        @Override // java.lang.Iterable
        public Iterator<InterfaceC2082> iterator() {
            InterfaceC2086 interfaceC2086;
            String type;
            C1974 c1974M5749 = this.f6292.m5749(this.f6293);
            int iM5694 = c1974M5749.m5694();
            int registerCount = this.f6294.getRegisterCount();
            InterfaceC2086[] interfaceC2086Arr = new InterfaceC2086[registerCount];
            Arrays.fill(interfaceC2086Arr, f6291);
            C1963 c1963 = this.f6294.f6201;
            C2050 c2050 = new C2050(c1963.getParameterTypes(), c1963.m5760(), mo5803(c1974M5749));
            int i = 0;
            if (!EnumC4440.STATIC.m9967(this.f6294.f6201.getAccessFlags())) {
                interfaceC2086Arr[0] = new C2043();
                i = 1;
            }
            while (c2050.hasNext()) {
                interfaceC2086Arr[i] = c2050.next();
                i++;
            }
            if (i < registerCount) {
                int i2 = registerCount - 1;
                while (true) {
                    i--;
                    if (i <= -1 || ((type = (interfaceC2086 = interfaceC2086Arr[i]).getType()) != null && ((type.equals("J") || type.equals("D")) && i2 - 1 == i))) {
                        break;
                    }
                    interfaceC2086Arr[i2] = interfaceC2086;
                    interfaceC2086Arr[i] = f6291;
                    i2--;
                }
            }
            return new C2044(this.f6292, c1974M5749.m5690(), iM5694, interfaceC2086Arr);
        }

        @Override // p009.AbstractC2040
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC2055<String> mo5803(C1974 c1974) {
            if (c1974 == null) {
                c1974 = this.f6292.m5749(this.f6293);
                c1974.m5708();
            }
            return new C2045(c1974, c1974.m5703());
        }
    }

    /* JADX INFO: renamed from: ʻˊ.ʼ$ʼ, reason: contains not printable characters */
    private static class C2046 extends AbstractC2040 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final C2046 f6302 = new C2046();

        private C2046() {
        }

        @Override // java.lang.Iterable
        public Iterator<InterfaceC2082> iterator() {
            return AbstractC1478.m5280().iterator();
        }

        @Override // p009.AbstractC2040
        /* JADX INFO: renamed from: ʼ */
        public Iterator<String> mo5803(C1974 c1974) {
            return AbstractC1478.m5280().iterator();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static AbstractC2040 m5802(C1956 c1956, int i, C1966 c1966) {
        return i == 0 ? C2046.f6302 : new C2041(c1956, i, c1966);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract Iterator<String> mo5803(C1974 c1974);
}
