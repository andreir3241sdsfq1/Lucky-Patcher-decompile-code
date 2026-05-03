package p058;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import p065.C2846;

/* JADX INFO: renamed from: ʽˆ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2834 {

    /* JADX INFO: renamed from: ʽˆ.ʿ$ʼ, reason: contains not printable characters */
    public static class C2836 implements TypeEvaluator<C2839> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final TypeEvaluator<C2839> f8760 = new C2836();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C2839 f8761 = new C2839();

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2839 evaluate(float f, C2839 c2839, C2839 c28392) {
            this.f8761.m7568(C2846.m7584(c2839.f8764, c28392.f8764, f), C2846.m7584(c2839.f8765, c28392.f8765, f), C2846.m7584(c2839.f8766, c28392.f8766, f));
            return this.f8761;
        }
    }

    /* JADX INFO: renamed from: ʽˆ.ʿ$ʽ, reason: contains not printable characters */
    public static class C2837 extends Property<InterfaceC2834, C2839> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final Property<InterfaceC2834, C2839> f8762 = new C2837("circularReveal");

        private C2837(String str) {
            super(C2839.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2839 get(InterfaceC2834 interfaceC2834) {
            return interfaceC2834.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(InterfaceC2834 interfaceC2834, C2839 c2839) {
            interfaceC2834.setRevealInfo(c2839);
        }
    }

    /* JADX INFO: renamed from: ʽˆ.ʿ$ʾ, reason: contains not printable characters */
    public static class C2838 extends Property<InterfaceC2834, Integer> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final Property<InterfaceC2834, Integer> f8763 = new C2838("circularRevealScrimColor");

        private C2838(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer get(InterfaceC2834 interfaceC2834) {
            return Integer.valueOf(interfaceC2834.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(InterfaceC2834 interfaceC2834, Integer num) {
            interfaceC2834.setCircularRevealScrimColor(num.intValue());
        }
    }

    int getCircularRevealScrimColor();

    C2839 getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(C2839 c2839);

    /* JADX INFO: renamed from: ʻ */
    void mo7561();

    /* JADX INFO: renamed from: ʼ */
    void mo7562();

    /* JADX INFO: renamed from: ʽˆ.ʿ$ʿ, reason: contains not printable characters */
    public static class C2839 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public float f8764;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public float f8765;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public float f8766;

        private C2839() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m7568(float f, float f2, float f3) {
            this.f8764 = f;
            this.f8765 = f2;
            this.f8766 = f3;
        }

        public C2839(float f, float f2, float f3) {
            this.f8764 = f;
            this.f8765 = f2;
            this.f8766 = f3;
        }
    }
}
