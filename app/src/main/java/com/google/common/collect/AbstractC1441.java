package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1441<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Object[] f4668 = new Object[0];

    /* JADX INFO: renamed from: com.google.common.collect.ـ$ʻ, reason: contains not printable characters */
    static abstract class AbstractC1442<E> extends AbstractC1443<E> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        Object[] f4669;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f4670;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f4671;

        AbstractC1442(int i) {
            C1408.m5099(i, "initialCapacity");
            this.f4669 = new Object[i];
            this.f4670 = 0;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private void m5191(int i) {
            Object[] objArr = this.f4669;
            if (objArr.length < i) {
                this.f4669 = Arrays.copyOf(objArr, AbstractC1443.m5193(objArr.length, i));
                this.f4671 = false;
            } else if (this.f4671) {
                this.f4669 = (Object[]) objArr.clone();
                this.f4671 = false;
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public AbstractC1442<E> m5192(E e) {
            C2938.m7895(e);
            m5191(this.f4670 + 1);
            Object[] objArr = this.f4669;
            int i = this.f4670;
            this.f4670 = i + 1;
            objArr[i] = e;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ـ$ʼ, reason: contains not printable characters */
    public static abstract class AbstractC1443<E> {
        AbstractC1443() {
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        static int m5193(int i, int i2) {
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i + (i >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public abstract AbstractC1443<E> mo5194(E e);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public AbstractC1443<E> m5195(Iterator<? extends E> it) {
            while (it.hasNext()) {
                mo5194(it.next());
            }
            return this;
        }
    }

    AbstractC1441() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f4668);
    }

    /* JADX INFO: renamed from: ʼ */
    public AbstractC1447<E> mo5171() {
        return isEmpty() ? AbstractC1447.m5208() : AbstractC1447.m5202(toArray());
    }

    /* JADX INFO: renamed from: ʽ */
    int mo5141(Object[] objArr, int i) {
        AbstractC1390<E> it = iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: ʾ */
    Object[] mo5142() {
        return null;
    }

    /* JADX INFO: renamed from: ʿ */
    int mo5143() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ˆ */
    int mo5144() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ˈ */
    abstract boolean mo5145();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ˉ */
    public abstract AbstractC1390<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        C2938.m7895(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrMo5142 = mo5142();
            if (objArrMo5142 != null) {
                return (T[]) C1413.m5120(objArrMo5142, mo5144(), mo5143(), tArr);
            }
            tArr = (T[]) C1403.m5094(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo5141(tArr, 0);
        return tArr;
    }
}
