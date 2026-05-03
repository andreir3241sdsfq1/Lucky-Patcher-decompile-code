package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import p115.C4142;

/* JADX INFO: renamed from: androidx.fragment.app.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0639 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final C4142<ClassLoader, C4142<String, Class<?>>> f2292 = new C4142<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static boolean m2043(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(m2044(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Class<?> m2044(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C4142<ClassLoader, C4142<String, Class<?>>> c4142 = f2292;
        C4142<String, Class<?>> c41422 = c4142.get(classLoader);
        if (c41422 == null) {
            c41422 = new C4142<>();
            c4142.put(classLoader, c41422);
        }
        Class<?> cls = c41422.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c41422.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static Class<? extends Fragment> m2045(ClassLoader classLoader, String str) {
        try {
            return m2044(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.C0587("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.C0587("Unable to instantiate fragment " + str + ": make sure class name exists", e2);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Fragment mo2046(ClassLoader classLoader, String str) {
        throw null;
    }
}
