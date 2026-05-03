package com.google.common.collect;

import com.google.common.collect.AbstractC1441;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1447<E> extends AbstractC1441<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final AbstractC1391<Object> f4674 = new C1449(C1425.f4638, 0);

    /* JADX INFO: renamed from: com.google.common.collect.ᐧ$ʻ, reason: contains not printable characters */
    public static final class C1448<E> extends AbstractC1441.AbstractC1442<E> {
        public C1448() {
            this(4);
        }

        @Override // com.google.common.collect.AbstractC1441.AbstractC1443
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1448<E> mo5194(E e) {
            super.m5192(e);
            return this;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public C1448<E> m5218(Iterator<? extends E> it) {
            super.m5195(it);
            return this;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public AbstractC1447<E> m5219() {
            this.f4671 = true;
            return AbstractC1447.m5203(this.f4669, this.f4670);
        }

        C1448(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᐧ$ʼ, reason: contains not printable characters */
    static class C1449<E> extends AbstractC1373<E> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final AbstractC1447<E> f4675;

        C1449(AbstractC1447<E> abstractC1447, int i) {
            super(abstractC1447.size(), i);
            this.f4675 = abstractC1447;
        }

        @Override // com.google.common.collect.AbstractC1373
        /* JADX INFO: renamed from: ʻ */
        protected E mo5070(int i) {
            return this.f4675.get(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᐧ$ʽ, reason: contains not printable characters */
    private static class C1450<E> extends AbstractC1447<E> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final transient AbstractC1447<E> f4676;

        C1450(AbstractC1447<E> abstractC1447) {
            this.f4676 = abstractC1447;
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        private int m5220(int i) {
            return (size() - 1) - i;
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        private int m5221(int i) {
            return size() - i;
        }

        @Override // com.google.common.collect.AbstractC1447, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f4676.contains(obj);
        }

        @Override // java.util.List
        public E get(int i) {
            C2938.m7893(i, size());
            return this.f4676.get(m5220(i));
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f4676.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return m5220(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.AbstractC1447, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f4676.indexOf(obj);
            if (iIndexOf >= 0) {
                return m5220(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f4676.size();
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ˈ */
        boolean mo5145() {
            return this.f4676.mo5145();
        }

        @Override // com.google.common.collect.AbstractC1447
        /* JADX INFO: renamed from: ᵔ */
        public AbstractC1447<E> mo5214() {
            return this.f4676;
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        /* JADX INFO: renamed from: ⁱ, reason: merged with bridge method [inline-methods] */
        public AbstractC1447<E> subList(int i, int i2) {
            C2938.m7899(i, i2, size());
            return this.f4676.subList(m5221(i2), m5221(i)).mo5214();
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ᐧ$ʾ, reason: contains not printable characters */
    class C1451 extends AbstractC1447<E> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final transient int f4677;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final transient int f4678;

        C1451(int i, int i2) {
            this.f4677 = i;
            this.f4678 = i2;
        }

        @Override // java.util.List
        public E get(int i) {
            C2938.m7893(i, this.f4678);
            return AbstractC1447.this.get(i + this.f4677);
        }

        @Override // com.google.common.collect.AbstractC1447, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f4678;
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ʾ */
        Object[] mo5142() {
            return AbstractC1447.this.mo5142();
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ʿ */
        int mo5143() {
            return AbstractC1447.this.mo5144() + this.f4677 + this.f4678;
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ˆ */
        int mo5144() {
            return AbstractC1447.this.mo5144() + this.f4677;
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ˈ */
        boolean mo5145() {
            return true;
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        /* JADX INFO: renamed from: ⁱ */
        public AbstractC1447<E> subList(int i, int i2) {
            C2938.m7899(i, i2, this.f4678);
            AbstractC1447 abstractC1447 = AbstractC1447.this;
            int i3 = this.f4677;
            return abstractC1447.subList(i + i3, i2 + i3);
        }

        @Override // com.google.common.collect.AbstractC1447, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    AbstractC1447() {
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static <E> AbstractC1447<E> m5202(Object[] objArr) {
        return m5203(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static <E> AbstractC1447<E> m5203(Object[] objArr, int i) {
        return i == 0 ? m5208() : new C1425(objArr, i);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static <E> AbstractC1447<E> m5204(Object... objArr) {
        return m5202(C1403.m5092(objArr));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static <E> AbstractC1447<E> m5205(Iterable<? extends E> iterable) {
        C2938.m7895(iterable);
        return iterable instanceof Collection ? m5206((Collection) iterable) : m5207(iterable.iterator());
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static <E> AbstractC1447<E> m5206(Collection<? extends E> collection) {
        if (!(collection instanceof AbstractC1441)) {
            return m5204(collection.toArray());
        }
        AbstractC1447<E> abstractC1447Mo5171 = ((AbstractC1441) collection).mo5171();
        return abstractC1447Mo5171.mo5145() ? m5202(abstractC1447Mo5171.toArray()) : abstractC1447Mo5171;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static <E> AbstractC1447<E> m5207(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return m5208();
        }
        E next = it.next();
        return !it.hasNext() ? m5209(next) : new C1448().mo5194(next).m5218(it).m5219();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static <E> AbstractC1447<E> m5208() {
        return (AbstractC1447<E>) C1425.f4638;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static <E> AbstractC1447<E> m5209(E e) {
        return m5204(e);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static <E> AbstractC1447<E> m5210(E e, E e2) {
        return m5204(e, e2);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static <E> AbstractC1447<E> m5211(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C2938.m7895(comparator);
        Object[] objArrM5342 = C1491.m5342(iterable);
        C1403.m5092(objArrM5342);
        Arrays.sort(objArrM5342, comparator);
        return m5202(objArrM5342);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return C1465.m5253(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C1465.m5254(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C1465.m5256(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʼ */
    public final AbstractC1447<E> mo5171() {
        return this;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʽ */
    int mo5141(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ˉ, reason: merged with bridge method [inline-methods] */
    public AbstractC1390<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1391<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1391<E> listIterator(int i) {
        C2938.m7897(i, size());
        return isEmpty() ? (AbstractC1391<E>) f4674 : new C1449(this, i);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public AbstractC1447<E> mo5214() {
        return size() <= 1 ? this : new C1450(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public AbstractC1447<E> subList(int i, int i2) {
        C2938.m7899(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? m5208() : m5216(i, i2);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    AbstractC1447<E> m5216(int i, int i2) {
        return new C1451(i, i2 - i);
    }
}
