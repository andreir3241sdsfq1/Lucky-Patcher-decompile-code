package p135;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: ⁱ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C4404 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int[] m9832(int[] iArr, int i, int i2) {
        if (i + 1 > iArr.length) {
            int[] iArr2 = new int[m9834(i)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr = iArr2;
        }
        iArr[i] = i2;
        return iArr;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T> T[] m9833(T[] tArr, int i, T t) {
        if (i + 1 > tArr.length) {
            Object[] objArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), m9834(i));
            System.arraycopy(tArr, 0, objArr, 0, i);
            tArr = (T[]) objArr;
        }
        tArr[i] = t;
        return tArr;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m9834(int i) {
        if (i <= 4) {
            return 8;
        }
        return i * 2;
    }
}
