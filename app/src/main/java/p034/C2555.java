package p034;

import java.util.Calendar;

/* JADX INFO: renamed from: ʼˉ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2555 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static long m6884(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        return calendar.getTime().getTime();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static long m6885(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        if (calendar.get(1) < 1980) {
            return 2162688L;
        }
        return (calendar.get(13) >> 1) | ((r5 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m6886(byte[] bArr, int i) {
        return ((((bArr[i + 3] & 255) << 8) | (bArr[i + 2] & 255)) << 16) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m6887(byte[] bArr, int i) {
        return bArr[i] & 255;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static int m6888(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }
}
