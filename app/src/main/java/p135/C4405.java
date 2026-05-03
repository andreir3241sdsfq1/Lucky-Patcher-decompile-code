package p135;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import java.lang.reflect.Method;
import p055.C2825;

/* JADX INFO: renamed from: ⁱ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4405 {

    /* JADX INFO: renamed from: ⁱ.ˈ$ʻ, reason: contains not printable characters */
    public static abstract class AbstractC4406 {

        /* JADX INFO: renamed from: ⁱ.ˈ$ʻ$ʻ, reason: contains not printable characters */
        class RunnableC4407 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Typeface f11948;

            RunnableC4407(Typeface typeface) {
                this.f11948 = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC4406.this.mo732(this.f11948);
            }
        }

        /* JADX INFO: renamed from: ⁱ.ˈ$ʻ$ʼ, reason: contains not printable characters */
        class RunnableC4408 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f11950;

            RunnableC4408(int i) {
                this.f11950 = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC4406.this.mo731(this.f11950);
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static Handler m9842(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final void m9843(int i, Handler handler) {
            m9842(handler).post(new RunnableC4408(i));
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final void m9844(Typeface typeface, Handler handler) {
            m9842(handler).post(new RunnableC4407(typeface));
        }

        /* JADX INFO: renamed from: ʾ */
        public abstract void mo731(int i);

        /* JADX INFO: renamed from: ʿ */
        public abstract void mo732(Typeface typeface);
    }

    /* JADX INFO: renamed from: ⁱ.ˈ$ʼ, reason: contains not printable characters */
    public static final class C4409 {

        /* JADX INFO: renamed from: ⁱ.ˈ$ʼ$ʻ, reason: contains not printable characters */
        static class C4410 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private static final Object f11952 = new Object();

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private static Method f11953;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private static boolean f11954;

            /* JADX WARN: Removed duplicated region for block: B:31:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            static void m9846(android.content.res.Resources.Theme r6) {
                /*
                    java.lang.Object r0 = p135.C4405.C4409.C4410.f11952
                    monitor-enter(r0)
                    boolean r1 = p135.C4405.C4409.C4410.f11954     // Catch: java.lang.Throwable -> L17
                    r2 = 0
                    if (r1 != 0) goto L23
                    r1 = 1
                    java.lang.Class<android.content.res.Resources$Theme> r3 = android.content.res.Resources.Theme.class
                    java.lang.String r4 = "rebase"
                    java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r2)     // Catch: java.lang.Throwable -> L17 java.lang.NoSuchMethodException -> L19
                    p135.C4405.C4409.C4410.f11953 = r3     // Catch: java.lang.Throwable -> L17 java.lang.NoSuchMethodException -> L19
                    r3.setAccessible(r1)     // Catch: java.lang.Throwable -> L17 java.lang.NoSuchMethodException -> L19
                    goto L21
                L17:
                    r6 = move-exception
                    goto L39
                L19:
                    r3 = move-exception
                    java.lang.String r4 = "ResourcesCompat"
                    java.lang.String r5 = "Failed to retrieve rebase() method"
                    android.util.Log.i(r4, r5, r3)     // Catch: java.lang.Throwable -> L17
                L21:
                    p135.C4405.C4409.C4410.f11954 = r1     // Catch: java.lang.Throwable -> L17
                L23:
                    java.lang.reflect.Method r1 = p135.C4405.C4409.C4410.f11953     // Catch: java.lang.Throwable -> L17
                    if (r1 == 0) goto L37
                    r1.invoke(r6, r2)     // Catch: java.lang.Throwable -> L17 java.lang.reflect.InvocationTargetException -> L2b java.lang.IllegalAccessException -> L2d
                    goto L37
                L2b:
                    r6 = move-exception
                    goto L2e
                L2d:
                    r6 = move-exception
                L2e:
                    java.lang.String r1 = "ResourcesCompat"
                    java.lang.String r3 = "Failed to invoke rebase() method via reflection"
                    android.util.Log.i(r1, r3, r6)     // Catch: java.lang.Throwable -> L17
                    p135.C4405.C4409.C4410.f11953 = r2     // Catch: java.lang.Throwable -> L17
                L37:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
                    return
                L39:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: p135.C4405.C4409.C4410.m9846(android.content.res.Resources$Theme):void");
            }
        }

        /* JADX INFO: renamed from: ⁱ.ˈ$ʼ$ʼ, reason: contains not printable characters */
        static class C4411 {
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            static void m9847(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static void m9845(Resources.Theme theme) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                C4411.m9847(theme);
            } else if (i >= 23) {
                C4410.m9846(theme);
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Typeface m9835(Context context, int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m9840(context, i, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static Drawable m9836(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i, theme) : resources.getDrawable(i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static Typeface m9837(Context context, int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m9840(context, i, new TypedValue(), 0, null, null, false, false);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static Typeface m9838(Context context, int i, TypedValue typedValue, int i2, AbstractC4406 abstractC4406) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m9840(context, i, typedValue, i2, abstractC4406, null, true, false);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m9839(Context context, int i, AbstractC4406 abstractC4406, Handler handler) throws Resources.NotFoundException {
        C2825.m7553(abstractC4406);
        if (context.isRestricted()) {
            abstractC4406.m9843(-4, handler);
        } else {
            m9840(context, i, new TypedValue(), 0, abstractC4406, handler, false, false);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static Typeface m9840(Context context, int i, TypedValue typedValue, int i2, AbstractC4406 abstractC4406, Handler handler, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceM9841 = m9841(context, resources, typedValue, i, i2, abstractC4406, handler, z, z2);
        if (typefaceM9841 != null || abstractC4406 != null || z2) {
            return typefaceM9841;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Typeface m9841(android.content.Context r15, android.content.res.Resources r16, android.util.TypedValue r17, int r18, int r19, p135.C4405.AbstractC4406 r20, android.os.Handler r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p135.C4405.m9841(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, ⁱ.ˈ$ʻ, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}
