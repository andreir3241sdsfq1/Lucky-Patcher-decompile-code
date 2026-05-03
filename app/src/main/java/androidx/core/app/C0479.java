package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: androidx.core.app.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0479 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected static final Class<?> f1876;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected static final Field f1877;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected static final Field f1878;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected static final Method f1879;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected static final Method f1880;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected static final Method f1881;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final Handler f1882 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: androidx.core.app.ˏ$ʻ, reason: contains not printable characters */
    class RunnableC0480 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C0483 f1883;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Object f1884;

        RunnableC0480(C0483 c0483, Object obj) {
            this.f1883 = c0483;
            this.f1884 = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1883.f1889 = this.f1884;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.ˏ$ʼ, reason: contains not printable characters */
    class RunnableC0481 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Application f1885;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C0483 f1886;

        RunnableC0481(Application application, C0483 c0483) {
            this.f1885 = application;
            this.f1886 = c0483;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1885.unregisterActivityLifecycleCallbacks(this.f1886);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.ˏ$ʽ, reason: contains not printable characters */
    class RunnableC0482 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Object f1887;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Object f1888;

        RunnableC0482(Object obj, Object obj2) {
            this.f1887 = obj;
            this.f1888 = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = C0479.f1879;
                if (method != null) {
                    method.invoke(this.f1887, this.f1888, Boolean.FALSE, "AppCompat recreation");
                } else {
                    C0479.f1880.invoke(this.f1887, this.f1888, Boolean.FALSE);
                }
            } catch (RuntimeException e) {
                if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.ˏ$ʾ, reason: contains not printable characters */
    private static final class C0483 implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        Object f1889;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Activity f1890;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f1891;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean f1892 = false;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f1893 = false;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean f1894 = false;

        C0483(Activity activity) {
            this.f1890 = activity;
            this.f1891 = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f1890 == activity) {
                this.f1890 = null;
                this.f1893 = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f1893 || this.f1894 || this.f1892 || !C0479.m1487(this.f1889, this.f1891, activity)) {
                return;
            }
            this.f1894 = true;
            this.f1889 = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f1890 == activity) {
                this.f1892 = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> clsM1480 = m1480();
        f1876 = clsM1480;
        f1877 = m1481();
        f1878 = m1485();
        f1879 = m1483(clsM1480);
        f1880 = m1482(clsM1480);
        f1881 = m1484(clsM1480);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Class<?> m1480() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Field m1481() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Method m1482(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Method m1483(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static Method m1484(Class<?> cls) {
        if (m1486() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static Field m1485() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static boolean m1486() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected static boolean m1487(Object obj, int i, Activity activity) {
        try {
            Object obj2 = f1878.get(activity);
            if (obj2 == obj && activity.hashCode() == i) {
                f1882.postAtFrontOfQueue(new RunnableC0482(f1877.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static boolean m1488(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (m1486() && f1881 == null) {
            return false;
        }
        if (f1880 == null && f1879 == null) {
            return false;
        }
        try {
            Object obj2 = f1878.get(activity);
            if (obj2 == null || (obj = f1877.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0483 c0483 = new C0483(activity);
            application.registerActivityLifecycleCallbacks(c0483);
            Handler handler = f1882;
            handler.post(new RunnableC0480(c0483, obj2));
            try {
                if (m1486()) {
                    Method method = f1881;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new RunnableC0481(application, c0483));
                return true;
            } catch (Throwable th) {
                f1882.post(new RunnableC0481(application, c0483));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
