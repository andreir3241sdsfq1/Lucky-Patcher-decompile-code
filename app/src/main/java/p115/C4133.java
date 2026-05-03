package p115;

/* JADX INFO: renamed from: ˏ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4133 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static final int[] f11140 = new int[0];

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static final long[] f11141 = new long[0];

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static final Object[] f11142 = new Object[0];

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static int m9120(int[] iArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return i4 ^ (-1);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static int m9121(long[] jArr, int i, long j) {
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return i3 ^ (-1);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean m9122(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m9123(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            int i3 = (1 << i2) - 12;
            if (i <= i3) {
                return i3;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static int m9124(int i) {
        return m9123(i * 4) / 4;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static int m9125(int i) {
        return m9123(i * 8) / 8;
    }
}
