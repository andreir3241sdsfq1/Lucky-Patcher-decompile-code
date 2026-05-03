package p028;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: ʼʼ.ــ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC2494 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final View f6721;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ViewTreeObserver f6722;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final Runnable f6723;

    private ViewTreeObserverOnPreDrawListenerC2494(View view, Runnable runnable) {
        this.f6721 = view;
        this.f6722 = view.getViewTreeObserver();
        this.f6723 = runnable;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static ViewTreeObserverOnPreDrawListenerC2494 m6596(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC2494 viewTreeObserverOnPreDrawListenerC2494 = new ViewTreeObserverOnPreDrawListenerC2494(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC2494);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC2494);
        return viewTreeObserverOnPreDrawListenerC2494;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m6597();
        this.f6723.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f6722 = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m6597();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m6597() {
        if (this.f6722.isAlive()) {
            this.f6722.removeOnPreDrawListener(this);
        } else {
            this.f6721.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f6721.removeOnAttachStateChangeListener(this);
    }
}
