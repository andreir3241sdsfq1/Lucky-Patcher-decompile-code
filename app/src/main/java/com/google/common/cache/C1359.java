package com.google.common.cache;

import com.google.common.cache.AbstractC1369;
import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.cache.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1359 extends AbstractC1369 implements Serializable, InterfaceC1354 {
    @Override // java.lang.Number
    public double doubleValue() {
        return m5060();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return m5060();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) m5060();
    }

    @Override // java.lang.Number
    public long longValue() {
        return m5060();
    }

    public String toString() {
        return Long.toString(m5060());
    }

    @Override // com.google.common.cache.InterfaceC1354
    /* JADX INFO: renamed from: ʻ */
    public void mo5054() {
        mo5055(1L);
    }

    @Override // com.google.common.cache.InterfaceC1354
    /* JADX INFO: renamed from: ʼ */
    public void mo5055(long j) {
        int length;
        AbstractC1369.C1371 c1371;
        AbstractC1369.C1371[] c1371Arr = this.f4592;
        if (c1371Arr == null) {
            long j2 = this.f4593;
            if (m5065(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = AbstractC1369.f4586.get();
        boolean zM5069 = true;
        if (iArr != null && c1371Arr != null && (length = c1371Arr.length) >= 1 && (c1371 = c1371Arr[(length - 1) & iArr[0]]) != null) {
            long j3 = c1371.f4597;
            zM5069 = c1371.m5069(j3, j3 + j);
            if (zM5069) {
                return;
            }
        }
        m5067(j, iArr, zM5069);
    }

    @Override // com.google.common.cache.AbstractC1369
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final long mo5059(long j, long j2) {
        return j + j2;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public long m5060() {
        long j = this.f4593;
        AbstractC1369.C1371[] c1371Arr = this.f4592;
        if (c1371Arr != null) {
            for (AbstractC1369.C1371 c1371 : c1371Arr) {
                if (c1371 != null) {
                    j += c1371.f4597;
                }
            }
        }
        return j;
    }
}
