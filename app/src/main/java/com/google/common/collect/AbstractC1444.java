package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: com.google.common.collect.ــ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1444<T> implements Comparator<T> {
    protected AbstractC1444() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> AbstractC1444<T> m5196(Comparator<T> comparator) {
        return comparator instanceof AbstractC1444 ? (AbstractC1444) comparator : new C1414(comparator);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <C extends Comparable> AbstractC1444<C> m5197() {
        return C1405.f4622;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static AbstractC1444<Object> m5198() {
        return C1392.f4611;
    }

    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public <E extends T> AbstractC1447<E> m5199(Iterable<E> iterable) {
        return AbstractC1447.m5211(this, iterable);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    <T2 extends T> AbstractC1444<Map.Entry<T2, ?>> m5200() {
        return (AbstractC1444<Map.Entry<T2, ?>>) m5201(C1398.m5081());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public <F> AbstractC1444<F> m5201(InterfaceC2924<F, ? extends T> interfaceC2924) {
        return new C1406(interfaceC2924, this);
    }

    /* JADX INFO: renamed from: ˆ */
    public <S extends T> AbstractC1444<S> mo5096() {
        return new C1480(this);
    }
}
