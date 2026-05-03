package p115;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ˏ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4129<K, V> extends C4142<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    AbstractC4136<K, V> f11127;

    /* JADX INFO: renamed from: ˏ.ʻ$ʻ, reason: contains not printable characters */
    class C4130 extends AbstractC4136<K, V> {
        C4130() {
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected void mo9103() {
            C4129.this.clear();
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        protected Object mo9104(int i, int i2) {
            return C4129.this.f11176[(i << 1) + i2];
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        protected Map<K, V> mo9105() {
            return C4129.this;
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        protected int mo9106() {
            return C4129.this.f11177;
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        protected int mo9107(Object obj) {
            return C4129.this.m9162(obj);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        protected int mo9108(Object obj) {
            return C4129.this.m9164(obj);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        protected void mo9109(K k, V v) {
            C4129.this.put(k, v);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        protected void mo9110(int i) {
            C4129.this.m9167(i);
        }

        @Override // p115.AbstractC4136
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        protected V mo9111(int i, V v) {
            return C4129.this.m9168(i, v);
        }
    }

    public C4129() {
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private AbstractC4136<K, V> m9101() {
        if (this.f11127 == null) {
            this.f11127 = new C4130();
        }
        return this.f11127;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m9101().m9150();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m9101().m9151();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m9160(this.f11177 + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m9101().m9152();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public boolean m9102(Collection<?> collection) {
        return AbstractC4136.m9149(this, collection);
    }

    public C4129(int i) {
        super(i);
    }

    public C4129(C4142 c4142) {
        super(c4142);
    }
}
