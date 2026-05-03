package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.ᵔᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1477<E> extends AbstractC1478<E> {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static final C1477<Object> f4726 = new C1477<>(new Object[0], 0, null, 0, 0);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final transient Object[] f4727;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final transient Object[] f4728;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final transient int f4729;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final transient int f4730;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final transient int f4731;

    C1477(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f4727 = objArr;
        this.f4728 = objArr2;
        this.f4729 = i2;
        this.f4730 = i;
        this.f4731 = i3;
    }

    @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f4728;
        if (obj == null || objArr == null) {
            return false;
        }
        int iM5159 = C1432.m5159(obj);
        while (true) {
            int i = iM5159 & this.f4729;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM5159 = i + 1;
        }
    }

    @Override // com.google.common.collect.AbstractC1478, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f4730;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f4731;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʽ */
    int mo5141(Object[] objArr, int i) {
        System.arraycopy(this.f4727, 0, objArr, i, this.f4731);
        return i + this.f4731;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʾ */
    Object[] mo5142() {
        return this.f4727;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʿ */
    int mo5143() {
        return this.f4731;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ˆ */
    int mo5144() {
        return 0;
    }

    @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ˉ */
    public AbstractC1390<E> iterator() {
        return mo5171().iterator();
    }

    @Override // com.google.common.collect.AbstractC1478
    /* JADX INFO: renamed from: י */
    AbstractC1447<E> mo5169() {
        return AbstractC1447.m5203(this.f4727, this.f4731);
    }

    @Override // com.google.common.collect.AbstractC1478
    /* JADX INFO: renamed from: ـ */
    boolean mo5268() {
        return true;
    }
}
