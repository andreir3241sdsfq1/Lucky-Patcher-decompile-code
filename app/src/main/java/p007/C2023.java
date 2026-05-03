package p007;

import p005.C1940;
import p021.C2196;

/* JADX INFO: renamed from: ʻˈ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2023 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final byte[] f6256 = {100, 101, 120, 10, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final int[] f6257 = {35, 36, 37, 38, 39};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m5779(byte[] bArr, int i) {
        return new C1940(bArr).m5682(i + 40);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static byte[] m5780(int i) {
        return i < 24 ? m5781(35) : m5781(37);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static byte[] m5781(int i) {
        byte[] bArr = (byte[]) f6256.clone();
        if (i < 0 || i > 999) {
            throw new IllegalArgumentException("dexVersion must be within [0, 999]");
        }
        for (int i2 = 6; i2 >= 4; i2--) {
            bArr[i2] = (byte) ((i % 10) + 48);
            i /= 10;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m5782(byte[] bArr, int i) {
        if (m5785(bArr, i)) {
            return m5783(bArr, i);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static int m5783(byte[] bArr, int i) {
        return ((bArr[i + 4] - 48) * 100) + ((bArr[i + 5] - 48) * 10) + (bArr[i + 6] - 48);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static boolean m5784(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f6257;
            if (i2 >= iArr.length) {
                try {
                    throw new C2196.C2198(String.format("Dex version %03d is not supported", Integer.valueOf(i)));
                } catch (Throwable th) {
                    th.printStackTrace();
                    return true;
                }
            }
            if (iArr[i2] == i) {
                return true;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static boolean m5785(byte[] bArr, int i) {
        if (bArr.length - i < 8) {
            return false;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                for (int i3 = 4; i3 < 7; i3++) {
                    byte b = bArr[i + i3];
                    if (b < 48 || b > 57) {
                        return false;
                    }
                }
                return bArr[i + 7] == f6256[7];
            }
            if (bArr[i + i2] != f6256[i2]) {
                return false;
            }
            i2++;
        }
    }
}
