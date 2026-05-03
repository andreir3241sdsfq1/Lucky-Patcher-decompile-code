package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import p077.C2932;
import p077.C2938;
import p077.InterfaceC2924;
import p077.InterfaceC2939;
import p083.C3000;

/* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1452 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ʻ, reason: contains not printable characters */
    static class C1453<T> extends AbstractC1390<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f4680 = 0;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Object[] f4681;

        C1453(Object[] objArr) {
            this.f4681 = objArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4680 < this.f4681.length;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = this.f4681;
            int i = this.f4680;
            T t = (T) objArr[i];
            objArr[i] = null;
            this.f4680 = i + 1;
            return t;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ʼ, reason: contains not printable characters */
    static class C1454<T> extends AbstractC1393<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Iterator f4682;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2939 f4683;

        C1454(Iterator it, InterfaceC2939 interfaceC2939) {
            this.f4682 = it;
            this.f4683 = interfaceC2939;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.AbstractC1393
        protected T computeNext() {
            while (this.f4682.hasNext()) {
                T t = (T) this.f4682.next();
                if (this.f4683.apply(t)) {
                    return t;
                }
            }
            return endOfData();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ʽ, reason: contains not printable characters */
    static class C1455<F, T> extends AbstractC1387<F, T> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2924 f4684;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1455(Iterator it, InterfaceC2924 interfaceC2924) {
            super(it);
            this.f4684 = interfaceC2924;
        }

        @Override // com.google.common.collect.AbstractC1387
        /* JADX INFO: renamed from: ʻ */
        T mo5076(F f) {
            return (T) this.f4684.apply(f);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ʾ, reason: contains not printable characters */
    static class C1456<T> implements Iterator<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int f4685;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f4686;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Iterator f4687;

        C1456(int i, Iterator it) {
            this.f4686 = i;
            this.f4687 = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4685 < this.f4686 && this.f4687.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f4685++;
            return (T) this.f4687.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f4687.remove();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ʿ, reason: contains not printable characters */
    static class C1457<T> extends AbstractC1390<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f4688;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Object f4689;

        C1457(Object obj) {
            this.f4689 = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f4688;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f4688) {
                throw new NoSuchElementException();
            }
            this.f4688 = true;
            return (T) this.f4689;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ˆ, reason: contains not printable characters */
    private static final class C1458<T> extends AbstractC1373<T> {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        static final AbstractC1391<Object> f4690 = new C1458(new Object[0], 0, 0, 0);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final T[] f4691;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final int f4692;

        C1458(T[] tArr, int i, int i2, int i3) {
            super(i2, i3);
            this.f4691 = tArr;
            this.f4692 = i;
        }

        @Override // com.google.common.collect.AbstractC1373
        /* JADX INFO: renamed from: ʻ */
        protected T mo5070(int i) {
            return this.f4691[this.f4692 + i];
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ˈ, reason: contains not printable characters */
    private static class C1459<T> implements Iterator<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Iterator<? extends T> f4693;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Iterator<? extends T> f4694 = C1452.m5229();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private Iterator<? extends Iterator<? extends T>> f4695;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private Deque<Iterator<? extends Iterator<? extends T>>> f4696;

        C1459(Iterator<? extends Iterator<? extends T>> it) {
            this.f4695 = (Iterator) C2938.m7895(it);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Iterator<? extends Iterator<? extends T>> m5243() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.f4695;
                if (it != null && it.hasNext()) {
                    return this.f4695;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.f4696;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f4695 = this.f4696.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) C2938.m7895(this.f4694)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> itM5243 = m5243();
                this.f4695 = itM5243;
                if (itM5243 == null) {
                    return false;
                }
                Iterator<? extends T> next = itM5243.next();
                this.f4694 = next;
                if (next instanceof C1459) {
                    C1459 c1459 = (C1459) next;
                    this.f4694 = c1459.f4694;
                    if (this.f4696 == null) {
                        this.f4696 = new ArrayDeque();
                    }
                    this.f4696.addFirst(this.f4695);
                    if (c1459.f4696 != null) {
                        while (!c1459.f4696.isEmpty()) {
                            this.f4696.addFirst(c1459.f4696.removeLast());
                        }
                    }
                    this.f4695 = c1459.f4695;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends T> it = this.f4694;
            this.f4693 = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            C1408.m5100(this.f4693 != null);
            this.f4693.remove();
            this.f4693 = null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ˉ, reason: contains not printable characters */
    private static class C1460<T> extends AbstractC1390<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Queue<InterfaceC1407<T>> f4697;

        /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ˉ$ʻ, reason: contains not printable characters */
        class C1461 implements Comparator<InterfaceC1407<T>> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Comparator f4698;

            C1461(Comparator comparator) {
                this.f4698 = comparator;
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(InterfaceC1407<T> interfaceC1407, InterfaceC1407<T> interfaceC14072) {
                return this.f4698.compare(interfaceC1407.peek(), interfaceC14072.peek());
            }
        }

        public C1460(Iterable<? extends Iterator<? extends T>> iterable, Comparator<? super T> comparator) {
            this.f4697 = new PriorityQueue(2, new C1461(comparator));
            for (Iterator<? extends T> it : iterable) {
                if (it.hasNext()) {
                    this.f4697.add(C1452.m5238(it));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f4697.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            InterfaceC1407<T> interfaceC1407Remove = this.f4697.remove();
            T next = interfaceC1407Remove.next();
            if (interfaceC1407Remove.hasNext()) {
                this.f4697.add(interfaceC1407Remove);
            }
            return next;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᐧᐧ$ˊ, reason: contains not printable characters */
    private static class C1462<E> implements InterfaceC1407<E> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Iterator<? extends E> f4700;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f4701;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private E f4702;

        public C1462(Iterator<? extends E> it) {
            this.f4700 = (Iterator) C2938.m7895(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4701 || this.f4700.hasNext();
        }

        @Override // com.google.common.collect.InterfaceC1407, java.util.Iterator
        public E next() {
            if (!this.f4701) {
                return this.f4700.next();
            }
            E e = this.f4702;
            this.f4701 = false;
            this.f4702 = null;
            return e;
        }

        @Override // com.google.common.collect.InterfaceC1407
        public E peek() {
            if (!this.f4701) {
                this.f4702 = this.f4700.next();
                this.f4701 = true;
            }
            return this.f4702;
        }

        @Override // java.util.Iterator
        public void remove() {
            C2938.m7901(!this.f4701, "Can't remove after you've peeked at next");
            this.f4700.remove();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> boolean m5222(Collection<T> collection, Iterator<? extends T> it) {
        C2938.m7895(collection);
        C2938.m7895(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T> boolean m5223(Iterator<T> it, InterfaceC2939<? super T> interfaceC2939) {
        return m5235(it, interfaceC2939) != -1;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static <T> ListIterator<T> m5224(Iterator<T> it) {
        return (ListIterator) it;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <T> Iterator<T> m5225(Iterator<? extends Iterator<? extends T>> it) {
        return new C1459(it);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <T> Iterator<T> m5226(Iterator<? extends T> it, Iterator<? extends T> it2) {
        C2938.m7895(it);
        C2938.m7895(it2);
        return m5225(m5227(it, it2));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static <T> Iterator<T> m5227(T... tArr) {
        return new C1453(tArr);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static boolean m5228(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !C2932.m7877(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static <T> AbstractC1390<T> m5229() {
        return m5230();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static <T> AbstractC1391<T> m5230() {
        return (AbstractC1391<T>) C1458.f4690;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static <T> AbstractC1390<T> m5231(Iterator<T> it, InterfaceC2939<? super T> interfaceC2939) {
        C2938.m7895(it);
        C2938.m7895(interfaceC2939);
        return new C1454(it, interfaceC2939);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <T> AbstractC1390<T> m5232(T... tArr) {
        return m5233(tArr, 0, tArr.length, 0);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static <T> AbstractC1391<T> m5233(T[] tArr, int i, int i2, int i3) {
        C2938.m7887(i2 >= 0);
        C2938.m7899(i, i + i2, tArr.length);
        C2938.m7897(i3, i2);
        return i2 == 0 ? m5230() : new C1458(tArr, i, i2, i3);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static <T> T m5234(Iterator<? extends T> it, T t) {
        return it.hasNext() ? it.next() : t;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static <T> int m5235(Iterator<T> it, InterfaceC2939<? super T> interfaceC2939) {
        C2938.m7896(interfaceC2939, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (interfaceC2939.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static <T> Iterator<T> m5236(Iterator<T> it, int i) {
        C2938.m7895(it);
        C2938.m7888(i >= 0, "limit is negative");
        return new C1456(i, it);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static <T> AbstractC1390<T> m5237(Iterable<? extends Iterator<? extends T>> iterable, Comparator<? super T> comparator) {
        C2938.m7896(iterable, "iterators");
        C2938.m7896(comparator, "comparator");
        return new C1460(iterable, comparator);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static <T> InterfaceC1407<T> m5238(Iterator<? extends T> it) {
        return it instanceof C1462 ? (C1462) it : new C1462(it);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static <T> AbstractC1390<T> m5239(T t) {
        return new C1457(t);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static int m5240(Iterator<?> it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return C3000.m8002(j);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static String m5241(Iterator<?> it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static <F, T> Iterator<T> m5242(Iterator<F> it, InterfaceC2924<? super F, ? extends T> interfaceC2924) {
        C2938.m7895(interfaceC2924);
        return new C1455(it, interfaceC2924);
    }
}
