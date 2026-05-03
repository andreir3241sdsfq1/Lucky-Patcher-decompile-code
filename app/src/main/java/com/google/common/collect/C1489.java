package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ﹶﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1489 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <E> Comparator<? super E> m5329(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? AbstractC1444.m5197() : comparator;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m5330(Comparator<?> comparator, Iterable<?> iterable) {
        Comparator comparator2;
        C2938.m7895(comparator);
        C2938.m7895(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m5329((SortedSet) iterable);
        } else {
            if (!(iterable instanceof InterfaceC1446)) {
                return false;
            }
            comparator2 = ((InterfaceC1446) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
