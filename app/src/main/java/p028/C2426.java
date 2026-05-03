package p028;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p055.C2819;
import p055.C2820;
import p055.C2825;
import p137.C4422;

/* JADX INFO: renamed from: ʼʼ.ʽᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2426 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final C2426 f6663;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C2438 f6664;

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ʻ, reason: contains not printable characters */
    static class C2427 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private static Field f6665;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static Field f6666;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static Field f6667;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private static boolean f6668;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f6665 = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f6666 = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f6667 = declaredField3;
                declaredField3.setAccessible(true);
                f6668 = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static C2426 m6492(View view) {
            if (f6668 && view.isAttachedToWindow()) {
                try {
                    Object obj = f6665.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f6666.get(obj);
                        Rect rect2 = (Rect) f6667.get(obj);
                        if (rect != null && rect2 != null) {
                            C2426 c2426M6493 = new C2428().m6494(C4422.m9891(rect)).m6495(C4422.m9891(rect2)).m6493();
                            c2426M6493.m6489(c2426M6493);
                            c2426M6493.m6477(view.getRootView());
                            return c2426M6493;
                        }
                    }
                } catch (IllegalAccessException e) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ʿ, reason: contains not printable characters */
    private static class C2431 extends C2430 {
        C2431() {
        }

        C2431(C2426 c2426) {
            super(c2426);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˆ, reason: contains not printable characters */
    private static class C2432 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C2426 f6677;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C4422[] f6678;

        C2432() {
            this(new C2426((C2426) null));
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected final void m6503() {
            C4422[] c4422Arr = this.f6678;
            if (c4422Arr != null) {
                C4422 c4422 = c4422Arr[C2439.m6522(1)];
                C4422 c44222 = this.f6678[C2439.m6522(2)];
                if (c4422 != null && c44222 != null) {
                    mo6499(C4422.m9889(c4422, c44222));
                } else if (c4422 != null) {
                    mo6499(c4422);
                } else if (c44222 != null) {
                    mo6499(c44222);
                }
                C4422 c44223 = this.f6678[C2439.m6522(16)];
                if (c44223 != null) {
                    mo6501(c44223);
                }
                C4422 c44224 = this.f6678[C2439.m6522(32)];
                if (c44224 != null) {
                    mo6500(c44224);
                }
                C4422 c44225 = this.f6678[C2439.m6522(64)];
                if (c44225 != null) {
                    mo6502(c44225);
                }
            }
        }

        /* JADX INFO: renamed from: ʼ */
        C2426 mo6497() {
            m6503();
            return this.f6677;
        }

        C2432(C2426 c2426) {
            this.f6677 = c2426;
        }

        /* JADX INFO: renamed from: ʽ */
        void mo6500(C4422 c4422) {
        }

        /* JADX INFO: renamed from: ʾ */
        void mo6498(C4422 c4422) {
        }

        /* JADX INFO: renamed from: ʿ */
        void mo6501(C4422 c4422) {
        }

        /* JADX INFO: renamed from: ˆ */
        void mo6499(C4422 c4422) {
        }

        /* JADX INFO: renamed from: ˈ */
        void mo6502(C4422 c4422) {
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˊ, reason: contains not printable characters */
    private static class C2435 extends C2434 {
        C2435(C2426 c2426, WindowInsets windowInsets) {
            super(c2426, windowInsets);
        }

        @Override // p028.C2426.C2433, p028.C2426.C2438
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2435)) {
                return false;
            }
            C2435 c2435 = (C2435) obj;
            return C2819.m7543(this.f6685, c2435.f6685) && C2819.m7543(this.f6689, c2435.f6689);
        }

        @Override // p028.C2426.C2438
        public int hashCode() {
            return this.f6685.hashCode();
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C2426 mo6519() {
            return C2426.m6472(this.f6685.consumeDisplayCutout());
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        C2476 mo6520() {
            return C2476.m6572(this.f6685.getDisplayCutout());
        }

        C2435(C2426 c2426, C2435 c2435) {
            super(c2426, c2435);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˎ, reason: contains not printable characters */
    private static class C2437 extends C2436 {

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        static final C2426 f6694 = C2426.m6472(WindowInsets.CONSUMED);

        C2437(C2426 c2426, WindowInsets windowInsets) {
            super(c2426, windowInsets);
        }

        C2437(C2426 c2426, C2437 c2437) {
            super(c2426, c2437);
        }

        @Override // p028.C2426.C2433, p028.C2426.C2438
        /* JADX INFO: renamed from: ʾ */
        final void mo6506(View view) {
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˑ, reason: contains not printable characters */
    public static final class C2439 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static int m6522(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f6663 = C2437.f6694;
        } else {
            f6663 = C2438.f6695;
        }
    }

    private C2426(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f6664 = new C2437(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f6664 = new C2436(this, windowInsets);
            return;
        }
        if (i >= 28) {
            this.f6664 = new C2435(this, windowInsets);
            return;
        }
        if (i >= 21) {
            this.f6664 = new C2434(this, windowInsets);
        } else if (i >= 20) {
            this.f6664 = new C2433(this, windowInsets);
        } else {
            this.f6664 = new C2438(this);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static C4422 m6471(C4422 c4422, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, c4422.f11962 - i);
        int iMax2 = Math.max(0, c4422.f11963 - i2);
        int iMax3 = Math.max(0, c4422.f11964 - i3);
        int iMax4 = Math.max(0, c4422.f11965 - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? c4422 : C4422.m9890(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static C2426 m6472(WindowInsets windowInsets) {
        return m6473(windowInsets, null);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static C2426 m6473(WindowInsets windowInsets, View view) {
        C2426 c2426 = new C2426(C2424.m6469(C2825.m7553(windowInsets)));
        if (view != null && view.isAttachedToWindow()) {
            c2426.m6489(C2377.m6345(view));
            c2426.m6477(view.getRootView());
        }
        return c2426;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2426) {
            return C2820.m7544(this.f6664, ((C2426) obj).f6664);
        }
        return false;
    }

    public int hashCode() {
        C2438 c2438 = this.f6664;
        if (c2438 == null) {
            return 0;
        }
        return c2438.hashCode();
    }

    @Deprecated
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C2426 m6474() {
        return this.f6664.mo6519();
    }

    @Deprecated
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C2426 m6475() {
        return this.f6664.mo6514();
    }

    @Deprecated
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public C2426 m6476() {
        return this.f6664.mo6515();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m6477(View view) {
        this.f6664.mo6506(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C4422 m6478() {
        return this.f6664.mo6521();
    }

    @Deprecated
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m6479() {
        return this.f6664.mo6508().f11965;
    }

    @Deprecated
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m6480() {
        return this.f6664.mo6508().f11962;
    }

    @Deprecated
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m6481() {
        return this.f6664.mo6508().f11964;
    }

    @Deprecated
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public int m6482() {
        return this.f6664.mo6508().f11963;
    }

    @Deprecated
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m6483() {
        return !this.f6664.mo6508().equals(C4422.f11961);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public C2426 m6484(int i, int i2, int i3, int i4) {
        return this.f6664.mo6509(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean m6485() {
        return this.f6664.mo6517();
    }

    @Deprecated
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public C2426 m6486(int i, int i2, int i3, int i4) {
        return new C2428(this).m6495(C4422.m9890(i, i2, i3, i4)).m6493();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m6487(C4422[] c4422Arr) {
        this.f6664.mo6511(c4422Arr);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m6488(C4422 c4422) {
        this.f6664.mo6512(c4422);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m6489(C2426 c2426) {
        this.f6664.mo6513(c2426);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m6490(C4422 c4422) {
        this.f6664.mo6518(c4422);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public WindowInsets m6491() {
        C2438 c2438 = this.f6664;
        if (c2438 instanceof C2433) {
            return ((C2433) c2438).f6685;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ʽ, reason: contains not printable characters */
    private static class C2429 extends C2432 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private static Field f6670 = null;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private static boolean f6671 = false;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private static Constructor<WindowInsets> f6672 = null;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private static boolean f6673 = false;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private WindowInsets f6674;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private C4422 f6675;

        C2429() {
            this.f6674 = m6496();
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private static WindowInsets m6496() {
            if (!f6671) {
                try {
                    f6670 = C2441.m6524().getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
                }
                f6671 = true;
            }
            Field field = f6670;
            if (field != null) {
                try {
                    WindowInsets windowInsetsM6469 = C2424.m6469(field.get(null));
                    if (windowInsetsM6469 != null) {
                        return new WindowInsets(windowInsetsM6469);
                    }
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
                }
            }
            if (!f6673) {
                try {
                    f6672 = C2441.m6524().getConstructor(Rect.class);
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                }
                f6673 = true;
            }
            Constructor<WindowInsets> constructor = f6672;
            if (constructor != null) {
                try {
                    return C2424.m6469(constructor.newInstance(new Rect()));
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                }
            }
            return null;
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C2426 mo6497() {
            m6503();
            C2426 c2426M6472 = C2426.m6472(this.f6674);
            c2426M6472.m6487(this.f6678);
            c2426M6472.m6490(this.f6675);
            return c2426M6472;
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void mo6498(C4422 c4422) {
            this.f6675 = c4422;
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        void mo6499(C4422 c4422) {
            WindowInsets windowInsets = this.f6674;
            if (windowInsets != null) {
                this.f6674 = windowInsets.replaceSystemWindowInsets(c4422.f11962, c4422.f11963, c4422.f11964, c4422.f11965);
            }
        }

        C2429(C2426 c2426) {
            this.f6674 = c2426.m6491();
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ʾ, reason: contains not printable characters */
    private static class C2430 extends C2432 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final WindowInsets.Builder f6676;

        C2430() {
            this.f6676 = new WindowInsets.Builder();
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ʼ */
        C2426 mo6497() {
            m6503();
            C2426 c2426M6472 = C2426.m6472(this.f6676.build());
            c2426M6472.m6487(this.f6678);
            return c2426M6472;
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void mo6500(C4422 c4422) {
            this.f6676.setMandatorySystemGestureInsets(c4422.m9893());
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ʾ */
        void mo6498(C4422 c4422) {
            this.f6676.setStableInsets(c4422.m9893());
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void mo6501(C4422 c4422) {
            this.f6676.setSystemGestureInsets(c4422.m9893());
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ˆ */
        void mo6499(C4422 c4422) {
            this.f6676.setSystemWindowInsets(c4422.m9893());
        }

        @Override // p028.C2426.C2432
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        void mo6502(C4422 c4422) {
            this.f6676.setTappableElementInsets(c4422.m9893());
        }

        C2430(C2426 c2426) {
            WindowInsets.Builder builder;
            WindowInsets windowInsetsM6491 = c2426.m6491();
            if (windowInsetsM6491 != null) {
                builder = new WindowInsets.Builder(windowInsetsM6491);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f6676 = builder;
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˉ, reason: contains not printable characters */
    private static class C2434 extends C2433 {

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private C4422 f6690;

        C2434(C2426 c2426, WindowInsets windowInsets) {
            super(c2426, windowInsets);
            this.f6690 = null;
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C2426 mo6514() {
            return C2426.m6472(this.f6685.consumeStableInsets());
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C2426 mo6515() {
            return C2426.m6472(this.f6685.consumeSystemWindowInsets());
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final C4422 mo6516() {
            if (this.f6690 == null) {
                this.f6690 = C4422.m9890(this.f6685.getStableInsetLeft(), this.f6685.getStableInsetTop(), this.f6685.getStableInsetRight(), this.f6685.getStableInsetBottom());
            }
            return this.f6690;
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        boolean mo6517() {
            return this.f6685.isConsumed();
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public void mo6518(C4422 c4422) {
            this.f6690 = c4422;
        }

        C2434(C2426 c2426, C2434 c2434) {
            super(c2426, c2434);
            this.f6690 = null;
            this.f6690 = c2434.f6690;
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˈ, reason: contains not printable characters */
    private static class C2433 extends C2438 {

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private static boolean f6679 = false;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static Method f6680;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static Class<?> f6681;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static Class<?> f6682;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static Field f6683;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private static Field f6684;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final WindowInsets f6685;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private C4422[] f6686;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private C4422 f6687;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private C2426 f6688;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        C4422 f6689;

        C2433(C2426 c2426, WindowInsets windowInsets) {
            super(c2426);
            this.f6687 = null;
            this.f6685 = windowInsets;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private C4422 m6504(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f6679) {
                m6505();
            }
            Method method = f6680;
            if (method != null && f6682 != null && f6683 != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f6683.get(f6684.get(objInvoke));
                    if (rect != null) {
                        return C4422.m9891(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        private static void m6505() {
            try {
                f6680 = View.class.getDeclaredMethod("getViewRootImpl", null);
                f6681 = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f6682 = cls;
                f6683 = cls.getDeclaredField("mVisibleInsets");
                f6684 = f6681.getDeclaredField("mAttachInfo");
                f6683.setAccessible(true);
                f6684.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            f6679 = true;
        }

        @Override // p028.C2426.C2438
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return C2819.m7543(this.f6689, ((C2433) obj).f6689);
            }
            return false;
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void mo6506(View view) {
            C4422 c4422M6504 = m6504(view);
            if (c4422M6504 == null) {
                c4422M6504 = C4422.f11961;
            }
            mo6512(c4422M6504);
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void mo6507(C2426 c2426) {
            c2426.m6489(this.f6688);
            c2426.m6488(this.f6689);
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final C4422 mo6508() {
            if (this.f6687 == null) {
                this.f6687 = C4422.m9890(this.f6685.getSystemWindowInsetLeft(), this.f6685.getSystemWindowInsetTop(), this.f6685.getSystemWindowInsetRight(), this.f6685.getSystemWindowInsetBottom());
            }
            return this.f6687;
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        C2426 mo6509(int i, int i2, int i3, int i4) {
            C2428 c2428 = new C2428(C2426.m6472(this.f6685));
            c2428.m6495(C2426.m6471(mo6508(), i, i2, i3, i4));
            c2428.m6494(C2426.m6471(mo6516(), i, i2, i3, i4));
            return c2428.m6493();
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        boolean mo6510() {
            return this.f6685.isRound();
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public void mo6511(C4422[] c4422Arr) {
            this.f6686 = c4422Arr;
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        void mo6512(C4422 c4422) {
            this.f6689 = c4422;
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        void mo6513(C2426 c2426) {
            this.f6688 = c2426;
        }

        C2433(C2426 c2426, C2433 c2433) {
            this(c2426, new WindowInsets(c2433.f6685));
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˋ, reason: contains not printable characters */
    private static class C2436 extends C2435 {

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        private C4422 f6691;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        private C4422 f6692;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private C4422 f6693;

        C2436(C2426 c2426, WindowInsets windowInsets) {
            super(c2426, windowInsets);
            this.f6691 = null;
            this.f6692 = null;
            this.f6693 = null;
        }

        @Override // p028.C2426.C2438
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        C4422 mo6521() {
            if (this.f6692 == null) {
                this.f6692 = C4422.m9892(this.f6685.getMandatorySystemGestureInsets());
            }
            return this.f6692;
        }

        @Override // p028.C2426.C2433, p028.C2426.C2438
        /* JADX INFO: renamed from: ˋ */
        C2426 mo6509(int i, int i2, int i3, int i4) {
            return C2426.m6472(this.f6685.inset(i, i2, i3, i4));
        }

        C2436(C2426 c2426, C2436 c2436) {
            super(c2426, c2436);
            this.f6691 = null;
            this.f6692 = null;
            this.f6693 = null;
        }

        @Override // p028.C2426.C2434, p028.C2426.C2438
        /* JADX INFO: renamed from: ٴ */
        public void mo6518(C4422 c4422) {
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ʼ, reason: contains not printable characters */
    public static final class C2428 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C2432 f6669;

        public C2428() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f6669 = new C2431();
                return;
            }
            if (i >= 29) {
                this.f6669 = new C2430();
            } else if (i >= 20) {
                this.f6669 = new C2429();
            } else {
                this.f6669 = new C2432();
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2426 m6493() {
            return this.f6669.mo6497();
        }

        @Deprecated
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C2428 m6494(C4422 c4422) {
            this.f6669.mo6498(c4422);
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C2428 m6495(C4422 c4422) {
            this.f6669.mo6499(c4422);
            return this;
        }

        public C2428(C2426 c2426) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f6669 = new C2431(c2426);
                return;
            }
            if (i >= 29) {
                this.f6669 = new C2430(c2426);
            } else if (i >= 20) {
                this.f6669 = new C2429(c2426);
            } else {
                this.f6669 = new C2432(c2426);
            }
        }
    }

    public C2426(C2426 c2426) {
        if (c2426 != null) {
            C2438 c2438 = c2426.f6664;
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && (c2438 instanceof C2437)) {
                this.f6664 = new C2437(this, (C2437) c2438);
            } else if (i >= 29 && (c2438 instanceof C2436)) {
                this.f6664 = new C2436(this, (C2436) c2438);
            } else if (i >= 28 && (c2438 instanceof C2435)) {
                this.f6664 = new C2435(this, (C2435) c2438);
            } else if (i >= 21 && (c2438 instanceof C2434)) {
                this.f6664 = new C2434(this, (C2434) c2438);
            } else if (i >= 20 && (c2438 instanceof C2433)) {
                this.f6664 = new C2433(this, (C2433) c2438);
            } else {
                this.f6664 = new C2438(this);
            }
            c2438.mo6507(this);
            return;
        }
        this.f6664 = new C2438(this);
    }

    /* JADX INFO: renamed from: ʼʼ.ʽᴵ$ˏ, reason: contains not printable characters */
    private static class C2438 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final C2426 f6695 = new C2428().m6493().m6474().m6475().m6476();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2426 f6696;

        C2438(C2426 c2426) {
            this.f6696 = c2426;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2438)) {
                return false;
            }
            C2438 c2438 = (C2438) obj;
            return mo6510() == c2438.mo6510() && mo6517() == c2438.mo6517() && C2820.m7544(mo6508(), c2438.mo6508()) && C2820.m7544(mo6516(), c2438.mo6516()) && C2820.m7544(mo6520(), c2438.mo6520());
        }

        public int hashCode() {
            return C2820.m7545(Boolean.valueOf(mo6510()), Boolean.valueOf(mo6517()), mo6508(), mo6516(), mo6520());
        }

        /* JADX INFO: renamed from: ʻ */
        C2426 mo6519() {
            return this.f6696;
        }

        /* JADX INFO: renamed from: ʼ */
        C2426 mo6514() {
            return this.f6696;
        }

        /* JADX INFO: renamed from: ʽ */
        C2426 mo6515() {
            return this.f6696;
        }

        /* JADX INFO: renamed from: ˆ */
        C2476 mo6520() {
            return null;
        }

        /* JADX INFO: renamed from: ˈ */
        C4422 mo6521() {
            return mo6508();
        }

        /* JADX INFO: renamed from: ˉ */
        C4422 mo6516() {
            return C4422.f11961;
        }

        /* JADX INFO: renamed from: ˊ */
        C4422 mo6508() {
            return C4422.f11961;
        }

        /* JADX INFO: renamed from: ˋ */
        C2426 mo6509(int i, int i2, int i3, int i4) {
            return f6695;
        }

        /* JADX INFO: renamed from: ˎ */
        boolean mo6517() {
            return false;
        }

        /* JADX INFO: renamed from: ˏ */
        boolean mo6510() {
            return false;
        }

        /* JADX INFO: renamed from: ʾ */
        void mo6506(View view) {
        }

        /* JADX INFO: renamed from: ʿ */
        void mo6507(C2426 c2426) {
        }

        /* JADX INFO: renamed from: ˑ */
        public void mo6511(C4422[] c4422Arr) {
        }

        /* JADX INFO: renamed from: י */
        void mo6512(C4422 c4422) {
        }

        /* JADX INFO: renamed from: ـ */
        void mo6513(C2426 c2426) {
        }

        /* JADX INFO: renamed from: ٴ */
        public void mo6518(C4422 c4422) {
        }
    }
}
