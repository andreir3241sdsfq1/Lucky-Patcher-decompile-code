package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import p028.C2377;
import p028.C2403;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class ViewOnLongClickListenerC0304 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static ViewOnLongClickListenerC0304 f1091;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static ViewOnLongClickListenerC0304 f1092;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final View f1093;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final CharSequence f1094;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f1095;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final Runnable f1096 = new RunnableC0305();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final Runnable f1097 = new RunnableC0306();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f1098;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f1099;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private C0307 f1100;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f1101;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽﹳ$ʻ, reason: contains not printable characters */
    class RunnableC0305 implements Runnable {
        RunnableC0305() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnLongClickListenerC0304.this.m1057(false);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽﹳ$ʼ, reason: contains not printable characters */
    class RunnableC0306 implements Runnable {
        RunnableC0306() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnLongClickListenerC0304.this.m1056();
        }
    }

    private ViewOnLongClickListenerC0304(View view, CharSequence charSequence) {
        this.f1093 = view;
        this.f1094 = charSequence;
        this.f1095 = C2403.m6432(ViewConfiguration.get(view.getContext()));
        m1051();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m1050() {
        this.f1093.removeCallbacks(this.f1096);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m1051() {
        this.f1098 = Integer.MAX_VALUE;
        this.f1099 = Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m1052() {
        this.f1093.postDelayed(this.f1096, ViewConfiguration.getLongPressTimeout());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static void m1053(ViewOnLongClickListenerC0304 viewOnLongClickListenerC0304) {
        ViewOnLongClickListenerC0304 viewOnLongClickListenerC03042 = f1091;
        if (viewOnLongClickListenerC03042 != null) {
            viewOnLongClickListenerC03042.m1050();
        }
        f1091 = viewOnLongClickListenerC0304;
        if (viewOnLongClickListenerC0304 != null) {
            viewOnLongClickListenerC0304.m1052();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m1054(View view, CharSequence charSequence) {
        ViewOnLongClickListenerC0304 viewOnLongClickListenerC0304 = f1091;
        if (viewOnLongClickListenerC0304 != null && viewOnLongClickListenerC0304.f1093 == view) {
            m1053(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC0304(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC0304 viewOnLongClickListenerC03042 = f1092;
        if (viewOnLongClickListenerC03042 != null && viewOnLongClickListenerC03042.f1093 == view) {
            viewOnLongClickListenerC03042.m1056();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean m1055(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f1098) <= this.f1095 && Math.abs(y - this.f1099) <= this.f1095) {
            return false;
        }
        this.f1098 = x;
        this.f1099 = y;
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1100 != null && this.f1101) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1093.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m1051();
                m1056();
            }
        } else if (this.f1093.isEnabled() && this.f1100 == null && m1055(motionEvent)) {
            m1053(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1098 = view.getWidth() / 2;
        this.f1099 = view.getHeight() / 2;
        m1057(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m1056();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m1056() {
        if (f1092 == this) {
            f1092 = null;
            C0307 c0307 = this.f1100;
            if (c0307 != null) {
                c0307.m1060();
                this.f1100 = null;
                m1051();
                this.f1093.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1091 == this) {
            m1053(null);
        }
        this.f1093.removeCallbacks(this.f1097);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m1057(boolean z) {
        long longPressTimeout;
        long j;
        long j2;
        if (C2377.m6373(this.f1093)) {
            m1053(null);
            ViewOnLongClickListenerC0304 viewOnLongClickListenerC0304 = f1092;
            if (viewOnLongClickListenerC0304 != null) {
                viewOnLongClickListenerC0304.m1056();
            }
            f1092 = this;
            this.f1101 = z;
            C0307 c0307 = new C0307(this.f1093.getContext());
            this.f1100 = c0307;
            c0307.m1062(this.f1093, this.f1098, this.f1099, this.f1101, this.f1094);
            this.f1093.addOnAttachStateChangeListener(this);
            if (this.f1101) {
                j2 = 2500;
            } else {
                if ((C2377.m6355(this.f1093) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            this.f1093.removeCallbacks(this.f1097);
            this.f1093.postDelayed(this.f1097, j2);
        }
    }
}
