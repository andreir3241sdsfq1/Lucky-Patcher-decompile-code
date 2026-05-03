package p137;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.lingala.zip4j.util.InternalZipConstants;
import p128.C4245;
import p135.C4397;

/* JADX INFO: renamed from: ﹳ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4429 extends C4434 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Class<?> f11973 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Constructor<?> f11974 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Method f11975 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static Method f11976 = null;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static boolean f11977 = false;

    C4429() {
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean m9918(Object obj, String str, int i, boolean z) throws NoSuchMethodException {
        m9921();
        try {
            return ((Boolean) f11975.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Typeface m9919(Object obj) throws NoSuchMethodException {
        m9921();
        try {
            Object objNewInstance = Array.newInstance(f11973, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f11976.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private File m9920(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static void m9921() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f11977) {
            return;
        }
        f11977 = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f11974 = constructor;
        f11973 = cls;
        f11975 = method2;
        f11976 = method;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static Object m9922() throws NoSuchMethodException {
        m9921();
        try {
            return f11974.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Typeface mo9923(Context context, C4397.C4399 c4399, Resources resources, int i) throws NoSuchMethodException {
        Object objM9922 = m9922();
        for (C4397.C4400 c4400 : c4399.m9817()) {
            File fileM9962 = C4439.m9962(context);
            if (fileM9962 == null) {
                return null;
            }
            try {
                if (!C4439.m9960(fileM9962, resources, c4400.m9819())) {
                    return null;
                }
                if (!m9918(objM9922, fileM9962.getPath(), c4400.m9822(), c4400.m9823())) {
                    return null;
                }
                fileM9962.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileM9962.delete();
            }
        }
        return m9919(objM9922);
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Typeface mo9924(Context context, CancellationSignal cancellationSignal, C4245.C4247[] c4247Arr, int i) throws IllegalAccessException, InvocationTargetException {
        if (c4247Arr.length < 1) {
            return null;
        }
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
                File fileM9920 = m9920(parcelFileDescriptorOpenFileDescriptor);
                if (fileM9920 != null && fileM9920.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileM9920);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceMo9944 = super.mo9944(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceMo9944;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
