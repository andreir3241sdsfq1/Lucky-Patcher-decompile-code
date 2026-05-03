package p077;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ʽﾞ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2911<T> implements Iterator<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private EnumC2913 f8969 = EnumC2913.NOT_READY;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private T f8970;

    /* JADX INFO: renamed from: ʽﾞ.ʼ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C2912 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f8971;

        static {
            int[] iArr = new int[EnumC2913.values().length];
            f8971 = iArr;
            try {
                iArr[EnumC2913.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8971[EnumC2913.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ʼ$ʼ, reason: contains not printable characters */
    private enum EnumC2913 {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC2911() {
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean m7839() {
        this.f8969 = EnumC2913.FAILED;
        this.f8970 = mo7840();
        if (this.f8969 == EnumC2913.DONE) {
            return false;
        }
        this.f8969 = EnumC2913.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2938.m7900(this.f8969 != EnumC2913.FAILED);
        int i = C2912.f8971[this.f8969.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return m7839();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8969 = EnumC2913.NOT_READY;
        T t = this.f8970;
        this.f8970 = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected abstract T mo7840();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final T m7841() {
        this.f8969 = EnumC2913.DONE;
        return null;
    }
}
