package com.google.common.cache;

import java.util.AbstractMap;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.cache.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1368<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final EnumC1361 f4585;

    private C1368(K k, V v, EnumC1361 enumC1361) {
        super(k, v);
        this.f4585 = (EnumC1361) C2938.m7895(enumC1361);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <K, V> C1368<K, V> m5062(K k, V v, EnumC1361 enumC1361) {
        return new C1368<>(k, v, enumC1361);
    }
}
