package p042;

import org.jf.dexlib2.analysis.RegisterType;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʼٴ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2735 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final byte[] f7654 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final byte[] f7655 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final byte[] f7656 = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, RegisterType.FLOAT, 12, RegisterType.LONG_HI, RegisterType.DOUBLE_LO, RegisterType.DOUBLE_HI, RegisterType.UNINIT_REF, RegisterType.UNINIT_THIS, RegisterType.REFERENCE, 19, DerValue.tag_T61String, 21, DerValue.tag_IA5String, DerValue.tag_UtcTime, DerValue.tag_GeneralizedTime, 25, -9, -9, -9, -9, -9, -9, 26, DerValue.tag_GeneralString, DerValue.tag_UniversalString, 29, DerValue.tag_BMPString, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final byte[] f7657 = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, RegisterType.FLOAT, 12, RegisterType.LONG_HI, RegisterType.DOUBLE_LO, RegisterType.DOUBLE_HI, RegisterType.UNINIT_REF, RegisterType.UNINIT_THIS, RegisterType.REFERENCE, 19, DerValue.tag_T61String, 21, DerValue.tag_IA5String, DerValue.tag_UtcTime, DerValue.tag_GeneralizedTime, 25, -9, -9, -9, -9, 63, -9, 26, DerValue.tag_GeneralString, DerValue.tag_UniversalString, 29, DerValue.tag_BMPString, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static byte[] m7444(String str) throws C2736 {
        byte[] bytes = str.getBytes();
        return m7446(bytes, 0, bytes.length);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static byte[] m7445(byte[] bArr) throws C2736 {
        return m7446(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static byte[] m7446(byte[] bArr, int i, int i2) throws C2736 {
        return m7447(bArr, i, i2, f7656);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static byte[] m7447(byte[] bArr, int i, int i2, byte[] bArr2) throws C2736 {
        byte[] bArr3 = new byte[((i2 * 3) / 4) + 2];
        byte[] bArr4 = new byte[4];
        int i3 = 0;
        int i4 = 0;
        int iM7448 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i5 = i3 + i;
            byte b = (byte) (bArr[i5] & 127);
            byte b2 = bArr2[b];
            if (b2 < -5) {
                throw new C2736("Bad Base64 input character at " + i3 + ": " + ((int) bArr[i5]) + "(decimal)");
            }
            if (b2 >= -1) {
                if (b == 61) {
                    int i6 = i2 - i3;
                    byte b3 = (byte) (bArr[(i2 - 1) + i] & 127);
                    if (i4 == 0 || i4 == 1) {
                        throw new C2736("invalid padding byte '=' at byte offset " + i3);
                    }
                    if ((i4 == 3 && i6 > 2) || (i4 == 4 && i6 > 1)) {
                        throw new C2736("padding byte '=' falsely signals end of encoded value at offset " + i3);
                    }
                    if (b3 != 61 && b3 != 10) {
                        throw new C2736("encoded value has invalid trailing byte");
                    }
                } else {
                    int i7 = i4 + 1;
                    bArr4[i4] = b;
                    if (i7 == 4) {
                        iM7448 += m7448(bArr4, 0, bArr3, iM7448, bArr2);
                        i4 = 0;
                    } else {
                        i4 = i7;
                    }
                }
            }
            i3++;
        }
        if (i4 != 0) {
            if (i4 == 1) {
                throw new C2736("single trailing character at offset " + (i2 - 1));
            }
            bArr4[i4] = 61;
            iM7448 += m7448(bArr4, 0, bArr3, iM7448, bArr2);
        }
        byte[] bArr5 = new byte[iM7448];
        System.arraycopy(bArr3, 0, bArr5, 0, iM7448);
        return bArr5;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static int m7448(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3) {
        byte b = bArr[i + 2];
        if (b == 61) {
            bArr2[i2] = (byte) ((((bArr3[bArr[i + 1]] << DerValue.tag_GeneralizedTime) >>> 12) | ((bArr3[bArr[i]] << DerValue.tag_GeneralizedTime) >>> 6)) >>> 16);
            return 1;
        }
        byte b2 = bArr[i + 3];
        if (b2 == 61) {
            int i3 = ((bArr3[bArr[i + 1]] << DerValue.tag_GeneralizedTime) >>> 12) | ((bArr3[bArr[i]] << DerValue.tag_GeneralizedTime) >>> 6) | ((bArr3[b] << DerValue.tag_GeneralizedTime) >>> 18);
            bArr2[i2] = (byte) (i3 >>> 16);
            bArr2[i2 + 1] = (byte) (i3 >>> 8);
            return 2;
        }
        int i4 = ((bArr3[bArr[i + 1]] << DerValue.tag_GeneralizedTime) >>> 12) | ((bArr3[bArr[i]] << DerValue.tag_GeneralizedTime) >>> 6) | ((bArr3[b] << DerValue.tag_GeneralizedTime) >>> 18) | ((bArr3[b2] << DerValue.tag_GeneralizedTime) >>> 24);
        bArr2[i2] = (byte) (i4 >> 16);
        bArr2[i2 + 1] = (byte) (i4 >> 8);
        bArr2[i2 + 2] = (byte) i4;
        return 3;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static String m7449(byte[] bArr) {
        return m7450(bArr, 0, bArr.length, f7654, true);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static String m7450(byte[] bArr, int i, int i2, byte[] bArr2, boolean z) {
        byte[] bArrM7451 = m7451(bArr, i, i2, bArr2, Integer.MAX_VALUE);
        int length = bArrM7451.length;
        while (!z && length > 0 && bArrM7451[length - 1] == 61) {
            length--;
        }
        return new String(bArrM7451, 0, length);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static byte[] m7451(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = ((i2 + 2) / 3) * 4;
        byte[] bArr3 = new byte[i4 + (i4 / i3)];
        int i5 = i2 - 2;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < i5) {
            int i9 = ((bArr[i6 + i] << DerValue.tag_GeneralizedTime) >>> 8) | ((bArr[(i6 + 1) + i] << DerValue.tag_GeneralizedTime) >>> 16) | ((bArr[(i6 + 2) + i] << DerValue.tag_GeneralizedTime) >>> 24);
            bArr3[i7] = bArr2[i9 >>> 18];
            int i10 = i7 + 1;
            bArr3[i10] = bArr2[(i9 >>> 12) & 63];
            bArr3[i7 + 2] = bArr2[(i9 >>> 6) & 63];
            bArr3[i7 + 3] = bArr2[i9 & 63];
            i8 += 4;
            if (i8 == i3) {
                bArr3[i7 + 4] = 10;
                i7 = i10;
                i8 = 0;
            }
            i6 += 3;
            i7 += 4;
        }
        if (i6 < i2) {
            m7452(bArr, i6 + i, i2 - i6, bArr3, i7, bArr2);
            if (i8 + 4 == i3) {
                bArr3[i7 + 4] = 10;
            }
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static byte[] m7452(byte[] bArr, int i, int i2, byte[] bArr2, int i3, byte[] bArr3) {
        int i4 = (i2 > 0 ? (bArr[i] << DerValue.tag_GeneralizedTime) >>> 8 : 0) | (i2 > 1 ? (bArr[i + 1] << DerValue.tag_GeneralizedTime) >>> 16 : 0) | (i2 > 2 ? (bArr[i + 2] << DerValue.tag_GeneralizedTime) >>> 24 : 0);
        if (i2 == 1) {
            bArr2[i3] = bArr3[i4 >>> 18];
            bArr2[i3 + 1] = bArr3[(i4 >>> 12) & 63];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
            return bArr2;
        }
        if (i2 == 2) {
            bArr2[i3] = bArr3[i4 >>> 18];
            bArr2[i3 + 1] = bArr3[(i4 >>> 12) & 63];
            bArr2[i3 + 2] = bArr3[(i4 >>> 6) & 63];
            bArr2[i3 + 3] = 61;
            return bArr2;
        }
        if (i2 != 3) {
            return bArr2;
        }
        bArr2[i3] = bArr3[i4 >>> 18];
        bArr2[i3 + 1] = bArr3[(i4 >>> 12) & 63];
        bArr2[i3 + 2] = bArr3[(i4 >>> 6) & 63];
        bArr2[i3 + 3] = bArr3[i4 & 63];
        return bArr2;
    }
}
