package p009;

import com.google.common.collect.AbstractC1478;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p011.InterfaceC2072;
import p011.InterfaceC2079;
import p124.AbstractC4197;

/* JADX INFO: renamed from: ʻˊ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2050 implements Iterator<InterfaceC2079> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Iterator<? extends CharSequence> f6305;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Iterator<? extends Set<? extends InterfaceC2072>> f6306;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Iterator<String> f6307;

    /* JADX INFO: renamed from: ʻˊ.ʿ$ʻ, reason: contains not printable characters */
    class C2051 extends AbstractC4197 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Set f6308;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f6309;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f6310;

        C2051(Set set, String str, String str2) {
            this.f6308 = set;
            this.f6309 = str;
            this.f6310 = str2;
        }

        @Override // p011.InterfaceC2079
        public Set<? extends InterfaceC2072> getAnnotations() {
            return this.f6308;
        }

        @Override // p011.InterfaceC2079, p012.InterfaceC2086
        public String getName() {
            return this.f6309;
        }

        @Override // p015.InterfaceC2151, p011.InterfaceC2074
        public String getType() {
            return this.f6310;
        }
    }

    public C2050(List<? extends CharSequence> list, List<? extends Set<? extends InterfaceC2072>> list2, Iterator<String> it) {
        this.f6305 = list.iterator();
        this.f6306 = list2.iterator();
        this.f6307 = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6305.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC2079 next() {
        return new C2051(this.f6306.hasNext() ? this.f6306.next() : AbstractC1478.m5280(), this.f6307.hasNext() ? this.f6307.next() : null, this.f6305.next().toString());
    }
}
