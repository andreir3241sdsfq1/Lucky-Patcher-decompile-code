package p071;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import p053.C2796;
import p055.C2820;
import p060.C2841;
import p063.C2844;
import p070.C2862;
import p071.C2879;
import p071.C2888;
import p071.C2892;
import p139.InterfaceC4450;

/* JADX INFO: renamed from: ʽᵎ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2872 extends Drawable implements InterfaceC4450, InterfaceC2900 {

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private static final String f8836 = "ˊ";

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private static final Paint f8837 = new Paint(1);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C2875 f8838;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C2892.AbstractC2899[] f8839;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C2892.AbstractC2899[] f8840;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final BitSet f8841;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f8842;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final Matrix f8843;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final Path f8844;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final Path f8845;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final RectF f8846;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final RectF f8847;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final Region f8848;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private final Region f8849;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C2879 f8850;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private final Paint f8851;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private final Paint f8852;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private final C2862 f8853;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private final C2888.InterfaceC2890 f8854;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private final C2888 f8855;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private PorterDuffColorFilter f8856;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private PorterDuffColorFilter f8857;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private final RectF f8858;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private boolean f8859;

    /* JADX INFO: renamed from: ʽᵎ.ˊ$ʻ, reason: contains not printable characters */
    class C2873 implements C2888.InterfaceC2890 {
        C2873() {
        }

        @Override // p071.C2888.InterfaceC2890
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo7687(C2892 c2892, Matrix matrix, int i) {
            C2872.this.f8841.set(i, c2892.m7784());
            C2872.this.f8839[i] = c2892.m7785(matrix);
        }

        @Override // p071.C2888.InterfaceC2890
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo7688(C2892 c2892, Matrix matrix, int i) {
            C2872.this.f8841.set(i + 4, c2892.m7784());
            C2872.this.f8840[i] = c2892.m7785(matrix);
        }
    }

    /* JADX INFO: renamed from: ʽᵎ.ˊ$ʼ, reason: contains not printable characters */
    class C2874 implements C2879.InterfaceC2882 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ float f8861;

        C2874(float f) {
            this.f8861 = f;
        }

        @Override // p071.C2879.InterfaceC2882
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public InterfaceC2866 mo7689(InterfaceC2866 interfaceC2866) {
            return interfaceC2866 instanceof C2877 ? interfaceC2866 : new C2865(this.f8861, interfaceC2866);
        }
    }

    /* synthetic */ C2872(C2875 c2875, C2873 c2873) {
        this(c2875);
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private boolean m7628(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f8838.f8866 == null || color2 == (colorForState2 = this.f8838.f8866.getColorForState(iArr, (color2 = this.f8851.getColor())))) {
            z = false;
        } else {
            this.f8851.setColor(colorForState2);
            z = true;
        }
        if (this.f8838.f8867 == null || color == (colorForState = this.f8838.f8867.getColorForState(iArr, (color = this.f8852.getColor())))) {
            return z;
        }
        this.f8852.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private boolean m7629() {
        PorterDuffColorFilter porterDuffColorFilter = this.f8856;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f8857;
        C2875 c2875 = this.f8838;
        this.f8856 = m7643(c2875.f8869, c2875.f8870, this.f8851, true);
        C2875 c28752 = this.f8838;
        this.f8857 = m7643(c28752.f8868, c28752.f8870, this.f8852, false);
        C2875 c28753 = this.f8838;
        if (c28753.f8883) {
            this.f8853.m7621(c28753.f8869.getColorForState(getState(), 0));
        }
        return (C2820.m7544(porterDuffColorFilter, this.f8856) && C2820.m7544(porterDuffColorFilter2, this.f8857)) ? false : true;
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private void m7630() {
        float fM7665 = m7665();
        this.f8838.f8880 = (int) Math.ceil(0.75f * fM7665);
        this.f8838.f8881 = (int) Math.ceil(fM7665 * 0.25f);
        m7629();
        m7644();
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private float m7633() {
        if (m7642()) {
            return this.f8852.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private PorterDuffColorFilter m7636(Paint paint, boolean z) {
        int color;
        int iM7669;
        if (!z || (iM7669 = m7669((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(iM7669, PorterDuff.Mode.SRC_IN);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m7637(RectF rectF, Path path) {
        m7666(rectF, path);
        if (this.f8838.f8872 != 1.0f) {
            this.f8843.reset();
            Matrix matrix = this.f8843;
            float f = this.f8838.f8872;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f8843);
        }
        path.computeBounds(this.f8858, true);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean m7638() {
        Paint.Style style = this.f8838.f8884;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private boolean m7639() {
        C2875 c2875 = this.f8838;
        int i = c2875.f8879;
        return i != 1 && c2875.f8880 > 0 && (i == 2 || m7679());
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m7640() {
        C2879 c2879M7720 = m7654().m7720(new C2874(-m7633()));
        this.f8850 = c2879M7720;
        this.f8855.m7770(c2879M7720, this.f8838.f8873, m7653(), this.f8845);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private PorterDuffColorFilter m7641(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = m7669(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean m7642() {
        Paint.Style style = this.f8838.f8884;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f8852.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private PorterDuffColorFilter m7643(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? m7636(paint, z) : m7641(colorStateList, mode, z);
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private void m7644() {
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static C2872 m7645(Context context, float f) {
        int iM7570 = C2841.m7570(context, C2796.f8159, C2872.class.getSimpleName());
        C2872 c2872 = new C2872();
        c2872.m7667(context);
        c2872.m7673(ColorStateList.valueOf(iM7570));
        c2872.m7682(f);
        return c2872;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m7646(Canvas canvas) {
        if (this.f8841.cardinality() > 0) {
            Log.w(f8836, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f8838.f8881 != 0) {
            canvas.drawPath(this.f8844, this.f8853.m7620());
        }
        for (int i = 0; i < 4; i++) {
            this.f8839[i].m7820(this.f8853, this.f8838.f8880, canvas);
            this.f8840[i].m7820(this.f8853, this.f8838.f8880, canvas);
        }
        if (this.f8859) {
            int iM7686 = m7686();
            int iM7674 = m7674();
            canvas.translate(-iM7686, -iM7674);
            canvas.drawPath(this.f8844, f8837);
            canvas.translate(iM7686, iM7674);
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private static int m7647(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m7648(Canvas canvas) {
        m7649(canvas, this.f8851, this.f8844, this.f8838.f8863, m7678());
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m7649(Canvas canvas, Paint paint, Path path, C2879 c2879, RectF rectF) {
        if (!c2879.m7716(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo7622 = c2879.m7715().mo7622(rectF) * this.f8838.f8873;
            canvas.drawRoundRect(rectF, fMo7622, fMo7622, paint);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m7650(Canvas canvas) {
        m7649(canvas, this.f8852, this.f8845, this.f8850, m7653());
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private void m7651(Canvas canvas) {
        int iM7686 = m7686();
        int iM7674 = m7674();
        if (Build.VERSION.SDK_INT < 21 && this.f8859) {
            Rect clipBounds = canvas.getClipBounds();
            int i = this.f8838.f8880;
            clipBounds.inset(-i, -i);
            clipBounds.offset(iM7686, iM7674);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(iM7686, iM7674);
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private void m7652(Canvas canvas) {
        if (m7639()) {
            canvas.save();
            m7651(canvas);
            if (!this.f8859) {
                m7646(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f8858.width() - getBounds().width());
            int iHeight = (int) (this.f8858.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f8858.width()) + (this.f8838.f8880 * 2) + iWidth, ((int) this.f8858.height()) + (this.f8838.f8880 * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = (getBounds().left - this.f8838.f8880) - iWidth;
            float f2 = (getBounds().top - this.f8838.f8880) - iHeight;
            canvas2.translate(-f, -f2);
            m7646(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private RectF m7653() {
        this.f8847.set(m7678());
        float fM7633 = m7633();
        this.f8847.inset(fM7633, fM7633);
        return this.f8847;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f8851.setColorFilter(this.f8856);
        int alpha = this.f8851.getAlpha();
        this.f8851.setAlpha(m7647(alpha, this.f8838.f8875));
        this.f8852.setColorFilter(this.f8857);
        this.f8852.setStrokeWidth(this.f8838.f8874);
        int alpha2 = this.f8852.getAlpha();
        this.f8852.setAlpha(m7647(alpha2, this.f8838.f8875));
        if (this.f8842) {
            m7640();
            m7637(m7678(), this.f8844);
            this.f8842 = false;
        }
        m7652(canvas);
        if (m7638()) {
            m7648(canvas);
        }
        if (m7642()) {
            m7650(canvas);
        }
        this.f8851.setAlpha(alpha);
        this.f8852.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f8838;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f8838.f8879 == 2) {
            return;
        }
        if (m7670()) {
            outline.setRoundRect(getBounds(), m7664() * this.f8838.f8873);
            return;
        }
        m7637(m7678(), this.f8844);
        if (this.f8844.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.f8844);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f8838.f8871;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f8848.set(getBounds());
        m7637(m7678(), this.f8844);
        this.f8849.setPath(this.f8844, this.f8848);
        this.f8848.op(this.f8849, Region.Op.DIFFERENCE);
        return this.f8848;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f8842 = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f8838.f8869) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f8838.f8868) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f8838.f8867) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f8838.f8866) != null && colorStateList4.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f8838 = new C2875(this.f8838);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f8842 = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C1166.InterfaceC1168
    protected boolean onStateChange(int[] iArr) {
        boolean z = m7628(iArr) || m7629();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C2875 c2875 = this.f8838;
        if (c2875.f8875 != i) {
            c2875.f8875 = i;
            m7644();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8838.f8865 = colorFilter;
        m7644();
    }

    @Override // p071.InterfaceC2900
    public void setShapeAppearanceModel(C2879 c2879) {
        this.f8838.f8863 = c2879;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        this.f8838.f8869 = colorStateList;
        m7629();
        m7644();
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        C2875 c2875 = this.f8838;
        if (c2875.f8870 != mode) {
            c2875.f8870 = mode;
            m7629();
            m7644();
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public C2879 m7654() {
        return this.f8838.f8863;
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public void m7655(int i, int i2, int i3, int i4) {
        C2875 c2875 = this.f8838;
        if (c2875.f8871 == null) {
            c2875.f8871 = new Rect();
        }
        this.f8838.f8871.set(i, i2, i3, i4);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public void m7656(float f) {
        C2875 c2875 = this.f8838;
        if (c2875.f8876 != f) {
            c2875.f8876 = f;
            m7630();
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public void m7657(int i) {
        C2875 c2875 = this.f8838;
        if (c2875.f8882 != i) {
            c2875.f8882 = i;
            m7644();
        }
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public void m7658(float f, int i) {
        m7661(f);
        m7660(ColorStateList.valueOf(i));
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public void m7659(float f, ColorStateList colorStateList) {
        m7661(f);
        m7660(colorStateList);
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public void m7660(ColorStateList colorStateList) {
        C2875 c2875 = this.f8838;
        if (c2875.f8867 != colorStateList) {
            c2875.f8867 = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public void m7661(float f) {
        this.f8838.f8874 = f;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public ColorStateList m7662() {
        return this.f8838.f8869;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public float m7663() {
        return this.f8838.f8863.m7715().mo7622(m7678());
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public float m7664() {
        return this.f8838.f8863.m7713().mo7622(m7678());
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public float m7665() {
        return m7681() + m7671();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected final void m7666(RectF rectF, Path path) {
        C2888 c2888 = this.f8855;
        C2875 c2875 = this.f8838;
        c2888.m7771(c2875.f8863, c2875.f8873, rectF, this.f8854, path);
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m7667(Context context) {
        this.f8838.f8864 = new C2844(context);
        m7630();
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public boolean m7668() {
        C2844 c2844 = this.f8838.f8864;
        return c2844 != null && c2844.m7581();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected int m7669(int i) {
        float fM7665 = m7665() + m7685();
        C2844 c2844 = this.f8838.f8864;
        return c2844 != null ? c2844.m7580(i, fM7665) : i;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public boolean m7670() {
        return this.f8838.f8863.m7716(m7678());
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public float m7671() {
        return this.f8838.f8878;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected void m7672(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m7649(canvas, paint, path, this.f8838.f8863, rectF);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public void m7673(ColorStateList colorStateList) {
        C2875 c2875 = this.f8838;
        if (c2875.f8866 != colorStateList) {
            c2875.f8866 = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public int m7674() {
        double d = this.f8838.f8881;
        double dCos = Math.cos(Math.toRadians(r0.f8882));
        Double.isNaN(d);
        return (int) (d * dCos);
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public int m7675() {
        return this.f8838.f8880;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public float m7676() {
        return this.f8838.f8863.m7706().mo7622(m7678());
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public float m7677() {
        return this.f8838.f8863.m7708().mo7622(m7678());
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    protected RectF m7678() {
        this.f8846.set(getBounds());
        return this.f8846;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public boolean m7679() {
        int i = Build.VERSION.SDK_INT;
        return i < 21 || !(m7670() || this.f8844.isConvex() || i >= 29);
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public void m7680(InterfaceC2866 interfaceC2866) {
        setShapeAppearanceModel(this.f8838.f8863.m7719(interfaceC2866));
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public float m7681() {
        return this.f8838.f8877;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public void m7682(float f) {
        C2875 c2875 = this.f8838;
        if (c2875.f8877 != f) {
            c2875.f8877 = f;
            m7630();
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public ColorStateList m7683() {
        return this.f8838.f8866;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public void m7684(float f) {
        C2875 c2875 = this.f8838;
        if (c2875.f8873 != f) {
            c2875.f8873 = f;
            this.f8842 = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public float m7685() {
        return this.f8838.f8876;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public int m7686() {
        double d = this.f8838.f8881;
        double dSin = Math.sin(Math.toRadians(r0.f8882));
        Double.isNaN(d);
        return (int) (d * dSin);
    }

    public C2872() {
        this(new C2879());
    }

    public C2872(Context context, AttributeSet attributeSet, int i, int i2) {
        this(C2879.m7700(context, attributeSet, i, i2).m7738());
    }

    public C2872(C2879 c2879) {
        this(new C2875(c2879, null));
    }

    private C2872(C2875 c2875) {
        this.f8839 = new C2892.AbstractC2899[4];
        this.f8840 = new C2892.AbstractC2899[4];
        this.f8841 = new BitSet(8);
        this.f8843 = new Matrix();
        this.f8844 = new Path();
        this.f8845 = new Path();
        this.f8846 = new RectF();
        this.f8847 = new RectF();
        this.f8848 = new Region();
        this.f8849 = new Region();
        Paint paint = new Paint(1);
        this.f8851 = paint;
        Paint paint2 = new Paint(1);
        this.f8852 = paint2;
        this.f8853 = new C2862();
        this.f8855 = Looper.getMainLooper().getThread() == Thread.currentThread() ? C2888.m7766() : new C2888();
        this.f8858 = new RectF();
        this.f8859 = true;
        this.f8838 = c2875;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f8837;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        m7629();
        m7628(getState());
        this.f8854 = new C2873();
    }

    /* JADX INFO: renamed from: ʽᵎ.ˊ$ʽ, reason: contains not printable characters */
    static final class C2875 extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2879 f8863;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C2844 f8864;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public ColorFilter f8865;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public ColorStateList f8866;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public ColorStateList f8867;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public ColorStateList f8868;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public ColorStateList f8869;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public PorterDuff.Mode f8870;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public Rect f8871;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public float f8872;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public float f8873;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public float f8874;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public int f8875;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public float f8876;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public float f8877;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public float f8878;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public int f8879;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public int f8880;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public int f8881;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public int f8882;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public boolean f8883;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public Paint.Style f8884;

        public C2875(C2879 c2879, C2844 c2844) {
            this.f8866 = null;
            this.f8867 = null;
            this.f8868 = null;
            this.f8869 = null;
            this.f8870 = PorterDuff.Mode.SRC_IN;
            this.f8871 = null;
            this.f8872 = 1.0f;
            this.f8873 = 1.0f;
            this.f8875 = 255;
            this.f8876 = 0.0f;
            this.f8877 = 0.0f;
            this.f8878 = 0.0f;
            this.f8879 = 0;
            this.f8880 = 0;
            this.f8881 = 0;
            this.f8882 = 0;
            this.f8883 = false;
            this.f8884 = Paint.Style.FILL_AND_STROKE;
            this.f8863 = c2879;
            this.f8864 = c2844;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C2872 c2872 = new C2872(this, null);
            c2872.f8842 = true;
            return c2872;
        }

        public C2875(C2875 c2875) {
            this.f8866 = null;
            this.f8867 = null;
            this.f8868 = null;
            this.f8869 = null;
            this.f8870 = PorterDuff.Mode.SRC_IN;
            this.f8871 = null;
            this.f8872 = 1.0f;
            this.f8873 = 1.0f;
            this.f8875 = 255;
            this.f8876 = 0.0f;
            this.f8877 = 0.0f;
            this.f8878 = 0.0f;
            this.f8879 = 0;
            this.f8880 = 0;
            this.f8881 = 0;
            this.f8882 = 0;
            this.f8883 = false;
            this.f8884 = Paint.Style.FILL_AND_STROKE;
            this.f8863 = c2875.f8863;
            this.f8864 = c2875.f8864;
            this.f8874 = c2875.f8874;
            this.f8865 = c2875.f8865;
            this.f8866 = c2875.f8866;
            this.f8867 = c2875.f8867;
            this.f8870 = c2875.f8870;
            this.f8869 = c2875.f8869;
            this.f8875 = c2875.f8875;
            this.f8872 = c2875.f8872;
            this.f8881 = c2875.f8881;
            this.f8879 = c2875.f8879;
            this.f8883 = c2875.f8883;
            this.f8873 = c2875.f8873;
            this.f8876 = c2875.f8876;
            this.f8877 = c2875.f8877;
            this.f8878 = c2875.f8878;
            this.f8880 = c2875.f8880;
            this.f8882 = c2875.f8882;
            this.f8868 = c2875.f8868;
            this.f8884 = c2875.f8884;
            if (c2875.f8871 != null) {
                this.f8871 = new Rect(c2875.f8871);
            }
        }
    }
}
