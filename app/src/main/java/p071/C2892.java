package p071;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p070.C2862;

/* JADX INFO: renamed from: ʽᵎ.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2892 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    @Deprecated
    public float f8930;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    @Deprecated
    public float f8931;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    @Deprecated
    public float f8932;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    @Deprecated
    public float f8933;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    @Deprecated
    public float f8934;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    @Deprecated
    public float f8935;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final List<AbstractC2898> f8936 = new ArrayList();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final List<AbstractC2899> f8937 = new ArrayList();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f8938;

    /* JADX INFO: renamed from: ʽᵎ.ᵔ$ʻ, reason: contains not printable characters */
    class C2893 extends AbstractC2899 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ List f8939;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Matrix f8940;

        C2893(List list, Matrix matrix) {
            this.f8939 = list;
            this.f8940 = matrix;
        }

        @Override // p071.C2892.AbstractC2899
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo7793(Matrix matrix, C2862 c2862, int i, Canvas canvas) {
            Iterator it = this.f8939.iterator();
            while (it.hasNext()) {
                ((AbstractC2899) it.next()).mo7793(this.f8940, c2862, i, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵔ$ʼ, reason: contains not printable characters */
    static class C2894 extends AbstractC2899 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final C2896 f8942;

        public C2894(C2896 c2896) {
            this.f8942 = c2896;
        }

        @Override // p071.C2892.AbstractC2899
        /* JADX INFO: renamed from: ʻ */
        public void mo7793(Matrix matrix, C2862 c2862, int i, Canvas canvas) {
            c2862.m7618(canvas, matrix, new RectF(this.f8942.m7804(), this.f8942.m7808(), this.f8942.m7805(), this.f8942.m7803()), i, this.f8942.m7806(), this.f8942.m7807());
        }
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵔ$ʽ, reason: contains not printable characters */
    static class C2895 extends AbstractC2899 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final C2897 f8943;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final float f8944;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final float f8945;

        public C2895(C2897 c2897, float f, float f2) {
            this.f8943 = c2897;
            this.f8944 = f;
            this.f8945 = f2;
        }

        @Override // p071.C2892.AbstractC2899
        /* JADX INFO: renamed from: ʻ */
        public void mo7793(Matrix matrix, C2862 c2862, int i, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f8943.f8954 - this.f8945, this.f8943.f8953 - this.f8944), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f8944, this.f8945);
            matrix2.preRotate(m7794());
            c2862.m7619(canvas, matrix2, rectF, i);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        float m7794() {
            return (float) Math.toDegrees(Math.atan((this.f8943.f8954 - this.f8945) / (this.f8943.f8953 - this.f8944)));
        }
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵔ$ʾ, reason: contains not printable characters */
    public static class C2896 extends AbstractC2898 {

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private static final RectF f8946 = new RectF();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        @Deprecated
        public float f8947;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        @Deprecated
        public float f8948;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        @Deprecated
        public float f8949;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        @Deprecated
        public float f8950;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        @Deprecated
        public float f8951;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        @Deprecated
        public float f8952;

        public C2896(float f, float f2, float f3, float f4) {
            m7810(f);
            m7814(f2);
            m7811(f3);
            m7809(f4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public float m7803() {
            return this.f8950;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public float m7804() {
            return this.f8947;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public float m7805() {
            return this.f8949;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public float m7806() {
            return this.f8951;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public float m7807() {
            return this.f8952;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public float m7808() {
            return this.f8948;
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        private void m7809(float f) {
            this.f8950 = f;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private void m7810(float f) {
            this.f8947 = f;
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        private void m7811(float f) {
            this.f8949 = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public void m7812(float f) {
            this.f8951 = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public void m7813(float f) {
            this.f8952 = f;
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        private void m7814(float f) {
            this.f8948 = f;
        }

        @Override // p071.C2892.AbstractC2898
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo7815(Matrix matrix, Path path) {
            Matrix matrix2 = this.f8955;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f8946;
            rectF.set(m7804(), m7808(), m7805(), m7803());
            path.arcTo(rectF, m7806(), m7807(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵔ$ʿ, reason: contains not printable characters */
    public static class C2897 extends AbstractC2898 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private float f8953;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private float f8954;

        @Override // p071.C2892.AbstractC2898
        /* JADX INFO: renamed from: ʻ */
        public void mo7815(Matrix matrix, Path path) {
            Matrix matrix2 = this.f8955;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f8953, this.f8954);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵔ$ˆ, reason: contains not printable characters */
    public static abstract class AbstractC2898 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected final Matrix f8955 = new Matrix();

        /* JADX INFO: renamed from: ʻ */
        public abstract void mo7815(Matrix matrix, Path path);
    }

    /* JADX INFO: renamed from: ʽᵎ.ᵔ$ˈ, reason: contains not printable characters */
    static abstract class AbstractC2899 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final Matrix f8956 = new Matrix();

        AbstractC2899() {
        }

        /* JADX INFO: renamed from: ʻ */
        public abstract void mo7793(Matrix matrix, C2862 c2862, int i, Canvas canvas);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final void m7820(C2862 c2862, int i, Canvas canvas) {
            mo7793(f8956, c2862, i, canvas);
        }
    }

    public C2892() {
        m7791(0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m7772(float f) {
        if (m7774() == f) {
            return;
        }
        float fM7774 = ((f - m7774()) + 360.0f) % 360.0f;
        if (fM7774 > 180.0f) {
            return;
        }
        C2896 c2896 = new C2896(m7786(), m7787(), m7786(), m7787());
        c2896.m7812(m7774());
        c2896.m7813(fM7774);
        this.f8937.add(new C2894(c2896));
        m7776(f);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m7773(AbstractC2899 abstractC2899, float f, float f2) {
        m7772(f);
        this.f8937.add(abstractC2899);
        m7776(f2);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private float m7774() {
        return this.f8934;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private float m7775() {
        return this.f8935;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m7776(float f) {
        this.f8934 = f;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m7777(float f) {
        this.f8935 = f;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m7778(float f) {
        this.f8932 = f;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private void m7779(float f) {
        this.f8933 = f;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private void m7780(float f) {
        this.f8930 = f;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private void m7781(float f) {
        this.f8931 = f;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m7782(float f, float f2, float f3, float f4, float f5, float f6) {
        C2896 c2896 = new C2896(f, f2, f3, f4);
        c2896.m7812(f5);
        c2896.m7813(f6);
        this.f8936.add(c2896);
        C2894 c2894 = new C2894(c2896);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        m7773(c2894, f5, z ? (180.0f + f7) % 360.0f : f7);
        double d = f7;
        m7778(((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))));
        m7779(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m7783(Matrix matrix, Path path) {
        int size = this.f8936.size();
        for (int i = 0; i < size; i++) {
            this.f8936.get(i).mo7815(matrix, path);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean m7784() {
        return this.f8938;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    AbstractC2899 m7785(Matrix matrix) {
        m7772(m7775());
        return new C2893(new ArrayList(this.f8937), new Matrix(matrix));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    float m7786() {
        return this.f8932;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    float m7787() {
        return this.f8933;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    float m7788() {
        return this.f8930;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    float m7789() {
        return this.f8931;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m7790(float f, float f2) {
        C2897 c2897 = new C2897();
        c2897.f8953 = f;
        c2897.f8954 = f2;
        this.f8936.add(c2897);
        C2895 c2895 = new C2895(c2897, m7786(), m7787());
        m7773(c2895, c2895.m7794() + 270.0f, c2895.m7794() + 270.0f);
        m7778(f);
        m7779(f2);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m7791(float f, float f2) {
        m7792(f, f2, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m7792(float f, float f2, float f3, float f4) {
        m7780(f);
        m7781(f2);
        m7778(f);
        m7779(f2);
        m7776(f3);
        m7777((f3 + f4) % 360.0f);
        this.f8936.clear();
        this.f8937.clear();
        this.f8938 = false;
    }
}
