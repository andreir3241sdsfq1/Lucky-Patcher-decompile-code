package p137;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import p128.C4245;
import p135.C4397;

/* JADX INFO: renamed from: ﹳ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4434 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    @SuppressLint({"BanConcurrentHashMap"})
    private ConcurrentHashMap<Long, C4397.C4399> f11989 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: ﹳ.ٴ$ʻ, reason: contains not printable characters */
    class C4435 implements InterfaceC4437<C4245.C4247> {
        C4435() {
        }

        @Override // p137.C4434.InterfaceC4437
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo9951(C4245.C4247 c4247) {
            return c4247.m9544();
        }

        @Override // p137.C4434.InterfaceC4437
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo9952(C4245.C4247 c4247) {
            return c4247.m9545();
        }
    }

    /* JADX INFO: renamed from: ﹳ.ٴ$ʼ, reason: contains not printable characters */
    class C4436 implements InterfaceC4437<C4397.C4400> {
        C4436() {
        }

        @Override // p137.C4434.InterfaceC4437
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo9951(C4397.C4400 c4400) {
            return c4400.m9822();
        }

        @Override // p137.C4434.InterfaceC4437
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo9952(C4397.C4400 c4400) {
            return c4400.m9823();
        }
    }

    /* JADX INFO: renamed from: ﹳ.ٴ$ʽ, reason: contains not printable characters */
    private interface InterfaceC4437<T> {
        /* JADX INFO: renamed from: ʻ */
        int mo9951(T t);

        /* JADX INFO: renamed from: ʼ */
        boolean mo9952(T t);
    }

    C4434() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m9946(Typeface typeface, C4397.C4399 c4399) {
        long jM9949 = m9949(typeface);
        if (jM9949 != 0) {
            this.f11989.put(Long.valueOf(jM9949), c4399);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private C4397.C4400 m9947(C4397.C4399 c4399, int i) {
        return (C4397.C4400) m9948(c4399.m9817(), i, new C4436());
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static <T> T m9948(T[] tArr, int i, InterfaceC4437<T> interfaceC4437) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(interfaceC4437.mo9951(t2) - i2) * 2) + (interfaceC4437.mo9952(t2) == z ? 0 : 1);
            if (t == null || i3 > iAbs) {
                t = t2;
                i3 = iAbs;
            }
        }
        return t;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static long m9949(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: ʼ */
    public Typeface mo9923(Context context, C4397.C4399 c4399, Resources resources, int i) {
        C4397.C4400 c4400M9947 = m9947(c4399, i);
        if (c4400M9947 == null) {
            return null;
        }
        Typeface typefaceM9912 = C4426.m9912(context, resources, c4400M9947.m9819(), c4400M9947.m9818(), i);
        m9946(typefaceM9912, c4399);
        return typefaceM9912;
    }

    /* JADX INFO: renamed from: ʽ */
    public Typeface mo9924(Context context, CancellationSignal cancellationSignal, C4245.C4247[] c4247Arr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (c4247Arr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(mo9945(c4247Arr, i).m9543());
        } catch (IOException unused) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Typeface typefaceMo9944 = mo9944(context, inputStreamOpenInputStream);
            C4439.m9958(inputStreamOpenInputStream);
            return typefaceMo9944;
        } catch (IOException unused2) {
            C4439.m9958(inputStreamOpenInputStream);
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = inputStreamOpenInputStream;
            C4439.m9958(inputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: ʾ */
    protected Typeface mo9944(Context context, InputStream inputStream) {
        File fileM9962 = C4439.m9962(context);
        if (fileM9962 == null) {
            return null;
        }
        try {
            if (C4439.m9961(fileM9962, inputStream)) {
                return Typeface.createFromFile(fileM9962.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM9962.delete();
        }
    }

    /* JADX INFO: renamed from: ʿ */
    public Typeface mo9935(Context context, Resources resources, int i, String str, int i2) {
        File fileM9962 = C4439.m9962(context);
        if (fileM9962 == null) {
            return null;
        }
        try {
            if (C4439.m9960(fileM9962, resources, i)) {
                return Typeface.createFromFile(fileM9962.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM9962.delete();
        }
    }

    /* JADX INFO: renamed from: ˉ */
    protected C4245.C4247 mo9945(C4245.C4247[] c4247Arr, int i) {
        return (C4245.C4247) m9948(c4247Arr, i, new C4435());
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    C4397.C4399 m9950(Typeface typeface) {
        long jM9949 = m9949(typeface);
        if (jM9949 == 0) {
            return null;
        }
        return this.f11989.get(Long.valueOf(jM9949));
    }
}
