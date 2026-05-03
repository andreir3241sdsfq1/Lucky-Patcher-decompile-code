package com.google.common.collect;

import java.util.Map;
import p077.C2932;

/* JADX INFO: renamed from: com.google.common.collect.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1397<K, V> implements Map.Entry<K, V> {
    AbstractC1397() {
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return C2932.m7877(getKey(), entry.getKey()) && C2932.m7877(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public abstract K getKey();

    @Override // java.util.Map.Entry
    public abstract V getValue();

    @Override // java.util.Map.Entry
    public int hashCode() {
        K key = getKey();
        V value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
