package p111;

import java.util.HashMap;
import java.util.Map;
import p111.C4106;

/* JADX INFO: renamed from: ˋ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4105<K, V> extends C4106<K, V> {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private HashMap<K, C4106.C4109<K, V>> f11052 = new HashMap<>();

    public boolean contains(K k) {
        return this.f11052.containsKey(k);
    }

    @Override // p111.C4106
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected C4106.C4109<K, V> mo9033(K k) {
        return this.f11052.get(k);
    }

    @Override // p111.C4106
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public V mo9034(K k, V v) {
        C4106.C4109<K, V> c4109Mo9033 = mo9033(k);
        if (c4109Mo9033 != null) {
            return c4109Mo9033.f11058;
        }
        this.f11052.put(k, m9040(k, v));
        return null;
    }

    @Override // p111.C4106
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public V mo9035(K k) {
        V v = (V) super.mo9035(k);
        this.f11052.remove(k);
        return v;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public Map.Entry<K, V> m9036(K k) {
        if (contains(k)) {
            return this.f11052.get(k).f11060;
        }
        return null;
    }
}
