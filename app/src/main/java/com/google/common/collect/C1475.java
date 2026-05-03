package com.google.common.collect;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.C1375;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1475<K extends Comparable<?>, V> implements InterfaceC1415<K, V>, Serializable {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final C1475<Comparable<?>, Object> f4722 = new C1475<>(AbstractC1447.m5208(), AbstractC1447.m5208());

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final transient AbstractC1447<C1409<K>> f4723;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final transient AbstractC1447<V> f4724;

    /* JADX INFO: renamed from: com.google.common.collect.ᵔ$ʻ, reason: contains not printable characters */
    public static final class C1476<K extends Comparable<?>, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final List<Map.Entry<C1409<K>, V>> f4725 = C1465.m5258();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C1475<K, V> m5273() {
            Collections.sort(this.f4725, C1409.m5109().m5200());
            AbstractC1447.C1448 c1448 = new AbstractC1447.C1448(this.f4725.size());
            AbstractC1447.C1448 c14482 = new AbstractC1447.C1448(this.f4725.size());
            for (int i = 0; i < this.f4725.size(); i++) {
                C1409<K> key = this.f4725.get(i).getKey();
                if (i > 0) {
                    C1409<K> key2 = this.f4725.get(i - 1).getKey();
                    if (key.m5114(key2) && !key.m5113(key2).m5115()) {
                        throw new IllegalArgumentException("Overlapping ranges: range " + key2 + " overlaps with entry " + key);
                    }
                }
                c1448.mo5194(key);
                c14482.mo5194(this.f4725.get(i).getValue());
            }
            return new C1475<>(c1448.m5219(), c14482.m5219());
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C1476<K, V> m5274(C1409<K> c1409, V v) {
            C2938.m7895(c1409);
            C2938.m7895(v);
            C2938.m7891(!c1409.m5115(), "Range must not be empty, but was %s", c1409);
            this.f4725.add(C1398.m5080(c1409, v));
            return this;
        }
    }

    C1475(AbstractC1447<C1409<K>> abstractC1447, AbstractC1447<V> abstractC14472) {
        this.f4723 = abstractC1447;
        this.f4724 = abstractC14472;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <K extends Comparable<?>, V> C1476<K, V> m5271() {
        return new C1476<>();
    }

    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC1415) {
            return mo5122().equals(((InterfaceC1415) obj).mo5122());
        }
        return false;
    }

    public int hashCode() {
        return mo5122().hashCode();
    }

    public String toString() {
        return mo5122().toString();
    }

    @Override // com.google.common.collect.InterfaceC1415
    /* JADX INFO: renamed from: ʼ */
    public V mo5123(K k) {
        int iM5072 = C1375.m5072(this.f4723, C1409.m5107(), AbstractC1420.m5134(k), C1375.EnumC1381.f4604, C1375.EnumC1377.f4600);
        if (iM5072 != -1 && this.f4723.get(iM5072).m5112(k)) {
            return this.f4724.get(iM5072);
        }
        return null;
    }

    @Override // com.google.common.collect.InterfaceC1415
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1463<C1409<K>, V> mo5122() {
        return this.f4723.isEmpty() ? AbstractC1463.m5246() : new C1481(new C1440(this.f4723, C1409.m5109()), this.f4724);
    }
}
