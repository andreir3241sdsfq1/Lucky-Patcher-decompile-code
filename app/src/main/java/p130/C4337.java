package p130;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import p028.C2377;

/* JADX INFO: renamed from: ᵎᵎ.ᵎᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4337 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final C4265 f11867;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static final Property<View, Float> f11868;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static final Property<View, Rect> f11869;

    /* JADX INFO: renamed from: ᵎᵎ.ᵎᵎ$ʻ, reason: contains not printable characters */
    static class C4338 extends Property<View, Float> {
        C4338(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C4337.m9703(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            C4337.m9707(view, f.floatValue());
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ᵎᵎ$ʼ, reason: contains not printable characters */
    static class C4339 extends Property<View, Rect> {
        C4339(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return C2377.m6372(view);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            C2377.m6321(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f11867 = new C4264();
        } else if (i >= 23) {
            f11867 = new C4263();
        } else if (i >= 22) {
            f11867 = new C4261();
        } else if (i >= 21) {
            f11867 = new C4259();
        } else if (i >= 19) {
            f11867 = new C4351();
        } else {
            f11867 = new C4265();
        }
        f11868 = new C4338(Float.class, "translationAlpha");
        f11869 = new C4339(Rect.class, "clipBounds");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m9701(View view) {
        f11867.mo9561(view);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static InterfaceC4321 m9702(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C4343(view) : C4309.m9621(view);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static float m9703(View view) {
        return f11867.mo9558(view);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static InterfaceC4275 m9704(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C4274(view) : new C4270(view.getWindowToken());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static void m9705(View view) {
        f11867.mo9562(view);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static void m9706(View view, int i, int i2, int i3, int i4) {
        f11867.mo9555(view, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static void m9707(View view, float f) {
        f11867.mo9559(view, f);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static void m9708(View view, int i) {
        f11867.mo9557(view, i);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m9709(View view, Matrix matrix) {
        f11867.mo9552(view, matrix);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static void m9710(View view, Matrix matrix) {
        f11867.mo9553(view, matrix);
    }
}
