package p027;

import com.google.common.collect.AbstractC1447;
import java.util.Iterator;

/* JADX INFO: renamed from: ʼʻ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2334<ImmutableItem, Item> {

    /* JADX INFO: renamed from: ʼʻ.ˉ$ʻ, reason: contains not printable characters */
    class C2335 implements Iterator<ImmutableItem> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Iterator f6618;

        C2335(Iterator it) {
            this.f6618 = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6618.hasNext();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public ImmutableItem next() {
            return (ImmutableItem) AbstractC2334.this.mo5830(this.f6618.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f6618.remove();
        }
    }

    /* JADX INFO: renamed from: ʻ */
    protected abstract boolean mo5829(Item item);

    /* JADX INFO: renamed from: ʼ */
    protected abstract ImmutableItem mo5830(Item item);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public AbstractC1447<ImmutableItem> m6254(Iterable<? extends Item> iterable) {
        if (iterable == null) {
            return AbstractC1447.m5208();
        }
        if (iterable instanceof AbstractC1447) {
            Iterator<? extends Item> it = iterable.iterator();
            while (it.hasNext()) {
                if (!mo5829(it.next())) {
                }
            }
            return (AbstractC1447) iterable;
        }
        return AbstractC1447.m5207(new C2335(iterable.iterator()));
    }
}
