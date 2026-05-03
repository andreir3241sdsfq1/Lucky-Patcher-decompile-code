package p009;

import java.util.AbstractList;

/* JADX INFO: renamed from: ʻˊ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2047<T> extends AbstractList<T> {
    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        if (i < 0 || i >= size()) {
            throw new IndexOutOfBoundsException();
        }
        return mo5762(i);
    }

    /* JADX INFO: renamed from: ʼ */
    public abstract T mo5762(int i);
}
