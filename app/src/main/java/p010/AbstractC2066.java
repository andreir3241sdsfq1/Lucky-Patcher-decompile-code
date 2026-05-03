package p010;

import p005.C1974;
import p016.InterfaceC2158;
import p020.C2187;
import p020.C2188;
import p020.C2189;
import p020.C2190;
import p020.C2191;
import p020.C2192;
import p020.C2193;
import p020.C2194;
import p020.C2195;
import p021.C2207;
import p027.C2332;

/* JADX INFO: renamed from: ʻˋ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2066 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC2158 m5824(C1974 c1974) {
        int iM5690 = c1974.m5690();
        try {
            int iM5705 = c1974.m5705();
            int i = iM5705 & 31;
            int i2 = iM5705 >>> 5;
            if (i == 0) {
                C2207.m5873(i2, 0);
                return new C2188((byte) c1974.m5695());
            }
            if (i == 6) {
                C2207.m5873(i2, 7);
                return new C2193(c1974.m5698(i2 + 1));
            }
            if (i == 2) {
                C2207.m5873(i2, 1);
                return new C2195((short) c1974.m5697(i2 + 1));
            }
            if (i == 3) {
                C2207.m5873(i2, 1);
                return new C2189((char) c1974.m5701(i2 + 1));
            }
            if (i == 4) {
                C2207.m5873(i2, 3);
                return new C2192(c1974.m5697(i2 + 1));
            }
            if (i == 16) {
                C2207.m5873(i2, 3);
                return new C2191(Float.intBitsToFloat(c1974.m5699(i2 + 1)));
            }
            if (i == 17) {
                C2207.m5873(i2, 7);
                return new C2190(Double.longBitsToDouble(c1974.m5700(i2 + 1)));
            }
            switch (i) {
                case 23:
                    C2207.m5873(i2, 3);
                    return new C2070(c1974, i2);
                case 24:
                    C2207.m5873(i2, 3);
                    return new C2071(c1974, i2);
                case 25:
                    C2207.m5873(i2, 3);
                    return new C2068(c1974, i2);
                case 26:
                    C2207.m5873(i2, 3);
                    return new C2069(c1974, i2);
                case 27:
                    C2207.m5873(i2, 3);
                    return new C2067(c1974, i2);
                case 28:
                    C2207.m5873(i2, 0);
                    return new C2064(c1974);
                case 29:
                    C2207.m5873(i2, 0);
                    return new C2062(c1974);
                case 30:
                    C2207.m5873(i2, 0);
                    return C2194.f6394;
                case 31:
                    C2207.m5873(i2, 1);
                    return C2187.m5846(i2 == 1);
                default:
                    throw new C2332("Invalid encoded_value type: 0x%x", Integer.valueOf(i));
            }
        } catch (Exception e) {
            throw C2332.m6250(e, "Error while reading encoded value at offset 0x%x", Integer.valueOf(iM5690));
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m5825(C1974 c1974) {
        int iM5690 = c1974.m5690();
        try {
            int iM5705 = c1974.m5705();
            int i = iM5705 & 31;
            if (i == 0) {
                c1974.m5707();
                return;
            }
            if (i != 6 && i != 2 && i != 3 && i != 4 && i != 16 && i != 17) {
                switch (i) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                        break;
                    case 28:
                        C2064.m5822(c1974);
                        return;
                    case 29:
                        C2062.m5819(c1974);
                        return;
                    case 30:
                    case 31:
                        return;
                    default:
                        throw new C2332("Invalid encoded_value type: 0x%x", Integer.valueOf(i));
                }
            }
            c1974.m5691((iM5705 >>> 5) + 1);
        } catch (Exception e) {
            throw C2332.m6250(e, "Error while skipping encoded value at offset 0x%x", Integer.valueOf(iM5690));
        }
    }
}
