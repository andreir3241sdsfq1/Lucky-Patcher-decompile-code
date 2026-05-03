package p111;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: ˋ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4106<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C4109<K, V> f11053;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C4109<K, V> f11054;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private WeakHashMap<InterfaceC4112<K, V>, Boolean> f11055 = new WeakHashMap<>();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f11056 = 0;

    /* JADX INFO: renamed from: ˋ.ʼ$ʻ, reason: contains not printable characters */
    static class C4107<K, V> extends AbstractC4111<K, V> {
        C4107(C4109<K, V> c4109, C4109<K, V> c41092) {
            super(c4109, c41092);
        }

        @Override // p111.C4106.AbstractC4111
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C4109<K, V> mo9041(C4109<K, V> c4109) {
            return c4109.f11060;
        }

        @Override // p111.C4106.AbstractC4111
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C4109<K, V> mo9042(C4109<K, V> c4109) {
            return c4109.f11059;
        }
    }

    /* JADX INFO: renamed from: ˋ.ʼ$ʼ, reason: contains not printable characters */
    private static class C4108<K, V> extends AbstractC4111<K, V> {
        C4108(C4109<K, V> c4109, C4109<K, V> c41092) {
            super(c4109, c41092);
        }

        @Override // p111.C4106.AbstractC4111
        /* JADX INFO: renamed from: ʼ */
        C4109<K, V> mo9041(C4109<K, V> c4109) {
            return c4109.f11059;
        }

        @Override // p111.C4106.AbstractC4111
        /* JADX INFO: renamed from: ʽ */
        C4109<K, V> mo9042(C4109<K, V> c4109) {
            return c4109.f11060;
        }
    }

    /* JADX INFO: renamed from: ˋ.ʼ$ʽ, reason: contains not printable characters */
    static class C4109<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final K f11057;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final V f11058;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C4109<K, V> f11059;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        C4109<K, V> f11060;

        C4109(K k, V v) {
            this.f11057 = k;
            this.f11058 = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C4109)) {
                return false;
            }
            C4109 c4109 = (C4109) obj;
            return this.f11057.equals(c4109.f11057) && this.f11058.equals(c4109.f11058);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11057;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11058;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f11057.hashCode() ^ this.f11058.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f11057 + "=" + this.f11058;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˋ.ʼ$ʾ, reason: contains not printable characters */
    public class C4110 implements Iterator<Map.Entry<K, V>>, InterfaceC4112<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private C4109<K, V> f11061;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f11062 = true;

        C4110() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11062) {
                return C4106.this.f11053 != null;
            }
            C4109<K, V> c4109 = this.f11061;
            return (c4109 == null || c4109.f11059 == null) ? false : true;
        }

        @Override // p111.C4106.InterfaceC4112
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo9043(C4109<K, V> c4109) {
            C4109<K, V> c41092 = this.f11061;
            if (c4109 == c41092) {
                C4109<K, V> c41093 = c41092.f11060;
                this.f11061 = c41093;
                this.f11062 = c41093 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f11062) {
                this.f11062 = false;
                this.f11061 = C4106.this.f11053;
            } else {
                C4109<K, V> c4109 = this.f11061;
                this.f11061 = c4109 != null ? c4109.f11059 : null;
            }
            return this.f11061;
        }
    }

    /* JADX INFO: renamed from: ˋ.ʼ$ʿ, reason: contains not printable characters */
    private static abstract class AbstractC4111<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC4112<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C4109<K, V> f11064;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C4109<K, V> f11065;

        AbstractC4111(C4109<K, V> c4109, C4109<K, V> c41092) {
            this.f11064 = c41092;
            this.f11065 = c4109;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private C4109<K, V> m9045() {
            C4109<K, V> c4109 = this.f11065;
            C4109<K, V> c41092 = this.f11064;
            if (c4109 == c41092 || c41092 == null) {
                return null;
            }
            return mo9042(c4109);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11065 != null;
        }

        @Override // p111.C4106.InterfaceC4112
        /* JADX INFO: renamed from: ʻ */
        public void mo9043(C4109<K, V> c4109) {
            if (this.f11064 == c4109 && c4109 == this.f11065) {
                this.f11065 = null;
                this.f11064 = null;
            }
            C4109<K, V> c41092 = this.f11064;
            if (c41092 == c4109) {
                this.f11064 = mo9041(c41092);
            }
            if (this.f11065 == c4109) {
                this.f11065 = m9045();
            }
        }

        /* JADX INFO: renamed from: ʼ */
        abstract C4109<K, V> mo9041(C4109<K, V> c4109);

        /* JADX INFO: renamed from: ʽ */
        abstract C4109<K, V> mo9042(C4109<K, V> c4109);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            C4109<K, V> c4109 = this.f11065;
            this.f11065 = m9045();
            return c4109;
        }
    }

    /* JADX INFO: renamed from: ˋ.ʼ$ˆ, reason: contains not printable characters */
    interface InterfaceC4112<K, V> {
        /* JADX INFO: renamed from: ʻ */
        void mo9043(C4109<K, V> c4109);
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C4108 c4108 = new C4108(this.f11054, this.f11053);
        this.f11055.put(c4108, Boolean.FALSE);
        return c4108;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4106)) {
            return false;
        }
        C4106 c4106 = (C4106) obj;
        if (size() != c4106.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c4106.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        C4107 c4107 = new C4107(this.f11053, this.f11054);
        this.f11055.put(c4107, Boolean.FALSE);
        return c4107;
    }

    public int size() {
        return this.f11056;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Map.Entry<K, V> m9037() {
        return this.f11053;
    }

    /* JADX INFO: renamed from: ʽ */
    protected C4109<K, V> mo9033(K k) {
        C4109<K, V> c4109 = this.f11053;
        while (c4109 != null && !c4109.f11057.equals(k)) {
            c4109 = c4109.f11059;
        }
        return c4109;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C4106<K, V>.C4110 m9038() {
        C4106<K, V>.C4110 c4110 = new C4110();
        this.f11055.put(c4110, Boolean.FALSE);
        return c4110;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Map.Entry<K, V> m9039() {
        return this.f11054;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected C4109<K, V> m9040(K k, V v) {
        C4109<K, V> c4109 = new C4109<>(k, v);
        this.f11056++;
        C4109<K, V> c41092 = this.f11054;
        if (c41092 == null) {
            this.f11053 = c4109;
            this.f11054 = c4109;
            return c4109;
        }
        c41092.f11059 = c4109;
        c4109.f11060 = c41092;
        this.f11054 = c4109;
        return c4109;
    }

    /* JADX INFO: renamed from: ˈ */
    public V mo9034(K k, V v) {
        C4109<K, V> c4109Mo9033 = mo9033(k);
        if (c4109Mo9033 != null) {
            return c4109Mo9033.f11058;
        }
        m9040(k, v);
        return null;
    }

    /* JADX INFO: renamed from: ˉ */
    public V mo9035(K k) {
        C4109<K, V> c4109Mo9033 = mo9033(k);
        if (c4109Mo9033 == null) {
            return null;
        }
        this.f11056--;
        if (!this.f11055.isEmpty()) {
            Iterator<InterfaceC4112<K, V>> it = this.f11055.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo9043(c4109Mo9033);
            }
        }
        C4109<K, V> c4109 = c4109Mo9033.f11060;
        if (c4109 != null) {
            c4109.f11059 = c4109Mo9033.f11059;
        } else {
            this.f11053 = c4109Mo9033.f11059;
        }
        C4109<K, V> c41092 = c4109Mo9033.f11059;
        if (c41092 != null) {
            c41092.f11060 = c4109;
        } else {
            this.f11054 = c4109;
        }
        c4109Mo9033.f11059 = null;
        c4109Mo9033.f11060 = null;
        return c4109Mo9033.f11058;
    }
}
