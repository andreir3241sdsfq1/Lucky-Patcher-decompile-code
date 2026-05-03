package p083;

/* JADX INFO: renamed from: ʾʿ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C3000 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m8001(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m8002(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }
}
