package p130;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import p028.C2377;

/* JADX INFO: renamed from: ᵎᵎ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4298 extends AbstractC4266 {

    /* JADX INFO: renamed from: ᵎᵎ.ˈ$ʻ, reason: contains not printable characters */
    class C4299 extends C4336 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f11776;

        C4299(View view) {
            this.f11776 = view;
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ */
        public void mo9576(AbstractC4328 abstractC4328) {
            C4337.m9707(this.f11776, 1.0f);
            C4337.m9701(this.f11776);
            abstractC4328.mo9677(this);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˈ$ʼ, reason: contains not printable characters */
    private static class C4300 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final View f11778;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f11779 = false;

        C4300(View view) {
            this.f11778 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4337.m9707(this.f11778, 1.0f);
            if (this.f11779) {
                this.f11778.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C2377.m6371(this.f11778) && this.f11778.getLayerType() == 0) {
                this.f11779 = true;
                this.f11778.setLayerType(2, null);
            }
        }
    }

    public C4298(int i) {
        m9569(i);
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private Animator m9613(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C4337.m9707(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C4337.f11868, f2);
        objectAnimatorOfFloat.addListener(new C4300(view));
        mo9660(new C4299(view));
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private static float m9614(C4258 c4258, float f) {
        Float f2;
        return (c4258 == null || (f2 = (Float) c4258.f11704.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // p130.AbstractC4266
    /* JADX INFO: renamed from: ʻˉ */
    public Animator mo9565(ViewGroup viewGroup, View view, C4258 c4258, C4258 c42582) {
        float fM9614 = m9614(c4258, 0.0f);
        return m9613(view, fM9614 != 1.0f ? fM9614 : 0.0f, 1.0f);
    }

    @Override // p130.AbstractC4266
    /* JADX INFO: renamed from: ʻˋ */
    public Animator mo9567(ViewGroup viewGroup, View view, C4258 c4258, C4258 c42582) {
        C4337.m9705(view);
        return m9613(view, m9614(c4258, 1.0f), 0.0f);
    }

    @Override // p130.AbstractC4266, p130.AbstractC4328
    /* JADX INFO: renamed from: ˋ */
    public void mo9573(C4258 c4258) {
        super.mo9573(c4258);
        c4258.f11704.put("android:fade:transitionAlpha", Float.valueOf(C4337.m9703(c4258.f11705)));
    }
}
