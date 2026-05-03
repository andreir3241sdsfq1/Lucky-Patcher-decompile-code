package p029;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.List;
import org.jf.dexlib2.Opcode;
import p136.C4414;
import p136.C4415;

/* JADX INFO: renamed from: ʼʽ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2516 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final CharsetDecoder f6729 = Charset.forName("UTF-16LE").newDecoder();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final CharsetDecoder f6730 = Charset.forName("UTF-8").newDecoder();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String[] f6731;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int[] f6732;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int[] f6733;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f6734;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f6735;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f6736;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f6737;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f6738;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f6739;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String m6642(int i, int i2, boolean z, byte[] bArr) {
        try {
            return (z ? f6730 : f6729).decode(ByteBuffer.wrap(bArr, i, i2)).toString();
        } catch (CharacterCodingException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int m6643(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected static byte[] m6644(int i) {
        return (i & 127) == i ? new byte[]{(byte) i} : new byte[]{(byte) ((i >>> 8) | Opcode.VOLATILE_FIELD_ACCESSOR), (byte) (i & 255)};
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static int[] m6645(byte[] bArr, int i) {
        int i2 = bArr[i];
        if ((i2 & Opcode.VOLATILE_FIELD_ACCESSOR) == 0) {
            return new int[]{i2 & 127, 1};
        }
        return new int[]{(bArr[i + 1] & 255) | ((i2 & 127) << 8), 2};
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static C2516 m6646(C4414 c4414) throws IOException {
        int i;
        int iM6643;
        c4414.m9870(1835009, 0);
        C2516 c2516 = new C2516();
        int iM9866 = c4414.m9866();
        c2516.f6738 = iM9866;
        int iM98662 = c4414.m9866();
        int iM98663 = c4414.m9866();
        c2516.f6735 = iM98663;
        int iM98664 = c4414.m9866();
        c2516.f6737 = iM98664;
        int iM98665 = c4414.m9866();
        int iM98666 = c4414.m9866();
        c2516.f6736 = iM98666;
        c2516.f6734 = (iM98664 & 256) != 0;
        int[] iArrM9867 = c4414.m9867(iM98662);
        if (iM98663 != 0) {
            c2516.f6732 = c4414.m9867(iM98663);
        }
        int i2 = (iM98666 == 0 ? iM9866 : iM98666) - iM98665;
        byte[] bArr = new byte[i2];
        c4414.m9865(bArr);
        c2516.f6739 = i2;
        if (iM98666 != 0) {
            int i3 = iM9866 - iM98666;
            c2516.f6733 = c4414.m9867(i3 / 4);
            int i4 = i3 % 4;
            if (i4 >= 1) {
                while (true) {
                    int i5 = i4 - 1;
                    if (i4 <= 0) {
                        break;
                    }
                    c4414.m9864();
                    i4 = i5;
                }
            }
        }
        c2516.f6731 = new String[iArrM9867.length];
        int length = iArrM9867.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = iArrM9867[i6];
            if (c2516.f6734) {
                int i9 = i8 + m6645(bArr, i8)[1];
                int[] iArrM6645 = m6645(bArr, i9);
                i = i9 + iArrM6645[1];
                iM6643 = iArrM6645[0];
            } else {
                iM6643 = m6643(bArr, i8) * 2;
                i = i8 + 2;
            }
            c2516.f6731[i7] = m6642(i, iM6643, c2516.f6734, bArr);
            i6++;
            i7++;
        }
        return c2516;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m6647(String str) {
        if (str == null) {
            return -1;
        }
        for (int i = 0; i < this.f6731.length; i++) {
            if (m6649(i).equals(str)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m6648() {
        return this.f6731.length;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public String m6649(int i) {
        if (i >= 0) {
            return this.f6731[i];
        }
        return null;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m6650(List<String> list) {
        int iM6648 = m6648();
        for (int i = 0; i < iM6648; i++) {
            list.add(m6649(i));
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m6651(String[] strArr, C4415 c4415) throws IOException {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C4415 c44152 = new C4415(byteArrayOutputStream);
        int length = strArr.length;
        int[] iArr = new int[length];
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        C4415 c44153 = new C4415(byteArrayOutputStream2);
        if (this.f6734) {
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = i2;
                String str = strArr[i3];
                byte[] bArrM6644 = m6644(str.toCharArray().length);
                c44153.m9875(bArrM6644);
                int length2 = i2 + bArrM6644.length;
                byte[] bytes = str.getBytes("UTF-8");
                byte[] bArrM66442 = m6644(bytes.length);
                c44153.m9875(bArrM66442);
                int length3 = length2 + bArrM66442.length;
                c44153.m9875(bytes);
                int length4 = length3 + bytes.length;
                c44153.m9873(0);
                i2 = length4 + 1;
            }
        } else {
            int length5 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = length5;
                char[] charArray = strArr[i4].toCharArray();
                c44153.m9879((short) charArray.length);
                for (char c : charArray) {
                    c44153.m9874(c);
                }
                c44153.m9879((short) 0);
                length5 += (charArray.length * 2) + 4;
            }
        }
        int size = byteArrayOutputStream2.size();
        int i5 = size % 4;
        if (i5 != 0) {
            int i6 = 0;
            while (true) {
                i = 4 - i5;
                if (i6 >= i) {
                    break;
                }
                byteArrayOutputStream2.write(0);
                i6++;
            }
            size += i;
        }
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        c44152.m9876(length);
        c44152.m9876(this.f6735);
        c44152.m9876(this.f6737);
        c44152.m9876(((length + this.f6735) * 4) + 28);
        int i7 = size - this.f6739;
        int i8 = this.f6736;
        c44152.m9876(i8 == 0 ? 0 : i8 + (i7 * 4));
        c44152.m9877(iArr);
        if (this.f6735 != 0) {
            for (int i9 : this.f6732) {
                c44152.m9876(i9);
            }
        }
        c44152.m9875(byteArray);
        int[] iArr2 = this.f6733;
        if (iArr2 != null) {
            c44152.m9877(iArr2);
        }
        c4415.m9876(1835009);
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        c44152.m9872();
        c4415.m9876(byteArray2.length + 8);
        c4415.m9875(byteArray2);
    }
}
