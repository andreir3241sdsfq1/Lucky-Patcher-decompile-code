package p115;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: ˏ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4142<K, V> {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static Object[] f11171;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static int f11172;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static Object[] f11173;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static int f11174;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int[] f11175;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Object[] f11176;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f11177;

    public C4142() {
        this.f11175 = C4133.f11140;
        this.f11176 = C4133.f11142;
        this.f11177 = 0;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m9157(int i) {
        if (i == 8) {
            synchronized (C4142.class) {
                try {
                    Object[] objArr = f11173;
                    if (objArr != null) {
                        this.f11176 = objArr;
                        f11173 = (Object[]) objArr[0];
                        this.f11175 = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f11174--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (C4142.class) {
                try {
                    Object[] objArr2 = f11171;
                    if (objArr2 != null) {
                        this.f11176 = objArr2;
                        f11171 = (Object[]) objArr2[0];
                        this.f11175 = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f11172--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f11175 = new int[i];
        this.f11176 = new Object[i << 1];
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int m9158(int[] iArr, int i, int i2) {
        try {
            return C4133.m9120(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static void m9159(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C4142.class) {
                try {
                    if (f11174 < 10) {
                        objArr[0] = f11173;
                        objArr[1] = iArr;
                        for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        f11173 = objArr;
                        f11174++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C4142.class) {
                try {
                    if (f11172 < 10) {
                        objArr[0] = f11171;
                        objArr[1] = iArr;
                        for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f11171 = objArr;
                        f11172++;
                    }
                } finally {
                }
            }
        }
    }

    public void clear() {
        int i = this.f11177;
        if (i > 0) {
            int[] iArr = this.f11175;
            Object[] objArr = this.f11176;
            this.f11175 = C4133.f11140;
            this.f11176 = C4133.f11142;
            this.f11177 = 0;
            m9159(iArr, objArr, i);
        }
        if (this.f11177 > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m9162(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m9164(obj) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4142) {
            C4142 c4142 = (C4142) obj;
            if (size() != c4142.size()) {
                return false;
            }
            for (int i = 0; i < this.f11177; i++) {
                try {
                    K kM9165 = m9165(i);
                    V vM9169 = m9169(i);
                    Object obj2 = c4142.get(kM9165);
                    if (vM9169 == null) {
                        if (obj2 != null || !c4142.containsKey(kM9165)) {
                            return false;
                        }
                    } else if (!vM9169.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f11177; i2++) {
                try {
                    K kM91652 = m9165(i2);
                    V vM91692 = m9169(i2);
                    Object obj3 = map.get(kM91652);
                    if (vM91692 == null) {
                        if (obj3 != null || !map.containsKey(kM91652)) {
                            return false;
                        }
                    } else if (!vM91692.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int iM9162 = m9162(obj);
        return iM9162 >= 0 ? (V) this.f11176[(iM9162 << 1) + 1] : v;
    }

    public int hashCode() {
        int[] iArr = this.f11175;
        Object[] objArr = this.f11176;
        int i = this.f11177;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.f11177 <= 0;
    }

    public V put(K k, V v) {
        int i;
        int iM9161;
        int i2 = this.f11177;
        if (k == null) {
            iM9161 = m9163();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iM9161 = m9161(k, iHashCode);
        }
        if (iM9161 >= 0) {
            int i3 = (iM9161 << 1) + 1;
            Object[] objArr = this.f11176;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = iM9161 ^ (-1);
        int[] iArr = this.f11175;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            Object[] objArr2 = this.f11176;
            m9157(i5);
            if (i2 != this.f11177) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f11175;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f11176, 0, objArr2.length);
            }
            m9159(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.f11175;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.f11176;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.f11177 - i4) << 1);
        }
        int i7 = this.f11177;
        if (i2 == i7) {
            int[] iArr4 = this.f11175;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.f11176;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.f11177 = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    public V remove(Object obj) {
        int iM9162 = m9162(obj);
        if (iM9162 >= 0) {
            return m9167(iM9162);
        }
        return null;
    }

    public V replace(K k, V v) {
        int iM9162 = m9162(k);
        if (iM9162 >= 0) {
            return m9168(iM9162, v);
        }
        return null;
    }

    public int size() {
        return this.f11177;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11177 * 28);
        sb.append('{');
        for (int i = 0; i < this.f11177; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K kM9165 = m9165(i);
            if (kM9165 != this) {
                sb.append(kM9165);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vM9169 = m9169(i);
            if (vM9169 != this) {
                sb.append(vM9169);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m9160(int i) {
        int i2 = this.f11177;
        int[] iArr = this.f11175;
        if (iArr.length < i) {
            Object[] objArr = this.f11176;
            m9157(i);
            if (this.f11177 > 0) {
                System.arraycopy(iArr, 0, this.f11175, 0, i2);
                System.arraycopy(objArr, 0, this.f11176, 0, i2 << 1);
            }
            m9159(iArr, objArr, i2);
        }
        if (this.f11177 != i2) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int m9161(Object obj, int i) {
        int i2 = this.f11177;
        if (i2 == 0) {
            return -1;
        }
        int iM9158 = m9158(this.f11175, i2, i);
        if (iM9158 < 0 || obj.equals(this.f11176[iM9158 << 1])) {
            return iM9158;
        }
        int i3 = iM9158 + 1;
        while (i3 < i2 && this.f11175[i3] == i) {
            if (obj.equals(this.f11176[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM9158 - 1; i4 >= 0 && this.f11175[i4] == i; i4--) {
            if (obj.equals(this.f11176[i4 << 1])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m9162(Object obj) {
        return obj == null ? m9163() : m9161(obj, obj.hashCode());
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int m9163() {
        int i = this.f11177;
        if (i == 0) {
            return -1;
        }
        int iM9158 = m9158(this.f11175, i, 0);
        if (iM9158 < 0 || this.f11176[iM9158 << 1] == null) {
            return iM9158;
        }
        int i2 = iM9158 + 1;
        while (i2 < i && this.f11175[i2] == 0) {
            if (this.f11176[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM9158 - 1; i3 >= 0 && this.f11175[i3] == 0; i3--) {
            if (this.f11176[i3 << 1] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    int m9164(Object obj) {
        int i = this.f11177 * 2;
        Object[] objArr = this.f11176;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public K m9165(int i) {
        return (K) this.f11176[i << 1];
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m9166(C4142<? extends K, ? extends V> c4142) {
        int i = c4142.f11177;
        m9160(this.f11177 + i);
        if (this.f11177 != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(c4142.m9165(i2), c4142.m9169(i2));
            }
        } else if (i > 0) {
            System.arraycopy(c4142.f11175, 0, this.f11175, 0, i);
            System.arraycopy(c4142.f11176, 0, this.f11176, 0, i << 1);
            this.f11177 = i;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public V m9167(int i) {
        Object[] objArr = this.f11176;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f11177;
        int i4 = 0;
        if (i3 <= 1) {
            m9159(this.f11175, objArr, i3);
            this.f11175 = C4133.f11140;
            this.f11176 = C4133.f11142;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f11175;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr, i6, iArr, i, i7);
                    Object[] objArr2 = this.f11176;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i2, i7 << 1);
                }
                Object[] objArr3 = this.f11176;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                m9157(i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i3 != this.f11177) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f11175, 0, i);
                    System.arraycopy(objArr, 0, this.f11176, 0, i2);
                }
                if (i < i5) {
                    int i9 = i + 1;
                    int i10 = i5 - i;
                    System.arraycopy(iArr, i9, this.f11175, i, i10);
                    System.arraycopy(objArr, i9 << 1, this.f11176, i2, i10 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 != this.f11177) {
            throw new ConcurrentModificationException();
        }
        this.f11177 = i4;
        return v;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public V m9168(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f11176;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public V m9169(int i) {
        return (V) this.f11176[(i << 1) + 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iM9162 = m9162(obj);
        if (iM9162 < 0) {
            return false;
        }
        V vM9169 = m9169(iM9162);
        if (obj2 != vM9169 && (obj2 == null || !obj2.equals(vM9169))) {
            return false;
        }
        m9167(iM9162);
        return true;
    }

    public boolean replace(K k, V v, V v2) {
        int iM9162 = m9162(k);
        if (iM9162 < 0) {
            return false;
        }
        V vM9169 = m9169(iM9162);
        if (vM9169 != v && (v == null || !v.equals(vM9169))) {
            return false;
        }
        m9168(iM9162, v2);
        return true;
    }

    public C4142(int i) {
        if (i == 0) {
            this.f11175 = C4133.f11140;
            this.f11176 = C4133.f11142;
        } else {
            m9157(i);
        }
        this.f11177 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4142(C4142<K, V> c4142) {
        this();
        if (c4142 != 0) {
            m9166(c4142);
        }
    }
}
