package com.google.common.collect;

import com.google.common.collect.C1433;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.ˏˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1431<K, V> extends AbstractC1438<K, V> {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static final C1431<Object, Object> f4646 = new C1431<>();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final transient Object f4647;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final transient Object[] f4648;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final transient int f4649;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final transient int f4650;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final transient C1431<V, K> f4651;

    /* JADX WARN: Multi-variable type inference failed */
    private C1431() {
        this.f4647 = null;
        this.f4648 = new Object[0];
        this.f4649 = 0;
        this.f4650 = 0;
        this.f4651 = this;
    }

    @Override // com.google.common.collect.AbstractC1463, java.util.Map
    public V get(Object obj) {
        return (V) C1433.m5163(this.f4647, this.f4648, this.f4650, this.f4649, obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f4650;
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    AbstractC1478<Map.Entry<K, V>> mo5155() {
        return new C1433.C1434(this, this.f4648, this.f4649, this.f4650);
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    AbstractC1478<K> mo5156() {
        return new C1433.C1436(this, new C1433.C1437(this.f4648, this.f4649, this.f4650));
    }

    @Override // com.google.common.collect.InterfaceC1404
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1438<V, K> mo5095() {
        return this.f4651;
    }

    C1431(Object[] objArr, int i) {
        this.f4648 = objArr;
        this.f4650 = i;
        this.f4649 = 0;
        int iM5277 = i >= 2 ? AbstractC1478.m5277(i) : 0;
        this.f4647 = C1433.m5161(objArr, i, iM5277, 0);
        this.f4651 = new C1431<>(C1433.m5161(objArr, i, iM5277, 1), objArr, i, this);
    }

    private C1431(Object obj, Object[] objArr, int i, C1431<V, K> c1431) {
        this.f4647 = obj;
        this.f4648 = objArr;
        this.f4649 = 1;
        this.f4650 = i;
        this.f4651 = c1431;
    }
}
