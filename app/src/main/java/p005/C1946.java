package p005;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.AbstractC1478;
import com.google.common.collect.C1491;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p009.AbstractC2032;
import p009.AbstractC2052;
import p009.AbstractC2059;
import p011.InterfaceC2074;
import p015.InterfaceC2146;
import p015.InterfaceC2148;
import p018.C2182;
import p018.C2184;
import p140.AbstractC4487;

/* JADX INFO: renamed from: ʻʿ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1946 extends AbstractC4487 implements InterfaceC2074 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6105;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6106;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6107;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f6108 = 0;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f6109 = 0;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f6110 = 0;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f6111;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int f6112;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f6113;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final int f6114;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private AbstractC2032 f6115;

    /* JADX INFO: renamed from: ʻʿ.ˆ$ʻ, reason: contains not printable characters */
    class C1947 extends AbstractList<String> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6116;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6117;

        C1947(int i, int i2) {
            this.f6116 = i;
            this.f6117 = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6117;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String get(int i) {
            C1956 c1956 = C1946.this.f6105;
            return c1956.m5747(c1956.m5688(this.f6116 + 4 + (i * 2)));
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˆ$ʼ, reason: contains not printable characters */
    class C1948 implements Iterable<C1962> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2032 f6119;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6120;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f6121;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ boolean f6122;

        /* JADX INFO: renamed from: ʻʿ.ˆ$ʼ$ʻ, reason: contains not printable characters */
        class C1949 extends AbstractC2059<C1962> {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private int f6124;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private InterfaceC2146 f6125;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            private int f6126;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            final /* synthetic */ AbstractC2052 f6127;

            /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
            final /* synthetic */ AbstractC2032.InterfaceC2036 f6128;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1949(C1956 c1956, int i, AbstractC2052 abstractC2052, AbstractC2032.InterfaceC2036 interfaceC2036) {
                super(c1956, i);
                this.f6127 = abstractC2052;
                this.f6128 = interfaceC2036;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // p009.AbstractC2059
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1962 mo5727(C1974 c1974) {
                C1962 c1962;
                InterfaceC2146 interfaceC2146;
                C2182 c2182M5840;
                do {
                    int i = this.f6124 + 1;
                    this.f6124 = i;
                    if (i > C1946.this.f6111) {
                        C1946.this.f6108 = c1974.m5690();
                        return endOfData();
                    }
                    c1962 = new C1962(c1974, C1946.this, this.f6126, this.f6127, this.f6128);
                    interfaceC2146 = this.f6125;
                    c2182M5840 = C2182.m5840(c1962);
                    this.f6125 = c2182M5840;
                    this.f6126 = c1962.f6180;
                    if (!C1948.this.f6122 || interfaceC2146 == null) {
                        break;
                    }
                } while (interfaceC2146.equals(c2182M5840));
                return c1962;
            }
        }

        C1948(AbstractC2032 abstractC2032, int i, int i2, boolean z) {
            this.f6119 = abstractC2032;
            this.f6120 = i;
            this.f6121 = i2;
            this.f6122 = z;
        }

        @Override // java.lang.Iterable
        public Iterator<C1962> iterator() {
            AbstractC2032.InterfaceC2036 interfaceC2036Mo5794 = this.f6119.mo5794();
            return new C1949(C1946.this.f6105, this.f6121, AbstractC2052.m5811(C1946.this.f6105, this.f6120), interfaceC2036Mo5794);
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˆ$ʽ, reason: contains not printable characters */
    class C1950 implements Iterable<C1962> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2032 f6130;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6131;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f6132;

        /* JADX INFO: renamed from: ʻʿ.ˆ$ʽ$ʻ, reason: contains not printable characters */
        class C1951 extends AbstractC2059<C1962> {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private int f6134;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private InterfaceC2146 f6135;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            private int f6136;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            final /* synthetic */ AbstractC2032.InterfaceC2036 f6137;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1951(C1956 c1956, int i, AbstractC2032.InterfaceC2036 interfaceC2036) {
                super(c1956, i);
                this.f6137 = interfaceC2036;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // p009.AbstractC2059
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1962 mo5727(C1974 c1974) {
                C1962 c1962;
                InterfaceC2146 interfaceC2146;
                C2182 c2182M5840;
                do {
                    int i = this.f6134 + 1;
                    this.f6134 = i;
                    if (i > C1946.this.f6112) {
                        C1946.this.f6109 = c1974.m5690();
                        return endOfData();
                    }
                    c1962 = new C1962(c1974, C1946.this, this.f6136, this.f6137);
                    interfaceC2146 = this.f6135;
                    c2182M5840 = C2182.m5840(c1962);
                    this.f6135 = c2182M5840;
                    this.f6136 = c1962.f6180;
                    if (!C1950.this.f6132 || interfaceC2146 == null) {
                        break;
                    }
                } while (interfaceC2146.equals(c2182M5840));
                return c1962;
            }
        }

        C1950(AbstractC2032 abstractC2032, int i, boolean z) {
            this.f6130 = abstractC2032;
            this.f6131 = i;
            this.f6132 = z;
        }

        @Override // java.lang.Iterable
        public Iterator<C1962> iterator() {
            return new C1951(C1946.this.f6105, this.f6131, this.f6130.mo5794());
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˆ$ʾ, reason: contains not printable characters */
    class C1952 implements Iterable<C1963> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2032 f6139;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6140;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f6141;

        /* JADX INFO: renamed from: ʻʿ.ˆ$ʾ$ʻ, reason: contains not printable characters */
        class C1953 extends AbstractC2059<C1963> {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private int f6143;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private InterfaceC2148 f6144;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            private int f6145;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            final /* synthetic */ AbstractC2032.InterfaceC2036 f6146;

            /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
            final /* synthetic */ AbstractC2032.InterfaceC2036 f6147;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1953(C1956 c1956, int i, AbstractC2032.InterfaceC2036 interfaceC2036, AbstractC2032.InterfaceC2036 interfaceC20362) {
                super(c1956, i);
                this.f6146 = interfaceC2036;
                this.f6147 = interfaceC20362;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // p009.AbstractC2059
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1963 mo5727(C1974 c1974) {
                C1963 c1963;
                InterfaceC2148 interfaceC2148;
                C2184 c2184M5841;
                do {
                    int i = this.f6143 + 1;
                    this.f6143 = i;
                    if (i > C1946.this.f6113) {
                        C1946.this.f6110 = c1974.m5690();
                        return endOfData();
                    }
                    c1963 = new C1963(c1974, C1946.this, this.f6145, this.f6146, this.f6147);
                    interfaceC2148 = this.f6144;
                    c2184M5841 = C2184.m5841(c1963);
                    this.f6144 = c2184M5841;
                    this.f6145 = c1963.f6190;
                    if (!C1952.this.f6141 || interfaceC2148 == null) {
                        break;
                    }
                } while (interfaceC2148.equals(c2184M5841));
                return c1963;
            }
        }

        C1952(AbstractC2032 abstractC2032, int i, boolean z) {
            this.f6139 = abstractC2032;
            this.f6140 = i;
            this.f6141 = z;
        }

        @Override // java.lang.Iterable
        public Iterator<C1963> iterator() {
            return new C1953(C1946.this.f6105, this.f6140, this.f6139.mo5795(), this.f6139.mo5796());
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˆ$ʿ, reason: contains not printable characters */
    class C1954 implements Iterable<C1963> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final AbstractC2032.InterfaceC2036 f6149;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final AbstractC2032.InterfaceC2036 f6150;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2032 f6151;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f6152;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ boolean f6153;

        /* JADX INFO: renamed from: ʻʿ.ˆ$ʿ$ʻ, reason: contains not printable characters */
        class C1955 extends AbstractC2059<C1963> {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private int f6155;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private InterfaceC2148 f6156;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            private int f6157;

            C1955(C1956 c1956, int i) {
                super(c1956, i);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // p009.AbstractC2059
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1963 mo5727(C1974 c1974) {
                C1963 c1963;
                InterfaceC2148 interfaceC2148;
                C2184 c2184M5841;
                do {
                    int i = this.f6155 + 1;
                    this.f6155 = i;
                    if (i > C1946.this.f6114) {
                        return endOfData();
                    }
                    C1954 c1954 = C1954.this;
                    c1963 = new C1963(c1974, C1946.this, this.f6157, c1954.f6149, c1954.f6150);
                    interfaceC2148 = this.f6156;
                    c2184M5841 = C2184.m5841(c1963);
                    this.f6156 = c2184M5841;
                    this.f6157 = c1963.f6190;
                    if (!C1954.this.f6153 || interfaceC2148 == null) {
                        break;
                    }
                } while (interfaceC2148.equals(c2184M5841));
                return c1963;
            }
        }

        C1954(AbstractC2032 abstractC2032, int i, boolean z) {
            this.f6151 = abstractC2032;
            this.f6152 = i;
            this.f6153 = z;
            this.f6149 = abstractC2032.mo5795();
            this.f6150 = abstractC2032.mo5796();
        }

        @Override // java.lang.Iterable
        public Iterator<C1963> iterator() {
            return new C1955(C1946.this.f6105, this.f6152);
        }
    }

    public C1946(C1956 c1956, int i) {
        this.f6105 = c1956;
        this.f6106 = i;
        int iM5686 = c1956.m5686(i + 24);
        if (iM5686 == 0) {
            this.f6107 = -1;
            this.f6111 = 0;
            this.f6112 = 0;
            this.f6113 = 0;
            this.f6114 = 0;
            return;
        }
        C1974 c1974M5749 = c1956.m5749(iM5686);
        this.f6111 = c1974M5749.m5703();
        this.f6112 = c1974M5749.m5703();
        this.f6113 = c1974M5749.m5703();
        this.f6114 = c1974M5749.m5703();
        this.f6107 = c1974M5749.m5690();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private AbstractC2032 m5718() {
        if (this.f6115 == null) {
            this.f6115 = AbstractC2032.m5792(this.f6105, this.f6105.m5686(this.f6106 + 20));
        }
        return this.f6115;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int m5719() {
        int i = this.f6109;
        if (i > 0) {
            return i;
        }
        C1974 c1974M5749 = this.f6105.m5749(m5720());
        C1962.m5754(c1974M5749, this.f6112);
        int iM5690 = c1974M5749.m5690();
        this.f6109 = iM5690;
        return iM5690;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int m5720() {
        int i = this.f6108;
        if (i > 0) {
            return i;
        }
        C1974 c1974 = new C1974(this.f6105, this.f6107);
        C1962.m5754(c1974, this.f6111);
        int iM5690 = c1974.m5690();
        this.f6108 = iM5690;
        return iM5690;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int m5721() {
        int i = this.f6110;
        if (i > 0) {
            return i;
        }
        C1974 c1974M5749 = this.f6105.m5749(m5719());
        C1963.m5758(c1974M5749, this.f6113);
        int iM5690 = c1974M5749.m5690();
        this.f6110 = iM5690;
        return iM5690;
    }

    @Override // p011.InterfaceC2074
    public int getAccessFlags() {
        return this.f6105.m5686(this.f6106 + 4);
    }

    @Override // p011.InterfaceC2074
    public Set<? extends C1942> getAnnotations() {
        return m5718().mo5793();
    }

    public Iterable<? extends C1963> getDirectMethods() {
        return m5722(true);
    }

    @Override // p011.InterfaceC2074
    public Iterable<? extends C1962> getFields() {
        return C1491.m5335(getStaticFields(), getInstanceFields());
    }

    public Iterable<? extends C1962> getInstanceFields() {
        return m5723(true);
    }

    @Override // p011.InterfaceC2074
    public List<String> getInterfaces() {
        int iM5686 = this.f6105.m5686(this.f6106 + 12);
        return iM5686 > 0 ? new C1947(iM5686, this.f6105.m5686(iM5686)) : AbstractC1447.m5208();
    }

    @Override // p011.InterfaceC2074
    public Iterable<? extends C1963> getMethods() {
        return C1491.m5335(getDirectMethods(), getVirtualMethods());
    }

    @Override // p011.InterfaceC2074
    public String getSourceFile() {
        C1956 c1956 = this.f6105;
        return c1956.m5742(c1956.m5684(this.f6106 + 16));
    }

    public Iterable<? extends C1962> getStaticFields() {
        return m5724(true);
    }

    @Override // p011.InterfaceC2074
    public String getSuperclass() {
        C1956 c1956 = this.f6105;
        return c1956.m5743(c1956.m5684(this.f6106 + 8));
    }

    @Override // p015.InterfaceC2151, p011.InterfaceC2074
    public String getType() {
        C1956 c1956 = this.f6105;
        return c1956.m5747(c1956.m5686(this.f6106));
    }

    public Iterable<? extends C1963> getVirtualMethods() {
        return m5725(true);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public Iterable<? extends C1963> m5722(boolean z) {
        if (this.f6113 > 0) {
            return new C1952(m5718(), this.f6105.m5749(m5719()).m5690(), z);
        }
        int i = this.f6109;
        if (i > 0) {
            this.f6110 = i;
        }
        return AbstractC1478.m5280();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public Iterable<? extends C1962> m5723(boolean z) {
        if (this.f6112 > 0) {
            return new C1950(m5718(), this.f6105.m5749(m5720()).m5690(), z);
        }
        int i = this.f6108;
        if (i > 0) {
            this.f6109 = i;
        }
        return AbstractC1478.m5280();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public Iterable<? extends C1962> m5724(boolean z) {
        if (this.f6111 > 0) {
            return new C1948(m5718(), this.f6105.m5686(this.f6106 + 28), this.f6105.m5749(this.f6107).m5690(), z);
        }
        this.f6108 = this.f6107;
        return AbstractC1478.m5280();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public Iterable<? extends C1963> m5725(boolean z) {
        if (this.f6114 <= 0) {
            return AbstractC1478.m5280();
        }
        return new C1954(m5718(), this.f6105.m5749(m5721()).m5690(), z);
    }
}
