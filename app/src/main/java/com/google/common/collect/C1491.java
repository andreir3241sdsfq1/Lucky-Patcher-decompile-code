package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import p077.C2938;
import p077.InterfaceC2924;
import p077.InterfaceC2939;

/* JADX INFO: renamed from: com.google.common.collect.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1491 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ﾞﾞ$ʻ, reason: contains not printable characters */
    static class C1492<T> implements InterfaceC2924<Iterable<? extends T>, Iterator<? extends T>> {
        C1492() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Iterator<? extends T> apply(Iterable<? extends T> iterable) {
            return iterable.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ﾞﾞ$ʼ, reason: contains not printable characters */
    static class C1493<T> extends AbstractC1426<T> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Iterable f4748;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2939 f4749;

        C1493(Iterable iterable, InterfaceC2939 interfaceC2939) {
            this.f4748 = iterable;
            this.f4749 = interfaceC2939;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C1452.m5231(this.f4748.iterator(), this.f4749);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ﾞﾞ$ʽ, reason: contains not printable characters */
    static class C1494<T> extends AbstractC1426<T> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Iterable f4750;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2924 f4751;

        C1494(Iterable iterable, InterfaceC2924 interfaceC2924) {
            this.f4750 = iterable;
            this.f4751 = interfaceC2924;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C1452.m5242(this.f4750.iterator(), this.f4751);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ﾞﾞ$ʾ, reason: contains not printable characters */
    static class C1495<T> extends AbstractC1426<T> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Iterable f4752;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f4753;

        C1495(Iterable iterable, int i) {
            this.f4752 = iterable;
            this.f4753 = i;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C1452.m5236(this.f4752.iterator(), this.f4753);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> boolean m5331(Collection<T> collection, Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? collection.addAll(C1412.m5118(iterable)) : C1452.m5222(collection, ((Iterable) C2938.m7895(iterable)).iterator());
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T> boolean m5332(Iterable<T> iterable, InterfaceC2939<? super T> interfaceC2939) {
        return C1452.m5223(iterable.iterator(), interfaceC2939);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static <E> Collection<E> m5333(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : C1465.m5260(iterable.iterator());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <T> Iterable<T> m5334(Iterable<? extends Iterable<? extends T>> iterable) {
        return AbstractC1426.m5146(iterable);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <T> Iterable<T> m5335(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return AbstractC1426.m5147(iterable, iterable2);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static boolean m5336(Iterable<?> iterable, Iterable<?> iterable2) {
        if ((iterable instanceof Collection) && (iterable2 instanceof Collection) && ((Collection) iterable).size() != ((Collection) iterable2).size()) {
            return false;
        }
        return C1452.m5228(iterable.iterator(), iterable2.iterator());
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static <T> Iterable<T> m5337(Iterable<T> iterable, InterfaceC2939<? super T> interfaceC2939) {
        C2938.m7895(iterable);
        C2938.m7895(interfaceC2939);
        return new C1493(iterable, interfaceC2939);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static <T> T m5338(Iterable<? extends T> iterable, T t) {
        return (T) C1452.m5234(iterable.iterator(), t);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static boolean m5339(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static <T> Iterable<T> m5340(Iterable<T> iterable, int i) {
        C2938.m7895(iterable);
        C2938.m7888(i >= 0, "limit is negative");
        return new C1495(iterable, i);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static int m5341(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : C1452.m5240(iterable.iterator());
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static Object[] m5342(Iterable<?> iterable) {
        return m5333(iterable).toArray();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    static <T> InterfaceC2924<Iterable<? extends T>, Iterator<? extends T>> m5343() {
        return new C1492();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static String m5344(Iterable<?> iterable) {
        return C1452.m5241(iterable.iterator());
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static <F, T> Iterable<T> m5345(Iterable<F> iterable, InterfaceC2924<? super F, ? extends T> interfaceC2924) {
        C2938.m7895(iterable);
        C2938.m7895(interfaceC2924);
        return new C1494(iterable, interfaceC2924);
    }
}
