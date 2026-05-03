package p070;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p137.C4416;

/* JADX INFO: renamed from: ʽᴵ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2862 {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final int[] f8820 = new int[3];

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final float[] f8821 = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final int[] f8822 = new int[4];

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final float[] f8823 = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Paint f8824;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Paint f8825;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Paint f8826;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f8827;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f8828;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f8829;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final Path f8830;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private Paint f8831;

    public C2862() {
        this(-16777216);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m7618(Canvas canvas, Matrix matrix, RectF rectF, int i, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.f8830;
        if (z) {
            int[] iArr = f8822;
            iArr[0] = 0;
            iArr[1] = this.f8829;
            iArr[2] = this.f8828;
            iArr[3] = this.f8827;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            int[] iArr2 = f8822;
            iArr2[0] = 0;
            iArr2[1] = this.f8827;
            iArr2[2] = this.f8828;
            iArr2[3] = this.f8829;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = f8823;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        this.f8825.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f8822, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f8831);
        }
        canvas.drawArc(rectF, f, f2, true, this.f8825);
        canvas.restore();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m7619(Canvas canvas, Matrix matrix, RectF rectF, int i) {
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = f8820;
        iArr[0] = this.f8829;
        iArr[1] = this.f8828;
        iArr[2] = this.f8827;
        Paint paint = this.f8826;
        float f = rectF.left;
        paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, f8821, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f8826);
        canvas.restore();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Paint m7620() {
        return this.f8824;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m7621(int i) {
        this.f8827 = C4416.m9883(i, 68);
        this.f8828 = C4416.m9883(i, 20);
        this.f8829 = C4416.m9883(i, 0);
        this.f8824.setColor(this.f8827);
    }

    public C2862(int i) {
        this.f8830 = new Path();
        this.f8831 = new Paint();
        this.f8824 = new Paint();
        m7621(i);
        this.f8831.setColor(0);
        Paint paint = new Paint(4);
        this.f8825 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f8826 = new Paint(paint);
    }
}
