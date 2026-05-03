package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.internal.C1159;
import java.util.ArrayList;
import java.util.Iterator;
import p028.C2377;
import p053.C2795;
import p054.C2806;
import p054.C2807;
import p054.C2811;
import p054.C2812;
import p054.C2813;
import p055.C2825;
import p069.C2861;
import p070.InterfaceC2863;
import p071.C2872;
import p071.C2876;
import p071.C2879;
import p071.InterfaceC2900;
import p139.C4470;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1109 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C2879 f3861;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    C2872 f3863;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Drawable f3864;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private ViewTreeObserver.OnPreDrawListener f3865;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    Drawable f3866;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean f3867;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    float f3869;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    float f3870;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    float f3871;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int f3872;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final C1159 f3873;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private C2813 f3874;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private C2813 f3875;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private Animator f3876;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private C2813 f3877;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C2813 f3878;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private float f3879;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f3883;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private ArrayList<Animator.AnimatorListener> f3885;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private ArrayList<Animator.AnimatorListener> f3886;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private ArrayList<InterfaceC1118> f3887;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    final FloatingActionButton f3888;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    final InterfaceC2863 f3889;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    static final TimeInterpolator f3854 = C2806.f8728;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    static final int[] f3856 = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    static final int[] f3855 = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    static final int[] f3860 = {R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    static final int[] f3857 = {R.attr.state_hovered, R.attr.state_enabled};

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    static final int[] f3859 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    static final int[] f3858 = new int[0];

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean f3868 = true;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private float f3881 = 1.0f;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int f3884 = 0;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private final Rect f3890 = new Rect();

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private final RectF f3880 = new RectF();

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private final RectF f3882 = new RectF();

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private final Matrix f3862 = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ʻ, reason: contains not printable characters */
    class C1110 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f3891;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f3892;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC1119 f3893;

        C1110(boolean z, InterfaceC1119 interfaceC1119) {
            this.f3892 = z;
            this.f3893 = interfaceC1119;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3891 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1109.this.f3884 = 0;
            C1109.this.f3876 = null;
            if (this.f3891) {
                return;
            }
            FloatingActionButton floatingActionButton = C1109.this.f3888;
            boolean z = this.f3892;
            floatingActionButton.m4570(z ? 8 : 4, z);
            InterfaceC1119 interfaceC1119 = this.f3893;
            if (interfaceC1119 != null) {
                interfaceC1119.mo4325();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1109.this.f3888.m4570(0, this.f3892);
            C1109.this.f3884 = 1;
            C1109.this.f3876 = animator;
            this.f3891 = false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ʼ, reason: contains not printable characters */
    class C1111 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f3895;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC1119 f3896;

        C1111(boolean z, InterfaceC1119 interfaceC1119) {
            this.f3895 = z;
            this.f3896 = interfaceC1119;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1109.this.f3884 = 0;
            C1109.this.f3876 = null;
            InterfaceC1119 interfaceC1119 = this.f3896;
            if (interfaceC1119 != null) {
                interfaceC1119.mo4324();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1109.this.f3888.m4570(0, this.f3895);
            C1109.this.f3884 = 2;
            C1109.this.f3876 = animator;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ʽ, reason: contains not printable characters */
    class C1112 extends C2812 {
        C1112() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            C1109.this.f3881 = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ʾ, reason: contains not printable characters */
    class C1113 implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        FloatEvaluator f3899 = new FloatEvaluator();

        C1113() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float evaluate(float f, Float f2, Float f3) {
            float fFloatValue = this.f3899.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ʿ, reason: contains not printable characters */
    class ViewTreeObserverOnPreDrawListenerC1114 implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC1114() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C1109.this.m4353();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ˆ, reason: contains not printable characters */
    private class C1115 extends AbstractC1121 {
        C1115() {
            super(C1109.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.AbstractC1121
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected float mo4389() {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ˈ, reason: contains not printable characters */
    private class C1116 extends AbstractC1121 {
        C1116() {
            super(C1109.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.AbstractC1121
        /* JADX INFO: renamed from: ʻ */
        protected float mo4389() {
            C1109 c1109 = C1109.this;
            return c1109.f3869 + c1109.f3870;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ˉ, reason: contains not printable characters */
    private class C1117 extends AbstractC1121 {
        C1117() {
            super(C1109.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.AbstractC1121
        /* JADX INFO: renamed from: ʻ */
        protected float mo4389() {
            C1109 c1109 = C1109.this;
            return c1109.f3869 + c1109.f3871;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ˊ, reason: contains not printable characters */
    interface InterfaceC1118 {
        /* JADX INFO: renamed from: ʻ */
        void mo4329();

        /* JADX INFO: renamed from: ʼ */
        void mo4330();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ˋ, reason: contains not printable characters */
    interface InterfaceC1119 {
        /* JADX INFO: renamed from: ʻ */
        void mo4324();

        /* JADX INFO: renamed from: ʼ */
        void mo4325();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ˎ, reason: contains not printable characters */
    private class C1120 extends AbstractC1121 {
        C1120() {
            super(C1109.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.AbstractC1121
        /* JADX INFO: renamed from: ʻ */
        protected float mo4389() {
            return C1109.this.f3869;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ʻ$ˏ, reason: contains not printable characters */
    private abstract class AbstractC1121 extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f3906;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private float f3907;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private float f3908;

        private AbstractC1121() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1109.this.m4347((int) this.f3908);
            this.f3906 = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f3906) {
                C2872 c2872 = C1109.this.f3863;
                this.f3907 = c2872 == null ? 0.0f : c2872.m7681();
                this.f3908 = mo4389();
                this.f3906 = true;
            }
            C1109 c1109 = C1109.this;
            float f = this.f3907;
            c1109.m4347((int) (f + ((this.f3908 - f) * valueAnimator.getAnimatedFraction())));
        }

        /* JADX INFO: renamed from: ʻ */
        protected abstract float mo4389();

        /* synthetic */ AbstractC1121(C1109 c1109, C1110 c1110) {
            this();
        }
    }

    C1109(FloatingActionButton floatingActionButton, InterfaceC2863 interfaceC2863) {
        this.f3888 = floatingActionButton;
        this.f3889 = interfaceC2863;
        C1159 c1159 = new C1159();
        this.f3873 = c1159;
        c1159.m4527(f3856, m4337(new C1117()));
        c1159.m4527(f3855, m4337(new C1116()));
        c1159.m4527(f3860, m4337(new C1116()));
        c1159.m4527(f3857, m4337(new C1116()));
        c1159.m4527(f3859, m4337(new C1120()));
        c1159.m4527(f3858, m4337(new C1115()));
        this.f3879 = floatingActionButton.getRotation();
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private void m4332(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new C1113());
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m4335(float f, Matrix matrix) {
        matrix.reset();
        if (this.f3888.getDrawable() == null || this.f3883 == 0) {
            return;
        }
        RectF rectF = this.f3880;
        RectF rectF2 = this.f3882;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i = this.f3883;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.f3883;
        matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private AnimatorSet m4336(C2813 c2813, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f3888, (Property<FloatingActionButton, Float>) View.ALPHA, f);
        c2813.m7528("opacity").m7535(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f3888, (Property<FloatingActionButton, Float>) View.SCALE_X, f2);
        c2813.m7528("scale").m7535(objectAnimatorOfFloat2);
        m4332(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f3888, (Property<FloatingActionButton, Float>) View.SCALE_Y, f2);
        c2813.m7528("scale").m7535(objectAnimatorOfFloat3);
        m4332(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        m4335(f3, this.f3862);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f3888, new C2811(), new C1112(), new Matrix(this.f3862));
        c2813.m7528("iconScale").m7535(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C2807.m7515(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ValueAnimator m4337(AbstractC1121 abstractC1121) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f3854);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(abstractC1121);
        valueAnimator.addUpdateListener(abstractC1121);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private C2813 m4338() {
        if (this.f3875 == null) {
            this.f3875 = C2813.m7526(this.f3888.getContext(), C2795.f8141);
        }
        return (C2813) C2825.m7553(this.f3875);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private C2813 m4339() {
        if (this.f3874 == null) {
            this.f3874 = C2813.m7526(this.f3888.getContext(), C2795.f8142);
        }
        return (C2813) C2825.m7553(this.f3874);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private boolean m4340() {
        return C2377.m6375(this.f3888) && !this.f3888.isInEditMode();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private ViewTreeObserver.OnPreDrawListener m4341() {
        if (this.f3865 == null) {
            this.f3865 = new ViewTreeObserverOnPreDrawListenerC1114();
        }
        return this.f3865;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    void mo4342(int[] iArr) {
        this.f3873.m4529(iArr);
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    void m4343(InterfaceC1119 interfaceC1119, boolean z) {
        if (m4383()) {
            return;
        }
        Animator animator = this.f3876;
        if (animator != null) {
            animator.cancel();
        }
        if (!m4340()) {
            this.f3888.m4570(0, z);
            this.f3888.setAlpha(1.0f);
            this.f3888.setScaleY(1.0f);
            this.f3888.setScaleX(1.0f);
            m4364(1.0f);
            if (interfaceC1119 != null) {
                interfaceC1119.mo4324();
                return;
            }
            return;
        }
        if (this.f3888.getVisibility() != 0) {
            this.f3888.setAlpha(0.0f);
            this.f3888.setScaleY(0.0f);
            this.f3888.setScaleX(0.0f);
            m4364(0.0f);
        }
        C2813 c2813M4339 = this.f3877;
        if (c2813M4339 == null) {
            c2813M4339 = m4339();
        }
        AnimatorSet animatorSetM4336 = m4336(c2813M4339, 1.0f, 1.0f, 1.0f);
        animatorSetM4336.addListener(new C1111(z, interfaceC1119));
        ArrayList<Animator.AnimatorListener> arrayList = this.f3885;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM4336.addListener(it.next());
            }
        }
        animatorSetM4336.start();
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    void mo4344() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f3879 % 90.0f != 0.0f) {
                if (this.f3888.getLayerType() != 1) {
                    this.f3888.setLayerType(1, null);
                }
            } else if (this.f3888.getLayerType() != 0) {
                this.f3888.setLayerType(0, null);
            }
        }
        C2872 c2872 = this.f3863;
        if (c2872 != null) {
            c2872.m7657((int) this.f3879);
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    final void m4345() {
        m4364(this.f3881);
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    final void m4346() {
        Rect rect = this.f3890;
        mo4371(rect);
        m4348(rect);
        this.f3889.mo4326(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    void m4347(float f) {
        C2872 c2872 = this.f3863;
        if (c2872 != null) {
            c2872.m7682(f);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    void m4348(Rect rect) {
        C2825.m7554(this.f3866, "Didn't initialize content background");
        if (!mo4382()) {
            this.f3889.mo4328(this.f3866);
        } else {
            this.f3889.mo4328(new InsetDrawable(this.f3866, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    void mo4349(float f, float f2, float f3) {
        m4346();
        m4347(f);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m4350(Animator.AnimatorListener animatorListener) {
        if (this.f3886 == null) {
            this.f3886 = new ArrayList<>();
        }
        this.f3886.add(animatorListener);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    void m4351() {
        ArrayList<InterfaceC1118> arrayList = this.f3887;
        if (arrayList != null) {
            Iterator<InterfaceC1118> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo4329();
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m4352(Animator.AnimatorListener animatorListener) {
        if (this.f3885 == null) {
            this.f3885 = new ArrayList<>();
        }
        this.f3885.add(animatorListener);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    void m4353() {
        float rotation = this.f3888.getRotation();
        if (this.f3879 != rotation) {
            this.f3879 = rotation;
            mo4344();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m4354(InterfaceC1118 interfaceC1118) {
        if (this.f3887 == null) {
            this.f3887 = new ArrayList<>();
        }
        this.f3887.add(interfaceC1118);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    boolean mo4355() {
        return true;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    void m4356(PorterDuff.Mode mode) {
        C2872 c2872 = this.f3863;
        if (c2872 != null) {
            c2872.setTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    void m4357(ColorStateList colorStateList) {
        C2872 c2872 = this.f3863;
        if (c2872 != null) {
            c2872.setTintList(colorStateList);
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    void m4358(boolean z) {
        this.f3867 = z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final Drawable m4359() {
        return this.f3866;
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    final void m4360(float f) {
        if (this.f3869 != f) {
            this.f3869 = f;
            mo4349(f, this.f3870, this.f3871);
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    final void m4361(float f) {
        if (this.f3870 != f) {
            this.f3870 = f;
            mo4349(this.f3869, f, this.f3871);
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    final void m4362(C2813 c2813) {
        this.f3878 = c2813;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    float mo4363() {
        return this.f3869;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    final void m4364(float f) {
        this.f3881 = f;
        Matrix matrix = this.f3862;
        m4335(f, matrix);
        this.f3888.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    boolean m4365() {
        return this.f3867;
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    void mo4366(ColorStateList colorStateList) {
        Drawable drawable = this.f3864;
        if (drawable != null) {
            C4470.m10026(drawable, C2861.m7616(colorStateList));
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    final C2813 m4367() {
        return this.f3878;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    void m4368() {
        ArrayList<InterfaceC1118> arrayList = this.f3887;
        if (arrayList != null) {
            Iterator<InterfaceC1118> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo4330();
            }
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    float m4369() {
        return this.f3870;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    void mo4370() {
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void mo4371(Rect rect) {
        int sizeDimension = this.f3867 ? (this.f3872 - this.f3888.getSizeDimension()) / 2 : 0;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(this.f3868 ? mo4363() + this.f3871 : 0.0f));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    void m4372() {
        ViewTreeObserver viewTreeObserver = this.f3888.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f3865;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f3865 = null;
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    float m4373() {
        return this.f3871;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    void m4374(boolean z) {
        this.f3868 = z;
        m4346();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    final C2879 m4375() {
        return this.f3861;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    final void m4376(float f) {
        if (this.f3871 != f) {
            this.f3871 = f;
            mo4349(this.f3869, this.f3870, f);
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    final C2813 m4377() {
        return this.f3877;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    final void m4378(C2879 c2879) {
        this.f3861 = c2879;
        C2872 c2872 = this.f3863;
        if (c2872 != null) {
            c2872.setShapeAppearanceModel(c2879);
        }
        Object obj = this.f3864;
        if (obj instanceof InterfaceC2900) {
            ((InterfaceC2900) obj).setShapeAppearanceModel(c2879);
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m4379(InterfaceC1119 interfaceC1119, boolean z) {
        if (m4381()) {
            return;
        }
        Animator animator = this.f3876;
        if (animator != null) {
            animator.cancel();
        }
        if (!m4340()) {
            this.f3888.m4570(z ? 8 : 4, z);
            if (interfaceC1119 != null) {
                interfaceC1119.mo4325();
                return;
            }
            return;
        }
        C2813 c2813M4338 = this.f3878;
        if (c2813M4338 == null) {
            c2813M4338 = m4338();
        }
        AnimatorSet animatorSetM4336 = m4336(c2813M4338, 0.0f, 0.0f, 0.0f);
        animatorSetM4336.addListener(new C1110(z, interfaceC1119));
        ArrayList<Animator.AnimatorListener> arrayList = this.f3886;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM4336.addListener(it.next());
            }
        }
        animatorSetM4336.start();
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    final void m4380(C2813 c2813) {
        this.f3877 = c2813;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    boolean m4381() {
        return this.f3888.getVisibility() == 0 ? this.f3884 == 1 : this.f3884 != 2;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    boolean mo4382() {
        return true;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    boolean m4383() {
        return this.f3888.getVisibility() != 0 ? this.f3884 == 2 : this.f3884 != 1;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    final boolean m4384() {
        return !this.f3867 || this.f3888.getSizeDimension() >= this.f3872;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void mo4385() {
        this.f3873.m4528();
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m4386() {
        C2872 c2872 = this.f3863;
        if (c2872 != null) {
            C2876.m7695(this.f3888, c2872);
        }
        if (mo4355()) {
            this.f3888.getViewTreeObserver().addOnPreDrawListener(m4341());
        }
    }
}
