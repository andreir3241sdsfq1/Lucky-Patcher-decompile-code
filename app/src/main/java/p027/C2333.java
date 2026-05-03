package p027;

/* JADX INFO: renamed from: ʼʻ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2333 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String m6252(int i) {
        char[] cArr = new char[2];
        for (int i2 = 0; i2 < 2; i2++) {
            cArr[1 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String m6253(int i) {
        char[] cArr = new char[8];
        for (int i2 = 0; i2 < 8; i2++) {
            cArr[7 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }
}
