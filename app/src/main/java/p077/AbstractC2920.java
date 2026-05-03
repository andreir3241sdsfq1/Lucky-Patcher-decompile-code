package p077;

import java.io.Serializable;

/* JADX INFO: renamed from: ʽﾞ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2920<T> {

    /* JADX INFO: renamed from: ʽﾞ.ʿ$ʻ, reason: contains not printable characters */
    static final class C2921 extends AbstractC2920<Object> implements Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final C2921 f8980 = new C2921();

        C2921() {
        }

        @Override // p077.AbstractC2920
        /* JADX INFO: renamed from: ʻ */
        protected boolean mo7853(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // p077.AbstractC2920
        /* JADX INFO: renamed from: ʼ */
        protected int mo7854(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ʿ$ʼ, reason: contains not printable characters */
    static final class C2922 extends AbstractC2920<Object> implements Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final C2922 f8981 = new C2922();

        C2922() {
        }

        @Override // p077.AbstractC2920
        /* JADX INFO: renamed from: ʻ */
        protected boolean mo7853(Object obj, Object obj2) {
            return false;
        }

        @Override // p077.AbstractC2920
        /* JADX INFO: renamed from: ʼ */
        protected int mo7854(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    protected AbstractC2920() {
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static AbstractC2920<Object> m7851() {
        return C2921.f8980;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static AbstractC2920<Object> m7852() {
        return C2922.f8981;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected abstract boolean mo7853(T t, T t2);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected abstract int mo7854(T t);

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final boolean m7855(T t, T t2) {
        if (t == t2) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return mo7853(t, t2);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final int m7856(T t) {
        if (t == null) {
            return 0;
        }
        return mo7854(t);
    }
}
