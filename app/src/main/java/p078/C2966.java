package p078;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.C0257;
import java.util.WeakHashMap;
import p131.C4362;
import p135.C4394;

/* JADX INFO: renamed from: ʾ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public final class C2966 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final ThreadLocal<TypedValue> f9029 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final WeakHashMap<Context, SparseArray<C2967>> f9030 = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final Object f9031 = new Object();

    /* JADX INFO: renamed from: ʾ.ʼ$ʻ, reason: contains not printable characters */
    private static class C2967 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final ColorStateList f9032;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Configuration f9033;

        C2967(ColorStateList colorStateList, Configuration configuration) {
            this.f9032 = colorStateList;
            this.f9033 = configuration;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static void m7940(Context context, int i, ColorStateList colorStateList) {
        synchronized (f9031) {
            try {
                WeakHashMap<Context, SparseArray<C2967>> weakHashMap = f9030;
                SparseArray<C2967> sparseArray = weakHashMap.get(context);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(context, sparseArray);
                }
                sparseArray.append(i, new C2967(colorStateList, context.getResources().getConfiguration()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static ColorStateList m7941(Context context, int i) {
        C2967 c2967;
        synchronized (f9031) {
            try {
                SparseArray<C2967> sparseArray = f9030.get(context);
                if (sparseArray != null && sparseArray.size() > 0 && (c2967 = sparseArray.get(i)) != null) {
                    if (c2967.f9033.equals(context.getResources().getConfiguration())) {
                        return c2967.f9032;
                    }
                    sparseArray.remove(i);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static ColorStateList m7942(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList colorStateListM7941 = m7941(context, i);
        if (colorStateListM7941 != null) {
            return colorStateListM7941;
        }
        ColorStateList colorStateListM7945 = m7945(context, i);
        if (colorStateListM7945 == null) {
            return C4362.m9748(context, i);
        }
        m7940(context, i, colorStateListM7945);
        return colorStateListM7945;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static Drawable m7943(Context context, int i) {
        return C0257.m914().m923(context, i);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static TypedValue m7944() {
        ThreadLocal<TypedValue> threadLocal = f9029;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static ColorStateList m7945(Context context, int i) {
        if (m7946(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return C4394.m9790(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static boolean m7946(Context context, int i) {
        Resources resources = context.getResources();
        TypedValue typedValueM7944 = m7944();
        resources.getValue(i, typedValueM7944, true);
        int i2 = typedValueM7944.type;
        return i2 >= 28 && i2 <= 31;
    }
}
