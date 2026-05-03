package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.vectordrawable.graphics.drawable.C0887;
import androidx.vectordrawable.graphics.drawable.C0899;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p101.C3948;
import p103.C4041;
import p115.C4134;
import p115.C4135;
import p115.C4142;
import p115.C4143;
import p131.C4362;
import p139.C4470;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0257 {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static C0257 f961;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private WeakHashMap<Context, C4143<ColorStateList>> f963;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C4142<String, InterfaceC0262> f964;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C4143<String> f965;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final WeakHashMap<Context, C4134<WeakReference<Drawable.ConstantState>>> f966 = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private TypedValue f967;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f968;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private InterfaceC0263 f969;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static final PorterDuff.Mode f960 = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final C0260 f962 = new C0260(6);

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ$ʻ, reason: contains not printable characters */
    static class C0258 implements InterfaceC0262 {
        C0258() {
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0262
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public Drawable mo931(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C3948.m8637(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ$ʼ, reason: contains not printable characters */
    private static class C0259 implements InterfaceC0262 {
        C0259() {
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0262
        /* JADX INFO: renamed from: ʻ */
        public Drawable mo931(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C0887.m3412(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ$ʽ, reason: contains not printable characters */
    private static class C0260 extends C4135<Integer, PorterDuffColorFilter> {
        public C0260(int i) {
            super(i);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private static int m932(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        PorterDuffColorFilter m933(int i, PorterDuff.Mode mode) {
            return m9142(Integer.valueOf(m932(i, mode)));
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        PorterDuffColorFilter m934(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m9143(Integer.valueOf(m932(i, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ$ʾ, reason: contains not printable characters */
    static class C0261 implements InterfaceC0262 {
        C0261() {
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0262
        /* JADX INFO: renamed from: ʻ */
        public Drawable mo931(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) C0261.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    if (Build.VERSION.SDK_INT >= 21) {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                    } else {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet);
                    }
                    return drawable;
                } catch (Exception e) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ$ʿ, reason: contains not printable characters */
    private interface InterfaceC0262 {
        /* JADX INFO: renamed from: ʻ */
        Drawable mo931(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ$ˆ, reason: contains not printable characters */
    public interface InterfaceC0263 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        Drawable mo935(C0257 c0257, Context context, int i);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean mo936(Context context, int i, Drawable drawable);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        ColorStateList mo937(Context context, int i);

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean mo938(Context context, int i, Drawable drawable);

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        PorterDuff.Mode mo939(int i);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʻ$ˈ, reason: contains not printable characters */
    private static class C0264 implements InterfaceC0262 {
        C0264() {
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0262
        /* JADX INFO: renamed from: ʻ */
        public Drawable mo931(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C0899.m3447(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m907(String str, InterfaceC0262 interfaceC0262) {
        if (this.f964 == null) {
            this.f964 = new C4142<>();
        }
        this.f964.put(str, interfaceC0262);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private synchronized boolean m908(Context context, long j, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C4134<WeakReference<Drawable.ConstantState>> c4134 = this.f966.get(context);
            if (c4134 == null) {
                c4134 = new C4134<>();
                this.f966.put(context, c4134);
            }
            c4134.m9134(j, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m909(Context context, int i, ColorStateList colorStateList) {
        if (this.f963 == null) {
            this.f963 = new WeakHashMap<>();
        }
        C4143<ColorStateList> c4143 = this.f963.get(context);
        if (c4143 == null) {
            c4143 = new C4143<>();
            this.f963.put(context, c4143);
        }
        c4143.m9171(i, colorStateList);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m910(Context context) {
        if (this.f968) {
            return;
        }
        this.f968 = true;
        Drawable drawableM923 = m923(context, C4041.f10862);
        if (drawableM923 == null || !m919(drawableM923)) {
            this.f968 = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static long m911(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Drawable m912(Context context, int i) {
        if (this.f967 == null) {
            this.f967 = new TypedValue();
        }
        TypedValue typedValue = this.f967;
        context.getResources().getValue(i, typedValue, true);
        long jM911 = m911(typedValue);
        Drawable drawableM915 = m915(context, jM911);
        if (drawableM915 != null) {
            return drawableM915;
        }
        InterfaceC0263 interfaceC0263 = this.f969;
        Drawable drawableMo935 = interfaceC0263 == null ? null : interfaceC0263.mo935(this, context, i);
        if (drawableMo935 != null) {
            drawableMo935.setChangingConfigurations(typedValue.changingConfigurations);
            m908(context, jM911, drawableMo935);
        }
        return drawableMo935;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static PorterDuffColorFilter m913(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m916(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static synchronized C0257 m914() {
        try {
            if (f961 == null) {
                C0257 c0257 = new C0257();
                f961 = c0257;
                m918(c0257);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f961;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private synchronized Drawable m915(Context context, long j) {
        C4134<WeakReference<Drawable.ConstantState>> c4134 = this.f966.get(context);
        if (c4134 == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceM9130 = c4134.m9130(j);
        if (weakReferenceM9130 != null) {
            Drawable.ConstantState constantState = weakReferenceM9130.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c4134.m9135(j);
        }
        return null;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static synchronized PorterDuffColorFilter m916(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM933;
        C0260 c0260 = f962;
        porterDuffColorFilterM933 = c0260.m933(i, mode);
        if (porterDuffColorFilterM933 == null) {
            porterDuffColorFilterM933 = new PorterDuffColorFilter(i, mode);
            c0260.m934(i, mode, porterDuffColorFilterM933);
        }
        return porterDuffColorFilterM933;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private ColorStateList m917(Context context, int i) {
        C4143<ColorStateList> c4143;
        WeakHashMap<Context, C4143<ColorStateList>> weakHashMap = this.f963;
        if (weakHashMap == null || (c4143 = weakHashMap.get(context)) == null) {
            return null;
        }
        return c4143.m9174(i);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static void m918(C0257 c0257) {
        if (Build.VERSION.SDK_INT < 24) {
            c0257.m907("vector", new C0264());
            c0257.m907("animated-vector", new C0259());
            c0257.m907("animated-selector", new C0258());
            c0257.m907("drawable", new C0261());
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static boolean m919(Drawable drawable) {
        return (drawable instanceof C0899) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Drawable m920(Context context, int i) {
        int next;
        C4142<String, InterfaceC0262> c4142 = this.f964;
        if (c4142 == null || c4142.isEmpty()) {
            return null;
        }
        C4143<String> c4143 = this.f965;
        if (c4143 != null) {
            String strM9174 = c4143.m9174(i);
            if ("appcompat_skip_skip".equals(strM9174) || (strM9174 != null && this.f964.get(strM9174) == null)) {
                return null;
            }
        } else {
            this.f965 = new C4143<>();
        }
        if (this.f967 == null) {
            this.f967 = new TypedValue();
        }
        TypedValue typedValue = this.f967;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long jM911 = m911(typedValue);
        Drawable drawableM915 = m915(context, jM911);
        if (drawableM915 != null) {
            return drawableM915;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f965.m9171(i, name);
                InterfaceC0262 interfaceC0262 = this.f964.get(name);
                if (interfaceC0262 != null) {
                    drawableM915 = interfaceC0262.mo931(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM915 != null) {
                    drawableM915.setChangingConfigurations(typedValue.changingConfigurations);
                    m908(context, jM911, drawableM915);
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (drawableM915 == null) {
            this.f965.m9171(i, "appcompat_skip_skip");
        }
        return drawableM915;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private Drawable m921(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList colorStateListM925 = m925(context, i);
        if (colorStateListM925 == null) {
            InterfaceC0263 interfaceC0263 = this.f969;
            if ((interfaceC0263 == null || !interfaceC0263.mo938(context, i, drawable)) && !m930(context, i, drawable) && z) {
                return null;
            }
            return drawable;
        }
        if (C0224.m815(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableM10029 = C4470.m10029(drawable);
        C4470.m10026(drawableM10029, colorStateListM925);
        PorterDuff.Mode modeM926 = m926(i);
        if (modeM926 == null) {
            return drawableM10029;
        }
        C4470.m10027(drawableM10029, modeM926);
        return drawableM10029;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    static void m922(Drawable drawable, C0296 c0296, int[] iArr) {
        if (C0224.m815(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = c0296.f1064;
        if (z || c0296.f1063) {
            drawable.setColorFilter(m913(z ? c0296.f1061 : null, c0296.f1063 ? c0296.f1062 : f960, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public synchronized Drawable m923(Context context, int i) {
        return m924(context, i, false);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    synchronized Drawable m924(Context context, int i, boolean z) {
        Drawable drawableM920;
        try {
            m910(context);
            drawableM920 = m920(context, i);
            if (drawableM920 == null) {
                drawableM920 = m912(context, i);
            }
            if (drawableM920 == null) {
                drawableM920 = C4362.m9749(context, i);
            }
            if (drawableM920 != null) {
                drawableM920 = m921(context, i, z, drawableM920);
            }
            if (drawableM920 != null) {
                C0224.m816(drawableM920);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM920;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    synchronized ColorStateList m925(Context context, int i) {
        ColorStateList colorStateListM917;
        colorStateListM917 = m917(context, i);
        if (colorStateListM917 == null) {
            InterfaceC0263 interfaceC0263 = this.f969;
            colorStateListM917 = interfaceC0263 == null ? null : interfaceC0263.mo937(context, i);
            if (colorStateListM917 != null) {
                m909(context, i, colorStateListM917);
            }
        }
        return colorStateListM917;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    PorterDuff.Mode m926(int i) {
        InterfaceC0263 interfaceC0263 = this.f969;
        if (interfaceC0263 == null) {
            return null;
        }
        return interfaceC0263.mo939(i);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public synchronized void m927(Context context) {
        C4134<WeakReference<Drawable.ConstantState>> c4134 = this.f966.get(context);
        if (c4134 != null) {
            c4134.m9128();
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    synchronized Drawable m928(Context context, C0308 c0308, int i) {
        try {
            Drawable drawableM920 = m920(context, i);
            if (drawableM920 == null) {
                drawableM920 = c0308.m1065(i);
            }
            if (drawableM920 == null) {
                return null;
            }
            return m921(context, i, false, drawableM920);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public synchronized void m929(InterfaceC0263 interfaceC0263) {
        this.f969 = interfaceC0263;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    boolean m930(Context context, int i, Drawable drawable) {
        InterfaceC0263 interfaceC0263 = this.f969;
        return interfaceC0263 != null && interfaceC0263.mo936(context, i, drawable);
    }
}
