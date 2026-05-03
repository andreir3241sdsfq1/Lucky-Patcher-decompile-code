package p077;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ʽﾞ.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2962 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Object f9025;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final Method f9026;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final Method f9027;

    static {
        Object objM7930 = m7930();
        f9025 = objM7930;
        f9026 = objM7930 == null ? null : m7929();
        f9027 = objM7930 != null ? m7932() : null;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Method m7929() {
        return m7931("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Object m7930() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Method m7931(String str, Class<?>... clsArr) throws ThreadDeath {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Method m7932() {
        try {
            Method methodM7931 = m7931("getStackTraceDepth", Throwable.class);
            if (methodM7931 == null) {
                return null;
            }
            methodM7931.invoke(m7930(), new Throwable());
            return methodM7931;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <X extends Throwable> void m7933(Throwable th, Class<X> cls) throws Throwable {
        if (th != null) {
            m7936(th, cls);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m7934(Throwable th) {
        if (th != null) {
            m7937(th);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static <X extends Throwable> void m7935(Throwable th, Class<X> cls) throws Throwable {
        m7933(th, cls);
        m7934(th);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static <X extends Throwable> void m7936(Throwable th, Class<X> cls) throws Throwable {
        C2938.m7895(th);
        if (cls.isInstance(th)) {
            throw cls.cast(th);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m7937(Throwable th) {
        C2938.m7895(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }
}
