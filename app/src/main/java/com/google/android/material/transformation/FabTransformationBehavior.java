package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p028.C2377;
import p053.C2800;
import p054.C2806;
import p054.C2807;
import p054.C2808;
import p054.C2809;
import p054.C2810;
import p054.C2813;
import p054.C2814;
import p054.C2815;
import p058.C2830;
import p058.C2833;
import p058.InterfaceC2834;
import p065.C2846;
import p074.C2904;
import p074.C2905;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Rect f4377;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final RectF f4378;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final RectF f4379;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int[] f4380;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private float f4381;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private float f4382;

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$ʻ, reason: contains not printable characters */
    class C1276 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f4383;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f4384;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f4385;

        C1276(boolean z, View view, View view2) {
            this.f4383 = z;
            this.f4384 = view;
            this.f4385 = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f4383) {
                return;
            }
            this.f4384.setVisibility(4);
            this.f4385.setAlpha(1.0f);
            this.f4385.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f4383) {
                this.f4384.setVisibility(0);
                this.f4385.setAlpha(0.0f);
                this.f4385.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$ʼ, reason: contains not printable characters */
    class C1277 implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f4387;

        C1277(View view) {
            this.f4387 = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f4387.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$ʽ, reason: contains not printable characters */
    class C1278 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2834 f4389;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Drawable f4390;

        C1278(InterfaceC2834 interfaceC2834, Drawable drawable) {
            this.f4389 = interfaceC2834;
            this.f4390 = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4389.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f4389.setCircularRevealOverlayDrawable(this.f4390);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$ʾ, reason: contains not printable characters */
    class C1279 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2834 f4392;

        C1279(InterfaceC2834 interfaceC2834) {
            this.f4392 = interfaceC2834;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC2834.C2839 revealInfo = this.f4392.getRevealInfo();
            revealInfo.f8766 = Float.MAX_VALUE;
            this.f4392.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$ʿ, reason: contains not printable characters */
    protected static class C1280 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2813 f4394;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C2815 f4395;

        protected C1280() {
        }
    }

    public FabTransformationBehavior() {
        this.f4377 = new Rect();
        this.f4378 = new RectF();
        this.f4379 = new RectF();
        this.f4380 = new int[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private void m4858(View view, View view2, boolean z, boolean z2, C1280 c1280, float f, float f2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animatorM7559;
        if (view2 instanceof InterfaceC2834) {
            InterfaceC2834 interfaceC2834 = (InterfaceC2834) view2;
            float fM4868 = m4868(view, view2, c1280.f4395);
            float fM4870 = m4870(view, view2, c1280.f4395);
            ((FloatingActionButton) view).m4308(this.f4377);
            float fWidth = this.f4377.width() / 2.0f;
            C2814 c2814M7528 = c1280.f4394.m7528("expansion");
            if (z) {
                if (!z2) {
                    interfaceC2834.setRevealInfo(new InterfaceC2834.C2839(fM4868, fM4870, fWidth));
                }
                if (z2) {
                    fWidth = interfaceC2834.getRevealInfo().f8766;
                }
                animatorM7559 = C2830.m7559(interfaceC2834, fM4868, fM4870, C2846.m7583(fM4868, fM4870, 0.0f, 0.0f, f, f2));
                animatorM7559.addListener(new C1279(interfaceC2834));
                m4861(view2, c2814M7528.m7536(), (int) fM4868, (int) fM4870, fWidth, list);
            } else {
                float f3 = interfaceC2834.getRevealInfo().f8766;
                Animator animatorM75592 = C2830.m7559(interfaceC2834, fM4868, fM4870, fWidth);
                int i = (int) fM4868;
                int i2 = (int) fM4870;
                m4861(view2, c2814M7528.m7536(), i, i2, f3, list);
                m4860(view2, c2814M7528.m7536(), c2814M7528.m7537(), c1280.f4394.m7529(), i, i2, fWidth, list);
                animatorM7559 = animatorM75592;
            }
            c2814M7528.m7535(animatorM7559);
            list.add(animatorM7559);
            list2.add(C2830.m7560(interfaceC2834));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private void m4859(View view, View view2, boolean z, boolean z2, C1280 c1280, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof InterfaceC2834) && (view instanceof ImageView)) {
            InterfaceC2834 interfaceC2834 = (InterfaceC2834) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z) {
                if (!z2) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C2810.f8733, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C2810.f8733, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new C1277(view2));
            c1280.f4394.m7528("iconFade").m7535(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new C1278(interfaceC2834, drawable));
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private void m4860(View view, long j, long j2, long j3, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT >= 21) {
            long j4 = j + j2;
            if (j4 < j3) {
                Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
                animatorCreateCircularReveal.setStartDelay(j4);
                animatorCreateCircularReveal.setDuration(j3 - j4);
                list.add(animatorCreateCircularReveal);
            }
        }
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private void m4861(View view, long j, int i, int i2, float f, List<Animator> list) {
        if (Build.VERSION.SDK_INT < 21 || j <= 0) {
            return;
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
        animatorCreateCircularReveal.setStartDelay(0L);
        animatorCreateCircularReveal.setDuration(j);
        list.add(animatorCreateCircularReveal);
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private void m4862(View view, View view2, boolean z, boolean z2, C1280 c1280, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fM4874 = m4874(view, view2, c1280.f4395);
        float fM4871 = m4871(view, view2, c1280.f4395);
        Pair<C2814, C2814> pairM4869 = m4869(fM4874, fM4871, z, c1280);
        C2814 c2814 = (C2814) pairM4869.first;
        C2814 c28142 = (C2814) pairM4869.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-fM4874);
                view2.setTranslationY(-fM4871);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            m4867(view2, c1280, c2814, c28142, -fM4874, -fM4871, 0.0f, 0.0f, rectF);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM4874);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fM4871);
        }
        c2814.m7535(objectAnimatorOfFloat);
        c28142.m7535(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private int m4863(View view) {
        ColorStateList colorStateListM6368 = C2377.m6368(view);
        if (colorStateListM6368 != null) {
            return colorStateListM6368.getColorForState(view.getDrawableState(), colorStateListM6368.getDefaultColor());
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private ViewGroup m4864(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private ViewGroup m4865(View view) {
        View viewFindViewById = view.findViewById(C2800.f8275);
        return viewFindViewById != null ? m4864(viewFindViewById) : ((view instanceof C2905) || (view instanceof C2904)) ? m4864(((ViewGroup) view).getChildAt(0)) : m4864(view);
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private void m4866(View view, RectF rectF) {
        m4875(view, rectF);
        rectF.offset(this.f4381, this.f4382);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private void m4867(View view, C1280 c1280, C2814 c2814, C2814 c28142, float f, float f2, float f3, float f4, RectF rectF) {
        float fM4873 = m4873(c1280, c2814, f, f3);
        float fM48732 = m4873(c1280, c28142, f2, f4);
        Rect rect = this.f4377;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f4378;
        rectF2.set(rect);
        RectF rectF3 = this.f4379;
        m4875(view, rectF3);
        rectF3.offset(fM4873, fM48732);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private float m4868(View view, View view2, C2815 c2815) {
        RectF rectF = this.f4378;
        RectF rectF2 = this.f4379;
        m4866(view, rectF);
        m4875(view2, rectF2);
        rectF2.offset(-m4874(view, view2, c2815), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private Pair<C2814, C2814> m4869(float f, float f2, boolean z, C1280 c1280) {
        C2814 c2814M7528;
        C2814 c2814M75282;
        if (f == 0.0f || f2 == 0.0f) {
            c2814M7528 = c1280.f4394.m7528("translationXLinear");
            c2814M75282 = c1280.f4394.m7528("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            c2814M7528 = c1280.f4394.m7528("translationXCurveDownwards");
            c2814M75282 = c1280.f4394.m7528("translationYCurveDownwards");
        } else {
            c2814M7528 = c1280.f4394.m7528("translationXCurveUpwards");
            c2814M75282 = c1280.f4394.m7528("translationYCurveUpwards");
        }
        return new Pair<>(c2814M7528, c2814M75282);
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private float m4870(View view, View view2, C2815 c2815) {
        RectF rectF = this.f4378;
        RectF rectF2 = this.f4379;
        m4866(view, rectF);
        m4875(view2, rectF2);
        rectF2.offset(0.0f, -m4871(view, view2, c2815));
        return rectF.centerY() - rectF2.top;
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private float m4871(View view, View view2, C2815 c2815) {
        float fCenterY;
        float fCenterY2;
        float f;
        RectF rectF = this.f4378;
        RectF rectF2 = this.f4379;
        m4866(view, rectF);
        m4875(view2, rectF2);
        int i = c2815.f8746 & 112;
        if (i == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else if (i == 48) {
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        } else {
            if (i != 80) {
                f = 0.0f;
                return f + c2815.f8748;
            }
            fCenterY = rectF2.bottom;
            fCenterY2 = rectF.bottom;
        }
        f = fCenterY - fCenterY2;
        return f + c2815.f8748;
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private void m4872(View view, View view2, boolean z, C1280 c1280, List<Animator> list) {
        float fM4874 = m4874(view, view2, c1280.f4395);
        float fM4871 = m4871(view, view2, c1280.f4395);
        Pair<C2814, C2814> pairM4869 = m4869(fM4874, fM4871, z, c1280);
        C2814 c2814 = (C2814) pairM4869.first;
        C2814 c28142 = (C2814) pairM4869.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            fM4874 = this.f4381;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM4874);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            fM4871 = this.f4382;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fM4871);
        c2814.m7535(objectAnimatorOfFloat);
        c28142.m7535(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private float m4873(C1280 c1280, C2814 c2814, float f, float f2) {
        long jM7536 = c2814.m7536();
        long jM7537 = c2814.m7537();
        C2814 c2814M7528 = c1280.f4394.m7528("expansion");
        return C2806.m7513(f, f2, c2814.m7538().getInterpolation((((c2814M7528.m7536() + c2814M7528.m7537()) + 17) - jM7536) / jM7537));
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private float m4874(View view, View view2, C2815 c2815) {
        float fCenterX;
        float fCenterX2;
        float f;
        RectF rectF = this.f4378;
        RectF rectF2 = this.f4379;
        m4866(view, rectF);
        m4875(view2, rectF2);
        int i = c2815.f8746 & 7;
        if (i == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else if (i == 3) {
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        } else {
            if (i != 5) {
                f = 0.0f;
                return f + c2815.f8747;
            }
            fCenterX = rectF2.right;
            fCenterX2 = rectF.right;
        }
        f = fCenterX - fCenterX2;
        return f + c2815.f8747;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private void m4875(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f4380);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private void m4876(View view, View view2, boolean z, boolean z2, C1280 c1280, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupM4865;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof InterfaceC2834) && C2833.f8759 == 0) || (viewGroupM4865 = m4865(view2)) == null) {
                return;
            }
            if (z) {
                if (!z2) {
                    C2809.f8732.set(viewGroupM4865, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM4865, C2809.f8732, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM4865, C2809.f8732, 0.0f);
            }
            c1280.f4394.m7528("contentFade").m7535(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private void m4877(View view, View view2, boolean z, boolean z2, C1280 c1280, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof InterfaceC2834) {
            InterfaceC2834 interfaceC2834 = (InterfaceC2834) view2;
            int iM4863 = m4863(view);
            int i = 16777215 & iM4863;
            if (z) {
                if (!z2) {
                    interfaceC2834.setCircularRevealScrimColor(iM4863);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC2834, InterfaceC2834.C2838.f8763, i);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC2834, InterfaceC2834.C2838.f8763, iM4863);
            }
            objectAnimatorOfInt.setEvaluator(C2808.m7516());
            c1280.f4394.m7528("color").m7535(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private void m4878(View view, View view2, boolean z, boolean z2, C1280 c1280, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fM6376 = C2377.m6376(view2) - C2377.m6376(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-fM6376);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fM6376);
        }
        c1280.f4394.m7528("elevation").m7535(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    protected abstract C1280 mo4879(Context context, boolean z);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʿ */
    public boolean mo1329(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˈ */
    public void mo1331(CoordinatorLayout.C0410 c0410) {
        if (c0410.f1826 == 0) {
            c0410.f1826 = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* JADX INFO: renamed from: ˉˉ */
    protected AnimatorSet mo4857(View view, View view2, boolean z, boolean z2) {
        C1280 c1280Mo4879 = mo4879(view2.getContext(), z);
        if (z) {
            this.f4381 = view.getTranslationX();
            this.f4382 = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            m4878(view, view2, z, z2, c1280Mo4879, arrayList, arrayList2);
        }
        RectF rectF = this.f4378;
        m4862(view, view2, z, z2, c1280Mo4879, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        m4872(view, view2, z, c1280Mo4879, arrayList);
        m4859(view, view2, z, z2, c1280Mo4879, arrayList, arrayList2);
        m4858(view, view2, z, z2, c1280Mo4879, fWidth, fHeight, arrayList, arrayList2);
        m4877(view, view2, z, z2, c1280Mo4879, arrayList, arrayList2);
        m4876(view, view2, z, z2, c1280Mo4879, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C2807.m7515(animatorSet, arrayList);
        animatorSet.addListener(new C1276(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4377 = new Rect();
        this.f4378 = new RectF();
        this.f4379 = new RectF();
        this.f4380 = new int[2];
    }
}
