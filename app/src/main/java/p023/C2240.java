package p023;

import com.google.common.collect.AbstractC1478;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: ʻﹳ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2240 extends AbstractSet<C2236> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static final C2240 f6473 = new C2240(AbstractC1478.m5280());

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Set<C2236> f6474;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f6475 = 0;

    public C2240(Set<C2236> set) {
        this.f6474 = set;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<C2236> iterator() {
        return this.f6474.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f6474.size();
    }
}
