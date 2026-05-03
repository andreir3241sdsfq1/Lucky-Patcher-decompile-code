package com.google.common.collect;

import com.google.common.collect.AbstractC1463;

/* JADX INFO: renamed from: com.google.common.collect.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1438<K, V> extends AbstractC1463<K, V> implements InterfaceC1404<K, V> {

    /* JADX INFO: renamed from: com.google.common.collect.י$ʻ, reason: contains not printable characters */
    public static final class C1439<K, V> extends AbstractC1463.C1464<K, V> {
        @Override // com.google.common.collect.AbstractC1463.C1464
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC1438<K, V> mo5177() {
            if (this.f4709 == 0) {
                return AbstractC1438.m5173();
            }
            m5251();
            this.f4710 = true;
            return new C1431(this.f4708, this.f4709);
        }

        @Override // com.google.common.collect.AbstractC1463.C1464
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1439<K, V> mo5178(K k, V v) {
            super.mo5178(k, v);
            return this;
        }
    }

    AbstractC1438() {
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <K, V> C1439<K, V> m5172() {
        return new C1439<>();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static <K, V> AbstractC1438<K, V> m5173() {
        return C1431.f4646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final AbstractC1478<V> mo5164() {
        throw new AssertionError("should never be called");
    }

    /* JADX INFO: renamed from: ˑ */
    public abstract AbstractC1438<V, K> mo5095();

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1478<V> values() {
        return mo5095().keySet();
    }
}
