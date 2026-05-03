package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p028.C2377;
import p142.C4491;

/* JADX INFO: renamed from: com.google.android.material.appbar.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0978<V extends View> extends C0981<V> {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Runnable f3356;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    OverScroller f3357;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f3358;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f3359;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f3360;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f3361;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private VelocityTracker f3362;

    /* JADX INFO: renamed from: com.google.android.material.appbar.ʻ$ʻ, reason: contains not printable characters */
    private class RunnableC0979 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final CoordinatorLayout f3363;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final V f3364;

        RunnableC0979(CoordinatorLayout coordinatorLayout, V v) {
            this.f3363 = coordinatorLayout;
            this.f3364 = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f3364 == null || (overScroller = AbstractC0978.this.f3357) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC0978.this.mo3648(this.f3363, this.f3364);
                return;
            }
            AbstractC0978 abstractC0978 = AbstractC0978.this;
            abstractC0978.m3677(this.f3363, this.f3364, abstractC0978.f3357.getCurrY());
            C2377.m6307(this.f3364, this);
        }
    }

    public AbstractC0978() {
        this.f3359 = -1;
        this.f3361 = -1;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m3674() {
        if (this.f3362 == null) {
            this.f3362 = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʽʽ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1327(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.MotionEvent r14) {
        /*
            r11 = this;
            int r0 = r14.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L4e
            r4 = 2
            if (r0 == r4) goto L2d
            r12 = 3
            if (r0 == r12) goto L72
            r12 = 6
            if (r0 == r12) goto L13
            goto L4c
        L13:
            int r12 = r14.getActionIndex()
            if (r12 != 0) goto L1b
            r12 = 1
            goto L1c
        L1b:
            r12 = 0
        L1c:
            int r13 = r14.getPointerId(r12)
            r11.f3359 = r13
            float r12 = r14.getY(r12)
            r13 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 + r13
            int r12 = (int) r12
            r11.f3360 = r12
            goto L4c
        L2d:
            int r0 = r11.f3359
            int r0 = r14.findPointerIndex(r0)
            if (r0 != r1) goto L36
            return r3
        L36:
            float r0 = r14.getY(r0)
            int r0 = (int) r0
            int r1 = r11.f3360
            int r7 = r1 - r0
            r11.f3360 = r0
            int r8 = r11.mo3645(r13)
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.m3676(r5, r6, r7, r8, r9)
        L4c:
            r12 = 0
            goto L81
        L4e:
            android.view.VelocityTracker r0 = r11.f3362
            if (r0 == 0) goto L72
            r0.addMovement(r14)
            android.view.VelocityTracker r0 = r11.f3362
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4)
            android.view.VelocityTracker r0 = r11.f3362
            int r4 = r11.f3359
            float r10 = r0.getYVelocity(r4)
            int r0 = r11.mo3647(r13)
            int r8 = -r0
            r9 = 0
            r5 = r11
            r6 = r12
            r7 = r13
            r5.m3675(r6, r7, r8, r9, r10)
            r12 = 1
            goto L73
        L72:
            r12 = 0
        L73:
            r11.f3358 = r3
            r11.f3359 = r1
            android.view.VelocityTracker r13 = r11.f3362
            if (r13 == 0) goto L81
            r13.recycle()
            r13 = 0
            r11.f3362 = r13
        L81:
            android.view.VelocityTracker r13 = r11.f3362
            if (r13 == 0) goto L88
            r13.addMovement(r14)
        L88:
            boolean r13 = r11.f3358
            if (r13 != 0) goto L90
            if (r12 == 0) goto L8f
            goto L90
        L8f:
            r2 = 0
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AbstractC0978.mo1327(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: renamed from: ˈˈ */
    int mo3645(V v) {
        return -v.getHeight();
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    final boolean m3675(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.f3356;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.f3356 = null;
        }
        if (this.f3357 == null) {
            this.f3357 = new OverScroller(v.getContext());
        }
        this.f3357.fling(0, mo3656(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.f3357.computeScrollOffset()) {
            mo3648(coordinatorLayout, v);
            return false;
        }
        RunnableC0979 runnableC0979 = new RunnableC0979(coordinatorLayout, v);
        this.f3356 = runnableC0979;
        C2377.m6307(v, runnableC0979);
        return true;
    }

    /* JADX INFO: renamed from: ˊˊ */
    int mo3646() {
        return mo3656();
    }

    /* JADX INFO: renamed from: ˋˋ */
    int mo3647(V v) {
        return v.getHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˎ */
    public boolean mo1335(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f3361 < 0) {
            this.f3361 = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f3358) {
            int i = this.f3359;
            if (i == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y - this.f3360) > this.f3361) {
                this.f3360 = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f3359 = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = mo3649(v) && coordinatorLayout.m1317(v, x, y2);
            this.f3358 = z;
            if (z) {
                this.f3360 = y2;
                this.f3359 = motionEvent.getPointerId(0);
                m3674();
                OverScroller overScroller = this.f3357;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f3357.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f3362;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    final int m3676(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return mo3651(coordinatorLayout, v, mo3646() - i, i2, i3);
    }

    /* JADX INFO: renamed from: ˏˏ */
    void mo3648(CoordinatorLayout coordinatorLayout, V v) {
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    int m3677(CoordinatorLayout coordinatorLayout, V v, int i) {
        return mo3651(coordinatorLayout, v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: ــ */
    boolean mo3649(V v) {
        return false;
    }

    /* JADX INFO: renamed from: ᵔᵔ */
    int mo3651(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int iM10044;
        int iMo3656 = mo3656();
        if (i2 == 0 || iMo3656 < i2 || iMo3656 > i3 || iMo3656 == (iM10044 = C4491.m10044(i, i2, i3))) {
            return 0;
        }
        mo3657(iM10044);
        return iMo3656 - iM10044;
    }

    public AbstractC0978(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3359 = -1;
        this.f3361 = -1;
    }
}
