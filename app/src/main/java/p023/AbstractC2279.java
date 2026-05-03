package p023;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ʻﹳ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2279<Key> extends AbstractCollection<Map.Entry<Key, Integer>> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Collection<Key> f6531;

    /* JADX INFO: renamed from: ʻﹳ.ˑ$ʻ, reason: contains not printable characters */
    class C2280 implements Iterator<Map.Entry<Key, Integer>> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Iterator f6532;

        C2280(Iterator it) {
            this.f6532 = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6532.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry<Key, Integer> next() {
            C2281 c2281 = new C2281(AbstractC2279.this, null);
            c2281.f6534 = this.f6532.next();
            return c2281;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˑ$ʼ, reason: contains not printable characters */
    private class C2281 implements Map.Entry<Key, Integer> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Key f6534;

        private C2281() {
        }

        @Override // java.util.Map.Entry
        public Key getKey() {
            return this.f6534;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer getValue() {
            return Integer.valueOf(AbstractC2279.this.mo6034(this.f6534));
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer setValue(Integer num) {
            return Integer.valueOf(AbstractC2279.this.mo6035(this.f6534, num.intValue()));
        }

        /* synthetic */ C2281(AbstractC2279 abstractC2279, C2280 c2280) {
            this();
        }
    }

    public AbstractC2279(Collection<Key> collection) {
        this.f6531 = collection;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<Map.Entry<Key, Integer>> iterator() {
        return new C2280(this.f6531.iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f6531.size();
    }

    /* JADX INFO: renamed from: ʼ */
    protected abstract int mo6034(Key key);

    /* JADX INFO: renamed from: ʽ */
    protected abstract int mo6035(Key key, int i);
}
