package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0729;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0695 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C0639 f2443;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ClassLoader f2444;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f2446;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int f2447;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f2448;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f2449;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int f2450;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    boolean f2451;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    String f2453;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int f2454;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    CharSequence f2455;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int f2456;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    CharSequence f2457;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    ArrayList<String> f2458;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    ArrayList<String> f2459;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    ArrayList<Runnable> f2461;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    ArrayList<C0696> f2445 = new ArrayList<>();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    boolean f2452 = true;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    boolean f2460 = false;

    /* JADX INFO: renamed from: androidx.fragment.app.ﹳ$ʻ, reason: contains not printable characters */
    static final class C0696 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f2462;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        Fragment f2463;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2464;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2465;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f2466;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2467;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        AbstractC0729.EnumC0732 f2468;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        AbstractC0729.EnumC0732 f2469;

        C0696() {
        }

        C0696(int i, Fragment fragment) {
            this.f2462 = i;
            this.f2463 = fragment;
            AbstractC0729.EnumC0732 enumC0732 = AbstractC0729.EnumC0732.RESUMED;
            this.f2468 = enumC0732;
            this.f2469 = enumC0732;
        }
    }

    AbstractC0695(C0639 c0639, ClassLoader classLoader) {
        this.f2443 = c0639;
        this.f2444 = classLoader;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public AbstractC0695 m2310(int i, Fragment fragment) {
        mo1945(i, fragment, null, 1);
        return this;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public AbstractC0695 m2311(int i, Fragment fragment, String str) {
        mo1945(i, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    AbstractC0695 m2312(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.f2132 = viewGroup;
        return m2311(viewGroup.getId(), fragment, str);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m2313(C0696 c0696) {
        this.f2445.add(c0696);
        c0696.f2464 = this.f2446;
        c0696.f2465 = this.f2447;
        c0696.f2466 = this.f2448;
        c0696.f2467 = this.f2449;
    }

    /* JADX INFO: renamed from: ˆ */
    public abstract int mo1941();

    /* JADX INFO: renamed from: ˈ */
    public abstract int mo1942();

    /* JADX INFO: renamed from: ˉ */
    public abstract void mo1943();

    /* JADX INFO: renamed from: ˊ */
    public abstract void mo1944();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public AbstractC0695 m2314() {
        if (this.f2451) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f2452 = false;
        return this;
    }

    /* JADX INFO: renamed from: ˎ */
    void mo1945(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.f2152;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f2152 + " now " + str);
            }
            fragment.f2152 = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.f2149;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f2149 + " now " + i);
            }
            fragment.f2149 = i;
            fragment.f2151 = i;
        }
        m2313(new C0696(i2, fragment));
    }

    /* JADX INFO: renamed from: ˏ */
    public AbstractC0695 mo1946(Fragment fragment) {
        m2313(new C0696(3, fragment));
        return this;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public AbstractC0695 m2315(int i, Fragment fragment) {
        return m2316(i, fragment, null);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public AbstractC0695 m2316(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo1945(i, fragment, str, 2);
        return this;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public AbstractC0695 m2317(boolean z) {
        this.f2460 = z;
        return this;
    }
}
