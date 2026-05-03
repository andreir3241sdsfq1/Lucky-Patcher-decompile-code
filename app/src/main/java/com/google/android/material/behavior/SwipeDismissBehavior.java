package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p028.C2377;
import p102.C3968;
import p102.InterfaceC3984;
import p108.C4090;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0407<V> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C4090 f3386;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f3387;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f3389;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float f3388 = 0.0f;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int f3390 = 2;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    float f3391 = 0.5f;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    float f3392 = 0.0f;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    float f3393 = 0.5f;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final C4090.AbstractC4093 f3394 = new C0987();

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$ʻ, reason: contains not printable characters */
    class C0987 extends C4090.AbstractC4093 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int f3395;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f3396 = -1;

        C0987() {
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private boolean m3707(View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.f3395) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f3391);
            }
            boolean z = C2377.m6297(view) == 1;
            int i = SwipeDismissBehavior.this.f3390;
            if (i == 2) {
                return true;
            }
            if (i == 0) {
                if (z) {
                    if (f >= 0.0f) {
                        return false;
                    }
                } else if (f <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i != 1) {
                return false;
            }
            if (z) {
                if (f <= 0.0f) {
                    return false;
                }
            } else if (f >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʻ */
        public int mo1781(View view, int i, int i2) {
            int width;
            int width2;
            int width3;
            boolean z = C2377.m6297(view) == 1;
            int i3 = SwipeDismissBehavior.this.f3390;
            if (i3 == 0) {
                if (z) {
                    width = this.f3395 - view.getWidth();
                    width2 = this.f3395;
                } else {
                    width = this.f3395;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i3 != 1) {
                width = this.f3395 - view.getWidth();
                width2 = view.getWidth() + this.f3395;
            } else if (z) {
                width = this.f3395;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f3395 - view.getWidth();
                width2 = this.f3395;
            }
            return SwipeDismissBehavior.m3698(width, i, width2);
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʼ */
        public int mo1782(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʾ */
        public int mo1783(View view) {
            return view.getWidth();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˊ */
        public void mo1787(View view, int i) {
            this.f3396 = i;
            this.f3395 = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˋ */
        public void mo1788(int i) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˎ */
        public void mo1789(View view, int i, int i2, int i3, int i4) {
            float width = this.f3395 + (view.getWidth() * SwipeDismissBehavior.this.f3392);
            float width2 = this.f3395 + (view.getWidth() * SwipeDismissBehavior.this.f3393);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m3699(0.0f, 1.0f - SwipeDismissBehavior.m3700(width, width2, f), 1.0f));
            }
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˏ */
        public void mo1790(View view, float f, float f2) {
            int i;
            boolean z;
            this.f3396 = -1;
            int width = view.getWidth();
            if (m3707(view, f)) {
                int left = view.getLeft();
                int i2 = this.f3395;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f3395;
                z = false;
            }
            if (SwipeDismissBehavior.this.f3386.m9013(i, view.getTop())) {
                C2377.m6307(view, new RunnableC0989(view, z));
            } else if (z) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˑ */
        public boolean mo1791(View view, int i) {
            int i2 = this.f3396;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.mo3703(view);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$ʼ, reason: contains not printable characters */
    class C0988 implements InterfaceC3984 {
        C0988() {
        }

        @Override // p102.InterfaceC3984
        /* JADX INFO: renamed from: ʻ */
        public boolean mo3652(View view, InterfaceC3984.AbstractC3985 abstractC3985) {
            if (!SwipeDismissBehavior.this.mo3703(view)) {
                return false;
            }
            boolean z = C2377.m6297(view) == 1;
            int i = SwipeDismissBehavior.this.f3390;
            C2377.m6299(view, (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$ʽ, reason: contains not printable characters */
    private class RunnableC0989 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final View f3399;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final boolean f3400;

        RunnableC0989(View view, boolean z) {
            this.f3399 = view;
            this.f3400 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4090 c4090 = SwipeDismissBehavior.this.f3386;
            if (c4090 != null && c4090.m9017(true)) {
                C2377.m6307(this.f3399, this);
            } else if (this.f3400) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    static int m3698(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    static float m3699(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    static float m3700(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private void m3701(View view) {
        C2377.m6309(view, 1048576);
        if (mo3703(view)) {
            C2377.m6311(view, C3968.C3969.f10851, null, new C0988());
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private void m3702(ViewGroup viewGroup) {
        if (this.f3386 == null) {
            this.f3386 = this.f3389 ? C4090.m8996(viewGroup, this.f3388, this.f3394) : C4090.m8997(viewGroup, this.f3394);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public boolean mo3703(View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʽʽ */
    public boolean mo1327(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C4090 c4090 = this.f3386;
        if (c4090 == null) {
            return false;
        }
        c4090.m9007(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m3704(float f) {
        this.f3392 = m3699(0.0f, f, 1.0f);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m3705(float f) {
        this.f3393 = m3699(0.0f, f, 1.0f);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m3706(int i) {
        this.f3390 = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˎ */
    public boolean mo1335(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zM1317 = this.f3387;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM1317 = coordinatorLayout.m1317(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f3387 = zM1317;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f3387 = false;
        }
        if (!zM1317) {
            return false;
        }
        m3702(coordinatorLayout);
        return this.f3386.m9016(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˏ */
    public boolean mo1336(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean zMo1336 = super.mo1336(coordinatorLayout, v, i);
        if (C2377.m6365(v) == 0) {
            C2377.m6326(v, 1);
            m3701(v);
        }
        return zMo1336;
    }
}
