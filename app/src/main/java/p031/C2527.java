package p031;

import org.jf.dexlib2.analysis.RegisterType;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʼʿ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2527 implements Cloneable {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static byte[] m6725(long j) {
        return new byte[]{(byte) (255 & j), (byte) ((65280 & j) >> 8), (byte) ((16711680 & j) >> 16), (byte) ((j & 4278190080L) >> 24)};
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static long m6726(byte[] bArr) {
        return m6727(bArr, 0);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static long m6727(byte[] bArr, int i) {
        return (((long) (bArr[i + 3] << DerValue.tag_GeneralizedTime)) & 4278190080L) + ((long) ((bArr[i + 2] << RegisterType.UNINIT_REF) & 16711680)) + ((long) ((bArr[i + 1] << 8) & 65280)) + ((long) (bArr[i] & 255));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m6728(long j, byte[] bArr, int i) {
        bArr[i] = (byte) (255 & j);
        bArr[i + 1] = (byte) ((65280 & j) >> 8);
        bArr[i + 2] = (byte) ((16711680 & j) >> 16);
        bArr[i + 3] = (byte) ((j & 4278190080L) >> 24);
    }
}
