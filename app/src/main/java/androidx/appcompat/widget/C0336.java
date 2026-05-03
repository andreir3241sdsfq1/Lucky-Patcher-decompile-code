package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.C0257;
import p052.C2785;
import p052.C2787;
import p052.C2788;
import p052.C2789;
import p078.C2966;
import p137.C4416;

/* JADX INFO: renamed from: androidx.appcompat.widget.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0336 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final PorterDuff.Mode f1166 = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static C0336 f1167;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C0257 f1168;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ˏ$ʻ, reason: contains not printable characters */
    class C0337 implements C0257.InterfaceC0263 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final int[] f1169 = {C2789.f7791, C2789.f7789, C2789.f7764};

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int[] f1170 = {C2789.f7792, C2789.f7798, C2789.f7801, C2789.f7794, C2789.f7795, C2789.f7799, C2789.f7797};

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int[] f1171 = {C2789.f7785, C2789.f7802, C2789.f7784, C2789.f7777, C2789.f7783, C2789.f7781, C2789.f7787};

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final int[] f1172 = {C2789.f7805, C2789.f7780, C2789.f7804};

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final int[] f1173 = {C2789.f7779, C2789.f7800};

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private final int[] f1174 = {C2789.f7768, C2789.f7776, C2789.f7770, C2789.f7778};

        C0337() {
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean m1129(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private ColorStateList m1130(Context context) {
            return m1131(context, 0);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private ColorStateList m1131(Context context, int i) {
            int iM1007 = C0293.m1007(context, C2785.f7735);
            return new ColorStateList(new int[][]{C0293.f1048, C0293.f1051, C0293.f1049, C0293.f1055}, new int[]{C0293.m1006(context, C2785.f7733), C4416.m9881(iM1007, i), C4416.m9881(iM1007, i), i});
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private ColorStateList m1132(Context context) {
            return m1131(context, C0293.m1007(context, C2785.f7732));
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private ColorStateList m1133(Context context) {
            return m1131(context, C0293.m1007(context, C2785.f7733));
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private ColorStateList m1134(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i = C2785.f7738;
            ColorStateList colorStateListM1009 = C0293.m1009(context, i);
            if (colorStateListM1009 == null || !colorStateListM1009.isStateful()) {
                iArr[0] = C0293.f1048;
                iArr2[0] = C0293.m1006(context, i);
                iArr[1] = C0293.f1052;
                iArr2[1] = C0293.m1007(context, C2785.f7734);
                iArr[2] = C0293.f1055;
                iArr2[2] = C0293.m1007(context, i);
            } else {
                int[] iArr3 = C0293.f1048;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM1009.getColorForState(iArr3, 0);
                iArr[1] = C0293.f1052;
                iArr2[1] = C0293.m1007(context, C2785.f7734);
                iArr[2] = C0293.f1055;
                iArr2[2] = colorStateListM1009.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private LayerDrawable m1135(C0257 c0257, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableM923 = c0257.m923(context, C2789.f7773);
            Drawable drawableM9232 = c0257.m923(context, C2789.f7771);
            if ((drawableM923 instanceof BitmapDrawable) && drawableM923.getIntrinsicWidth() == dimensionPixelSize && drawableM923.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM923;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM923.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM923.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM9232 instanceof BitmapDrawable) && drawableM9232.getIntrinsicWidth() == dimensionPixelSize && drawableM9232.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM9232;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM9232.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM9232.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private void m1136(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (C0224.m815(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C0336.f1166;
            }
            drawable.setColorFilter(C0336.m1122(i, mode));
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0263
        /* JADX INFO: renamed from: ʻ */
        public Drawable mo935(C0257 c0257, Context context, int i) {
            if (i == C2789.f7782) {
                return new LayerDrawable(new Drawable[]{c0257.m923(context, C2789.f7780), c0257.m923(context, C2789.f7784)});
            }
            if (i == C2789.f7807) {
                return m1135(c0257, context, C2788.f7757);
            }
            if (i == C2789.f7806) {
                return m1135(c0257, context, C2788.f7758);
            }
            if (i == C2789.f7808) {
                return m1135(c0257, context, C2788.f7759);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[RETURN] */
        @Override // androidx.appcompat.widget.C0257.InterfaceC0263
        /* JADX INFO: renamed from: ʼ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo936(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0336.m1120()
                int[] r1 = r6.f1169
                boolean r1 = r6.m1129(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = p052.C2785.f7736
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.f1171
                boolean r1 = r6.m1129(r1, r8)
                if (r1 == 0) goto L20
                int r8 = p052.C2785.f7734
                goto L11
            L20:
                int[] r1 = r6.f1172
                boolean r1 = r6.m1129(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = p052.C2789.f7803
                if (r8 != r1) goto L47
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r0
                r5 = 1
                r0 = r8
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                goto L50
            L47:
                int r1 = p052.C2789.f7786
                if (r8 != r1) goto L4c
                goto L2d
            L4c:
                r1 = r0
                r8 = 0
                r0 = -1
                r5 = 0
            L50:
                if (r5 == 0) goto L6d
                boolean r3 = androidx.appcompat.widget.C0224.m815(r9)
                if (r3 == 0) goto L5c
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L5c:
                int r7 = androidx.appcompat.widget.C0293.m1007(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.C0336.m1122(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L6c
                r9.setAlpha(r0)
            L6c:
                return r2
            L6d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0336.C0337.mo936(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0263
        /* JADX INFO: renamed from: ʽ */
        public ColorStateList mo937(Context context, int i) {
            if (i == C2789.f7788) {
                return C2966.m7942(context, C2787.f7745);
            }
            if (i == C2789.f7775) {
                return C2966.m7942(context, C2787.f7748);
            }
            if (i == C2789.f7793) {
                return m1134(context);
            }
            if (i == C2789.f7774) {
                return m1133(context);
            }
            if (i == C2789.f7766) {
                return m1130(context);
            }
            if (i == C2789.f7772) {
                return m1132(context);
            }
            if (i == C2789.f7769 || i == C2789.f7767) {
                return C2966.m7942(context, C2787.f7747);
            }
            if (m1129(this.f1170, i)) {
                return C0293.m1009(context, C2785.f7736);
            }
            if (m1129(this.f1173, i)) {
                return C2966.m7942(context, C2787.f7744);
            }
            if (m1129(this.f1174, i)) {
                return C2966.m7942(context, C2787.f7743);
            }
            if (i == C2789.f7796) {
                return C2966.m7942(context, C2787.f7746);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0263
        /* JADX INFO: renamed from: ʾ */
        public boolean mo938(Context context, int i, Drawable drawable) {
            if (i == C2789.f7765) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i2 = C2785.f7736;
                m1136(drawableFindDrawableByLayerId, C0293.m1007(context, i2), C0336.f1166);
                m1136(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), C0293.m1007(context, i2), C0336.f1166);
                m1136(layerDrawable.findDrawableByLayerId(R.id.progress), C0293.m1007(context, C2785.f7734), C0336.f1166);
                return true;
            }
            if (i != C2789.f7807 && i != C2789.f7806 && i != C2789.f7808) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m1136(layerDrawable2.findDrawableByLayerId(R.id.background), C0293.m1006(context, C2785.f7736), C0336.f1166);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i3 = C2785.f7734;
            m1136(drawableFindDrawableByLayerId2, C0293.m1007(context, i3), C0336.f1166);
            m1136(layerDrawable2.findDrawableByLayerId(R.id.progress), C0293.m1007(context, i3), C0336.f1166);
            return true;
        }

        @Override // androidx.appcompat.widget.C0257.InterfaceC0263
        /* JADX INFO: renamed from: ʿ */
        public PorterDuff.Mode mo939(int i) {
            if (i == C2789.f7793) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static synchronized C0336 m1121() {
        try {
            if (f1167 == null) {
                m1123();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1167;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static synchronized PorterDuffColorFilter m1122(int i, PorterDuff.Mode mode) {
        return C0257.m916(i, mode);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static synchronized void m1123() {
        if (f1167 == null) {
            C0336 c0336 = new C0336();
            f1167 = c0336;
            c0336.f1168 = C0257.m914();
            f1167.f1168.m929(new C0337());
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m1124(Drawable drawable, C0296 c0296, int[] iArr) {
        C0257.m922(drawable, c0296, iArr);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public synchronized Drawable m1125(Context context, int i) {
        return this.f1168.m923(context, i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    synchronized Drawable m1126(Context context, int i, boolean z) {
        return this.f1168.m924(context, i, z);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    synchronized ColorStateList m1127(Context context, int i) {
        return this.f1168.m925(context, i);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public synchronized void m1128(Context context) {
        this.f1168.m927(context);
    }
}
