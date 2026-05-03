package p096;

import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: renamed from: ʾᴵ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3917 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m8601(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new ArithmeticException("unsigned integer overflow");
        }
        return (int) j;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static long m8602(int i) {
        return ((long) i) & InternalZipConstants.ZIP_64_LIMIT;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static short m8603(byte b) {
        return (short) (b & 255);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static byte m8604(short s) {
        return (byte) s;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static int m8605(long j) {
        return (int) j;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static short m8606(int i) {
        return (short) i;
    }
}
