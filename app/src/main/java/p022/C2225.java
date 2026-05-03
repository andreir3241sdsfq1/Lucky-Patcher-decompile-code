package p022;

import com.google.common.collect.AbstractC1444;
import com.google.common.collect.AbstractC1447;
import java.io.IOException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p013.InterfaceC2091;
import p013.InterfaceC2100;
import p013.InterfaceC2102;
import p014.InterfaceC2110;
import p014.InterfaceC2111;
import p014.InterfaceC2112;
import p014.InterfaceC2113;
import p014.InterfaceC2114;
import p014.InterfaceC2115;
import p014.InterfaceC2116;
import p014.InterfaceC2117;
import p014.InterfaceC2118;
import p014.InterfaceC2119;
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
import p015.InterfaceC2146;
import p015.InterfaceC2147;
import p015.InterfaceC2148;
import p015.InterfaceC2149;
import p015.InterfaceC2150;
import p015.InterfaceC2151;
import p027.C2332;
import p083.C3000;
import p138.C4444;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻⁱ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2225<StringRef extends InterfaceC2150, TypeRef extends InterfaceC2151, FieldRefKey extends InterfaceC2146, MethodRefKey extends InterfaceC2148, ProtoRefKey extends InterfaceC2147> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C4444 f6455;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C2213 f6456;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final InterfaceC2232<?, StringRef> f6457;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final InterfaceC2234<?, ?, TypeRef> f6458;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final InterfaceC2223<?, ?, FieldRefKey, ?> f6459;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final InterfaceC2227<?, ?, ?, MethodRefKey, ?> f6460;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final InterfaceC2231<?, ?, ProtoRefKey, ?> f6461;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final Comparator<InterfaceC2102> f6462 = new C2226();

    /* JADX INFO: renamed from: ʻⁱ.ˋ$ʻ, reason: contains not printable characters */
    class C2226 implements Comparator<InterfaceC2102> {
        C2226() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(InterfaceC2102 interfaceC2102, InterfaceC2102 interfaceC21022) {
            return C3000.m8001(interfaceC2102.getKey(), interfaceC21022.getKey());
        }
    }

    C2225(C4444 c4444, C2213 c2213, InterfaceC2232<?, StringRef> interfaceC2232, InterfaceC2234<?, ?, TypeRef> interfaceC2234, InterfaceC2223<?, ?, FieldRefKey, ?> interfaceC2223, InterfaceC2227<?, ?, ?, MethodRefKey, ?> interfaceC2227, InterfaceC2231<?, ?, ProtoRefKey, ?> interfaceC2231) {
        this.f6455 = c4444;
        this.f6456 = c2213;
        this.f6457 = interfaceC2232;
        this.f6458 = interfaceC2234;
        this.f6459 = interfaceC2223;
        this.f6460 = interfaceC2227;
        this.f6461 = interfaceC2231;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private short m5979(EnumC4442 enumC4442) {
        Short shM9981 = this.f6455.m9981(enumC4442);
        if (shM9981 != null) {
            return shM9981.shortValue();
        }
        throw new C2332("Instruction %s is invalid for api %d", enumC4442.f12322, Integer.valueOf(this.f6455.f12330));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int m5980(InterfaceC2091 interfaceC2091) {
        return m5981(interfaceC2091.getReferenceType2(), interfaceC2091.getReference2());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int m5981(int i, InterfaceC2149 interfaceC2149) {
        if (i == 0) {
            return this.f6457.mo6025((InterfaceC2150) interfaceC2149);
        }
        if (i == 1) {
            return this.f6458.mo6026((InterfaceC2151) interfaceC2149);
        }
        if (i == 2) {
            return this.f6459.mo6026((InterfaceC2146) interfaceC2149);
        }
        if (i == 3) {
            return this.f6460.mo6026((InterfaceC2148) interfaceC2149);
        }
        if (i == 4) {
            return this.f6461.mo6026((InterfaceC2147) interfaceC2149);
        }
        throw new C2332("Unknown reference type: %d", Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int m5982(InterfaceC2100 interfaceC2100) {
        return m5981(interfaceC2100.getReferenceType(), interfaceC2100.getReference());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static <StringRef extends InterfaceC2150, TypeRef extends InterfaceC2151, FieldRefKey extends InterfaceC2146, MethodRefKey extends InterfaceC2148, ProtoRefKey extends InterfaceC2147> C2225<StringRef, TypeRef, FieldRefKey, MethodRefKey, ProtoRefKey> m5983(C4444 c4444, C2213 c2213, InterfaceC2232<?, StringRef> interfaceC2232, InterfaceC2234<?, ?, TypeRef> interfaceC2234, InterfaceC2223<?, ?, FieldRefKey, ?> interfaceC2223, InterfaceC2227<?, ?, ?, MethodRefKey, ?> interfaceC2227, InterfaceC2231<?, ?, ProtoRefKey, ?> interfaceC2231) {
        return new C2225<>(c4444, c2213, interfaceC2232, interfaceC2234, interfaceC2223, interfaceC2227, interfaceC2231);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static int m5984(int i, int i2) {
        return i | (i2 << 4);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public void m5985(InterfaceC2142 interfaceC2142) {
        try {
            this.f6456.write(m5979(interfaceC2142.getOpcode()));
            this.f6456.write(interfaceC2142.getRegisterA());
            this.f6456.m5906(interfaceC2142.getNarrowLiteral());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public void m5986(InterfaceC2144 interfaceC2144) {
        try {
            this.f6456.write(m5979(interfaceC2144.getOpcode()));
            this.f6456.write(0);
            this.f6456.m5915(interfaceC2144.getRegisterA());
            this.f6456.m5915(interfaceC2144.getRegisterB());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m5987(InterfaceC2143 interfaceC2143) {
        try {
            this.f6456.write(m5979(interfaceC2143.getOpcode()));
            this.f6456.write(interfaceC2143.getRegisterA());
            this.f6456.m5906(interfaceC2143.getCodeOffset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public void m5988(InterfaceC2135 interfaceC2135) {
        try {
            this.f6456.write(m5979(interfaceC2135.getOpcode()));
            this.f6456.write(m5984(interfaceC2135.getRegisterG(), interfaceC2135.getRegisterCount()));
            this.f6456.m5915(interfaceC2135.getInlineIndex());
            this.f6456.write(m5984(interfaceC2135.getRegisterC(), interfaceC2135.getRegisterD()));
            this.f6456.write(m5984(interfaceC2135.getRegisterE(), interfaceC2135.getRegisterF()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m5989(InterfaceC2145 interfaceC2145) {
        try {
            this.f6456.write(m5979(interfaceC2145.getOpcode()));
            this.f6456.write(m5984(interfaceC2145.getRegisterG(), interfaceC2145.getRegisterCount()));
            this.f6456.m5915(m5982(interfaceC2145));
            this.f6456.write(m5984(interfaceC2145.getRegisterC(), interfaceC2145.getRegisterD()));
            this.f6456.write(m5984(interfaceC2145.getRegisterE(), interfaceC2145.getRegisterF()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m5990(InterfaceC2111 interfaceC2111) {
        try {
            this.f6456.write(m5979(interfaceC2111.getOpcode()));
            this.f6456.write(interfaceC2111.getRegisterCount());
            this.f6456.m5915(m5982(interfaceC2111));
            this.f6456.m5915(interfaceC2111.getStartRegister());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m5991(InterfaceC2110 interfaceC2110) {
        try {
            this.f6456.m5915(m5979(interfaceC2110.getOpcode()));
            this.f6456.m5915(interfaceC2110.getElementWidth());
            List<Number> arrayElements = interfaceC2110.getArrayElements();
            this.f6456.m5906(arrayElements.size());
            int elementWidth = interfaceC2110.getElementWidth();
            if (elementWidth == 1) {
                Iterator<Number> it = arrayElements.iterator();
                while (it.hasNext()) {
                    this.f6456.write(it.next().byteValue());
                }
            } else if (elementWidth == 2) {
                Iterator<Number> it2 = arrayElements.iterator();
                while (it2.hasNext()) {
                    this.f6456.m5910(it2.next().shortValue());
                }
            } else if (elementWidth == 4) {
                Iterator<Number> it3 = arrayElements.iterator();
                while (it3.hasNext()) {
                    this.f6456.m5906(it3.next().intValue());
                }
            } else if (elementWidth == 8) {
                Iterator<Number> it4 = arrayElements.iterator();
                while (it4.hasNext()) {
                    this.f6456.m5907(it4.next().longValue());
                }
            }
            if ((this.f6456.m5899() & 1) != 0) {
                this.f6456.write(0);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m5992(InterfaceC2113 interfaceC2113) {
        try {
            this.f6456.write(m5979(interfaceC2113.getOpcode()));
            this.f6456.write(interfaceC2113.getRegisterCount());
            this.f6456.m5915(interfaceC2113.getVtableIndex());
            this.f6456.m5915(interfaceC2113.getStartRegister());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m5993(InterfaceC2112 interfaceC2112) {
        try {
            this.f6456.write(m5979(interfaceC2112.getOpcode()));
            this.f6456.write(interfaceC2112.getCodeOffset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m5994(InterfaceC2115 interfaceC2115) {
        try {
            this.f6456.write(m5979(interfaceC2115.getOpcode()));
            this.f6456.write(interfaceC2115.getRegisterCount());
            this.f6456.m5915(interfaceC2115.getInlineIndex());
            this.f6456.m5915(interfaceC2115.getStartRegister());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m5995(InterfaceC2114 interfaceC2114) {
        try {
            this.f6456.write(m5979(interfaceC2114.getOpcode()));
            this.f6456.write(0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m5996(InterfaceC2117 interfaceC2117) {
        try {
            this.f6456.write(m5979(interfaceC2117.getOpcode()));
            this.f6456.write(interfaceC2117.getRegisterCount());
            this.f6456.m5915(m5982(interfaceC2117));
            this.f6456.m5915(interfaceC2117.getStartRegister());
            this.f6456.m5915(m5980(interfaceC2117));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m5997(InterfaceC2116 interfaceC2116) {
        try {
            this.f6456.write(m5979(interfaceC2116.getOpcode()));
            this.f6456.write(m5984(interfaceC2116.getRegisterA(), interfaceC2116.getNarrowLiteral()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m5998(InterfaceC2119 interfaceC2119) {
        try {
            this.f6456.write(m5979(interfaceC2119.getOpcode()));
            this.f6456.write(m5984(interfaceC2119.getRegisterG(), interfaceC2119.getRegisterCount()));
            this.f6456.m5915(m5982(interfaceC2119));
            this.f6456.write(m5984(interfaceC2119.getRegisterC(), interfaceC2119.getRegisterD()));
            this.f6456.write(m5984(interfaceC2119.getRegisterE(), interfaceC2119.getRegisterF()));
            this.f6456.m5915(m5980(interfaceC2119));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m5999(InterfaceC2118 interfaceC2118) {
        try {
            this.f6456.write(m5979(interfaceC2118.getOpcode()));
            this.f6456.write(interfaceC2118.getRegisterA());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public void m6000(InterfaceC2121 interfaceC2121) {
        try {
            this.f6456.m5913(0);
            this.f6456.m5913(m5979(interfaceC2121.getOpcode()) >> 8);
            List<? extends InterfaceC2102> switchElements = interfaceC2121.getSwitchElements();
            this.f6456.m5915(switchElements.size());
            if (switchElements.size() == 0) {
                this.f6456.m5906(0);
                return;
            }
            this.f6456.m5906(switchElements.get(0).getKey());
            Iterator<? extends InterfaceC2102> it = switchElements.iterator();
            while (it.hasNext()) {
                this.f6456.m5906(it.next().getOffset());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m6001(InterfaceC2120 interfaceC2120) {
        try {
            this.f6456.write(m5979(interfaceC2120.getOpcode()));
            this.f6456.write(m5984(interfaceC2120.getRegisterA(), interfaceC2120.getRegisterB()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public void m6002(InterfaceC2132 interfaceC2132) {
        try {
            this.f6456.write(m5979(interfaceC2132.getOpcode()));
            this.f6456.write(interfaceC2132.getRegisterA());
            this.f6456.m5907(interfaceC2132.getWideLiteral());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m6003(InterfaceC2122 interfaceC2122) {
        try {
            this.f6456.write(m5979(interfaceC2122.getOpcode()));
            this.f6456.write(interfaceC2122.getVerificationError());
            this.f6456.m5915(m5982(interfaceC2122));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public void m6004(InterfaceC2124 interfaceC2124) {
        try {
            this.f6456.m5913(0);
            this.f6456.m5913(m5979(interfaceC2124.getOpcode()) >> 8);
            AbstractC1447 abstractC1447M5199 = AbstractC1444.m5196(this.f6462).m5199(interfaceC2124.getSwitchElements());
            this.f6456.m5915(abstractC1447M5199.size());
            Iterator<E> it = abstractC1447M5199.iterator();
            while (it.hasNext()) {
                this.f6456.m5906(((InterfaceC2102) it.next()).getKey());
            }
            Iterator<E> it2 = abstractC1447M5199.iterator();
            while (it2.hasNext()) {
                this.f6456.m5906(((InterfaceC2102) it2.next()).getOffset());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m6005(InterfaceC2123 interfaceC2123) {
        try {
            this.f6456.write(m5979(interfaceC2123.getOpcode()));
            this.f6456.write(0);
            this.f6456.m5910(interfaceC2123.getCodeOffset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m6006(InterfaceC2125 interfaceC2125) {
        try {
            this.f6456.write(m5979(interfaceC2125.getOpcode()));
            this.f6456.write(interfaceC2125.getRegisterA());
            this.f6456.m5915(m5982(interfaceC2125));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m6007(InterfaceC2137 interfaceC2137) {
        try {
            this.f6456.write(m5979(interfaceC2137.getOpcode()));
            this.f6456.write(m5984(interfaceC2137.getRegisterG(), interfaceC2137.getRegisterCount()));
            this.f6456.m5915(interfaceC2137.getVtableIndex());
            this.f6456.write(m5984(interfaceC2137.getRegisterC(), interfaceC2137.getRegisterD()));
            this.f6456.write(m5984(interfaceC2137.getRegisterE(), interfaceC2137.getRegisterF()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void m6008(InterfaceC2126 interfaceC2126) {
        try {
            this.f6456.write(m5979(interfaceC2126.getOpcode()));
            this.f6456.write(interfaceC2126.getRegisterA());
            this.f6456.m5910(interfaceC2126.getHatLiteral());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m6009(InterfaceC2127 interfaceC2127) {
        try {
            this.f6456.write(m5979(interfaceC2127.getOpcode()));
            this.f6456.write(interfaceC2127.getRegisterA());
            this.f6456.m5910(interfaceC2127.getHatLiteral());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public void m6010(InterfaceC2140 interfaceC2140) {
        try {
            this.f6456.write(m5979(interfaceC2140.getOpcode()));
            this.f6456.write(0);
            this.f6456.m5906(interfaceC2140.getCodeOffset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m6011(InterfaceC2128 interfaceC2128) {
        try {
            this.f6456.write(m5979(interfaceC2128.getOpcode()));
            this.f6456.write(interfaceC2128.getRegisterA());
            this.f6456.m5910(interfaceC2128.getNarrowLiteral());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m6012(InterfaceC2141 interfaceC2141) {
        try {
            this.f6456.write(m5979(interfaceC2141.getOpcode()));
            this.f6456.write(interfaceC2141.getRegisterA());
            this.f6456.m5906(m5982(interfaceC2141));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m6013(InterfaceC2129 interfaceC2129) {
        try {
            this.f6456.write(m5979(interfaceC2129.getOpcode()));
            this.f6456.write(interfaceC2129.getRegisterA());
            this.f6456.m5910(interfaceC2129.getCodeOffset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public void m6014(InterfaceC2130 interfaceC2130) {
        try {
            this.f6456.write(m5979(interfaceC2130.getOpcode()));
            this.f6456.write(interfaceC2130.getRegisterA());
            this.f6456.write(interfaceC2130.getRegisterB());
            this.f6456.write(interfaceC2130.getNarrowLiteral());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public void m6015(InterfaceC2131 interfaceC2131) {
        try {
            this.f6456.write(m5979(interfaceC2131.getOpcode()));
            this.f6456.write(m5984(interfaceC2131.getRegisterA(), interfaceC2131.getRegisterB()));
            this.f6456.m5915(m5982(interfaceC2131));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public void m6016(InterfaceC2133 interfaceC2133) {
        try {
            this.f6456.write(m5979(interfaceC2133.getOpcode()));
            this.f6456.write(m5984(interfaceC2133.getRegisterA(), interfaceC2133.getRegisterB()));
            this.f6456.m5915(interfaceC2133.getFieldOffset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void m6017(InterfaceC2134 interfaceC2134) {
        try {
            this.f6456.write(m5979(interfaceC2134.getOpcode()));
            this.f6456.write(m5984(interfaceC2134.getRegisterA(), interfaceC2134.getRegisterB()));
            this.f6456.m5910(interfaceC2134.getNarrowLiteral());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void m6018(InterfaceC2136 interfaceC2136) {
        try {
            this.f6456.write(m5979(interfaceC2136.getOpcode()));
            this.f6456.write(m5984(interfaceC2136.getRegisterA(), interfaceC2136.getRegisterB()));
            this.f6456.m5910(interfaceC2136.getCodeOffset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public void m6019(InterfaceC2138 interfaceC2138) {
        try {
            this.f6456.write(m5979(interfaceC2138.getOpcode()));
            this.f6456.write(interfaceC2138.getRegisterA());
            this.f6456.m5915(interfaceC2138.getRegisterB());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void m6020(InterfaceC2139 interfaceC2139) {
        try {
            this.f6456.write(m5979(interfaceC2139.getOpcode()));
            this.f6456.write(interfaceC2139.getRegisterA());
            this.f6456.write(interfaceC2139.getRegisterB());
            this.f6456.write(interfaceC2139.getRegisterC());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
