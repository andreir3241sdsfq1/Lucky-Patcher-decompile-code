package p115;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ˏ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4131<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final int[] f11129 = new int[0];

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static final Object[] f11130 = new Object[0];

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static Object[] f11131;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static int f11132;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Object[] f11133;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f11134;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int[] f11135;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Object[] f11136;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f11137;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private AbstractC4136<E, E> f11138;

    /* JADX INFO: renamed from: ˏ.ʼ$ʻ, reason: contains not printable characters */
    class C4132 extends AbstractC4136<E, E> {
        C4132() {
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʻ */
        protected void mo9103() {
            C4131.this.clear();
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʼ */
        protected Object mo9104(int i, int i2) {
            return C4131.this.f11136[i];
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʽ */
        protected Map<E, E> mo9105() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʾ */
        protected int mo9106() {
            return C4131.this.f11137;
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʿ */
        protected int mo9107(Object obj) {
            return C4131.this.indexOf(obj);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˆ */
        protected int mo9108(Object obj) {
            return C4131.this.indexOf(obj);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˈ */
        protected void mo9109(E e, E e2) {
            C4131.this.add(e);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˉ */
        protected void mo9110(int i) {
            C4131.this.m9118(i);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˊ */
        protected E mo9111(int i, E e) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public C4131() {
        this(0);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m9112(int i) {
        if (i == 8) {
            synchronized (C4131.class) {
                try {
                    Object[] objArr = f11133;
                    if (objArr != null) {
                        this.f11136 = objArr;
                        f11133 = (Object[]) objArr[0];
                        this.f11135 = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f11134--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (C4131.class) {
                try {
                    Object[] objArr2 = f11131;
                    if (objArr2 != null) {
                        this.f11136 = objArr2;
                        f11131 = (Object[]) objArr2[0];
                        this.f11135 = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f11132--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f11135 = new int[i];
        this.f11136 = new Object[i];
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m9113(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C4131.class) {
                try {
                    if (f11134 < 10) {
                        objArr[0] = f11133;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        f11133 = objArr;
                        f11134++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C4131.class) {
                try {
                    if (f11132 < 10) {
                        objArr[0] = f11131;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f11131 = objArr;
                        f11132++;
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private AbstractC4136<E, E> m9114() {
        if (this.f11138 == null) {
            this.f11138 = new C4132();
        }
        return this.f11138;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int m9115(Object obj, int i) {
        int i2 = this.f11137;
        if (i2 == 0) {
            return -1;
        }
        int iM9120 = C4133.m9120(this.f11135, i2, i);
        if (iM9120 < 0 || obj.equals(this.f11136[iM9120])) {
            return iM9120;
        }
        int i3 = iM9120 + 1;
        while (i3 < i2 && this.f11135[i3] == i) {
            if (obj.equals(this.f11136[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM9120 - 1; i4 >= 0 && this.f11135[i4] == i; i4--) {
            if (obj.equals(this.f11136[i4])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int m9116() {
        int i = this.f11137;
        if (i == 0) {
            return -1;
        }
        int iM9120 = C4133.m9120(this.f11135, i, 0);
        if (iM9120 < 0 || this.f11136[iM9120] == null) {
            return iM9120;
        }
        int i2 = iM9120 + 1;
        while (i2 < i && this.f11135[i2] == 0) {
            if (this.f11136[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM9120 - 1; i3 >= 0 && this.f11135[i3] == 0; i3--) {
            if (this.f11136[i3] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iM9115;
        if (e == null) {
            iM9115 = m9116();
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iM9115 = m9115(e, iHashCode);
        }
        if (iM9115 >= 0) {
            return false;
        }
        int i2 = iM9115 ^ (-1);
        int i3 = this.f11137;
        int[] iArr = this.f11135;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.f11136;
            m9112(i4);
            int[] iArr2 = this.f11135;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f11136, 0, objArr.length);
            }
            m9113(iArr, objArr, this.f11137);
        }
        int i5 = this.f11137;
        if (i2 < i5) {
            int[] iArr3 = this.f11135;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.f11136;
            System.arraycopy(objArr2, i2, objArr2, i6, this.f11137 - i2);
        }
        this.f11135[i2] = i;
        this.f11136[i2] = e;
        this.f11137++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        m9117(this.f11137 + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f11137;
        if (i != 0) {
            m9113(this.f11135, this.f11136, i);
            this.f11135 = f11129;
            this.f11136 = f11130;
            this.f11137 = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f11137; i++) {
                try {
                    if (!set.contains(m9119(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f11135;
        int i = this.f11137;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public int indexOf(Object obj) {
        return obj == null ? m9116() : m9115(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f11137 <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m9114().m9151().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        m9118(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.f11137 - 1; i >= 0; i--) {
            if (!collection.contains(this.f11136[i])) {
                m9118(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f11137;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f11137;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f11136, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11137 * 14);
        sb.append('{');
        for (int i = 0; i < this.f11137; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eM9119 = m9119(i);
            if (eM9119 != this) {
                sb.append(eM9119);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m9117(int i) {
        int[] iArr = this.f11135;
        if (iArr.length < i) {
            Object[] objArr = this.f11136;
            m9112(i);
            int i2 = this.f11137;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f11135, 0, i2);
                System.arraycopy(objArr, 0, this.f11136, 0, this.f11137);
            }
            m9113(iArr, objArr, this.f11137);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public E m9118(int i) {
        Object[] objArr = this.f11136;
        E e = (E) objArr[i];
        int i2 = this.f11137;
        if (i2 <= 1) {
            m9113(this.f11135, objArr, i2);
            this.f11135 = f11129;
            this.f11136 = f11130;
            this.f11137 = 0;
        } else {
            int[] iArr = this.f11135;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i3 = i2 - 1;
                this.f11137 = i3;
                if (i < i3) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, iArr, i, i3 - i);
                    Object[] objArr2 = this.f11136;
                    System.arraycopy(objArr2, i4, objArr2, i, this.f11137 - i);
                }
                this.f11136[this.f11137] = null;
            } else {
                m9112(i2 > 8 ? i2 + (i2 >> 1) : 8);
                this.f11137--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f11135, 0, i);
                    System.arraycopy(objArr, 0, this.f11136, 0, i);
                }
                int i5 = this.f11137;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, this.f11135, i, i5 - i);
                    System.arraycopy(objArr, i6, this.f11136, i, this.f11137 - i);
                }
            }
        }
        return e;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public E m9119(int i) {
        return (E) this.f11136[i];
    }

    public C4131(int i) {
        if (i == 0) {
            this.f11135 = f11129;
            this.f11136 = f11130;
        } else {
            m9112(i);
        }
        this.f11137 = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f11137) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f11137));
        }
        System.arraycopy(this.f11136, 0, tArr, 0, this.f11137);
        int length = tArr.length;
        int i = this.f11137;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }
}
