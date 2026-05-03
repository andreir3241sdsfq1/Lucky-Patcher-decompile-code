package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.יי, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1440<E> extends AbstractC1487<E> {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static final C1440<Comparable> f4666 = new C1440<>(AbstractC1447.m5208(), AbstractC1444.m5197());

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final transient AbstractC1447<E> f4667;

    C1440(AbstractC1447<E> abstractC1447, Comparator<? super E> comparator) {
        super(comparator);
        this.f4667 = abstractC1447;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private int m5181(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.f4667, obj, m5189());
    }

    @Override // com.google.common.collect.AbstractC1487, java.util.NavigableSet
    public E ceiling(E e) {
        int iM5186 = m5186(e, true);
        if (iM5186 == size()) {
            return null;
        }
        return this.f4667.get(iM5186);
    }

    @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return m5181(obj) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof InterfaceC1396) {
            collection = ((InterfaceC1396) collection).m5078();
        }
        if (!C1489.m5330(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC1390<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iM5323 = m5323(next2, next);
                if (iM5323 < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iM5323 == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iM5323 > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC1478, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!C1489.m5330(this.f4745, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            AbstractC1390<E> it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || m5323(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.AbstractC1487, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f4667.get(0);
    }

    @Override // com.google.common.collect.AbstractC1487, java.util.NavigableSet
    public E floor(E e) {
        int iM5188 = m5188(e, true) - 1;
        if (iM5188 == -1) {
            return null;
        }
        return this.f4667.get(iM5188);
    }

    @Override // com.google.common.collect.AbstractC1487, java.util.NavigableSet
    public E higher(E e) {
        int iM5186 = m5186(e, false);
        if (iM5186 == size()) {
            return null;
        }
        return this.f4667.get(iM5186);
    }

    int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.f4667, obj, m5189());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // com.google.common.collect.AbstractC1487, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f4667.get(size() - 1);
    }

    @Override // com.google.common.collect.AbstractC1487, java.util.NavigableSet
    public E lower(E e) {
        int iM5188 = m5188(e, false) - 1;
        if (iM5188 == -1) {
            return null;
        }
        return this.f4667.get(iM5188);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f4667.size();
    }

    @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʼ */
    public AbstractC1447<E> mo5171() {
        return this.f4667;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʽ */
    int mo5141(Object[] objArr, int i) {
        return this.f4667.mo5141(objArr, i);
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʾ */
    Object[] mo5142() {
        return this.f4667.mo5142();
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʿ */
    int mo5143() {
        return this.f4667.mo5143();
    }

    @Override // com.google.common.collect.AbstractC1487
    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    AbstractC1487<E> mo5182(E e, boolean z) {
        return m5185(0, m5188(e, z));
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ˆ */
    int mo5144() {
        return this.f4667.mo5144();
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ˈ */
    boolean mo5145() {
        return this.f4667.mo5145();
    }

    @Override // com.google.common.collect.AbstractC1487, com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ˉ */
    public AbstractC1390<E> iterator() {
        return this.f4667.iterator();
    }

    @Override // com.google.common.collect.AbstractC1487
    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    AbstractC1487<E> mo5183(E e, boolean z, E e2, boolean z2) {
        return mo5184(e, z).mo5182(e2, z2);
    }

    @Override // com.google.common.collect.AbstractC1487
    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    AbstractC1487<E> mo5184(E e, boolean z) {
        return m5185(m5186(e, z), size());
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    C1440<E> m5185(int i, int i2) {
        return (i == 0 && i2 == size()) ? this : i < i2 ? new C1440<>(this.f4667.subList(i, i2), this.f4745) : AbstractC1487.m5309(this.f4745);
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    int m5186(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.f4667, C2938.m7895(e), comparator());
        return iBinarySearch >= 0 ? z ? iBinarySearch : iBinarySearch + 1 : iBinarySearch ^ (-1);
    }

    @Override // com.google.common.collect.AbstractC1487, java.util.NavigableSet
    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public AbstractC1390<E> descendingIterator() {
        return this.f4667.mo5214().iterator();
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    int m5188(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.f4667, C2938.m7895(e), comparator());
        return iBinarySearch >= 0 ? z ? iBinarySearch + 1 : iBinarySearch : iBinarySearch ^ (-1);
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    Comparator<Object> m5189() {
        return this.f4745;
    }

    @Override // com.google.common.collect.AbstractC1487
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    AbstractC1487<E> mo5190() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f4745);
        return isEmpty() ? AbstractC1487.m5309(comparatorReverseOrder) : new C1440(this.f4667.mo5214(), comparatorReverseOrder);
    }
}
