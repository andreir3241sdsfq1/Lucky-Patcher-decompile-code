package com.google.common.collect;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.ⁱⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1484 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static boolean m5304(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static int m5305(Set<?> set) {
        Iterator<?> it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <E> HashSet<E> m5306() {
        return new HashSet<>();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <E> HashSet<E> m5307(Iterable<? extends E> iterable) {
        return iterable instanceof Collection ? new HashSet<>(C1412.m5118(iterable)) : m5308(iterable.iterator());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <E> HashSet<E> m5308(Iterator<? extends E> it) {
        HashSet<E> hashSetM5306 = m5306();
        C1452.m5222(hashSetM5306, it);
        return hashSetM5306;
    }
}
