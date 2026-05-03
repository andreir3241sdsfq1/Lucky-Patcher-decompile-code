package p130;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ᵎᵎ.ʻˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4265 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Method f11711;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f11712;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Field f11713;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static boolean f11714;

    C4265() {
    }

    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m9560() {
        if (f11712) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f11711 = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e);
        }
        f11712 = true;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo9561(View view) {
        if (view.getVisibility() == 0) {
            view.setTag(C4322.f11813, null);
        }
    }

    /* JADX INFO: renamed from: ʽ */
    public float mo9558(View view) {
        Float f = (Float) view.getTag(C4322.f11813);
        return f != null ? view.getAlpha() / f.floatValue() : view.getAlpha();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void mo9562(View view) {
        int i = C4322.f11813;
        if (view.getTag(i) == null) {
            view.setTag(i, Float.valueOf(view.getAlpha()));
        }
    }

    /* JADX INFO: renamed from: ʿ */
    public void mo9555(View view, int i, int i2, int i3, int i4) {
        m9560();
        Method method = f11711;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    /* JADX INFO: renamed from: ˆ */
    public void mo9559(View view, float f) {
        Float f2 = (Float) view.getTag(C4322.f11813);
        if (f2 != null) {
            view.setAlpha(f2.floatValue() * f);
        } else {
            view.setAlpha(f);
        }
    }

    /* JADX INFO: renamed from: ˈ */
    public void mo9557(View view, int i) {
        if (!f11714) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f11713 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f11714 = true;
        }
        Field field = f11713;
        if (field != null) {
            try {
                f11713.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: ˉ */
    public void mo9552(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            mo9552((View) parent, matrix);
            matrix.preTranslate(-r0.getScrollX(), -r0.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    /* JADX INFO: renamed from: ˊ */
    public void mo9553(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            mo9553((View) parent, matrix);
            matrix.postTranslate(r0.getScrollX(), r0.getScrollY());
        }
        matrix.postTranslate(-view.getLeft(), -view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        Matrix matrix3 = new Matrix();
        if (matrix2.invert(matrix3)) {
            matrix.postConcat(matrix3);
        }
    }
}
