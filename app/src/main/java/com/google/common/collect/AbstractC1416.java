package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1416 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final AbstractC1416 f4631 = new C1417();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final AbstractC1416 f4632 = new C1418(-1);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final AbstractC1416 f4633 = new C1418(1);

    /* JADX INFO: renamed from: com.google.common.collect.ˋ$ʻ, reason: contains not printable characters */
    static class C1417 extends AbstractC1416 {
        C1417() {
            super(null);
        }

        @Override // com.google.common.collect.AbstractC1416
        /* JADX INFO: renamed from: ʾ */
        public AbstractC1416 mo5128(Comparable comparable, Comparable comparable2) {
            return m5130(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.AbstractC1416
        /* JADX INFO: renamed from: ʿ */
        public int mo5129() {
            return 0;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        AbstractC1416 m5130(int i) {
            return i < 0 ? AbstractC1416.f4632 : i > 0 ? AbstractC1416.f4633 : AbstractC1416.f4631;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ˋ$ʼ, reason: contains not printable characters */
    private static final class C1418 extends AbstractC1416 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final int f4634;

        C1418(int i) {
            super(null);
            this.f4634 = i;
        }

        @Override // com.google.common.collect.AbstractC1416
        /* JADX INFO: renamed from: ʾ */
        public AbstractC1416 mo5128(Comparable comparable, Comparable comparable2) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC1416
        /* JADX INFO: renamed from: ʿ */
        public int mo5129() {
            return this.f4634;
        }
    }

    private AbstractC1416() {
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static AbstractC1416 m5127() {
        return f4631;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public abstract AbstractC1416 mo5128(Comparable<?> comparable, Comparable<?> comparable2);

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public abstract int mo5129();

    /* synthetic */ AbstractC1416(C1417 c1417) {
        this();
    }
}
