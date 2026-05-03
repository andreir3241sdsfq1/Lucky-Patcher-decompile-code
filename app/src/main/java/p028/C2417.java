package p028;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: ʼʼ.ʽˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2417 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private WeakReference<View> f6651;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Runnable f6652 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Runnable f6653 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f6654 = -1;

    /* JADX INFO: renamed from: ʼʼ.ʽˏ$ʻ, reason: contains not printable characters */
    class C2418 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2421 f6655;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f6656;

        C2418(InterfaceC2421 interfaceC2421, View view) {
            this.f6655 = interfaceC2421;
            this.f6656 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6655.mo695(this.f6656);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f6655.mo146(this.f6656);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f6655.mo274(this.f6656);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽˏ$ʼ, reason: contains not printable characters */
    class C2419 implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2423 f6658;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f6659;

        C2419(InterfaceC2423 interfaceC2423, View view) {
            this.f6658 = interfaceC2423;
            this.f6659 = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f6658.mo147(this.f6659);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʽˏ$ʽ, reason: contains not printable characters */
    static class C2420 implements InterfaceC2421 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C2417 f6661;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f6662;

        C2420(C2417 c2417) {
            this.f6661 = c2417;
        }

        @Override // p028.InterfaceC2421
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: ʻ */
        public void mo146(View view) {
            int i = this.f6661.f6654;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f6661.f6654 = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f6662) {
                C2417 c2417 = this.f6661;
                Runnable runnable = c2417.f6653;
                if (runnable != null) {
                    c2417.f6653 = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                InterfaceC2421 interfaceC2421 = tag instanceof InterfaceC2421 ? (InterfaceC2421) tag : null;
                if (interfaceC2421 != null) {
                    interfaceC2421.mo146(view);
                }
                this.f6662 = true;
            }
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʼ */
        public void mo274(View view) {
            this.f6662 = false;
            if (this.f6661.f6654 > -1) {
                view.setLayerType(2, null);
            }
            C2417 c2417 = this.f6661;
            Runnable runnable = c2417.f6652;
            if (runnable != null) {
                c2417.f6652 = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            InterfaceC2421 interfaceC2421 = tag instanceof InterfaceC2421 ? (InterfaceC2421) tag : null;
            if (interfaceC2421 != null) {
                interfaceC2421.mo274(view);
            }
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʽ */
        public void mo695(View view) {
            Object tag = view.getTag(2113929216);
            InterfaceC2421 interfaceC2421 = tag instanceof InterfaceC2421 ? (InterfaceC2421) tag : null;
            if (interfaceC2421 != null) {
                interfaceC2421.mo695(view);
            }
        }
    }

    C2417(View view) {
        this.f6651 = new WeakReference<>(view);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m6458(View view, InterfaceC2421 interfaceC2421) {
        if (interfaceC2421 != null) {
            view.animate().setListener(new C2418(interfaceC2421, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C2417 m6459(float f) {
        View view = this.f6651.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m6460() {
        View view = this.f6651.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public long m6461() {
        View view = this.f6651.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C2417 m6462(long j) {
        View view = this.f6651.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C2417 m6463(Interpolator interpolator) {
        View view = this.f6651.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C2417 m6464(InterfaceC2421 interfaceC2421) {
        View view = this.f6651.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                m6458(view, interfaceC2421);
            } else {
                view.setTag(2113929216, interfaceC2421);
                m6458(view, new C2420(this));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public C2417 m6465(long j) {
        View view = this.f6651.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C2417 m6466(InterfaceC2423 interfaceC2423) {
        View view = this.f6651.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            view.animate().setUpdateListener(interfaceC2423 != null ? new C2419(interfaceC2423, view) : null);
        }
        return this;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m6467() {
        View view = this.f6651.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public C2417 m6468(float f) {
        View view = this.f6651.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}
