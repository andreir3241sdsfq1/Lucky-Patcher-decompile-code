package p071;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: renamed from: ʽᵎ.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2888 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C2892[] f8912 = new C2892[4];

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Matrix[] f8913 = new Matrix[4];

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Matrix[] f8914 = new Matrix[4];

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final PointF f8915 = new PointF();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final Path f8916 = new Path();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final Path f8917 = new Path();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final C2892 f8918 = new C2892();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final float[] f8919 = new float[2];

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final float[] f8920 = new float[2];

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Path f8921 = new Path();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final Path f8922 = new Path();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f8923 = true;

    /* JADX INFO: renamed from: ʽᵎ.ᵎ$ʻ, reason: contains not printable characters */
    private static class C2889 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final C2888 f8924 = new C2888();
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵎ$ʼ, reason: contains not printable characters */
    public interface InterfaceC2890 {
        /* JADX INFO: renamed from: ʻ */
        void mo7687(C2892 c2892, Matrix matrix, int i);

        /* JADX INFO: renamed from: ʼ */
        void mo7688(C2892 c2892, Matrix matrix, int i);
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵎ$ʽ, reason: contains not printable characters */
    static final class C2891 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final C2879 f8925;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final Path f8926;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public final RectF f8927;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public final InterfaceC2890 f8928;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public final float f8929;

        C2891(C2879 c2879, float f, RectF rectF, InterfaceC2890 interfaceC2890, Path path) {
            this.f8928 = interfaceC2890;
            this.f8925 = c2879;
            this.f8929 = f;
            this.f8927 = rectF;
            this.f8926 = path;
        }
    }

    public C2888() {
        for (int i = 0; i < 4; i++) {
            this.f8912[i] = new C2892();
            this.f8913[i] = new Matrix();
            this.f8914[i] = new Matrix();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private float m7758(int i) {
        return (i + 1) * 90;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m7759(C2891 c2891, int i) {
        this.f8919[0] = this.f8912[i].m7788();
        this.f8919[1] = this.f8912[i].m7789();
        this.f8913[i].mapPoints(this.f8919);
        if (i == 0) {
            Path path = c2891.f8926;
            float[] fArr = this.f8919;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = c2891.f8926;
            float[] fArr2 = this.f8919;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f8912[i].m7783(this.f8913[i], c2891.f8926);
        InterfaceC2890 interfaceC2890 = c2891.f8928;
        if (interfaceC2890 != null) {
            interfaceC2890.mo7687(this.f8912[i], this.f8913[i], i);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m7760(C2891 c2891, int i) {
        int i2 = (i + 1) % 4;
        this.f8919[0] = this.f8912[i].m7786();
        this.f8919[1] = this.f8912[i].m7787();
        this.f8913[i].mapPoints(this.f8919);
        this.f8920[0] = this.f8912[i2].m7788();
        this.f8920[1] = this.f8912[i2].m7789();
        this.f8913[i2].mapPoints(this.f8920);
        float f = this.f8919[0];
        float[] fArr = this.f8920;
        float fMax = Math.max(((float) Math.hypot(f - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fM7764 = m7764(c2891.f8927, i);
        this.f8918.m7791(0.0f, 0.0f);
        C2869 c2869M7765 = m7765(i, c2891.f8925);
        c2869M7765.mo3758(fMax, fM7764, c2891.f8929, this.f8918);
        this.f8921.reset();
        this.f8918.m7783(this.f8914[i], this.f8921);
        if (this.f8923 && Build.VERSION.SDK_INT >= 19 && (c2869M7765.m7625() || m7767(this.f8921, i) || m7767(this.f8921, i2))) {
            Path path = this.f8921;
            path.op(path, this.f8917, Path.Op.DIFFERENCE);
            this.f8919[0] = this.f8918.m7788();
            this.f8919[1] = this.f8918.m7789();
            this.f8914[i].mapPoints(this.f8919);
            Path path2 = this.f8916;
            float[] fArr2 = this.f8919;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f8918.m7783(this.f8914[i], this.f8916);
        } else {
            this.f8918.m7783(this.f8914[i], c2891.f8926);
        }
        InterfaceC2890 interfaceC2890 = c2891.f8928;
        if (interfaceC2890 != null) {
            interfaceC2890.mo7688(this.f8918, this.f8914[i], i);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m7761(int i, RectF rectF, PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private InterfaceC2866 m7762(int i, C2879 c2879) {
        return i != 1 ? i != 2 ? i != 3 ? c2879.m7715() : c2879.m7713() : c2879.m7706() : c2879.m7708();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C2867 m7763(int i, C2879 c2879) {
        return i != 1 ? i != 2 ? i != 3 ? c2879.m7714() : c2879.m7712() : c2879.m7705() : c2879.m7707();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private float m7764(RectF rectF, int i) {
        float[] fArr = this.f8919;
        C2892 c2892 = this.f8912[i];
        fArr[0] = c2892.f8932;
        fArr[1] = c2892.f8933;
        this.f8913[i].mapPoints(fArr);
        return (i == 1 || i == 3) ? Math.abs(rectF.centerX() - this.f8919[0]) : Math.abs(rectF.centerY() - this.f8919[1]);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private C2869 m7765(int i, C2879 c2879) {
        return i != 1 ? i != 2 ? i != 3 ? c2879.m7710() : c2879.m7711() : c2879.m7709() : c2879.m7704();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static C2888 m7766() {
        return C2889.f8924;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean m7767(Path path, int i) {
        this.f8922.reset();
        this.f8912[i].m7783(this.f8913[i], this.f8922);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f8922.computeBounds(rectF, true);
        path.op(this.f8922, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m7768(C2891 c2891, int i) {
        m7763(i, c2891.f8925).m7624(this.f8912[i], 90.0f, c2891.f8929, c2891.f8927, m7762(i, c2891.f8925));
        float fM7758 = m7758(i);
        this.f8913[i].reset();
        m7761(i, c2891.f8927, this.f8915);
        Matrix matrix = this.f8913[i];
        PointF pointF = this.f8915;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f8913[i].preRotate(fM7758);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m7769(int i) {
        this.f8919[0] = this.f8912[i].m7786();
        this.f8919[1] = this.f8912[i].m7787();
        this.f8913[i].mapPoints(this.f8919);
        float fM7758 = m7758(i);
        this.f8914[i].reset();
        Matrix matrix = this.f8914[i];
        float[] fArr = this.f8919;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f8914[i].preRotate(fM7758);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m7770(C2879 c2879, float f, RectF rectF, Path path) {
        m7771(c2879, f, rectF, null, path);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m7771(C2879 c2879, float f, RectF rectF, InterfaceC2890 interfaceC2890, Path path) {
        path.rewind();
        this.f8916.rewind();
        this.f8917.rewind();
        this.f8917.addRect(rectF, Path.Direction.CW);
        C2891 c2891 = new C2891(c2879, f, rectF, interfaceC2890, path);
        for (int i = 0; i < 4; i++) {
            m7768(c2891, i);
            m7769(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            m7759(c2891, i2);
            m7760(c2891, i2);
        }
        path.close();
        this.f8916.close();
        if (Build.VERSION.SDK_INT < 19 || this.f8916.isEmpty()) {
            return;
        }
        path.op(this.f8916, Path.Op.UNION);
    }
}
