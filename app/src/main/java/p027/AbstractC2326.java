package p027;

import java.util.AbstractSequentialList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ʼʻ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2326<T> extends AbstractSequentialList<T> {

    /* JADX INFO: renamed from: ʼʻ.ʻ$ʻ, reason: contains not printable characters */
    class C2327 extends AbstractC2328<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int f6611;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Iterator<T> f6612;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f6613;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ Iterator f6614;

        C2327(int i, Iterator it) {
            this.f6613 = i;
            this.f6614 = it;
            this.f6611 = i - 1;
            this.f6612 = it;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Iterator<T> m6239() {
            if (this.f6612 == null) {
                try {
                    this.f6612 = AbstractC2326.this.m6238(this.f6611 + 1);
                } catch (IndexOutOfBoundsException unused) {
                    throw new NoSuchElementException();
                }
            }
            return this.f6612;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return m6239().hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f6611 >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            T next = m6239().next();
            this.f6611++;
            return next;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f6611 + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            this.f6612 = null;
            try {
                AbstractC2326 abstractC2326 = AbstractC2326.this;
                int i = this.f6611;
                this.f6611 = i - 1;
                return (T) abstractC2326.m6238(i).next();
            } catch (IndexOutOfBoundsException unused) {
                throw new NoSuchElementException();
            }
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f6611;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Iterator<T> m6238(int i) {
        if (i < 0) {
            throw new NoSuchElementException();
        }
        Iterator<T> it = iterator();
        for (int i2 = 0; i2 < i; i2++) {
            it.next();
        }
        return it;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public abstract Iterator<T> iterator();

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public ListIterator<T> listIterator(int i) {
        try {
            return new C2327(i, m6238(i));
        } catch (NoSuchElementException unused) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }
}
