package p003;

import com.google.common.collect.AbstractC1447;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p013.InterfaceC2096;

/* JADX INFO: renamed from: ʻʽ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1891 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    AbstractC1885 f5948;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f5949;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f5950;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private List<C1889> f5951 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private List<AbstractC1881> f5952 = null;

    /* JADX INFO: renamed from: ʻʽ.ˊ$ʻ, reason: contains not printable characters */
    class C1892 extends AbstractSet<C1889> {

        /* JADX INFO: renamed from: ʻʽ.ˊ$ʻ$ʻ, reason: contains not printable characters */
        class C1893 implements Iterator<C1889> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private C1889 f5954 = null;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ Iterator f5955;

            C1893(Iterator it) {
                this.f5955 = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f5955.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                C1889 c1889 = this.f5954;
                if (c1889 != null) {
                    c1889.f5944 = null;
                }
                this.f5955.remove();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1889 next() {
                C1889 c1889 = (C1889) this.f5955.next();
                this.f5954 = c1889;
                return c1889;
            }
        }

        C1892() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<C1889> iterator() {
            return new C1893(C1891.this.m5616(false).iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1891.this.m5616(false).size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean add(C1889 c1889) {
            if (c1889.m5610()) {
                throw new IllegalArgumentException("Cannot add a label that is already placed. You must remove it from its current location first.");
            }
            C1891 c1891 = C1891.this;
            c1889.f5944 = c1891;
            c1891.m5616(true).add(c1889);
            return true;
        }
    }

    /* JADX INFO: renamed from: ʻʽ.ˊ$ʼ, reason: contains not printable characters */
    class C1894 extends AbstractSet<AbstractC1881> {

        /* JADX INFO: renamed from: ʻʽ.ˊ$ʼ$ʻ, reason: contains not printable characters */
        class C1895 implements Iterator<AbstractC1881> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private AbstractC1881 f5958 = null;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ Iterator f5959;

            C1895(Iterator it) {
                this.f5959 = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f5959.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC1881 abstractC1881 = this.f5958;
                if (abstractC1881 != null) {
                    abstractC1881.f5934 = null;
                }
                this.f5959.remove();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public AbstractC1881 next() {
                AbstractC1881 abstractC1881 = (AbstractC1881) this.f5959.next();
                this.f5958 = abstractC1881;
                return abstractC1881;
            }
        }

        C1894() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<AbstractC1881> iterator() {
            return new C1895(C1891.this.m5615(false).iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1891.this.m5615(false).size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean add(AbstractC1881 abstractC1881) {
            if (abstractC1881.f5934 != null) {
                throw new IllegalArgumentException("Cannot add a debug item that has already been added to a method. You must remove it from its current location first.");
            }
            C1891 c1891 = C1891.this;
            abstractC1881.f5934 = c1891;
            c1891.m5615(true).add(abstractC1881);
            return true;
        }
    }

    C1891(AbstractC1885 abstractC1885, int i, int i2) {
        this.f5948 = abstractC1885;
        this.f5949 = i;
        this.f5950 = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public List<AbstractC1881> m5615(boolean z) {
        List<AbstractC1881> list = this.f5952;
        if (list != null) {
            return list;
        }
        if (!z) {
            return AbstractC1447.m5208();
        }
        ArrayList arrayList = new ArrayList(1);
        this.f5952 = arrayList;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public List<C1889> m5616(boolean z) {
        List<C1889> list = this.f5951;
        if (list != null) {
            return list;
        }
        if (!z) {
            return AbstractC1447.m5208();
        }
        ArrayList arrayList = new ArrayList(1);
        this.f5951 = arrayList;
        return arrayList;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public C1889 m5617() {
        C1889 c1889 = new C1889(this);
        m5616(true).add(c1889);
        return c1889;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m5618() {
        return this.f5949;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public Set<AbstractC1881> m5619() {
        return new C1894();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public InterfaceC2096 m5620() {
        return this.f5948;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public Set<C1889> m5621() {
        return new C1892();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m5622(C1891 c1891) {
        if (this.f5951 != null || c1891.f5951 != null) {
            List<C1889> listM5616 = c1891.m5616(true);
            for (C1889 c1889 : m5616(false)) {
                c1889.f5944 = c1891;
                listM5616.add(c1889);
            }
            this.f5951 = null;
        }
        if (this.f5952 == null && c1891.f5951 == null) {
            return;
        }
        List<AbstractC1881> listM5615 = m5615(true);
        Iterator<AbstractC1881> it = listM5615.iterator();
        while (it.hasNext()) {
            it.next().f5934 = c1891;
        }
        listM5615.addAll(c1891.m5615(false));
        c1891.f5952 = listM5615;
        this.f5952 = null;
    }
}
