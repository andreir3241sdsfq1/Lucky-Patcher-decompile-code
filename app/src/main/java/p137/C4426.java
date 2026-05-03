package p137;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import p115.C4135;
import p128.C4245;
import p135.C4397;
import p135.C4405;

/* JADX INFO: renamed from: ﹳ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class C4426 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final C4434 f11970;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final C4135<String, Typeface> f11971;

    /* JADX INFO: renamed from: ﹳ.ˊ$ʻ, reason: contains not printable characters */
    public static class C4427 extends C4245.C4248 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private C4405.AbstractC4406 f11972;

        public C4427(C4405.AbstractC4406 abstractC4406) {
            this.f11972 = abstractC4406;
        }

        @Override // p128.C4245.C4248
        /* JADX INFO: renamed from: ʻ */
        public void mo9546(int i) {
            C4405.AbstractC4406 abstractC4406 = this.f11972;
            if (abstractC4406 != null) {
                abstractC4406.mo731(i);
            }
        }

        @Override // p128.C4245.C4248
        /* JADX INFO: renamed from: ʼ */
        public void mo9547(Typeface typeface) {
            C4405.AbstractC4406 abstractC4406 = this.f11972;
            if (abstractC4406 != null) {
                abstractC4406.mo732(typeface);
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f11970 = new C4433();
        } else if (i >= 28) {
            f11970 = new C4432();
        } else if (i >= 26) {
            f11970 = new C4431();
        } else if (i >= 24 && C4430.m9927()) {
            f11970 = new C4430();
        } else if (i >= 21) {
            f11970 = new C4429();
        } else {
            f11970 = new C4434();
        }
        f11971 = new C4135<>(16);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Typeface m9909(Context context, Typeface typeface, int i) {
        Typeface typefaceM9915;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (typefaceM9915 = m9915(context, typeface, i)) == null) ? Typeface.create(typeface, i) : typefaceM9915;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static Typeface m9910(Context context, CancellationSignal cancellationSignal, C4245.C4247[] c4247Arr, int i) {
        return f11970.mo9924(context, cancellationSignal, c4247Arr, i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static Typeface m9911(Context context, C4397.InterfaceC4398 interfaceC4398, Resources resources, int i, int i2, C4405.AbstractC4406 abstractC4406, Handler handler, boolean z) {
        Typeface typefaceMo9923;
        if (interfaceC4398 instanceof C4397.C4401) {
            C4397.C4401 c4401 = (C4397.C4401) interfaceC4398;
            Typeface typefaceM9916 = m9916(c4401.m9826());
            if (typefaceM9916 != null) {
                if (abstractC4406 != null) {
                    abstractC4406.m9844(typefaceM9916, handler);
                }
                return typefaceM9916;
            }
            typefaceMo9923 = C4245.m9536(context, c4401.m9825(), i2, !z ? abstractC4406 != null : c4401.m9824() != 0, z ? c4401.m9827() : -1, C4405.AbstractC4406.m9842(handler), new C4427(abstractC4406));
        } else {
            typefaceMo9923 = f11970.mo9923(context, (C4397.C4399) interfaceC4398, resources, i2);
            if (abstractC4406 != null) {
                if (typefaceMo9923 != null) {
                    abstractC4406.m9844(typefaceMo9923, handler);
                } else {
                    abstractC4406.m9843(-3, handler);
                }
            }
        }
        if (typefaceMo9923 != null) {
            f11971.m9143(m9913(resources, i, i2), typefaceMo9923);
        }
        return typefaceMo9923;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static Typeface m9912(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceMo9935 = f11970.mo9935(context, resources, i, str, i2);
        if (typefaceMo9935 != null) {
            f11971.m9143(m9913(resources, i, i2), typefaceMo9935);
        }
        return typefaceMo9935;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static String m9913(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static Typeface m9914(Resources resources, int i, int i2) {
        return f11971.m9142(m9913(resources, i, i2));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static Typeface m9915(Context context, Typeface typeface, int i) {
        C4434 c4434 = f11970;
        C4397.C4399 c4399M9950 = c4434.m9950(typeface);
        if (c4399M9950 == null) {
            return null;
        }
        return c4434.mo9923(context, c4399M9950, context.getResources(), i);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static Typeface m9916(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}
