package p130;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: renamed from: ᵎᵎ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4316<T> extends Property<T, Float> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Property<T, PointF> f11807;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final PathMeasure f11808;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final float f11809;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final float[] f11810;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final PointF f11811;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float f11812;

    C4316(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f11810 = new float[2];
        this.f11811 = new PointF();
        this.f11807 = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f11808 = pathMeasure;
        this.f11809 = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Float get(T t) {
        return Float.valueOf(this.f11812);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void set(T t, Float f) {
        this.f11812 = f.floatValue();
        this.f11808.getPosTan(this.f11809 * f.floatValue(), this.f11810, null);
        PointF pointF = this.f11811;
        float[] fArr = this.f11810;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f11807.set(t, pointF);
    }
}
