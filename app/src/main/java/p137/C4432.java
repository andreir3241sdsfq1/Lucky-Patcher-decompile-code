package p137;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ﹳ.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4432 extends C4431 {
    @Override // p137.C4431
    /* JADX INFO: renamed from: ˏ */
    protected Typeface mo9936(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f11982, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f11988.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p137.C4431
    /* JADX INFO: renamed from: ﹶ */
    protected Method mo9941(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
