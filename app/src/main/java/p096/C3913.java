package p096;

import java.nio.ByteBuffer;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: renamed from: ʾᴵ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3913 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m8581(ByteBuffer byteBuffer, int i) {
        byteBuffer.position(i);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m8582(ByteBuffer byteBuffer, long j) {
        m8581(byteBuffer, C3917.m8601(j));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static byte[] m8583(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String m8584(ByteBuffer byteBuffer, int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(byteBuffer.getChar());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static short m8585(ByteBuffer byteBuffer) {
        return (short) (byteBuffer.get() & 255);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static long m8586(ByteBuffer byteBuffer) {
        return ((long) byteBuffer.getInt()) & InternalZipConstants.ZIP_64_LIMIT;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static int m8587(ByteBuffer byteBuffer) {
        return byteBuffer.getShort() & 65535;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static String m8588(ByteBuffer byteBuffer, int i) {
        StringBuilder sb = new StringBuilder(i);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            char c = byteBuffer.getChar();
            if (c == 0) {
                m8589(byteBuffer, ((i - i2) - 1) * 2);
                break;
            }
            sb.append(c);
            i2++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m8589(ByteBuffer byteBuffer, int i) {
        m8581(byteBuffer, byteBuffer.position() + i);
    }
}
