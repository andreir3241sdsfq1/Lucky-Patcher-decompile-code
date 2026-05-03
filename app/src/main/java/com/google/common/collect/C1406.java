package com.google.common.collect;

import java.io.Serializable;
import p077.C2932;
import p077.C2938;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: com.google.common.collect.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1406<F, T> extends AbstractC1444<F> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final InterfaceC2924<F, ? extends T> f4623;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final AbstractC1444<T> f4624;

    C1406(InterfaceC2924<F, ? extends T> interfaceC2924, AbstractC1444<T> abstractC1444) {
        this.f4623 = (InterfaceC2924) C2938.m7895(interfaceC2924);
        this.f4624 = (AbstractC1444) C2938.m7895(abstractC1444);
    }

    @Override // com.google.common.collect.AbstractC1444, java.util.Comparator
    public int compare(F f, F f2) {
        return this.f4624.compare(this.f4623.apply(f), this.f4623.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1406)) {
            return false;
        }
        C1406 c1406 = (C1406) obj;
        return this.f4623.equals(c1406.f4623) && this.f4624.equals(c1406.f4624);
    }

    public int hashCode() {
        return C2932.m7878(this.f4623, this.f4624);
    }

    public String toString() {
        return this.f4624 + ".onResultOf(" + this.f4623 + ")";
    }
}
