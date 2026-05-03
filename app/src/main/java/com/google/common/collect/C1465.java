package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p077.C2932;
import p077.C2938;
import p077.InterfaceC2924;
import p083.C3000;

/* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1465 {

    /* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ$ʻ, reason: contains not printable characters */
    private static class C1466<T> extends C1467<T> implements RandomAccess {
        C1466(List<T> list) {
            super(list);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ$ʼ, reason: contains not printable characters */
    private static class C1467<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final List<T> f4711;

        /* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ$ʼ$ʻ, reason: contains not printable characters */
        class C1468 implements ListIterator<T> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            boolean f4712;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ ListIterator f4713;

            C1468(ListIterator listIterator) {
                this.f4713 = listIterator;
            }

            @Override // java.util.ListIterator
            public void add(T t) {
                this.f4713.add(t);
                this.f4713.previous();
                this.f4712 = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f4713.hasPrevious();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f4713.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f4712 = true;
                return (T) this.f4713.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return C1467.this.m5266(this.f4713.nextIndex());
            }

            @Override // java.util.ListIterator
            public T previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f4712 = true;
                return (T) this.f4713.next();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                C1408.m5100(this.f4712);
                this.f4713.remove();
                this.f4712 = false;
            }

            @Override // java.util.ListIterator
            public void set(T t) {
                C2938.m7900(this.f4712);
                this.f4713.set(t);
            }
        }

        C1467(List<T> list) {
            this.f4711 = (List) C2938.m7895(list);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private int m5265(int i) {
            int size = size();
            C2938.m7893(i, size);
            return (size - 1) - i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int m5266(int i) {
            int size = size();
            C2938.m7897(i, size);
            return size - i;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, T t) {
            this.f4711.add(m5266(i), t);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f4711.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return this.f4711.get(m5265(i));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            return new C1468(this.f4711.listIterator(m5266(i)));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.f4711.remove(m5265(i));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i, int i2) {
            subList(i, i2).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T set(int i, T t) {
            return this.f4711.set(m5265(i), t);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f4711.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> subList(int i, int i2) {
            C2938.m7899(i, i2, size());
            return C1465.m5262(this.f4711.subList(m5266(i2), m5266(i)));
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        List<T> m5267() {
            return this.f4711;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ$ʽ, reason: contains not printable characters */
    private static class C1469<F, T> extends AbstractList<T> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final List<F> f4715;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final InterfaceC2924<? super F, ? extends T> f4716;

        /* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ$ʽ$ʻ, reason: contains not printable characters */
        class C1470 extends AbstractC1388<F, T> {
            C1470(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.AbstractC1387
            /* JADX INFO: renamed from: ʻ */
            T mo5076(F f) {
                return C1469.this.f4716.apply(f);
            }
        }

        C1469(List<F> list, InterfaceC2924<? super F, ? extends T> interfaceC2924) {
            this.f4715 = (List) C2938.m7895(list);
            this.f4716 = (InterfaceC2924) C2938.m7895(interfaceC2924);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f4715.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return this.f4716.apply(this.f4715.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f4715.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            return new C1470(this.f4715.listIterator(i));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.f4716.apply(this.f4715.remove(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f4715.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ$ʾ, reason: contains not printable characters */
    private static class C1471<F, T> extends AbstractSequentialList<T> implements Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final List<F> f4718;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final InterfaceC2924<? super F, ? extends T> f4719;

        /* JADX INFO: renamed from: com.google.common.collect.ᴵᴵ$ʾ$ʻ, reason: contains not printable characters */
        class C1472 extends AbstractC1388<F, T> {
            C1472(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.AbstractC1387
            /* JADX INFO: renamed from: ʻ */
            T mo5076(F f) {
                return C1471.this.f4719.apply(f);
            }
        }

        C1471(List<F> list, InterfaceC2924<? super F, ? extends T> interfaceC2924) {
            this.f4718 = (List) C2938.m7895(list);
            this.f4719 = (InterfaceC2924) C2938.m7895(interfaceC2924);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f4718.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            return new C1472(this.f4718.listIterator(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f4718.size();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static int m5252(int i) {
        C1408.m5099(i, "arraySize");
        return C3000.m8002(((long) i) + 5 + ((long) (i / 10)));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static boolean m5253(List<?> list, Object obj) {
        if (obj == C2938.m7895(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return C1452.m5228(list.iterator(), list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!C2932.m7877(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static int m5254(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m5255(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (C2932.m7877(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static int m5255(List<?> list, Object obj) {
        int size = list.size();
        int i = 0;
        if (obj == null) {
            while (i < size) {
                if (list.get(i) == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < size) {
            if (obj.equals(list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static int m5256(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m5257(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (C2932.m7877(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static int m5257(List<?> list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static <E> ArrayList<E> m5258() {
        return new ArrayList<>();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static <E> ArrayList<E> m5259(Iterable<? extends E> iterable) {
        C2938.m7895(iterable);
        return iterable instanceof Collection ? new ArrayList<>(C1412.m5118(iterable)) : m5260(iterable.iterator());
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static <E> ArrayList<E> m5260(Iterator<? extends E> it) {
        ArrayList<E> arrayListM5258 = m5258();
        C1452.m5222(arrayListM5258, it);
        return arrayListM5258;
    }

    @SafeVarargs
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static <E> ArrayList<E> m5261(E... eArr) {
        C2938.m7895(eArr);
        ArrayList<E> arrayList = new ArrayList<>(m5252(eArr.length));
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <T> List<T> m5262(List<T> list) {
        return list instanceof AbstractC1447 ? ((AbstractC1447) list).mo5214() : list instanceof C1467 ? ((C1467) list).m5267() : list instanceof RandomAccess ? new C1466(list) : new C1467(list);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static <F, T> List<T> m5263(List<F> list, InterfaceC2924<? super F, ? extends T> interfaceC2924) {
        return list instanceof RandomAccess ? new C1469(list, interfaceC2924) : new C1471(list, interfaceC2924);
    }
}
