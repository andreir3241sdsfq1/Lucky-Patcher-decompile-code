package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;
import p135.C4413;
import p137.C4423;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class InterpolatorC0897 implements Interpolator {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private float[] f3149;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private float[] f3150;

    public InterpolatorC0897(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m3441(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        m3442(path);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m3442(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int iMin = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (iMin <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.f3149 = new float[iMin];
        this.f3150 = new float[iMin];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < iMin; i2++) {
            pathMeasure.getPosTan((i2 * length) / (iMin - 1), fArr, null);
            this.f3149[i2] = fArr[0];
            this.f3150[i2] = fArr[1];
        }
        if (Math.abs(this.f3149[0]) <= 1.0E-5d && Math.abs(this.f3150[0]) <= 1.0E-5d) {
            int i3 = iMin - 1;
            if (Math.abs(this.f3149[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f3150[i3] - 1.0f) <= 1.0E-5d) {
                float f = 0.0f;
                int i4 = 0;
                while (i < iMin) {
                    float[] fArr2 = this.f3149;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("The Path must start at (0,0) and end at (1,1) start: ");
        sb.append(this.f3149[0]);
        sb.append(",");
        sb.append(this.f3150[0]);
        sb.append(" end:");
        int i6 = iMin - 1;
        sb.append(this.f3149[i6]);
        sb.append(",");
        sb.append(this.f3150[i6]);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m3443(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        m3442(path);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m3444(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (C4413.m9858(xmlPullParser, "pathData")) {
            String strM9857 = C4413.m9857(typedArray, xmlPullParser, "pathData", 4);
            Path pathM9898 = C4423.m9898(strM9857);
            if (pathM9898 != null) {
                m3442(pathM9898);
                return;
            }
            throw new InflateException("The path is null, which is created from " + strM9857);
        }
        if (!C4413.m9858(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        }
        if (!C4413.m9858(xmlPullParser, "controlY1")) {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
        float fM9854 = C4413.m9854(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
        float fM98542 = C4413.m9854(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
        boolean zM9858 = C4413.m9858(xmlPullParser, "controlX2");
        if (zM9858 != C4413.m9858(xmlPullParser, "controlY2")) {
            throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
        }
        if (zM9858) {
            m3441(fM9854, fM98542, C4413.m9854(typedArray, xmlPullParser, "controlX2", 2, 0.0f), C4413.m9854(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
        } else {
            m3443(fM9854, fM98542);
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.f3149.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f3149[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f3149;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.f3150[i];
        }
        float f5 = (f - f3) / f4;
        float[] fArr2 = this.f3150;
        float f6 = fArr2[i];
        return f6 + (f5 * (fArr2[length] - f6));
    }

    public InterpolatorC0897(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3133);
        m3444(typedArrayM9859, xmlPullParser);
        typedArrayM9859.recycle();
    }
}
