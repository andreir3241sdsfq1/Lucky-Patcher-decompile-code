package com.google.common.collect;

import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1473<K, V> extends AbstractC1478<Map.Entry<K, V>> {
    AbstractC1473() {
    }

    @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        V v = mo5269().get(entry.getKey());
        return v != null && v.equals(entry.getValue());
    }

    @Override // com.google.common.collect.AbstractC1478, java.util.Collection, java.util.Set
    public int hashCode() {
        return mo5269().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return mo5269().size();
    }

    @Override // com.google.common.collect.AbstractC1478
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean mo5268() {
        return mo5269().m5248();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    abstract AbstractC1463<K, V> mo5269();
}
