package p115;

/* JADX INFO: renamed from: ˏ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4134<E> implements Cloneable {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final Object f11143 = new Object();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f11144;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long[] f11145;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Object[] f11146;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f11147;

    public C4134() {
        this(10);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m9126() {
        int i = this.f11147;
        long[] jArr = this.f11145;
        Object[] objArr = this.f11146;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f11143) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f11144 = false;
        this.f11147 = i2;
    }

    public String toString() {
        if (m9137() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11147 * 28);
        sb.append('{');
        for (int i = 0; i < this.f11147; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m9133(i));
            sb.append('=');
            E eM9138 = m9138(i);
            if (eM9138 != this) {
                sb.append(eM9138);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9127(long j, E e) {
        int i = this.f11147;
        if (i != 0 && j <= this.f11145[i - 1]) {
            m9134(j, e);
            return;
        }
        if (this.f11144 && i >= this.f11145.length) {
            m9126();
        }
        int i2 = this.f11147;
        if (i2 >= this.f11145.length) {
            int iM9125 = C4133.m9125(i2 + 1);
            long[] jArr = new long[iM9125];
            Object[] objArr = new Object[iM9125];
            long[] jArr2 = this.f11145;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f11146;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f11145 = jArr;
            this.f11146 = objArr;
        }
        this.f11145[i2] = j;
        this.f11146[i2] = e;
        this.f11147 = i2 + 1;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m9128() {
        int i = this.f11147;
        Object[] objArr = this.f11146;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f11147 = 0;
        this.f11144 = false;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4134<E> clone() {
        try {
            C4134<E> c4134 = (C4134) super.clone();
            c4134.f11145 = (long[]) this.f11145.clone();
            c4134.f11146 = (Object[]) this.f11146.clone();
            return c4134;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public E m9130(long j) {
        return m9131(j, null);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public E m9131(long j, E e) {
        E e2;
        int iM9121 = C4133.m9121(this.f11145, this.f11147, j);
        return (iM9121 < 0 || (e2 = (E) this.f11146[iM9121]) == f11143) ? e : e2;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m9132(long j) {
        if (this.f11144) {
            m9126();
        }
        return C4133.m9121(this.f11145, this.f11147, j);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public long m9133(int i) {
        if (this.f11144) {
            m9126();
        }
        return this.f11145[i];
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m9134(long j, E e) {
        int iM9121 = C4133.m9121(this.f11145, this.f11147, j);
        if (iM9121 >= 0) {
            this.f11146[iM9121] = e;
            return;
        }
        int iM91212 = iM9121 ^ (-1);
        int i = this.f11147;
        if (iM91212 < i) {
            Object[] objArr = this.f11146;
            if (objArr[iM91212] == f11143) {
                this.f11145[iM91212] = j;
                objArr[iM91212] = e;
                return;
            }
        }
        if (this.f11144 && i >= this.f11145.length) {
            m9126();
            iM91212 = C4133.m9121(this.f11145, this.f11147, j) ^ (-1);
        }
        int i2 = this.f11147;
        if (i2 >= this.f11145.length) {
            int iM9125 = C4133.m9125(i2 + 1);
            long[] jArr = new long[iM9125];
            Object[] objArr2 = new Object[iM9125];
            long[] jArr2 = this.f11145;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f11146;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f11145 = jArr;
            this.f11146 = objArr2;
        }
        int i3 = this.f11147;
        if (i3 - iM91212 != 0) {
            long[] jArr3 = this.f11145;
            int i4 = iM91212 + 1;
            System.arraycopy(jArr3, iM91212, jArr3, i4, i3 - iM91212);
            Object[] objArr4 = this.f11146;
            System.arraycopy(objArr4, iM91212, objArr4, i4, this.f11147 - iM91212);
        }
        this.f11145[iM91212] = j;
        this.f11146[iM91212] = e;
        this.f11147++;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m9135(long j) {
        int iM9121 = C4133.m9121(this.f11145, this.f11147, j);
        if (iM9121 >= 0) {
            Object[] objArr = this.f11146;
            Object obj = objArr[iM9121];
            Object obj2 = f11143;
            if (obj != obj2) {
                objArr[iM9121] = obj2;
                this.f11144 = true;
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m9136(int i) {
        Object[] objArr = this.f11146;
        Object obj = objArr[i];
        Object obj2 = f11143;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f11144 = true;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int m9137() {
        if (this.f11144) {
            m9126();
        }
        return this.f11147;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public E m9138(int i) {
        if (this.f11144) {
            m9126();
        }
        return (E) this.f11146[i];
    }

    public C4134(int i) {
        this.f11144 = false;
        if (i == 0) {
            this.f11145 = C4133.f11141;
            this.f11146 = C4133.f11142;
        } else {
            int iM9125 = C4133.m9125(i);
            this.f11145 = new long[iM9125];
            this.f11146 = new Object[iM9125];
        }
    }
}
