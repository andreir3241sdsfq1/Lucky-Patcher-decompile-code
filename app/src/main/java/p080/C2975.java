package p080;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import p077.C2938;
import p077.C2962;

/* JADX INFO: renamed from: ʾʼ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2975 implements Closeable {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final InterfaceC2978 f9038;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final InterfaceC2978 f9039;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Deque<Closeable> f9040 = new ArrayDeque(4);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Throwable f9041;

    /* JADX INFO: renamed from: ʾʼ.ʿ$ʻ, reason: contains not printable characters */
    static final class C2976 implements InterfaceC2978 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final C2976 f9042 = new C2976();

        C2976() {
        }

        @Override // p080.C2975.InterfaceC2978
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo7965(Closeable closeable, Throwable th, Throwable th2) {
            C2974.f9037.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    /* JADX INFO: renamed from: ʾʼ.ʿ$ʼ, reason: contains not printable characters */
    static final class C2977 implements InterfaceC2978 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final C2977 f9043 = new C2977();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final Method f9044 = m7966();

        C2977() {
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static Method m7966() {
            try {
                return Throwable.class.getMethod("addSuppressed", Throwable.class);
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        static boolean m7967() {
            return f9044 != null;
        }

        @Override // p080.C2975.InterfaceC2978
        /* JADX INFO: renamed from: ʻ */
        public void mo7965(Closeable closeable, Throwable th, Throwable th2) {
            if (th == th2) {
                return;
            }
            try {
                f9044.invoke(th, th2);
            } catch (Throwable unused) {
                C2976.f9042.mo7965(closeable, th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: ʾʼ.ʿ$ʽ, reason: contains not printable characters */
    interface InterfaceC2978 {
        /* JADX INFO: renamed from: ʻ */
        void mo7965(Closeable closeable, Throwable th, Throwable th2);
    }

    static {
        f9038 = C2977.m7967() ? C2977.f9043 : C2976.f9042;
    }

    C2975(InterfaceC2978 interfaceC2978) {
        this.f9039 = (InterfaceC2978) C2938.m7895(interfaceC2978);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C2975 m7962() {
        return new C2975(f9038);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th = this.f9041;
        while (!this.f9040.isEmpty()) {
            Closeable closeableRemoveFirst = this.f9040.removeFirst();
            try {
                closeableRemoveFirst.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.f9039.mo7965(closeableRemoveFirst, th, th2);
                }
            }
        }
        if (this.f9041 != null || th == null) {
            return;
        }
        C2962.m7935(th, IOException.class);
        throw new AssertionError(th);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public <C extends Closeable> C m7963(C c) {
        if (c != null) {
            this.f9040.addFirst(c);
        }
        return c;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public RuntimeException m7964(Throwable th) throws Throwable {
        C2938.m7895(th);
        this.f9041 = th;
        C2962.m7935(th, IOException.class);
        throw new RuntimeException(th);
    }
}
