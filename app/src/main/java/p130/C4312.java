package p130;

import android.animation.LayoutTransition;
import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ᵎᵎ.ˋˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4312 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static LayoutTransition f11802;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Field f11803;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean f11804;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Method f11805;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static boolean f11806;

    /* JADX INFO: renamed from: ᵎᵎ.ˋˋ$ʻ, reason: contains not printable characters */
    static class C4313 extends LayoutTransition {
        C4313() {
        }

        @Override // android.animation.LayoutTransition
        public boolean isChangingLayout() {
            return true;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static void m9633(LayoutTransition layoutTransition) {
        if (!f11806) {
            try {
                Method declaredMethod = LayoutTransition.class.getDeclaredMethod("cancel", null);
                f11805 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            }
            f11806 = true;
        }
        Method method = f11805;
        if (method != null) {
            try {
                method.invoke(layoutTransition, null);
            } catch (IllegalAccessException unused2) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i("ViewGroupUtilsApi14", "Failed to invoke cancel method by reflection");
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static void m9634(ViewGroup viewGroup, boolean z) {
        boolean z2 = false;
        if (f11802 == null) {
            C4313 c4313 = new C4313();
            f11802 = c4313;
            c4313.setAnimator(2, null);
            f11802.setAnimator(0, null);
            f11802.setAnimator(1, null);
            f11802.setAnimator(3, null);
            f11802.setAnimator(4, null);
        }
        if (z) {
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null) {
                if (layoutTransition.isRunning()) {
                    m9633(layoutTransition);
                }
                if (layoutTransition != f11802) {
                    viewGroup.setTag(C4322.f11816, layoutTransition);
                }
            }
            viewGroup.setLayoutTransition(f11802);
            return;
        }
        viewGroup.setLayoutTransition(null);
        if (!f11804) {
            try {
                Field declaredField = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
                f11803 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access mLayoutSuppressed field by reflection");
            }
            f11804 = true;
        }
        Field field = f11803;
        if (field != null) {
            try {
                boolean z3 = field.getBoolean(viewGroup);
                if (z3) {
                    try {
                        f11803.setBoolean(viewGroup, false);
                    } catch (IllegalAccessException unused2) {
                        z2 = z3;
                        Log.i("ViewGroupUtilsApi14", "Failed to get mLayoutSuppressed field by reflection");
                    }
                }
                z2 = z3;
            } catch (IllegalAccessException unused3) {
            }
        }
        if (z2) {
            viewGroup.requestLayout();
        }
        int i = C4322.f11816;
        LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(i);
        if (layoutTransition2 != null) {
            viewGroup.setTag(i, null);
            viewGroup.setLayoutTransition(layoutTransition2);
        }
    }
}
