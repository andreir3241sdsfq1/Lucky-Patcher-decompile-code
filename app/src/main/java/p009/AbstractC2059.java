package p009;

import com.google.common.collect.AbstractC1393;
import java.util.Iterator;
import p005.C1956;
import p005.C1974;

/* JADX INFO: renamed from: ʻˊ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2059<T> extends AbstractC1393<T> implements Iterator<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C1974 f6327;

    protected AbstractC2059(C1956 c1956, int i) {
        this.f6327 = c1956.m5749(i);
    }

    @Override // com.google.common.collect.AbstractC1393
    protected T computeNext() {
        return mo5727(this.f6327);
    }

    /* JADX INFO: renamed from: ʻ */
    protected abstract T mo5727(C1974 c1974);
}
