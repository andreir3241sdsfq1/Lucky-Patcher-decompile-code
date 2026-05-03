package p115;

/* JADX INFO: renamed from: ˏ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4143<E> implements Cloneable {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final Object f11178 = new Object();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f11179;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int[] f11180;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Object[] f11181;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f11182;

    public C4143() {
        this(10);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m9170() {
        int i = this.f11182;
        int[] iArr = this.f11180;
        Object[] objArr = this.f11181;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f11178) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f11179 = false;
        this.f11182 = i2;
    }

    public String toString() {
        if (m9179() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11182 * 28);
        sb.append('{');
        for (int i = 0; i < this.f11182; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m9177(i));
            sb.append('=');
            E eM9180 = m9180(i);
            if (eM9180 != this) {
                sb.append(eM9180);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9171(int i, E e) {
        int i2 = this.f11182;
        if (i2 != 0 && i <= this.f11180[i2 - 1]) {
            m9178(i, e);
            return;
        }
        if (this.f11179 && i2 >= this.f11180.length) {
            m9170();
        }
        int i3 = this.f11182;
        if (i3 >= this.f11180.length) {
            int iM9124 = C4133.m9124(i3 + 1);
            int[] iArr = new int[iM9124];
            Object[] objArr = new Object[iM9124];
            int[] iArr2 = this.f11180;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f11181;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f11180 = iArr;
            this.f11181 = objArr;
        }
        this.f11180[i3] = i;
        this.f11181[i3] = e;
        this.f11182 = i3 + 1;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m9172() {
        int i = this.f11182;
        Object[] objArr = this.f11181;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f11182 = 0;
        this.f11179 = false;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4143<E> clone() {
        try {
            C4143<E> c4143 = (C4143) super.clone();
            c4143.f11180 = (int[]) this.f11180.clone();
            c4143.f11181 = (Object[]) this.f11181.clone();
            return c4143;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public E m9174(int i) {
        return m9175(i, null);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public E m9175(int i, E e) {
        E e2;
        int iM9120 = C4133.m9120(this.f11180, this.f11182, i);
        return (iM9120 < 0 || (e2 = (E) this.f11181[iM9120]) == f11178) ? e : e2;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m9176(E e) {
        if (this.f11179) {
            m9170();
        }
        for (int i = 0; i < this.f11182; i++) {
            if (this.f11181[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m9177(int i) {
        if (this.f11179) {
            m9170();
        }
        return this.f11180[i];
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m9178(int i, E e) {
        int iM9120 = C4133.m9120(this.f11180, this.f11182, i);
        if (iM9120 >= 0) {
            this.f11181[iM9120] = e;
            return;
        }
        int iM91202 = iM9120 ^ (-1);
        int i2 = this.f11182;
        if (iM91202 < i2) {
            Object[] objArr = this.f11181;
            if (objArr[iM91202] == f11178) {
                this.f11180[iM91202] = i;
                objArr[iM91202] = e;
                return;
            }
        }
        if (this.f11179 && i2 >= this.f11180.length) {
            m9170();
            iM91202 = C4133.m9120(this.f11180, this.f11182, i) ^ (-1);
        }
        int i3 = this.f11182;
        if (i3 >= this.f11180.length) {
            int iM9124 = C4133.m9124(i3 + 1);
            int[] iArr = new int[iM9124];
            Object[] objArr2 = new Object[iM9124];
            int[] iArr2 = this.f11180;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f11181;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f11180 = iArr;
            this.f11181 = objArr2;
        }
        int i4 = this.f11182;
        if (i4 - iM91202 != 0) {
            int[] iArr3 = this.f11180;
            int i5 = iM91202 + 1;
            System.arraycopy(iArr3, iM91202, iArr3, i5, i4 - iM91202);
            Object[] objArr4 = this.f11181;
            System.arraycopy(objArr4, iM91202, objArr4, i5, this.f11182 - iM91202);
        }
        this.f11180[iM91202] = i;
        this.f11181[iM91202] = e;
        this.f11182++;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public int m9179() {
        if (this.f11179) {
            m9170();
        }
        return this.f11182;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public E m9180(int i) {
        if (this.f11179) {
            m9170();
        }
        return (E) this.f11181[i];
    }

    public C4143(int i) {
        this.f11179 = false;
        if (i == 0) {
            this.f11180 = C4133.f11140;
            this.f11181 = C4133.f11142;
        } else {
            int iM9124 = C4133.m9124(i);
            this.f11180 = new int[iM9124];
            this.f11181 = new Object[iM9124];
        }
    }
}
