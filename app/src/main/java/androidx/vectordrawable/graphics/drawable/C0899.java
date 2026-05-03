package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import net.lingala.zip4j.util.InternalZipConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p115.C4129;
import p135.C4395;
import p135.C4405;
import p135.C4413;
import p137.C4423;
import p139.C4470;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0899 extends AbstractC0898 {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static final PorterDuff.Mode f3152 = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C0907 f3153;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private PorterDuffColorFilter f3154;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ColorFilter f3155;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f3156;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f3157;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private Drawable.ConstantState f3158;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final float[] f3159;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Matrix f3160;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final Rect f3161;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ʼ, reason: contains not printable characters */
    private static class C0901 extends AbstractC0905 {
        C0901() {
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private void m3455(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f3188 = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f3187 = C4423.m9897(string2);
            }
            this.f3189 = C4413.m9855(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.C0899.AbstractC0905
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public boolean mo3456() {
            return true;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void m3457(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (C4413.m9858(xmlPullParser, "pathData")) {
                TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3125);
                m3455(typedArrayM9859, xmlPullParser);
                typedArrayM9859.recycle();
            }
        }

        C0901(C0901 c0901) {
            super(c0901);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ʿ, reason: contains not printable characters */
    private static abstract class AbstractC0904 {
        private AbstractC0904() {
        }

        /* JADX INFO: renamed from: ʻ */
        public boolean mo3461() {
            return false;
        }

        /* JADX INFO: renamed from: ʼ */
        public boolean mo3462(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ˉ, reason: contains not printable characters */
    private static class C0907 extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f3208;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C0906 f3209;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        ColorStateList f3210;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        PorterDuff.Mode f3211;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        boolean f3212;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        Bitmap f3213;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        ColorStateList f3214;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        PorterDuff.Mode f3215;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        int f3216;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean f3217;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        boolean f3218;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        Paint f3219;

        public C0907(C0907 c0907) {
            this.f3210 = null;
            this.f3211 = C0899.f3152;
            if (c0907 != null) {
                this.f3208 = c0907.f3208;
                C0906 c0906 = new C0906(c0907.f3209);
                this.f3209 = c0906;
                if (c0907.f3209.f3196 != null) {
                    c0906.f3196 = new Paint(c0907.f3209.f3196);
                }
                if (c0907.f3209.f3195 != null) {
                    this.f3209.f3195 = new Paint(c0907.f3209.f3195);
                }
                this.f3210 = c0907.f3210;
                this.f3211 = c0907.f3211;
                this.f3212 = c0907.f3212;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3208;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0899(this);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean m3475(int i, int i2) {
            return i == this.f3213.getWidth() && i2 == this.f3213.getHeight();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean m3476() {
            return !this.f3218 && this.f3214 == this.f3210 && this.f3215 == this.f3211 && this.f3217 == this.f3212 && this.f3216 == this.f3209.getRootAlpha();
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m3477(int i, int i2) {
            if (this.f3213 == null || !m3475(i, i2)) {
                this.f3213 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f3218 = true;
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void m3478(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f3213, (Rect) null, rect, m3479(colorFilter));
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public Paint m3479(ColorFilter colorFilter) {
            if (!m3480() && colorFilter == null) {
                return null;
            }
            if (this.f3219 == null) {
                Paint paint = new Paint();
                this.f3219 = paint;
                paint.setFilterBitmap(true);
            }
            this.f3219.setAlpha(this.f3209.getRootAlpha());
            this.f3219.setColorFilter(colorFilter);
            return this.f3219;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public boolean m3480() {
            return this.f3209.getRootAlpha() < 255;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public boolean m3481() {
            return this.f3209.m3473();
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public boolean m3482(int[] iArr) {
            boolean zM3474 = this.f3209.m3474(iArr);
            this.f3218 |= zM3474;
            return zM3474;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void m3483() {
            this.f3214 = this.f3210;
            this.f3215 = this.f3211;
            this.f3216 = this.f3209.getRootAlpha();
            this.f3217 = this.f3212;
            this.f3218 = false;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public void m3484(int i, int i2) {
            this.f3213.eraseColor(0);
            this.f3209.m3472(new Canvas(this.f3213), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0899(this);
        }

        public C0907() {
            this.f3210 = null;
            this.f3211 = C0899.f3152;
            this.f3209 = new C0906();
        }
    }

    C0899() {
        this.f3157 = true;
        this.f3159 = new float[9];
        this.f3160 = new Matrix();
        this.f3161 = new Rect();
        this.f3153 = new C0907();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static int m3445(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C0899 m3446(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C0899 c0899 = new C0899();
            c0899.f3151 = C4405.m9836(resources, i, theme);
            c0899.f3158 = new C0908(c0899.f3151.getConstantState());
            return c0899;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m3447(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C0899 m3447(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0899 c0899 = new C0899();
        c0899.inflate(resources, xmlPullParser, attributeSet, theme);
        return c0899;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m3448(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0907 c0907 = this.f3153;
        C0906 c0906 = c0907.f3209;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0906.f3199);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C0903 c0903 = (C0903) arrayDeque.peek();
                if ("path".equals(name)) {
                    C0902 c0902 = new C0902();
                    c0902.m3463(resources, attributeSet, theme, xmlPullParser);
                    c0903.f3175.add(c0902);
                    if (c0902.getPathName() != null) {
                        c0906.f3207.put(c0902.getPathName(), c0902);
                    }
                    c0907.f3208 = c0902.f3190 | c0907.f3208;
                    z = false;
                } else if ("clip-path".equals(name)) {
                    C0901 c0901 = new C0901();
                    c0901.m3457(resources, attributeSet, theme, xmlPullParser);
                    c0903.f3175.add(c0901);
                    if (c0901.getPathName() != null) {
                        c0906.f3207.put(c0901.getPathName(), c0901);
                    }
                    c0907.f3208 = c0901.f3190 | c0907.f3208;
                } else if ("group".equals(name)) {
                    C0903 c09032 = new C0903();
                    c09032.m3466(resources, attributeSet, theme, xmlPullParser);
                    c0903.f3175.add(c09032);
                    arrayDeque.push(c09032);
                    if (c09032.getGroupName() != null) {
                        c0906.f3207.put(c09032.getGroupName(), c09032);
                    }
                    c0907.f3208 = c09032.f3184 | c0907.f3208;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m3449() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && C4470.m10017(this) == 1;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static PorterDuff.Mode m3450(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m3451(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        C0907 c0907 = this.f3153;
        C0906 c0906 = c0907.f3209;
        c0907.f3211 = m3450(C4413.m9855(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM9851 = C4413.m9851(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM9851 != null) {
            c0907.f3210 = colorStateListM9851;
        }
        c0907.f3212 = C4413.m9849(typedArray, xmlPullParser, "autoMirrored", 5, c0907.f3212);
        c0906.f3202 = C4413.m9854(typedArray, xmlPullParser, "viewportWidth", 7, c0906.f3202);
        float fM9854 = C4413.m9854(typedArray, xmlPullParser, "viewportHeight", 8, c0906.f3203);
        c0906.f3203 = fM9854;
        if (c0906.f3202 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM9854 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0906.f3200 = typedArray.getDimension(3, c0906.f3200);
        float dimension = typedArray.getDimension(2, c0906.f3201);
        c0906.f3201 = dimension;
        if (c0906.f3200 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0906.setAlpha(C4413.m9854(typedArray, xmlPullParser, "alpha", 4, c0906.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c0906.f3205 = string;
            c0906.f3207.put(string, c0906);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f3151;
        if (drawable == null) {
            return false;
        }
        C4470.m10013(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f3161);
        if (this.f3161.width() <= 0 || this.f3161.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f3155;
        if (colorFilter == null) {
            colorFilter = this.f3154;
        }
        canvas.getMatrix(this.f3160);
        this.f3160.getValues(this.f3159);
        float fAbs = Math.abs(this.f3159[0]);
        float fAbs2 = Math.abs(this.f3159[4]);
        float fAbs3 = Math.abs(this.f3159[1]);
        float fAbs4 = Math.abs(this.f3159[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(InternalZipConstants.UFT8_NAMES_FLAG, (int) (this.f3161.width() * fAbs));
        int iMin2 = Math.min(InternalZipConstants.UFT8_NAMES_FLAG, (int) (this.f3161.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f3161;
        canvas.translate(rect.left, rect.top);
        if (m3449()) {
            canvas.translate(this.f3161.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f3161.offsetTo(0, 0);
        this.f3153.m3477(iMin, iMin2);
        if (!this.f3157) {
            this.f3153.m3484(iMin, iMin2);
        } else if (!this.f3153.m3476()) {
            this.f3153.m3484(iMin, iMin2);
            this.f3153.m3483();
        }
        this.f3153.m3478(canvas, colorFilter, this.f3161);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f3151;
        return drawable != null ? C4470.m10015(drawable) : this.f3153.f3209.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3153.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f3151;
        return drawable != null ? C4470.m10016(drawable) : this.f3155;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f3151 != null && Build.VERSION.SDK_INT >= 24) {
            return new C0908(this.f3151.getConstantState());
        }
        this.f3153.f3208 = getChangingConfigurations();
        return this.f3153;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f3153.f3209.f3201;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f3153.f3209.f3200;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f3151;
        return drawable != null ? C4470.m10019(drawable) : this.f3153.f3212;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0907 c0907;
        ColorStateList colorStateList;
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((c0907 = this.f3153) != null && (c0907.m3481() || ((colorStateList = this.f3153.f3210) != null && colorStateList.isStateful())));
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f3156 && super.mutate() == this) {
            this.f3153 = new C0907(this.f3153);
            this.f3156 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f3151;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C0907 c0907 = this.f3153;
        ColorStateList colorStateList = c0907.f3210;
        if (colorStateList == null || (mode = c0907.f3211) == null) {
            z = false;
        } else {
            this.f3154 = m3454(this.f3154, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!c0907.m3481() || !c0907.m3482(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f3153.f3209.getRootAlpha() != i) {
            this.f3153.f3209.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10021(drawable, z);
        } else {
            this.f3153.f3212 = z;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTint(int i) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10025(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10026(drawable, colorStateList);
            return;
        }
        C0907 c0907 = this.f3153;
        if (c0907.f3210 != colorStateList) {
            c0907.f3210 = colorStateList;
            this.f3154 = m3454(this.f3154, colorStateList, c0907.f3211);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10027(drawable, mode);
            return;
        }
        C0907 c0907 = this.f3153;
        if (c0907.f3211 != mode) {
            c0907.f3211 = mode;
            this.f3154 = m3454(this.f3154, c0907.f3210, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    Object m3452(String str) {
        return this.f3153.f3209.f3207.get(str);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m3453(boolean z) {
        this.f3157 = z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    PorterDuffColorFilter m3454(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ˊ, reason: contains not printable characters */
    private static class C0908 extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Drawable.ConstantState f3220;

        public C0908(Drawable.ConstantState constantState) {
            this.f3220 = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f3220.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3220.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C0899 c0899 = new C0899();
            c0899.f3151 = C0909.m3485(this.f3220.newDrawable());
            return c0899;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C0899 c0899 = new C0899();
            c0899.f3151 = C0909.m3485(this.f3220.newDrawable(resources));
            return c0899;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C0899 c0899 = new C0899();
            c0899.f3151 = C0909.m3485(this.f3220.newDrawable(resources, theme));
            return c0899;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3155 = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ˆ, reason: contains not printable characters */
    private static abstract class AbstractC0905 extends AbstractC0904 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected C4423.C4425[] f3187;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        String f3188;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f3189;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f3190;

        public AbstractC0905() {
            super();
            this.f3187 = null;
            this.f3189 = 0;
        }

        public C4423.C4425[] getPathData() {
            return this.f3187;
        }

        public String getPathName() {
            return this.f3188;
        }

        public void setPathData(C4423.C4425[] c4425Arr) {
            if (C4423.m9895(this.f3187, c4425Arr)) {
                C4423.m9903(this.f3187, c4425Arr);
            } else {
                this.f3187 = C4423.m9899(c4425Arr);
            }
        }

        /* JADX INFO: renamed from: ʽ */
        public boolean mo3456() {
            return false;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void m3467(Path path) {
            path.reset();
            C4423.C4425[] c4425Arr = this.f3187;
            if (c4425Arr != null) {
                C4423.C4425.m9907(c4425Arr, path);
            }
        }

        public AbstractC0905(AbstractC0905 abstractC0905) {
            super();
            this.f3187 = null;
            this.f3189 = 0;
            this.f3188 = abstractC0905.f3188;
            this.f3190 = abstractC0905.f3190;
            this.f3187 = C4423.m9899(abstractC0905.f3187);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10018(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0907 c0907 = this.f3153;
        c0907.f3209 = new C0906();
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3122);
        m3451(typedArrayM9859, xmlPullParser, theme);
        typedArrayM9859.recycle();
        c0907.f3208 = getChangingConfigurations();
        c0907.f3218 = true;
        m3448(resources, xmlPullParser, attributeSet, theme);
        this.f3154 = m3454(this.f3154, c0907.f3210, c0907.f3211);
    }

    C0899(C0907 c0907) {
        this.f3157 = true;
        this.f3159 = new float[9];
        this.f3160 = new Matrix();
        this.f3161 = new Rect();
        this.f3153 = c0907;
        this.f3154 = m3454(this.f3154, c0907.f3210, c0907.f3211);
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ʽ, reason: contains not printable characters */
    private static class C0902 extends AbstractC0905 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private int[] f3162;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        C4395 f3163;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        float f3164;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        C4395 f3165;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        float f3166;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        float f3167;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        float f3168;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        float f3169;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        float f3170;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        Paint.Cap f3171;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        Paint.Join f3172;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        float f3173;

        C0902() {
            this.f3164 = 0.0f;
            this.f3166 = 1.0f;
            this.f3167 = 1.0f;
            this.f3168 = 0.0f;
            this.f3169 = 1.0f;
            this.f3170 = 0.0f;
            this.f3171 = Paint.Cap.BUTT;
            this.f3172 = Paint.Join.MITER;
            this.f3173 = 4.0f;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private Paint.Cap m3458(int i, Paint.Cap cap) {
            return i != 0 ? i != 1 ? i != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private Paint.Join m3459(int i, Paint.Join join) {
            return i != 0 ? i != 1 ? i != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private void m3460(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f3162 = null;
            if (C4413.m9858(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f3188 = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f3187 = C4423.m9897(string2);
                }
                this.f3165 = C4413.m9853(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f3167 = C4413.m9854(typedArray, xmlPullParser, "fillAlpha", 12, this.f3167);
                this.f3171 = m3458(C4413.m9855(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f3171);
                this.f3172 = m3459(C4413.m9855(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f3172);
                this.f3173 = C4413.m9854(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f3173);
                this.f3163 = C4413.m9853(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f3166 = C4413.m9854(typedArray, xmlPullParser, "strokeAlpha", 11, this.f3166);
                this.f3164 = C4413.m9854(typedArray, xmlPullParser, "strokeWidth", 4, this.f3164);
                this.f3169 = C4413.m9854(typedArray, xmlPullParser, "trimPathEnd", 6, this.f3169);
                this.f3170 = C4413.m9854(typedArray, xmlPullParser, "trimPathOffset", 7, this.f3170);
                this.f3168 = C4413.m9854(typedArray, xmlPullParser, "trimPathStart", 5, this.f3168);
                this.f3189 = C4413.m9855(typedArray, xmlPullParser, "fillType", 13, this.f3189);
            }
        }

        float getFillAlpha() {
            return this.f3167;
        }

        int getFillColor() {
            return this.f3165.m9801();
        }

        float getStrokeAlpha() {
            return this.f3166;
        }

        int getStrokeColor() {
            return this.f3163.m9801();
        }

        float getStrokeWidth() {
            return this.f3164;
        }

        float getTrimPathEnd() {
            return this.f3169;
        }

        float getTrimPathOffset() {
            return this.f3170;
        }

        float getTrimPathStart() {
            return this.f3168;
        }

        void setFillAlpha(float f) {
            this.f3167 = f;
        }

        void setFillColor(int i) {
            this.f3165.m9806(i);
        }

        void setStrokeAlpha(float f) {
            this.f3166 = f;
        }

        void setStrokeColor(int i) {
            this.f3163.m9806(i);
        }

        void setStrokeWidth(float f) {
            this.f3164 = f;
        }

        void setTrimPathEnd(float f) {
            this.f3169 = f;
        }

        void setTrimPathOffset(float f) {
            this.f3170 = f;
        }

        void setTrimPathStart(float f) {
            this.f3168 = f;
        }

        @Override // androidx.vectordrawable.graphics.drawable.C0899.AbstractC0904
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean mo3461() {
            return this.f3165.m9804() || this.f3163.m9804();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C0899.AbstractC0904
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean mo3462(int[] iArr) {
            return this.f3163.m9805(iArr) | this.f3165.m9805(iArr);
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void m3463(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3124);
            m3460(typedArrayM9859, xmlPullParser, theme);
            typedArrayM9859.recycle();
        }

        C0902(C0902 c0902) {
            super(c0902);
            this.f3164 = 0.0f;
            this.f3166 = 1.0f;
            this.f3167 = 1.0f;
            this.f3168 = 0.0f;
            this.f3169 = 1.0f;
            this.f3170 = 0.0f;
            this.f3171 = Paint.Cap.BUTT;
            this.f3172 = Paint.Join.MITER;
            this.f3173 = 4.0f;
            this.f3162 = c0902.f3162;
            this.f3163 = c0902.f3163;
            this.f3164 = c0902.f3164;
            this.f3166 = c0902.f3166;
            this.f3165 = c0902.f3165;
            this.f3189 = c0902.f3189;
            this.f3167 = c0902.f3167;
            this.f3168 = c0902.f3168;
            this.f3169 = c0902.f3169;
            this.f3170 = c0902.f3170;
            this.f3171 = c0902.f3171;
            this.f3172 = c0902.f3172;
            this.f3173 = c0902.f3173;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ˈ, reason: contains not printable characters */
    private static class C0906 {

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private static final Matrix f3191 = new Matrix();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Path f3192;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final Path f3193;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final Matrix f3194;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        Paint f3195;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        Paint f3196;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private PathMeasure f3197;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private int f3198;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final C0903 f3199;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        float f3200;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        float f3201;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        float f3202;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        float f3203;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        int f3204;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        String f3205;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        Boolean f3206;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        final C4129<String, Object> f3207;

        public C0906() {
            this.f3194 = new Matrix();
            this.f3200 = 0.0f;
            this.f3201 = 0.0f;
            this.f3202 = 0.0f;
            this.f3203 = 0.0f;
            this.f3204 = 255;
            this.f3205 = null;
            this.f3206 = null;
            this.f3207 = new C4129<>();
            this.f3199 = new C0903();
            this.f3192 = new Path();
            this.f3193 = new Path();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private static float m3468(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private void m3469(C0903 c0903, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            c0903.f3174.set(matrix);
            c0903.f3174.preConcat(c0903.f3183);
            canvas.save();
            for (int i3 = 0; i3 < c0903.f3175.size(); i3++) {
                AbstractC0904 abstractC0904 = c0903.f3175.get(i3);
                if (abstractC0904 instanceof C0903) {
                    m3469((C0903) abstractC0904, c0903.f3174, canvas, i, i2, colorFilter);
                } else if (abstractC0904 instanceof AbstractC0905) {
                    m3470(c0903, (AbstractC0905) abstractC0904, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private void m3470(C0903 c0903, AbstractC0905 abstractC0905, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f3202;
            float f2 = i2 / this.f3203;
            float fMin = Math.min(f, f2);
            Matrix matrix = c0903.f3174;
            this.f3194.set(matrix);
            this.f3194.postScale(f, f2);
            float fM3471 = m3471(matrix);
            if (fM3471 == 0.0f) {
                return;
            }
            abstractC0905.m3467(this.f3192);
            Path path = this.f3192;
            this.f3193.reset();
            if (abstractC0905.mo3456()) {
                this.f3193.setFillType(abstractC0905.f3189 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f3193.addPath(path, this.f3194);
                canvas.clipPath(this.f3193);
                return;
            }
            C0902 c0902 = (C0902) abstractC0905;
            float f3 = c0902.f3168;
            if (f3 != 0.0f || c0902.f3169 != 1.0f) {
                float f4 = c0902.f3170;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (c0902.f3169 + f4) % 1.0f;
                if (this.f3197 == null) {
                    this.f3197 = new PathMeasure();
                }
                this.f3197.setPath(this.f3192, false);
                float length = this.f3197.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.f3197.getSegment(f7, length, path, true);
                    this.f3197.getSegment(0.0f, f8, path, true);
                } else {
                    this.f3197.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f3193.addPath(path, this.f3194);
            if (c0902.f3165.m9807()) {
                C4395 c4395 = c0902.f3165;
                if (this.f3196 == null) {
                    Paint paint = new Paint(1);
                    this.f3196 = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f3196;
                if (c4395.m9803()) {
                    Shader shaderM9802 = c4395.m9802();
                    shaderM9802.setLocalMatrix(this.f3194);
                    paint2.setShader(shaderM9802);
                    paint2.setAlpha(Math.round(c0902.f3167 * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C0899.m3445(c4395.m9801(), c0902.f3167));
                }
                paint2.setColorFilter(colorFilter);
                this.f3193.setFillType(c0902.f3189 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f3193, paint2);
            }
            if (c0902.f3163.m9807()) {
                C4395 c43952 = c0902.f3163;
                if (this.f3195 == null) {
                    Paint paint3 = new Paint(1);
                    this.f3195 = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f3195;
                Paint.Join join = c0902.f3172;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = c0902.f3171;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(c0902.f3173);
                if (c43952.m9803()) {
                    Shader shaderM98022 = c43952.m9802();
                    shaderM98022.setLocalMatrix(this.f3194);
                    paint4.setShader(shaderM98022);
                    paint4.setAlpha(Math.round(c0902.f3166 * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(C0899.m3445(c43952.m9801(), c0902.f3166));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(c0902.f3164 * fMin * fM3471);
                canvas.drawPath(this.f3193, paint4);
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private float m3471(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM3468 = m3468(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM3468) / fMax;
            }
            return 0.0f;
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f3204;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.f3204 = i;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m3472(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m3469(this.f3199, f3191, canvas, i, i2, colorFilter);
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public boolean m3473() {
            if (this.f3206 == null) {
                this.f3206 = Boolean.valueOf(this.f3199.mo3461());
            }
            return this.f3206.booleanValue();
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public boolean m3474(int[] iArr) {
            return this.f3199.mo3462(iArr);
        }

        public C0906(C0906 c0906) {
            this.f3194 = new Matrix();
            this.f3200 = 0.0f;
            this.f3201 = 0.0f;
            this.f3202 = 0.0f;
            this.f3203 = 0.0f;
            this.f3204 = 255;
            this.f3205 = null;
            this.f3206 = null;
            C4129<String, Object> c4129 = new C4129<>();
            this.f3207 = c4129;
            this.f3199 = new C0903(c0906.f3199, c4129);
            this.f3192 = new Path(c0906.f3192);
            this.f3193 = new Path(c0906.f3193);
            this.f3200 = c0906.f3200;
            this.f3201 = c0906.f3201;
            this.f3202 = c0906.f3202;
            this.f3203 = c0906.f3203;
            this.f3198 = c0906.f3198;
            this.f3204 = c0906.f3204;
            this.f3205 = c0906.f3205;
            String str = c0906.f3205;
            if (str != null) {
                c4129.put(str, this);
            }
            this.f3206 = c0906.f3206;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.י$ʾ, reason: contains not printable characters */
    private static class C0903 extends AbstractC0904 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Matrix f3174;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final ArrayList<AbstractC0904> f3175;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        float f3176;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private float f3177;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private float f3178;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private float f3179;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private float f3180;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private float f3181;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private float f3182;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final Matrix f3183;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        int f3184;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private int[] f3185;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private String f3186;

        public C0903(C0903 c0903, C4129<String, Object> c4129) {
            AbstractC0905 c0901;
            super();
            this.f3174 = new Matrix();
            this.f3175 = new ArrayList<>();
            this.f3176 = 0.0f;
            this.f3177 = 0.0f;
            this.f3178 = 0.0f;
            this.f3179 = 1.0f;
            this.f3180 = 1.0f;
            this.f3181 = 0.0f;
            this.f3182 = 0.0f;
            Matrix matrix = new Matrix();
            this.f3183 = matrix;
            this.f3186 = null;
            this.f3176 = c0903.f3176;
            this.f3177 = c0903.f3177;
            this.f3178 = c0903.f3178;
            this.f3179 = c0903.f3179;
            this.f3180 = c0903.f3180;
            this.f3181 = c0903.f3181;
            this.f3182 = c0903.f3182;
            this.f3185 = c0903.f3185;
            String str = c0903.f3186;
            this.f3186 = str;
            this.f3184 = c0903.f3184;
            if (str != null) {
                c4129.put(str, this);
            }
            matrix.set(c0903.f3183);
            ArrayList<AbstractC0904> arrayList = c0903.f3175;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC0904 abstractC0904 = arrayList.get(i);
                if (abstractC0904 instanceof C0903) {
                    this.f3175.add(new C0903((C0903) abstractC0904, c4129));
                } else {
                    if (abstractC0904 instanceof C0902) {
                        c0901 = new C0902((C0902) abstractC0904);
                    } else {
                        if (!(abstractC0904 instanceof C0901)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        c0901 = new C0901((C0901) abstractC0904);
                    }
                    this.f3175.add(c0901);
                    String str2 = c0901.f3188;
                    if (str2 != null) {
                        c4129.put(str2, c0901);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private void m3464() {
            this.f3183.reset();
            this.f3183.postTranslate(-this.f3177, -this.f3178);
            this.f3183.postScale(this.f3179, this.f3180);
            this.f3183.postRotate(this.f3176, 0.0f, 0.0f);
            this.f3183.postTranslate(this.f3181 + this.f3177, this.f3182 + this.f3178);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private void m3465(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f3185 = null;
            this.f3176 = C4413.m9854(typedArray, xmlPullParser, "rotation", 5, this.f3176);
            this.f3177 = typedArray.getFloat(1, this.f3177);
            this.f3178 = typedArray.getFloat(2, this.f3178);
            this.f3179 = C4413.m9854(typedArray, xmlPullParser, "scaleX", 3, this.f3179);
            this.f3180 = C4413.m9854(typedArray, xmlPullParser, "scaleY", 4, this.f3180);
            this.f3181 = C4413.m9854(typedArray, xmlPullParser, "translateX", 6, this.f3181);
            this.f3182 = C4413.m9854(typedArray, xmlPullParser, "translateY", 7, this.f3182);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f3186 = string;
            }
            m3464();
        }

        public String getGroupName() {
            return this.f3186;
        }

        public Matrix getLocalMatrix() {
            return this.f3183;
        }

        public float getPivotX() {
            return this.f3177;
        }

        public float getPivotY() {
            return this.f3178;
        }

        public float getRotation() {
            return this.f3176;
        }

        public float getScaleX() {
            return this.f3179;
        }

        public float getScaleY() {
            return this.f3180;
        }

        public float getTranslateX() {
            return this.f3181;
        }

        public float getTranslateY() {
            return this.f3182;
        }

        public void setPivotX(float f) {
            if (f != this.f3177) {
                this.f3177 = f;
                m3464();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f3178) {
                this.f3178 = f;
                m3464();
            }
        }

        public void setRotation(float f) {
            if (f != this.f3176) {
                this.f3176 = f;
                m3464();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f3179) {
                this.f3179 = f;
                m3464();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f3180) {
                this.f3180 = f;
                m3464();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f3181) {
                this.f3181 = f;
                m3464();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f3182) {
                this.f3182 = f;
                m3464();
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.C0899.AbstractC0904
        /* JADX INFO: renamed from: ʻ */
        public boolean mo3461() {
            for (int i = 0; i < this.f3175.size(); i++) {
                if (this.f3175.get(i).mo3461()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.C0899.AbstractC0904
        /* JADX INFO: renamed from: ʼ */
        public boolean mo3462(int[] iArr) {
            boolean zMo3462 = false;
            for (int i = 0; i < this.f3175.size(); i++) {
                zMo3462 |= this.f3175.get(i).mo3462(iArr);
            }
            return zMo3462;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m3466(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3123);
            m3465(typedArrayM9859, xmlPullParser);
            typedArrayM9859.recycle();
        }

        public C0903() {
            super();
            this.f3174 = new Matrix();
            this.f3175 = new ArrayList<>();
            this.f3176 = 0.0f;
            this.f3177 = 0.0f;
            this.f3178 = 0.0f;
            this.f3179 = 1.0f;
            this.f3180 = 1.0f;
            this.f3181 = 0.0f;
            this.f3182 = 0.0f;
            this.f3183 = new Matrix();
            this.f3186 = null;
        }
    }
}
