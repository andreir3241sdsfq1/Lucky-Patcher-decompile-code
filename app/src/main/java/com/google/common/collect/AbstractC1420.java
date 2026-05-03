package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;
import net.lingala.zip4j.util.InternalZipConstants;
import p077.C2938;
import p083.C2998;

/* JADX INFO: renamed from: com.google.common.collect.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1420<C extends Comparable> implements Comparable<AbstractC1420<C>>, Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C f4635;

    /* JADX INFO: renamed from: com.google.common.collect.ˎ$ʻ, reason: contains not printable characters */
    private static final class C1421 extends AbstractC1420<Comparable<?>> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static final C1421 f4636 = new C1421();

        private C1421() {
            super(null);
        }

        @Override // com.google.common.collect.AbstractC1420
        public int hashCode() {
            return System.identityHashCode(this);
        }

        public String toString() {
            return "+∞";
        }

        @Override // com.google.common.collect.AbstractC1420, java.lang.Comparable
        /* JADX INFO: renamed from: ˆ, reason: merged with bridge method [inline-methods] */
        public int compareTo(AbstractC1420<Comparable<?>> abstractC1420) {
            return abstractC1420 == this ? 0 : 1;
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˈ */
        void mo5136(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˊ */
        void mo5137(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˋ */
        boolean mo5138(Comparable<?> comparable) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ˎ$ʼ, reason: contains not printable characters */
    private static final class C1422<C extends Comparable> extends AbstractC1420<C> {
        C1422(C c) {
            super((Comparable) C2938.m7895(c));
        }

        @Override // com.google.common.collect.AbstractC1420, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((AbstractC1420) obj);
        }

        @Override // com.google.common.collect.AbstractC1420
        public int hashCode() {
            return this.f4635.hashCode() ^ (-1);
        }

        public String toString() {
            return InternalZipConstants.ZIP_FILE_SEPARATOR + this.f4635 + "\\";
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˈ */
        void mo5136(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f4635);
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˊ */
        void mo5137(StringBuilder sb) {
            sb.append(this.f4635);
            sb.append(']');
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˋ */
        boolean mo5138(C c) {
            return C1409.m5105(this.f4635, c) < 0;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ˎ$ʽ, reason: contains not printable characters */
    private static final class C1423 extends AbstractC1420<Comparable<?>> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static final C1423 f4637 = new C1423();

        private C1423() {
            super(null);
        }

        @Override // com.google.common.collect.AbstractC1420
        public int hashCode() {
            return System.identityHashCode(this);
        }

        public String toString() {
            return "-∞";
        }

        @Override // com.google.common.collect.AbstractC1420, java.lang.Comparable
        /* JADX INFO: renamed from: ˆ */
        public int compareTo(AbstractC1420<Comparable<?>> abstractC1420) {
            return abstractC1420 == this ? 0 : -1;
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˈ */
        void mo5136(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˊ */
        void mo5137(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˋ */
        boolean mo5138(Comparable<?> comparable) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ˎ$ʾ, reason: contains not printable characters */
    private static final class C1424<C extends Comparable> extends AbstractC1420<C> {
        C1424(C c) {
            super((Comparable) C2938.m7895(c));
        }

        @Override // com.google.common.collect.AbstractC1420, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((AbstractC1420) obj);
        }

        @Override // com.google.common.collect.AbstractC1420
        public int hashCode() {
            return this.f4635.hashCode();
        }

        public String toString() {
            return "\\" + this.f4635 + InternalZipConstants.ZIP_FILE_SEPARATOR;
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˈ */
        void mo5136(StringBuilder sb) {
            sb.append('[');
            sb.append(this.f4635);
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˊ */
        void mo5137(StringBuilder sb) {
            sb.append(this.f4635);
            sb.append(')');
        }

        @Override // com.google.common.collect.AbstractC1420
        /* JADX INFO: renamed from: ˋ */
        boolean mo5138(C c) {
            return C1409.m5105(this.f4635, c) <= 0;
        }
    }

    AbstractC1420(C c) {
        this.f4635 = c;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static <C extends Comparable> AbstractC1420<C> m5131() {
        return C1421.f4636;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static <C extends Comparable> AbstractC1420<C> m5132(C c) {
        return new C1422(c);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static <C extends Comparable> AbstractC1420<C> m5133() {
        return C1423.f4637;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static <C extends Comparable> AbstractC1420<C> m5134(C c) {
        return new C1424(c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC1420)) {
            return false;
        }
        try {
            return compareTo((AbstractC1420) obj) == 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public abstract int hashCode();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int compareTo(AbstractC1420<C> abstractC1420) {
        if (abstractC1420 == m5133()) {
            return 1;
        }
        if (abstractC1420 == m5131()) {
            return -1;
        }
        int iM5105 = C1409.m5105(this.f4635, abstractC1420.f4635);
        return iM5105 != 0 ? iM5105 : C2998.m7999(this instanceof C1422, abstractC1420 instanceof C1422);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    abstract void mo5136(StringBuilder sb);

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    abstract void mo5137(StringBuilder sb);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    abstract boolean mo5138(C c);
}
