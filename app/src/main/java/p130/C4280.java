package p130;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: renamed from: ᵎᵎ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4280 {

    /* JADX INFO: renamed from: ᵎᵎ.ʾ$ʻ, reason: contains not printable characters */
    interface InterfaceC4281 {
        void onAnimationPause(Animator animator);

        void onAnimationResume(Animator animator);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m9590(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (Build.VERSION.SDK_INT >= 19) {
            animator.addPauseListener(animatorListenerAdapter);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static void m9591(Animator animator) {
        if (Build.VERSION.SDK_INT >= 19) {
            animator.pause();
            return;
        }
        ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            for (int i = 0; i < size; i++) {
                Animator.AnimatorListener animatorListener = listeners.get(i);
                if (animatorListener instanceof InterfaceC4281) {
                    ((InterfaceC4281) animatorListener).onAnimationPause(animator);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static void m9592(Animator animator) {
        if (Build.VERSION.SDK_INT >= 19) {
            animator.resume();
            return;
        }
        ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            for (int i = 0; i < size; i++) {
                Animator.AnimatorListener animatorListener = listeners.get(i);
                if (animatorListener instanceof InterfaceC4281) {
                    ((InterfaceC4281) animatorListener).onAnimationResume(animator);
                }
            }
        }
    }
}
