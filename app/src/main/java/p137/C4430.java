package p137;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import p115.C4142;
import p128.C4245;
import p135.C4397;

/* JADX INFO: renamed from: ﹳ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4430 extends C4434 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final Class<?> f11978;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final Constructor<?> f11979;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final Method f11980;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final Method f11981;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f11979 = constructor;
        f11978 = cls;
        f11980 = method2;
        f11981 = method;
    }

    C4430() {
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean m9925(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f11980.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Typeface m9926(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f11978, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f11981.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static boolean m9927() {
        Method method = f11980;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static Object m9928() {
        try {
            return f11979.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʼ */
    public Typeface mo9923(Context context, C4397.C4399 c4399, Resources resources, int i) {
        Object objM9928 = m9928();
        if (objM9928 == null) {
            return null;
        }
        for (C4397.C4400 c4400 : c4399.m9817()) {
            ByteBuffer byteBufferM9959 = C4439.m9959(context, resources, c4400.m9819());
            if (byteBufferM9959 == null || !m9925(objM9928, byteBufferM9959, c4400.m9820(), c4400.m9822(), c4400.m9823())) {
                return null;
            }
        }
        return m9926(objM9928);
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʽ */
    public Typeface mo9924(Context context, CancellationSignal cancellationSignal, C4245.C4247[] c4247Arr, int i) throws IllegalAccessException, InvocationTargetException {
        Object objM9928 = m9928();
        if (objM9928 == null) {
            return null;
        }
        C4142 c4142 = new C4142();
        for (C4245.C4247 c4247 : c4247Arr) {
            Uri uriM9543 = c4247.m9543();
            ByteBuffer byteBufferM9963 = (ByteBuffer) c4142.get(uriM9543);
            if (byteBufferM9963 == null) {
                byteBufferM9963 = C4439.m9963(context, cancellationSignal, uriM9543);
                c4142.put(uriM9543, byteBufferM9963);
            }
            if (byteBufferM9963 == null || !m9925(objM9928, byteBufferM9963, c4247.m9542(), c4247.m9544(), c4247.m9545())) {
                return null;
            }
        }
        Typeface typefaceM9926 = m9926(objM9928);
        if (typefaceM9926 == null) {
            return null;
        }
        return Typeface.create(typefaceM9926, i);
    }
}
