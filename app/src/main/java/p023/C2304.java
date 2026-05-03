package p023;

import com.google.common.collect.AbstractC1447;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: ʻﹳ.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2304 extends AbstractList<C2310> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static final C2304 f6584 = new C2304(AbstractC1447.m5208());

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final List<? extends C2310> f6585;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f6586 = 0;

    public C2304(List<? extends C2310> list) {
        this.f6585 = list;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f6585.size();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 get(int i) {
        return this.f6585.get(i);
    }
}
