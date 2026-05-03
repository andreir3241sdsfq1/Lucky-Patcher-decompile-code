package com.google.common.collect;

import android.Manifest;
import com.google.common.collect.AbstractC1478;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1487<E> extends AbstractC1490<E> implements NavigableSet<E>, InterfaceC1446<E> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final transient Comparator<? super E> f4745;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    transient AbstractC1487<E> f4746;

    /* JADX INFO: renamed from: com.google.common.collect.ﹶ$ʻ, reason: contains not printable characters */
    public static final class C1488<E> extends AbstractC1478.C1479<E> {

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private final Comparator<? super E> f4747;

        public C1488(Comparator<? super E> comparator) {
            this.f4747 = (Comparator) C2938.m7895(comparator);
        }

        @Override // com.google.common.collect.AbstractC1478.C1479
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1488<E> mo5194(E e) {
            super.mo5194(e);
            return this;
        }

        @Override // com.google.common.collect.AbstractC1478.C1479
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1488<E> mo5286(Iterator<? extends E> it) {
            super.mo5286(it);
            return this;
        }

        @Override // com.google.common.collect.AbstractC1478.C1479
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC1487<E> mo5287() {
            AbstractC1487<E> abstractC1487M5312 = AbstractC1487.m5312(this.f4747, this.f4670, this.f4669);
            this.f4670 = abstractC1487M5312.size();
            this.f4671 = true;
            return abstractC1487M5312;
        }
    }

    AbstractC1487(Comparator<? super E> comparator) {
        this.f4745 = comparator;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    static <E> C1440<E> m5309(Comparator<? super E> comparator) {
        return AbstractC1444.m5197().equals(comparator) ? (C1440<E>) C1440.f4666 : new C1440<>(AbstractC1447.m5208(), comparator);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public static <E> AbstractC1487<E> m5310() {
        return C1440.f4666;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    static int m5311(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    static <E> AbstractC1487<E> m5312(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return m5309(comparator);
        }
        C1403.m5093(eArr, i);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            Manifest manifest = (Object) eArr[i3];
            if (comparator.compare(manifest, (Object) eArr[i2 - 1]) != 0) {
                eArr[i2] = manifest;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new C1440(AbstractC1447.m5203(eArr, i2), comparator);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static <E> AbstractC1487<E> m5313(Iterable<? extends E> iterable) {
        return m5315(AbstractC1444.m5197(), iterable);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public static <E> AbstractC1487<E> m5314(Collection<? extends E> collection) {
        return m5316(AbstractC1444.m5197(), collection);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public static <E> AbstractC1487<E> m5315(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C2938.m7895(comparator);
        if (C1489.m5330(comparator, iterable) && (iterable instanceof AbstractC1487)) {
            AbstractC1487<E> abstractC1487 = (AbstractC1487) iterable;
            if (!abstractC1487.mo5145()) {
                return abstractC1487;
            }
        }
        Object[] objArrM5342 = C1491.m5342(iterable);
        return m5312(comparator, objArrM5342.length, objArrM5342);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public static <E> AbstractC1487<E> m5316(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return m5315(comparator, collection);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public static <E> AbstractC1487<E> m5317(Comparator<? super E> comparator, Iterator<? extends E> it) {
        return new C1488(comparator).mo5286(it).mo5287();
    }

    public E ceiling(E e) {
        return (E) C1491.m5338(tailSet(e, true), null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.InterfaceC1446
    public Comparator<? super E> comparator() {
        return this.f4745;
    }

    public E first() {
        return iterator().next();
    }

    public E floor(E e) {
        return (E) C1452.m5234(headSet(e, true).descendingIterator(), null);
    }

    public E higher(E e) {
        return (E) C1491.m5338(tailSet(e, false), null);
    }

    public E last() {
        return descendingIterator().next();
    }

    public E lower(E e) {
        return (E) C1452.m5234(headSet(e, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<E> headSet(E e, boolean z) {
        return mo5182(C2938.m7895(e), z);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<E> headSet(E e) {
        return headSet(e, false);
    }

    /* JADX INFO: renamed from: ʿʿ */
    abstract AbstractC1487<E> mo5182(E e, boolean z);

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<E> subSet(E e, boolean z, E e2, boolean z2) {
        C2938.m7895(e);
        C2938.m7895(e2);
        C2938.m7887(this.f4745.compare(e, e2) <= 0);
        return mo5183(e, z, e2, z2);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<E> tailSet(E e) {
        return tailSet(e, true);
    }

    @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ˉ */
    public abstract AbstractC1390<E> iterator();

    /* JADX INFO: renamed from: ˉˉ */
    abstract AbstractC1487<E> mo5183(E e, boolean z, E e2, boolean z2);

    /* JADX INFO: renamed from: ˊˊ */
    abstract AbstractC1487<E> mo5184(E e, boolean z);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<E> tailSet(E e, boolean z) {
        return mo5184(C2938.m7895(e), z);
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    int m5323(Object obj, Object obj2) {
        return m5311(this.f4745, obj, obj2);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: ــ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<E> subSet(E e, E e2) {
        return subSet(e, true, e2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: ᐧᐧ, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC1390<E> descendingIterator();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<E> descendingSet() {
        AbstractC1487<E> abstractC1487 = this.f4746;
        if (abstractC1487 != null) {
            return abstractC1487;
        }
        AbstractC1487<E> abstractC1487Mo5190 = mo5190();
        this.f4746 = abstractC1487Mo5190;
        abstractC1487Mo5190.f4746 = this;
        return abstractC1487Mo5190;
    }

    /* JADX INFO: renamed from: ﾞﾞ */
    abstract AbstractC1487<E> mo5190();
}
