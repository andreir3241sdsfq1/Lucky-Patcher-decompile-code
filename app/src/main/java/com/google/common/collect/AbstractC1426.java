package com.google.common.collect;

import java.util.Iterator;
import p077.AbstractC2933;
import p077.C2938;
import p077.InterfaceC2924;
import p077.InterfaceC2939;

/* JADX INFO: renamed from: com.google.common.collect.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1426<E> implements Iterable<E> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final AbstractC2933<Iterable<E>> f4641;

    /* JADX INFO: renamed from: com.google.common.collect.ˏ$ʻ, reason: contains not printable characters */
    static class C1427 extends AbstractC1426<E> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Iterable f4642;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1427(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.f4642 = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.f4642.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ˏ$ʼ, reason: contains not printable characters */
    static class C1428<T> extends AbstractC1426<T> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Iterable f4643;

        C1428(Iterable iterable) {
            this.f4643 = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C1452.m5225(C1452.m5242(this.f4643.iterator(), C1491.m5343()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ˏ$ʽ, reason: contains not printable characters */
    static class C1429<T> extends AbstractC1426<T> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Iterable[] f4644;

        /* JADX INFO: renamed from: com.google.common.collect.ˏ$ʽ$ʻ, reason: contains not printable characters */
        class C1430 extends AbstractC1373<Iterator<? extends T>> {
            C1430(int i) {
                super(i);
            }

            @Override // com.google.common.collect.AbstractC1373
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Iterator<? extends T> mo5070(int i) {
                return C1429.this.f4644[i].iterator();
            }
        }

        C1429(Iterable[] iterableArr) {
            this.f4644 = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C1452.m5225(new C1430(this.f4644.length));
        }
    }

    protected AbstractC1426() {
        this.f4641 = AbstractC2933.m7879();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T> AbstractC1426<T> m5146(Iterable<? extends Iterable<? extends T>> iterable) {
        C2938.m7895(iterable);
        return new C1428(iterable);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <T> AbstractC1426<T> m5147(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return m5148(iterable, iterable2);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static <T> AbstractC1426<T> m5148(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            C2938.m7895(iterable);
        }
        return new C1429(iterableArr);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static <E> AbstractC1426<E> m5149(Iterable<E> iterable) {
        return iterable instanceof AbstractC1426 ? (AbstractC1426) iterable : new C1427(iterable, iterable);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Iterable<E> m5150() {
        return this.f4641.mo7838(this);
    }

    public String toString() {
        return C1491.m5344(m5150());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final AbstractC1426<E> m5151(InterfaceC2939<? super E> interfaceC2939) {
        return m5149(C1491.m5337(m5150(), interfaceC2939));
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public final AbstractC1426<E> m5152(int i) {
        return m5149(C1491.m5340(m5150(), i));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final <T> AbstractC1426<T> m5153(InterfaceC2924<? super E, T> interfaceC2924) {
        return m5149(C1491.m5345(m5150(), interfaceC2924));
    }

    AbstractC1426(Iterable<E> iterable) {
        C2938.m7895(iterable);
        this.f4641 = AbstractC2933.m7880(this == iterable ? null : iterable);
    }
}
