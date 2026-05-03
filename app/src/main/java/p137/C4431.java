package p137;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import net.lingala.zip4j.util.InternalZipConstants;
import p128.C4245;
import p135.C4397;

/* JADX INFO: renamed from: ﹳ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4431 extends C4429 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected final Class<?> f11982;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected final Constructor<?> f11983;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final Method f11984;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected final Method f11985;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected final Method f11986;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final Method f11987;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected final Method f11988;

    public C4431() {
        Class<?> clsM9942;
        Constructor<?> constructorM9943;
        Method methodM9939;
        Method methodM9940;
        Method methodM9937;
        Method methodM9938;
        Method methodMo9941;
        try {
            clsM9942 = m9942();
            constructorM9943 = m9943(clsM9942);
            methodM9939 = m9939(clsM9942);
            methodM9940 = m9940(clsM9942);
            methodM9937 = m9937(clsM9942);
            methodM9938 = m9938(clsM9942);
            methodMo9941 = mo9941(clsM9942);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            clsM9942 = null;
            constructorM9943 = null;
            methodM9939 = null;
            methodM9940 = null;
            methodM9937 = null;
            methodM9938 = null;
            methodMo9941 = null;
        }
        this.f11982 = clsM9942;
        this.f11983 = constructorM9943;
        this.f11984 = methodM9939;
        this.f11985 = methodM9940;
        this.f11986 = methodM9937;
        this.f11987 = methodM9938;
        this.f11988 = methodMo9941;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private Object m9929() {
        try {
            return this.f11983.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m9930(Object obj) {
        try {
            this.f11987.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean m9931(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f11984.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean m9932(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f11985.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean m9933(Object obj) {
        try {
            return ((Boolean) this.f11986.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean m9934() {
        if (this.f11984 == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f11984 != null;
    }

    @Override // p137.C4429, p137.C4434
    /* JADX INFO: renamed from: ʼ */
    public Typeface mo9923(Context context, C4397.C4399 c4399, Resources resources, int i) {
        if (!m9934()) {
            return super.mo9923(context, c4399, resources, i);
        }
        Object objM9929 = m9929();
        if (objM9929 == null) {
            return null;
        }
        for (C4397.C4400 c4400 : c4399.m9817()) {
            if (!m9931(context, objM9929, c4400.m9818(), c4400.m9820(), c4400.m9822(), c4400.m9823() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c4400.m9821()))) {
                m9930(objM9929);
                return null;
            }
        }
        if (m9933(objM9929)) {
            return mo9936(objM9929);
        }
        return null;
    }

    @Override // p137.C4429, p137.C4434
    /* JADX INFO: renamed from: ʽ */
    public Typeface mo9924(Context context, CancellationSignal cancellationSignal, C4245.C4247[] c4247Arr, int i) throws IllegalAccessException, InvocationTargetException {
        Typeface typefaceMo9936;
        if (c4247Arr.length < 1) {
            return null;
        }
        if (!m9934()) {
            C4245.C4247 c4247Mo9945 = mo9945(c4247Arr, i);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c4247Mo9945.m9543(), InternalZipConstants.READ_MODE, cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c4247Mo9945.m9544()).setItalic(c4247Mo9945.m9545()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapM9965 = C4439.m9965(context, c4247Arr, cancellationSignal);
        Object objM9929 = m9929();
        if (objM9929 == null) {
            return null;
        }
        boolean z = false;
        for (C4245.C4247 c4247 : c4247Arr) {
            ByteBuffer byteBuffer = mapM9965.get(c4247.m9543());
            if (byteBuffer != null) {
                if (!m9932(objM9929, byteBuffer, c4247.m9542(), c4247.m9544(), c4247.m9545() ? 1 : 0)) {
                    m9930(objM9929);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            m9930(objM9929);
            return null;
        }
        if (m9933(objM9929) && (typefaceMo9936 = mo9936(objM9929)) != null) {
            return Typeface.create(typefaceMo9936, i);
        }
        return null;
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Typeface mo9935(Context context, Resources resources, int i, String str, int i2) {
        if (!m9934()) {
            return super.mo9935(context, resources, i, str, i2);
        }
        Object objM9929 = m9929();
        if (objM9929 == null) {
            return null;
        }
        if (!m9931(context, objM9929, str, 0, -1, -1, null)) {
            m9930(objM9929);
            return null;
        }
        if (m9933(objM9929)) {
            return mo9936(objM9929);
        }
        return null;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected Typeface mo9936(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f11982, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f11988.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    protected Method m9937(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", null);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    protected Method m9938(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", null);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    protected Method m9939(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    protected Method m9940(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    protected Method mo9941(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    protected Class<?> m9942() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    protected Constructor<?> m9943(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(null);
    }
}
