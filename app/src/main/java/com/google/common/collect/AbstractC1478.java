package com.google.common.collect;

import com.google.common.collect.AbstractC1441;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1478<E> extends AbstractC1441<E> implements Set<E> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private transient AbstractC1447<E> f4732;

    /* JADX INFO: renamed from: com.google.common.collect.ᵢ$ʻ, reason: contains not printable characters */
    public static class C1479<E> extends AbstractC1441.AbstractC1442<E> {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        Object[] f4733;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private int f4734;

        public C1479() {
            super(4);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private void m5284(E e) {
            int length = this.f4733.length - 1;
            int iHashCode = e.hashCode();
            int iM5158 = C1432.m5158(iHashCode);
            while (true) {
                int i = iM5158 & length;
                Object[] objArr = this.f4733;
                Object obj = objArr[i];
                if (obj == null) {
                    objArr[i] = e;
                    this.f4734 += iHashCode;
                    super.m5192(e);
                    return;
                } else if (obj.equals(e)) {
                    return;
                } else {
                    iM5158 = i + 1;
                }
            }
        }

        @Override // com.google.common.collect.AbstractC1441.AbstractC1443
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1479<E> mo5194(E e) {
            C2938.m7895(e);
            if (this.f4733 != null && AbstractC1478.m5277(this.f4670) <= this.f4733.length) {
                m5284(e);
                return this;
            }
            this.f4733 = null;
            super.m5192(e);
            return this;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public C1479<E> mo5286(Iterator<? extends E> it) {
            C2938.m7895(it);
            while (it.hasNext()) {
                mo5194(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public AbstractC1478<E> mo5287() {
            AbstractC1478<E> abstractC1478M5278;
            int i = this.f4670;
            if (i == 0) {
                return AbstractC1478.m5280();
            }
            if (i == 1) {
                return AbstractC1478.m5281(this.f4669[0]);
            }
            if (this.f4733 == null || AbstractC1478.m5277(i) != this.f4733.length) {
                abstractC1478M5278 = AbstractC1478.m5278(this.f4670, this.f4669);
                this.f4670 = abstractC1478M5278.size();
            } else {
                Object[] objArrCopyOf = AbstractC1478.m5283(this.f4670, this.f4669.length) ? Arrays.copyOf(this.f4669, this.f4670) : this.f4669;
                abstractC1478M5278 = new C1477<>(objArrCopyOf, this.f4734, this.f4733, r5.length - 1, this.f4670);
            }
            this.f4671 = true;
            this.f4733 = null;
            return abstractC1478M5278;
        }
    }

    AbstractC1478() {
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static int m5277(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            C2938.m7888(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (true) {
            double d = iHighestOneBit;
            Double.isNaN(d);
            if (d * 0.7d >= iMax) {
                return iHighestOneBit;
            }
            iHighestOneBit <<= 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static <E> AbstractC1478<E> m5278(int i, Object... objArr) {
        if (i == 0) {
            return m5280();
        }
        if (i == 1) {
            return m5281(objArr[0]);
        }
        int iM5277 = m5277(i);
        Object[] objArr2 = new Object[iM5277];
        int i2 = iM5277 - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objM5091 = C1403.m5091(objArr[i5], i5);
            int iHashCode = objM5091.hashCode();
            int iM5158 = C1432.m5158(iHashCode);
            while (true) {
                int i6 = iM5158 & i2;
                Object obj = objArr2[i6];
                if (obj == null) {
                    objArr[i4] = objM5091;
                    objArr2[i6] = objM5091;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj.equals(objM5091)) {
                    break;
                }
                iM5158++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            return new C1486(objArr[0], i3);
        }
        if (m5277(i4) < iM5277 / 2) {
            return m5278(i4, objArr);
        }
        if (m5283(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new C1477(objArr, i3, objArr2, i2, i4);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static <E> AbstractC1478<E> m5279(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return m5280();
        }
        E next = it.next();
        return !it.hasNext() ? m5281(next) : new C1479().mo5194(next).mo5286(it).mo5287();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static <E> AbstractC1478<E> m5280() {
        return C1477.f4726;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static <E> AbstractC1478<E> m5281(E e) {
        return new C1486(e);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static <E> AbstractC1478<E> m5282(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        C2938.m7888(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return m5278(length, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static boolean m5283(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1478) && mo5268() && ((AbstractC1478) obj).mo5268() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C1484.m5304(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C1484.m5305(this);
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʼ */
    public AbstractC1447<E> mo5171() {
        AbstractC1447<E> abstractC1447 = this.f4732;
        if (abstractC1447 != null) {
            return abstractC1447;
        }
        AbstractC1447<E> abstractC1447Mo5169 = mo5169();
        this.f4732 = abstractC1447Mo5169;
        return abstractC1447Mo5169;
    }

    @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ˉ */
    public abstract AbstractC1390<E> iterator();

    /* JADX INFO: renamed from: י */
    AbstractC1447<E> mo5169() {
        return AbstractC1447.m5202(toArray());
    }

    /* JADX INFO: renamed from: ـ */
    boolean mo5268() {
        return false;
    }
}
