package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.collect.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1445<K, V> extends AbstractC1397<K, V> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final K f4672;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final V f4673;

    C1445(K k, V v) {
        this.f4672 = k;
        this.f4673 = v;
    }

    @Override // com.google.common.collect.AbstractC1397, java.util.Map.Entry
    public final K getKey() {
        return this.f4672;
    }

    @Override // com.google.common.collect.AbstractC1397, java.util.Map.Entry
    public final V getValue() {
        return this.f4673;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
