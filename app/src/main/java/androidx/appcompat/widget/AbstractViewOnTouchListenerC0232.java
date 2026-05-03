package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p107.InterfaceC4080;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0232 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final float f885;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f886;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f887;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final View f888;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Runnable f889;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Runnable f890;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f891;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f892;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final int[] f893 = new int[2];

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼˑ$ʻ, reason: contains not printable characters */
    private class RunnableC0233 implements Runnable {
        RunnableC0233() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC0232.this.f888.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼˑ$ʼ, reason: contains not printable characters */
    private class RunnableC0234 implements Runnable {
        RunnableC0234() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC0232.this.m842();
        }
    }

    public AbstractViewOnTouchListenerC0232(View view) {
        this.f888 = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f885 = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f886 = tapTimeout;
        this.f887 = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m835() {
        Runnable runnable = this.f890;
        if (runnable != null) {
            this.f888.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f889;
        if (runnable2 != null) {
            this.f888.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m836(MotionEvent motionEvent) {
        C0227 c0227;
        View view = this.f888;
        InterfaceC4080 interfaceC4080Mo357 = mo357();
        if (interfaceC4080Mo357 == null || !interfaceC4080Mo357.mo392() || (c0227 = (C0227) interfaceC4080Mo357.mo397()) == null || !c0227.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m839(view, motionEventObtainNoHistory);
        m840(c0227, motionEventObtainNoHistory);
        boolean zMo831 = c0227.mo831(motionEventObtainNoHistory, this.f892);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zMo831 && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m837(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f888
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f892
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f885
            boolean r6 = m838(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.m835()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.m835()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f892 = r6
            java.lang.Runnable r6 = r5.f889
            if (r6 != 0) goto L52
            androidx.appcompat.widget.ʼˑ$ʻ r6 = new androidx.appcompat.widget.ʼˑ$ʻ
            r6.<init>()
            r5.f889 = r6
        L52:
            java.lang.Runnable r6 = r5.f889
            int r1 = r5.f886
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f890
            if (r6 != 0) goto L65
            androidx.appcompat.widget.ʼˑ$ʼ r6 = new androidx.appcompat.widget.ʼˑ$ʼ
            r6.<init>()
            r5.f890 = r6
        L65:
            java.lang.Runnable r6 = r5.f890
            int r1 = r5.f887
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AbstractViewOnTouchListenerC0232.m837(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static boolean m838(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean m839(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f893);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean m840(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f893);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f891;
        if (z2) {
            z = m836(motionEvent) || !mo841();
        } else {
            z = m837(motionEvent) && mo358();
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f888.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f891 = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f891 = false;
        this.f892 = -1;
        Runnable runnable = this.f889;
        if (runnable != null) {
            this.f888.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: renamed from: ʼ */
    public abstract InterfaceC4080 mo357();

    /* JADX INFO: renamed from: ʽ */
    protected abstract boolean mo358();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected boolean mo841() {
        InterfaceC4080 interfaceC4080Mo357 = mo357();
        if (interfaceC4080Mo357 == null || !interfaceC4080Mo357.mo392()) {
            return true;
        }
        interfaceC4080Mo357.dismiss();
        return true;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m842() {
        m835();
        View view = this.f888;
        if (view.isEnabled() && !view.isLongClickable() && mo358()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f891 = true;
        }
    }
}
