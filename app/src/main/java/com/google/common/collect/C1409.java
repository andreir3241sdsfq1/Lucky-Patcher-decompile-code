package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;
import p077.C2938;
import p077.InterfaceC2924;
import p077.InterfaceC2939;

/* JADX INFO: renamed from: com.google.common.collect.ˈˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1409<C extends Comparable> extends AbstractC1419 implements InterfaceC2939<C>, Serializable {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final C1409<Comparable> f4625 = new C1409<>(AbstractC1420.m5133(), AbstractC1420.m5131());

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final AbstractC1420<C> f4626;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final AbstractC1420<C> f4627;

    /* JADX INFO: renamed from: com.google.common.collect.ˈˈ$ʻ, reason: contains not printable characters */
    static class C1410 implements InterfaceC2924<C1409, AbstractC1420> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final C1410 f4628 = new C1410();

        C1410() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC1420 apply(C1409 c1409) {
            return c1409.f4626;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ˈˈ$ʼ, reason: contains not printable characters */
    private static class C1411 extends AbstractC1444<C1409<?>> implements Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final AbstractC1444<C1409<?>> f4629 = new C1411();

        private C1411() {
        }

        @Override // com.google.common.collect.AbstractC1444, java.util.Comparator
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C1409<?> c1409, C1409<?> c14092) {
            return AbstractC1416.m5127().mo5128(c1409.f4626, c14092.f4626).mo5128(c1409.f4627, c14092.f4627).mo5129();
        }
    }

    private C1409(AbstractC1420<C> abstractC1420, AbstractC1420<C> abstractC14202) {
        this.f4626 = (AbstractC1420) C2938.m7895(abstractC1420);
        this.f4627 = (AbstractC1420) C2938.m7895(abstractC14202);
        if (abstractC1420.compareTo(abstractC14202) > 0 || abstractC1420 == AbstractC1420.m5131() || abstractC14202 == AbstractC1420.m5133()) {
            throw new IllegalArgumentException("Invalid range: " + m5110(abstractC1420, abstractC14202));
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <C extends Comparable<?>> C1409<C> m5101() {
        return (C1409<C>) f4625;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <C extends Comparable<?>> C1409<C> m5102(C c) {
        return m5106(AbstractC1420.m5134(c), AbstractC1420.m5131());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <C extends Comparable<?>> C1409<C> m5103(C c) {
        return m5106(AbstractC1420.m5133(), AbstractC1420.m5132(c));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <C extends Comparable<?>> C1409<C> m5104(C c, C c2) {
        return m5106(AbstractC1420.m5134(c), AbstractC1420.m5132(c2));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static int m5105(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static <C extends Comparable<?>> C1409<C> m5106(AbstractC1420<C> abstractC1420, AbstractC1420<C> abstractC14202) {
        return new C1409<>(abstractC1420, abstractC14202);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static <C extends Comparable<?>> InterfaceC2924<C1409<C>, AbstractC1420<C>> m5107() {
        return C1410.f4628;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static <C extends Comparable<?>> C1409<C> m5108(C c, C c2) {
        return m5106(AbstractC1420.m5132(c), AbstractC1420.m5132(c2));
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    static <C extends Comparable<?>> AbstractC1444<C1409<C>> m5109() {
        return (AbstractC1444<C1409<C>>) C1411.f4629;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static String m5110(AbstractC1420<?> abstractC1420, AbstractC1420<?> abstractC14202) {
        StringBuilder sb = new StringBuilder(16);
        abstractC1420.mo5136(sb);
        sb.append("..");
        abstractC14202.mo5137(sb);
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1409)) {
            return false;
        }
        C1409 c1409 = (C1409) obj;
        return this.f4626.equals(c1409.f4626) && this.f4627.equals(c1409.f4627);
    }

    public int hashCode() {
        return (this.f4626.hashCode() * 31) + this.f4627.hashCode();
    }

    public String toString() {
        return m5110(this.f4626, this.f4627);
    }

    @Override // p077.InterfaceC2939
    @Deprecated
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean apply(C c) {
        return m5112(c);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m5112(C c) {
        C2938.m7895(c);
        return this.f4626.mo5138(c) && !this.f4627.mo5138(c);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C1409<C> m5113(C1409<C> c1409) {
        int iMo5135 = this.f4626.compareTo(c1409.f4626);
        int iMo51352 = this.f4627.compareTo(c1409.f4627);
        if (iMo5135 >= 0 && iMo51352 <= 0) {
            return this;
        }
        if (iMo5135 > 0 || iMo51352 < 0) {
            return m5106(iMo5135 >= 0 ? this.f4626 : c1409.f4626, iMo51352 <= 0 ? this.f4627 : c1409.f4627);
        }
        return c1409;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m5114(C1409<C> c1409) {
        return this.f4626.compareTo(c1409.f4627) <= 0 && c1409.f4626.compareTo(this.f4627) <= 0;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean m5115() {
        return this.f4626.equals(this.f4627);
    }
}
