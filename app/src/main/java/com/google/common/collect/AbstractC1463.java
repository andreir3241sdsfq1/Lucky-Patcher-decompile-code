package com.google.common.collect;

import com.google.common.collect.AbstractC1441;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1463<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static final Map.Entry<?, ?>[] f4703 = new Map.Entry[0];

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private transient AbstractC1478<Map.Entry<K, V>> f4704;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private transient AbstractC1478<K> f4705;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private transient AbstractC1441<V> f4706;

    /* JADX INFO: renamed from: com.google.common.collect.ᴵ$ʻ, reason: contains not printable characters */
    public static class C1464<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        Comparator<? super V> f4707;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        Object[] f4708;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f4709;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f4710;

        public C1464() {
            this(4);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private void m5250(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f4708;
            if (i2 > objArr.length) {
                this.f4708 = Arrays.copyOf(objArr, AbstractC1441.AbstractC1443.m5193(objArr.length, i2));
                this.f4710 = false;
            }
        }

        /* JADX INFO: renamed from: ʻ */
        public AbstractC1463<K, V> mo5177() {
            m5251();
            this.f4710 = true;
            return C1433.m5160(this.f4709, this.f4708);
        }

        /* JADX INFO: renamed from: ʽ */
        public C1464<K, V> mo5178(K k, V v) {
            m5250(this.f4709 + 1);
            C1408.m5098(k, v);
            Object[] objArr = this.f4708;
            int i = this.f4709;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.f4709 = i + 1;
            return this;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m5251() {
            int i;
            if (this.f4707 != null) {
                if (this.f4710) {
                    this.f4708 = Arrays.copyOf(this.f4708, this.f4709 * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f4709];
                int i2 = 0;
                while (true) {
                    i = this.f4709;
                    if (i2 >= i) {
                        break;
                    }
                    Object[] objArr = this.f4708;
                    int i3 = i2 * 2;
                    entryArr[i2] = new AbstractMap.SimpleImmutableEntry(objArr[i3], objArr[i3 + 1]);
                    i2++;
                }
                Arrays.sort(entryArr, 0, i, AbstractC1444.m5196(this.f4707).m5201(C1398.m5088()));
                for (int i4 = 0; i4 < this.f4709; i4++) {
                    int i5 = i4 * 2;
                    this.f4708[i5] = entryArr[i4].getKey();
                    this.f4708[i5 + 1] = entryArr[i4].getValue();
                }
            }
        }

        C1464(int i) {
            this.f4708 = new Object[i * 2];
            this.f4709 = 0;
            this.f4710 = false;
        }
    }

    AbstractC1463() {
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <K, V> C1464<K, V> m5245() {
        return new C1464<>();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static <K, V> AbstractC1463<K, V> m5246() {
        return (AbstractC1463<K, V>) C1433.f4652;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return C1398.m5079(this, obj);
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public int hashCode() {
        return C1484.m5305(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return C1398.m5087(this);
    }

    /* JADX INFO: renamed from: ʽ */
    abstract AbstractC1478<Map.Entry<K, V>> mo5155();

    /* JADX INFO: renamed from: ʾ */
    abstract AbstractC1478<K> mo5156();

    /* JADX INFO: renamed from: ʿ */
    abstract AbstractC1441<V> mo5164();

    @Override // java.util.Map
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1478<Map.Entry<K, V>> entrySet() {
        AbstractC1478<Map.Entry<K, V>> abstractC1478 = this.f4704;
        if (abstractC1478 != null) {
            return abstractC1478;
        }
        AbstractC1478<Map.Entry<K, V>> abstractC1478Mo5155 = mo5155();
        this.f4704 = abstractC1478Mo5155;
        return abstractC1478Mo5155;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    boolean m5248() {
        return false;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1478<K> keySet() {
        AbstractC1478<K> abstractC1478 = this.f4705;
        if (abstractC1478 != null) {
            return abstractC1478;
        }
        AbstractC1478<K> abstractC1478Mo5156 = mo5156();
        this.f4705 = abstractC1478Mo5156;
        return abstractC1478Mo5156;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: ˋ, reason: merged with bridge method [inline-methods] */
    public AbstractC1441<V> values() {
        AbstractC1441<V> abstractC1441 = this.f4706;
        if (abstractC1441 != null) {
            return abstractC1441;
        }
        AbstractC1441<V> abstractC1441Mo5164 = mo5164();
        this.f4706 = abstractC1441Mo5164;
        return abstractC1441Mo5164;
    }
}
