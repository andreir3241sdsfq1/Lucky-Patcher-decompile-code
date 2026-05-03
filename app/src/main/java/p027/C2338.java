package p027;

import org.jf.dexlib2.analysis.RegisterType;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʼʻ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2338 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final ThreadLocal<char[]> f6622 = new C2339();

    /* JADX INFO: renamed from: ʼʻ.ˎ$ʻ, reason: contains not printable characters */
    class C2339 extends ThreadLocal<char[]> {
        C2339() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[256];
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String m6258(int i, int i2) {
        throw new IllegalArgumentException("bad utf-8 byte " + C2333.m6252(i) + " at offset " + C2333.m6253(i2));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String m6259(byte[] bArr, int i, int i2, int[] iArr) {
        char c;
        ThreadLocal<char[]> threadLocal = f6622;
        char[] cArr = threadLocal.get();
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
            threadLocal.set(cArr);
        }
        int i3 = i;
        int i4 = 0;
        while (i2 > 0) {
            byte b = bArr[i3];
            int i5 = b & 255;
            switch (i5 >> 4) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    if (i5 == 0) {
                        return m6258(i5, i3);
                    }
                    c = (char) i5;
                    i3++;
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    return m6258(i5, i3);
                case 12:
                case 13:
                    int i6 = i3 + 1;
                    byte b2 = bArr[i6];
                    int i7 = b2 & 255;
                    if ((b2 & DerValue.TAG_PRIVATE) != 128) {
                        return m6258(i7, i6);
                    }
                    int i8 = ((b & 31) << 6) | (b2 & 63);
                    if (i8 != 0 && i8 < 128) {
                        return m6258(i7, i6);
                    }
                    c = (char) i8;
                    i3 += 2;
                    break;
                    break;
                case 14:
                    int i9 = i3 + 1;
                    byte b3 = bArr[i9];
                    int i10 = b3 & 255;
                    if ((b3 & DerValue.TAG_PRIVATE) != 128) {
                        return m6258(i10, i9);
                    }
                    int i11 = i3 + 2;
                    byte b4 = bArr[i11];
                    int i12 = b4 & 255;
                    if ((b4 & DerValue.TAG_PRIVATE) != 128) {
                        return m6258(i12, i11);
                    }
                    int i13 = ((b & RegisterType.DOUBLE_HI) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                    if (i13 < 2048) {
                        return m6258(i12, i11);
                    }
                    c = (char) i13;
                    i3 += 3;
                    break;
            }
            cArr[i4] = c;
            i4++;
            i2--;
        }
        if (iArr != null && iArr.length > 0) {
            int i14 = i3 - i;
            iArr[0] = i14;
            iArr[0] = i14;
        }
        return new String(cArr, 0, i4);
    }
}
