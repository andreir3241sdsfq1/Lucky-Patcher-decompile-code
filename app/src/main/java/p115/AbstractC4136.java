package p115;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: ˏ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4136<K, V> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    AbstractC4136<K, V>.C4138 f11156;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    AbstractC4136<K, V>.C4139 f11157;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    AbstractC4136<K, V>.C4141 f11158;

    /* JADX INFO: renamed from: ˏ.ˆ$ʻ, reason: contains not printable characters */
    final class C4137<T> implements Iterator<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final int f11159;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f11160;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f11161;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f11162 = false;

        C4137(int i) {
            this.f11159 = i;
            this.f11160 = AbstractC4136.this.mo9106();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11161 < this.f11160;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) AbstractC4136.this.mo9104(this.f11161, this.f11159);
            this.f11161++;
            this.f11162 = true;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f11162) {
                throw new IllegalStateException();
            }
            int i = this.f11161 - 1;
            this.f11161 = i;
            this.f11160--;
            this.f11162 = false;
            AbstractC4136.this.mo9110(i);
        }
    }

    /* JADX INFO: renamed from: ˏ.ˆ$ʼ, reason: contains not printable characters */
    final class C4138 implements Set<Map.Entry<K, V>> {
        C4138() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int iMo9106 = AbstractC4136.this.mo9106();
            for (Map.Entry<K, V> entry : collection) {
                AbstractC4136.this.mo9109(entry.getKey(), entry.getValue());
            }
            return iMo9106 != AbstractC4136.this.mo9106();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC4136.this.mo9103();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iMo9107 = AbstractC4136.this.mo9107(entry.getKey());
            if (iMo9107 < 0) {
                return false;
            }
            return C4133.m9122(AbstractC4136.this.mo9104(iMo9107, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC4136.m9147(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iMo9106 = AbstractC4136.this.mo9106() - 1; iMo9106 >= 0; iMo9106--) {
                Object objMo9104 = AbstractC4136.this.mo9104(iMo9106, 0);
                Object objMo91042 = AbstractC4136.this.mo9104(iMo9106, 1);
                iHashCode += (objMo9104 == null ? 0 : objMo9104.hashCode()) ^ (objMo91042 == null ? 0 : objMo91042.hashCode());
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC4136.this.mo9106() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C4140();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC4136.this.mo9106();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: ˏ.ˆ$ʽ, reason: contains not printable characters */
    final class C4139 implements Set<K> {
        C4139() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC4136.this.mo9103();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC4136.this.mo9107(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return AbstractC4136.m9146(AbstractC4136.this.mo9105(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC4136.m9147(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iMo9106 = AbstractC4136.this.mo9106() - 1; iMo9106 >= 0; iMo9106--) {
                Object objMo9104 = AbstractC4136.this.mo9104(iMo9106, 0);
                iHashCode += objMo9104 == null ? 0 : objMo9104.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC4136.this.mo9106() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new C4137(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iMo9107 = AbstractC4136.this.mo9107(obj);
            if (iMo9107 < 0) {
                return false;
            }
            AbstractC4136.this.mo9110(iMo9107);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return AbstractC4136.m9148(AbstractC4136.this.mo9105(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return AbstractC4136.m9149(AbstractC4136.this.mo9105(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC4136.this.mo9106();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return AbstractC4136.this.m9153(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC4136.this.m9154(tArr, 0);
        }
    }

    /* JADX INFO: renamed from: ˏ.ˆ$ʾ, reason: contains not printable characters */
    final class C4140 implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f11166;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f11168 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f11167 = -1;

        C4140() {
            this.f11166 = AbstractC4136.this.mo9106() - 1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f11168) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C4133.m9122(entry.getKey(), AbstractC4136.this.mo9104(this.f11167, 0)) && C4133.m9122(entry.getValue(), AbstractC4136.this.mo9104(this.f11167, 1));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f11168) {
                return (K) AbstractC4136.this.mo9104(this.f11167, 0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f11168) {
                return (V) AbstractC4136.this.mo9104(this.f11167, 1);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11167 < this.f11166;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f11168) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objMo9104 = AbstractC4136.this.mo9104(this.f11167, 0);
            Object objMo91042 = AbstractC4136.this.mo9104(this.f11167, 1);
            return (objMo9104 == null ? 0 : objMo9104.hashCode()) ^ (objMo91042 != null ? objMo91042.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f11168) {
                throw new IllegalStateException();
            }
            AbstractC4136.this.mo9110(this.f11167);
            this.f11167--;
            this.f11166--;
            this.f11168 = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.f11168) {
                return (V) AbstractC4136.this.mo9111(this.f11167, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f11167++;
            this.f11168 = true;
            return this;
        }
    }

    /* JADX INFO: renamed from: ˏ.ˆ$ʿ, reason: contains not printable characters */
    final class C4141 implements Collection<V> {
        C4141() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            AbstractC4136.this.mo9103();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC4136.this.mo9108(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return AbstractC4136.this.mo9106() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C4137(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iMo9108 = AbstractC4136.this.mo9108(obj);
            if (iMo9108 < 0) {
                return false;
            }
            AbstractC4136.this.mo9110(iMo9108);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int iMo9106 = AbstractC4136.this.mo9106();
            int i = 0;
            boolean z = false;
            while (i < iMo9106) {
                if (collection.contains(AbstractC4136.this.mo9104(i, 1))) {
                    AbstractC4136.this.mo9110(i);
                    i--;
                    iMo9106--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int iMo9106 = AbstractC4136.this.mo9106();
            int i = 0;
            boolean z = false;
            while (i < iMo9106) {
                if (!collection.contains(AbstractC4136.this.mo9104(i, 1))) {
                    AbstractC4136.this.mo9110(i);
                    i--;
                    iMo9106--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return AbstractC4136.this.mo9106();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return AbstractC4136.this.m9153(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC4136.this.m9154(tArr, 1);
        }
    }

    AbstractC4136() {
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static <K, V> boolean m9146(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <T> boolean m9147(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static <K, V> boolean m9148(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static <K, V> boolean m9149(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    /* JADX INFO: renamed from: ʻ */
    protected abstract void mo9103();

    /* JADX INFO: renamed from: ʼ */
    protected abstract Object mo9104(int i, int i2);

    /* JADX INFO: renamed from: ʽ */
    protected abstract Map<K, V> mo9105();

    /* JADX INFO: renamed from: ʾ */
    protected abstract int mo9106();

    /* JADX INFO: renamed from: ʿ */
    protected abstract int mo9107(Object obj);

    /* JADX INFO: renamed from: ˆ */
    protected abstract int mo9108(Object obj);

    /* JADX INFO: renamed from: ˈ */
    protected abstract void mo9109(K k, V v);

    /* JADX INFO: renamed from: ˉ */
    protected abstract void mo9110(int i);

    /* JADX INFO: renamed from: ˊ */
    protected abstract V mo9111(int i, V v);

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public Set<Map.Entry<K, V>> m9150() {
        if (this.f11156 == null) {
            this.f11156 = new C4138();
        }
        return this.f11156;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public Set<K> m9151() {
        if (this.f11157 == null) {
            this.f11157 = new C4139();
        }
        return this.f11157;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public Collection<V> m9152() {
        if (this.f11158 == null) {
            this.f11158 = new C4141();
        }
        return this.f11158;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public Object[] m9153(int i) {
        int iMo9106 = mo9106();
        Object[] objArr = new Object[iMo9106];
        for (int i2 = 0; i2 < iMo9106; i2++) {
            objArr[i2] = mo9104(i2, i);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public <T> T[] m9154(T[] tArr, int i) {
        int iMo9106 = mo9106();
        if (tArr.length < iMo9106) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iMo9106));
        }
        for (int i2 = 0; i2 < iMo9106; i2++) {
            tArr[i2] = mo9104(i2, i);
        }
        if (tArr.length > iMo9106) {
            tArr[iMo9106] = null;
        }
        return tArr;
    }
}
