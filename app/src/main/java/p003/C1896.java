package p003;

import com.google.common.collect.C1465;
import com.google.common.collect.C1484;
import com.google.common.collect.C1491;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p004.C1904;
import p004.C1905;
import p004.C1906;
import p004.C1907;
import p004.C1908;
import p004.C1909;
import p004.C1910;
import p004.C1911;
import p004.C1912;
import p004.C1913;
import p004.C1914;
import p004.C1916;
import p004.C1917;
import p004.C1918;
import p004.C1919;
import p004.C1920;
import p004.C1921;
import p004.C1922;
import p004.C1923;
import p004.C1924;
import p004.C1925;
import p004.C1927;
import p004.C1928;
import p004.C1929;
import p004.C1930;
import p004.C1931;
import p004.C1932;
import p004.C1933;
import p004.C1934;
import p004.C1935;
import p004.C1936;
import p004.C1937;
import p004.C1938;
import p004.C1939;
import p011.InterfaceC2075;
import p011.InterfaceC2078;
import p011.InterfaceC2080;
import p012.InterfaceC2082;
import p013.InterfaceC2096;
import p013.InterfaceC2102;
import p014.InterfaceC2110;
import p014.InterfaceC2111;
import p014.InterfaceC2112;
import p014.InterfaceC2113;
import p014.InterfaceC2114;
import p014.InterfaceC2115;
import p014.InterfaceC2116;
import p014.InterfaceC2118;
import p014.InterfaceC2120;
import p014.InterfaceC2121;
import p014.InterfaceC2122;
import p014.InterfaceC2123;
import p014.InterfaceC2124;
import p014.InterfaceC2125;
import p014.InterfaceC2126;
import p014.InterfaceC2127;
import p014.InterfaceC2128;
import p014.InterfaceC2129;
import p014.InterfaceC2130;
import p014.InterfaceC2131;
import p014.InterfaceC2132;
import p014.InterfaceC2133;
import p014.InterfaceC2134;
import p014.InterfaceC2135;
import p014.InterfaceC2136;
import p014.InterfaceC2137;
import p014.InterfaceC2138;
import p014.InterfaceC2139;
import p014.InterfaceC2140;
import p014.InterfaceC2141;
import p014.InterfaceC2142;
import p014.InterfaceC2143;
import p014.InterfaceC2144;
import p014.InterfaceC2145;
import p027.C2332;
import p077.InterfaceC2924;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʽ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1896 implements InterfaceC2078 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f5961;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final ArrayList<C1891> f5962;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final ArrayList<C1888> f5963;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f5964;

    /* JADX INFO: renamed from: ʻʽ.ˋ$ʻ, reason: contains not printable characters */
    class C1897 implements InterfaceC1902 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C1891 f5965;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int[] f5966;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2096 f5967;

        C1897(C1891 c1891, int[] iArr, InterfaceC2096 interfaceC2096) {
            this.f5965 = c1891;
            this.f5966 = iArr;
            this.f5967 = interfaceC2096;
        }

        @Override // p003.C1896.InterfaceC1902
        public void perform() {
            C1896.this.m5635(this.f5965, this.f5966, this.f5967);
        }
    }

    /* JADX INFO: renamed from: ʻʽ.ˋ$ʼ, reason: contains not printable characters */
    class C1898 extends AbstractList<AbstractC1885> {
        C1898() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            if (C1896.this.f5964) {
                C1896.this.m5639();
            }
            return C1896.this.f5962.size() - 1;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC1885 get(int i) {
            if (i >= size()) {
                throw new IndexOutOfBoundsException();
            }
            if (C1896.this.f5964) {
                C1896.this.m5639();
            }
            return C1896.this.f5962.get(i).f5948;
        }
    }

    /* JADX INFO: renamed from: ʻʽ.ˋ$ʽ, reason: contains not printable characters */
    class C1899 implements InterfaceC2924<C1891, Iterable<? extends InterfaceC2082>> {
        C1899() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Iterable<? extends InterfaceC2082> apply(C1891 c1891) {
            if (C1896.this.f5964) {
                throw new IllegalStateException("This iterator was invalidated by a change to this MutableMethodImplementation.");
            }
            return c1891.m5619();
        }
    }

    /* JADX INFO: renamed from: ʻʽ.ˋ$ʾ, reason: contains not printable characters */
    static /* synthetic */ class C1900 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f5971;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final /* synthetic */ int[] f5972;

        static {
            int[] iArr = new int[EnumC4441.values().length];
            f5972 = iArr;
            try {
                iArr[EnumC4441.Format10t.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5972[EnumC4441.Format10x.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5972[EnumC4441.Format11n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5972[EnumC4441.Format11x.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5972[EnumC4441.Format12x.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5972[EnumC4441.Format20bc.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5972[EnumC4441.Format20t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5972[EnumC4441.Format21c.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5972[EnumC4441.Format21ih.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5972[EnumC4441.Format21lh.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5972[EnumC4441.Format21s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5972[EnumC4441.Format21t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5972[EnumC4441.Format22b.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5972[EnumC4441.Format22c.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5972[EnumC4441.Format22cs.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f5972[EnumC4441.Format22s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f5972[EnumC4441.Format22t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f5972[EnumC4441.Format22x.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f5972[EnumC4441.Format23x.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f5972[EnumC4441.Format30t.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f5972[EnumC4441.Format31c.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f5972[EnumC4441.Format31i.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f5972[EnumC4441.Format31t.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f5972[EnumC4441.Format32x.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f5972[EnumC4441.Format35c.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f5972[EnumC4441.Format35mi.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f5972[EnumC4441.Format35ms.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f5972[EnumC4441.Format3rc.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f5972[EnumC4441.Format3rmi.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f5972[EnumC4441.Format3rms.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f5972[EnumC4441.Format51l.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f5972[EnumC4441.PackedSwitchPayload.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f5972[EnumC4441.SparseSwitchPayload.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f5972[EnumC4441.ArrayPayload.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            int[] iArr2 = new int[EnumC4442.values().length];
            f5971 = iArr2;
            try {
                iArr2[EnumC4442.f12061.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f5971[EnumC4442.f12060.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f5971[EnumC4442.f12315.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f5971[EnumC4442.f12301.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f5971[EnumC4442.f12283.ordinal()] = 5;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f5971[EnumC4442.f12282.ordinal()] = 6;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f5971[EnumC4442.f12284.ordinal()] = 7;
            } catch (NoSuchFieldError unused41) {
            }
        }
    }

    /* JADX INFO: renamed from: ʻʽ.ˋ$ʿ, reason: contains not printable characters */
    private static class C1901 extends C1889 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C1891 f5973;

        private C1901() {
        }

        /* synthetic */ C1901(C1897 c1897) {
            this();
        }
    }

    /* JADX INFO: renamed from: ʻʽ.ˋ$ˆ, reason: contains not printable characters */
    private interface InterfaceC1902 {
        void perform();
    }

    public C1896(InterfaceC2078 interfaceC2078) {
        int i = 0;
        this.f5962 = C1465.m5261(new C1891(null, 0, 0));
        this.f5963 = C1465.m5258();
        this.f5964 = true;
        this.f5961 = interfaceC2078.getRegisterCount();
        Iterator<? extends InterfaceC2096> it = interfaceC2078.getInstructions().iterator();
        int codeUnits = 0;
        int i2 = 0;
        while (it.hasNext()) {
            codeUnits += it.next().getCodeUnits();
            i2++;
            this.f5962.add(new C1891(null, codeUnits, i2));
        }
        int[] iArr = new int[codeUnits + 1];
        Arrays.fill(iArr, -1);
        for (int i3 = 0; i3 < this.f5962.size(); i3++) {
            iArr[this.f5962.get(i3).f5949] = i3;
        }
        ArrayList arrayListM5258 = C1465.m5258();
        for (InterfaceC2096 interfaceC2096 : interfaceC2078.getInstructions()) {
            C1891 c1891 = this.f5962.get(i);
            EnumC4442 opcode = interfaceC2096.getOpcode();
            if (opcode == EnumC4442.f12282 || opcode == EnumC4442.f12283) {
                arrayListM5258.add(new C1897(c1891, iArr, interfaceC2096));
            } else {
                m5635(c1891, iArr, interfaceC2096);
            }
            i++;
        }
        Iterator it2 = arrayListM5258.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1902) it2.next()).perform();
        }
        for (InterfaceC2080<? extends InterfaceC2075> interfaceC2080 : interfaceC2078.getTryBlocks()) {
            C1889 c1889M5664 = m5664(iArr, interfaceC2080.getStartCodeAddress());
            C1889 c1889M56642 = m5664(iArr, interfaceC2080.getStartCodeAddress() + interfaceC2080.getCodeUnitCount());
            Iterator it3 = interfaceC2080.getExceptionHandlers().iterator();
            while (it3.hasNext()) {
                InterfaceC2075 interfaceC2075 = (InterfaceC2075) it3.next();
                this.f5963.add(new C1888(c1889M5664, c1889M56642, interfaceC2075.getExceptionTypeReference(), m5664(iArr, interfaceC2075.getHandlerCodeAddress())));
            }
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private C1930 m5628(int i, int[] iArr, InterfaceC2136 interfaceC2136) {
        return new C1930(interfaceC2136.getOpcode(), interfaceC2136.getRegisterA(), interfaceC2136.getRegisterB(), m5664(iArr, i + interfaceC2136.getCodeOffset()));
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private C1933 m5630(InterfaceC2139 interfaceC2139) {
        return new C1933(interfaceC2139.getOpcode(), interfaceC2139.getRegisterA(), interfaceC2139.getRegisterB(), interfaceC2139.getRegisterC());
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private C1932 m5632(InterfaceC2138 interfaceC2138) {
        return new C1932(interfaceC2138.getOpcode(), interfaceC2138.getRegisterA(), interfaceC2138.getRegisterB());
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private C1935 m5633(InterfaceC2141 interfaceC2141) {
        return new C1935(interfaceC2141.getOpcode(), interfaceC2141.getRegisterA(), interfaceC2141.getReference());
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private C1934 m5634(int i, int[] iArr, InterfaceC2140 interfaceC2140) {
        return new C1934(interfaceC2140.getOpcode(), m5664(iArr, i + interfaceC2140.getCodeOffset()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m5635(C1891 c1891, int[] iArr, InterfaceC2096 interfaceC2096) {
        switch (C1900.f5972[interfaceC2096.getOpcode().f12324.ordinal()]) {
            case 1:
                m5668(c1891, m5648(c1891.f5949, iArr, (InterfaceC2112) interfaceC2096));
                return;
            case 2:
                m5668(c1891, m5650((InterfaceC2114) interfaceC2096));
                return;
            case 3:
                m5668(c1891, m5652((InterfaceC2116) interfaceC2096));
                return;
            case 4:
                m5668(c1891, m5654((InterfaceC2118) interfaceC2096));
                return;
            case 5:
                m5668(c1891, m5655((InterfaceC2120) interfaceC2096));
                return;
            case 6:
                m5668(c1891, m5657((InterfaceC2122) interfaceC2096));
                return;
            case 7:
                m5668(c1891, m5659(c1891.f5949, iArr, (InterfaceC2123) interfaceC2096));
                return;
            case 8:
                m5668(c1891, m5661((InterfaceC2125) interfaceC2096));
                return;
            case 9:
                m5668(c1891, m5663((InterfaceC2126) interfaceC2096));
                return;
            case 10:
                m5668(c1891, m5665((InterfaceC2127) interfaceC2096));
                return;
            case 11:
                m5668(c1891, m5666((InterfaceC2128) interfaceC2096));
                return;
            case 12:
                m5668(c1891, m5667(c1891.f5949, iArr, (InterfaceC2129) interfaceC2096));
                return;
            case 13:
                m5668(c1891, m5669((InterfaceC2130) interfaceC2096));
                return;
            case 14:
                m5668(c1891, m5670((InterfaceC2131) interfaceC2096));
                return;
            case 15:
                m5668(c1891, m5656((InterfaceC2133) interfaceC2096));
                return;
            case 16:
                m5668(c1891, m5658((InterfaceC2134) interfaceC2096));
                return;
            case 17:
                m5668(c1891, m5628(c1891.f5949, iArr, (InterfaceC2136) interfaceC2096));
                return;
            case 18:
                m5668(c1891, m5632((InterfaceC2138) interfaceC2096));
                return;
            case 19:
                m5668(c1891, m5630((InterfaceC2139) interfaceC2096));
                return;
            case 20:
                m5668(c1891, m5634(c1891.f5949, iArr, (InterfaceC2140) interfaceC2096));
                return;
            case 21:
                m5668(c1891, m5633((InterfaceC2141) interfaceC2096));
                return;
            case 22:
                m5668(c1891, m5653((InterfaceC2142) interfaceC2096));
                return;
            case 23:
                m5668(c1891, m5636(c1891, iArr, (InterfaceC2143) interfaceC2096));
                return;
            case 24:
                m5668(c1891, m5640((InterfaceC2144) interfaceC2096));
                return;
            case 25:
                m5668(c1891, m5638((InterfaceC2145) interfaceC2096));
                return;
            case 26:
                m5668(c1891, m5643((InterfaceC2135) interfaceC2096));
                return;
            case 27:
                m5668(c1891, m5642((InterfaceC2137) interfaceC2096));
                return;
            case 28:
                m5668(c1891, m5647((InterfaceC2111) interfaceC2096));
                return;
            case 29:
                m5668(c1891, m5645((InterfaceC2115) interfaceC2096));
                return;
            case 30:
                m5668(c1891, m5649((InterfaceC2113) interfaceC2096));
                return;
            case 31:
                m5668(c1891, m5662((InterfaceC2132) interfaceC2096));
                return;
            case 32:
                m5668(c1891, m5651(c1891, iArr, (InterfaceC2121) interfaceC2096));
                return;
            case 33:
                m5668(c1891, m5660(c1891, iArr, (InterfaceC2124) interfaceC2096));
                return;
            case 34:
                m5668(c1891, m5646((InterfaceC2110) interfaceC2096));
                return;
            default:
                throw new C2332("Instruction format %s not supported", interfaceC2096.getOpcode().f12324);
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private C1937 m5636(C1891 c1891, int[] iArr, InterfaceC2143 interfaceC2143) {
        int iM5618 = c1891.m5618();
        return new C1937(interfaceC2143.getOpcode(), interfaceC2143.getRegisterA(), interfaceC2143.getOpcode() != EnumC4442.f12311 ? m5675(c1891, iArr, iM5618 + interfaceC2143.getCodeOffset()) : m5664(iArr, iM5618 + interfaceC2143.getCodeOffset()));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private C1891 m5637(C1891 c1891) {
        AbstractC1885 abstractC1885;
        C1891 c18912 = null;
        do {
            for (C1889 c1889 : c1891.m5621()) {
                if (c1889 instanceof C1901) {
                    if (c18912 != null) {
                        throw new IllegalStateException("Multiple switch instructions refer to the same payload. This is not currently supported. Please file a bug :)");
                    }
                    c18912 = ((C1901) c1889).f5973;
                }
            }
            int i = c1891.f5950;
            if (i == 0) {
                return c18912;
            }
            c1891 = this.f5962.get(i - 1);
            abstractC1885 = c1891.f5948;
            if (abstractC1885 == null) {
                break;
            }
        } while (abstractC1885.getOpcode() == EnumC4442.f12234);
        return c18912;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private C1939 m5638(InterfaceC2145 interfaceC2145) {
        return new C1939(interfaceC2145.getOpcode(), interfaceC2145.getRegisterCount(), interfaceC2145.getRegisterC(), interfaceC2145.getRegisterD(), interfaceC2145.getRegisterE(), interfaceC2145.getRegisterF(), interfaceC2145.getRegisterG(), interfaceC2145.getReference());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m5639() {
        boolean z;
        int i;
        HashSet hashSetM5306 = C1484.m5306();
        for (C1891 c1891 : this.f5962) {
            AbstractC1885 abstractC1885 = c1891.f5948;
            if (abstractC1885 != null && ((i = C1900.f5971[abstractC1885.getOpcode().ordinal()]) == 1 || i == 2)) {
                C1891 c1891M5609 = ((AbstractC1886) abstractC1885).m5605().m5609();
                AbstractC1885 abstractC1885M5641 = c1891M5609.f5948;
                if (abstractC1885M5641 == null) {
                    throw new IllegalStateException(String.format("Switch instruction at address/index 0x%x/%d points to the end of the method.", Integer.valueOf(c1891.f5949), Integer.valueOf(c1891.f5950)));
                }
                if (abstractC1885M5641.getOpcode() == EnumC4442.f12234) {
                    abstractC1885M5641 = m5641(c1891M5609.f5950 + 1);
                }
                if (abstractC1885M5641 == null || !(abstractC1885M5641 instanceof AbstractC1887)) {
                    throw new IllegalStateException(String.format("Switch instruction at address/index 0x%x/%d does not refer to a payload instruction.", Integer.valueOf(c1891.f5949), Integer.valueOf(c1891.f5950)));
                }
                if ((abstractC1885.f5937 == EnumC4442.f12060 && abstractC1885M5641.getOpcode() != EnumC4442.f12282) || (abstractC1885.f5937 == EnumC4442.f12061 && abstractC1885M5641.getOpcode() != EnumC4442.f12283)) {
                    throw new IllegalStateException(String.format("Switch instruction at address/index 0x%x/%d refers to the wrong type of payload instruction.", Integer.valueOf(c1891.f5949), Integer.valueOf(c1891.f5950)));
                }
                if (!hashSetM5306.add(c1891M5609)) {
                    throw new IllegalStateException("Multiple switch instructions refer to the same payload. This is not currently supported. Please file a bug :)");
                }
                ((AbstractC1887) abstractC1885M5641).f5940 = c1891;
            }
        }
        do {
            int i2 = 0;
            z = false;
            while (i2 < this.f5962.size()) {
                C1891 c18912 = this.f5962.get(i2);
                AbstractC1885 abstractC18852 = c18912.f5948;
                if (abstractC18852 != null) {
                    int i3 = C1900.f5971[abstractC18852.getOpcode().ordinal()];
                    if (i3 == 3) {
                        AbstractC1886 abstractC1886 = (AbstractC1886) abstractC18852;
                        int iM5606 = abstractC1886.m5606();
                        if (iM5606 < -128 || iM5606 > 127) {
                            m5674(c18912.f5950, (iM5606 < -32768 || iM5606 > 32767) ? new C1934(EnumC4442.f12317, abstractC1886.m5605()) : new C1917(EnumC4442.f12301, abstractC1886.m5605()));
                            z = true;
                        }
                    } else if (i3 != 4) {
                        if (i3 == 5 || i3 == 6) {
                            if (((AbstractC1887) abstractC18852).f5940 == null) {
                                m5676(i2);
                            }
                            i2--;
                            z = true;
                        } else if (i3 != 7) {
                        }
                        if ((c18912.f5949 & 1) != 0) {
                            int i4 = c18912.f5950 - 1;
                            EnumC4442 opcode = this.f5962.get(i4).f5948.getOpcode();
                            EnumC4442 enumC4442 = EnumC4442.f12234;
                            if (opcode == enumC4442) {
                                m5676(i4);
                                i2--;
                                z = true;
                            } else {
                                m5671(c18912.f5950, new C1908(enumC4442));
                                i2++;
                                z = true;
                            }
                        }
                    } else {
                        AbstractC1886 abstractC18862 = (AbstractC1886) abstractC18852;
                        int iM56062 = abstractC18862.m5606();
                        if (iM56062 < -32768 || iM56062 > 32767) {
                            m5674(c18912.f5950, new C1934(EnumC4442.f12317, abstractC18862.m5605()));
                            z = true;
                        }
                    }
                }
                i2++;
            }
        } while (z);
        this.f5964 = false;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private C1938 m5640(InterfaceC2144 interfaceC2144) {
        return new C1938(interfaceC2144.getOpcode(), interfaceC2144.getRegisterA(), interfaceC2144.getRegisterB());
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private AbstractC1885 m5641(int i) {
        while (i < this.f5962.size() - 1) {
            AbstractC1885 abstractC1885 = this.f5962.get(i).f5948;
            if (abstractC1885.getOpcode() != EnumC4442.f12234) {
                return abstractC1885;
            }
            i++;
        }
        return null;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private C1931 m5642(InterfaceC2137 interfaceC2137) {
        return new C1931(interfaceC2137.getOpcode(), interfaceC2137.getRegisterCount(), interfaceC2137.getRegisterC(), interfaceC2137.getRegisterD(), interfaceC2137.getRegisterE(), interfaceC2137.getRegisterF(), interfaceC2137.getRegisterG(), interfaceC2137.getVtableIndex());
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private C1929 m5643(InterfaceC2135 interfaceC2135) {
        return new C1929(interfaceC2135.getOpcode(), interfaceC2135.getRegisterCount(), interfaceC2135.getRegisterC(), interfaceC2135.getRegisterD(), interfaceC2135.getRegisterE(), interfaceC2135.getRegisterF(), interfaceC2135.getRegisterG(), interfaceC2135.getInlineIndex());
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int m5644(int[] iArr, int i) {
        while (true) {
            int i2 = iArr[i];
            if (i2 >= 0) {
                return i2;
            }
            i--;
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private C1909 m5645(InterfaceC2115 interfaceC2115) {
        return new C1909(interfaceC2115.getOpcode(), interfaceC2115.getStartRegister(), interfaceC2115.getRegisterCount(), interfaceC2115.getInlineIndex());
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private C1904 m5646(InterfaceC2110 interfaceC2110) {
        return new C1904(interfaceC2110.getElementWidth(), interfaceC2110.getArrayElements());
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private C1905 m5647(InterfaceC2111 interfaceC2111) {
        return new C1905(interfaceC2111.getOpcode(), interfaceC2111.getStartRegister(), interfaceC2111.getRegisterCount(), interfaceC2111.getReference());
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private C1906 m5648(int i, int[] iArr, InterfaceC2112 interfaceC2112) {
        return new C1906(interfaceC2112.getOpcode(), m5664(iArr, i + interfaceC2112.getCodeOffset()));
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private C1907 m5649(InterfaceC2113 interfaceC2113) {
        return new C1907(interfaceC2113.getOpcode(), interfaceC2113.getStartRegister(), interfaceC2113.getRegisterCount(), interfaceC2113.getVtableIndex());
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C1908 m5650(InterfaceC2114 interfaceC2114) {
        return new C1908(interfaceC2114.getOpcode());
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private C1911 m5651(C1891 c1891, int[] iArr, InterfaceC2121 interfaceC2121) {
        List<? extends InterfaceC2102> switchElements = interfaceC2121.getSwitchElements();
        if (switchElements.size() == 0) {
            return new C1911(0, null);
        }
        C1891 c1891M5637 = m5637(c1891);
        int i = c1891M5637 == null ? 0 : c1891M5637.f5949;
        ArrayList arrayListM5258 = C1465.m5258();
        Iterator<? extends InterfaceC2102> it = switchElements.iterator();
        while (it.hasNext()) {
            arrayListM5258.add(m5664(iArr, it.next().getOffset() + i));
        }
        return new C1911(switchElements.get(0).getKey(), arrayListM5258);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private C1910 m5652(InterfaceC2116 interfaceC2116) {
        return new C1910(interfaceC2116.getOpcode(), interfaceC2116.getRegisterA(), interfaceC2116.getNarrowLiteral());
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private C1936 m5653(InterfaceC2142 interfaceC2142) {
        return new C1936(interfaceC2142.getOpcode(), interfaceC2142.getRegisterA(), interfaceC2142.getNarrowLiteral());
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C1912 m5654(InterfaceC2118 interfaceC2118) {
        return new C1912(interfaceC2118.getOpcode(), interfaceC2118.getRegisterA());
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private C1914 m5655(InterfaceC2120 interfaceC2120) {
        return new C1914(interfaceC2120.getOpcode(), interfaceC2120.getRegisterA(), interfaceC2120.getRegisterB());
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private C1927 m5656(InterfaceC2133 interfaceC2133) {
        return new C1927(interfaceC2133.getOpcode(), interfaceC2133.getRegisterA(), interfaceC2133.getRegisterB(), interfaceC2133.getFieldOffset());
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private C1916 m5657(InterfaceC2122 interfaceC2122) {
        return new C1916(interfaceC2122.getOpcode(), interfaceC2122.getVerificationError(), interfaceC2122.getReference());
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private C1928 m5658(InterfaceC2134 interfaceC2134) {
        return new C1928(interfaceC2134.getOpcode(), interfaceC2134.getRegisterA(), interfaceC2134.getRegisterB(), interfaceC2134.getNarrowLiteral());
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private C1917 m5659(int i, int[] iArr, InterfaceC2123 interfaceC2123) {
        return new C1917(interfaceC2123.getOpcode(), m5664(iArr, i + interfaceC2123.getCodeOffset()));
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private C1925 m5660(C1891 c1891, int[] iArr, InterfaceC2124 interfaceC2124) {
        List<? extends InterfaceC2102> switchElements = interfaceC2124.getSwitchElements();
        if (switchElements.size() == 0) {
            return new C1925(null);
        }
        C1891 c1891M5637 = m5637(c1891);
        int i = c1891M5637 == null ? 0 : c1891M5637.f5949;
        ArrayList arrayListM5258 = C1465.m5258();
        for (InterfaceC2102 interfaceC2102 : switchElements) {
            arrayListM5258.add(new C1903(interfaceC2102.getKey(), m5664(iArr, interfaceC2102.getOffset() + i)));
        }
        return new C1925(arrayListM5258);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private C1918 m5661(InterfaceC2125 interfaceC2125) {
        return new C1918(interfaceC2125.getOpcode(), interfaceC2125.getRegisterA(), interfaceC2125.getReference());
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private C1913 m5662(InterfaceC2132 interfaceC2132) {
        return new C1913(interfaceC2132.getOpcode(), interfaceC2132.getRegisterA(), interfaceC2132.getWideLiteral());
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private C1919 m5663(InterfaceC2126 interfaceC2126) {
        return new C1919(interfaceC2126.getOpcode(), interfaceC2126.getRegisterA(), interfaceC2126.getNarrowLiteral());
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private C1889 m5664(int[] iArr, int i) {
        return this.f5962.get(m5644(iArr, i)).m5617();
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private C1920 m5665(InterfaceC2127 interfaceC2127) {
        return new C1920(interfaceC2127.getOpcode(), interfaceC2127.getRegisterA(), interfaceC2127.getWideLiteral());
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private C1921 m5666(InterfaceC2128 interfaceC2128) {
        return new C1921(interfaceC2128.getOpcode(), interfaceC2128.getRegisterA(), interfaceC2128.getNarrowLiteral());
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private C1922 m5667(int i, int[] iArr, InterfaceC2129 interfaceC2129) {
        return new C1922(interfaceC2129.getOpcode(), interfaceC2129.getRegisterA(), m5664(iArr, i + interfaceC2129.getCodeOffset()));
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private void m5668(C1891 c1891, AbstractC1885 abstractC1885) {
        c1891.f5948 = abstractC1885;
        abstractC1885.f5938 = c1891;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private C1923 m5669(InterfaceC2130 interfaceC2130) {
        return new C1923(interfaceC2130.getOpcode(), interfaceC2130.getRegisterA(), interfaceC2130.getRegisterB(), interfaceC2130.getNarrowLiteral());
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private C1924 m5670(InterfaceC2131 interfaceC2131) {
        return new C1924(interfaceC2131.getOpcode(), interfaceC2131.getRegisterA(), interfaceC2131.getRegisterB(), interfaceC2131.getReference());
    }

    @Override // p011.InterfaceC2078
    public Iterable<? extends InterfaceC2082> getDebugItems() {
        if (this.f5964) {
            m5639();
        }
        return C1491.m5334(C1491.m5345(this.f5962, new C1899()));
    }

    @Override // p011.InterfaceC2078
    public int getRegisterCount() {
        return this.f5961;
    }

    @Override // p011.InterfaceC2078
    public List<C1888> getTryBlocks() {
        if (this.f5964) {
            m5639();
        }
        return Collections.unmodifiableList(this.f5963);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m5671(int i, AbstractC1885 abstractC1885) {
        if (i >= this.f5962.size()) {
            throw new IndexOutOfBoundsException();
        }
        if (i == this.f5962.size() - 1) {
            m5672(abstractC1885);
            return;
        }
        int iM5618 = this.f5962.get(i).m5618();
        C1891 c1891 = new C1891(abstractC1885, iM5618, i);
        this.f5962.add(i, c1891);
        abstractC1885.f5938 = c1891;
        int codeUnits = iM5618 + abstractC1885.getCodeUnits();
        for (int i2 = i + 1; i2 < this.f5962.size(); i2++) {
            C1891 c18912 = this.f5962.get(i2);
            c18912.f5950++;
            c18912.f5949 = codeUnits;
            AbstractC1885 abstractC18852 = c18912.f5948;
            if (abstractC18852 != null) {
                codeUnits += abstractC18852.getCodeUnits();
            }
        }
        this.f5964 = true;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m5672(AbstractC1885 abstractC1885) {
        ArrayList<C1891> arrayList = this.f5962;
        C1891 c1891 = arrayList.get(arrayList.size() - 1);
        c1891.f5948 = abstractC1885;
        abstractC1885.f5938 = c1891;
        int codeUnits = c1891.f5949 + abstractC1885.getCodeUnits();
        ArrayList<C1891> arrayList2 = this.f5962;
        arrayList2.add(new C1891(null, codeUnits, arrayList2.size()));
        this.f5964 = true;
    }

    @Override // p011.InterfaceC2078
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public List<AbstractC1885> getInstructions() {
        if (this.f5964) {
            m5639();
        }
        return new C1898();
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public void m5674(int i, AbstractC1885 abstractC1885) {
        if (i >= this.f5962.size() - 1) {
            throw new IndexOutOfBoundsException();
        }
        C1891 c1891 = this.f5962.get(i);
        abstractC1885.f5938 = c1891;
        c1891.f5948.f5938 = null;
        c1891.f5948 = abstractC1885;
        int codeUnits = c1891.f5949 + abstractC1885.getCodeUnits();
        for (int i2 = i + 1; i2 < this.f5962.size(); i2++) {
            C1891 c18912 = this.f5962.get(i2);
            c18912.f5949 = codeUnits;
            InterfaceC2096 interfaceC2096M5620 = c18912.m5620();
            if (interfaceC2096M5620 != null) {
                codeUnits += interfaceC2096M5620.getCodeUnits();
            }
        }
        this.f5964 = true;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public C1889 m5675(C1891 c1891, int[] iArr, int i) {
        C1891 c18912 = this.f5962.get(m5644(iArr, i));
        C1901 c1901 = new C1901(null);
        c1901.f5973 = c1891;
        c18912.m5621().add(c1901);
        return c1901;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public void m5676(int i) {
        if (i >= this.f5962.size() - 1) {
            throw new IndexOutOfBoundsException();
        }
        C1891 c1891 = this.f5962.get(i);
        c1891.f5948 = null;
        c1891.m5622(this.f5962.get(i + 1));
        this.f5962.remove(i);
        int codeUnits = c1891.f5949;
        while (i < this.f5962.size()) {
            C1891 c18912 = this.f5962.get(i);
            c18912.f5950 = i;
            c18912.f5949 = codeUnits;
            InterfaceC2096 interfaceC2096M5620 = c18912.m5620();
            if (interfaceC2096M5620 != null) {
                codeUnits += interfaceC2096M5620.getCodeUnits();
            }
            i++;
        }
        this.f5964 = true;
    }

    public C1896(int i) {
        this.f5962 = C1465.m5261(new C1891(null, 0, 0));
        this.f5963 = C1465.m5258();
        this.f5964 = true;
        this.f5961 = i;
    }
}
