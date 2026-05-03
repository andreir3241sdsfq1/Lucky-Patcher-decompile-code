package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.C1188;

/* JADX INFO: renamed from: com.google.android.material.snackbar.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1183 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C1188.InterfaceC1190 f4100;

    public C1183(SwipeDismissBehavior<?> swipeDismissBehavior) {
        swipeDismissBehavior.m3704(0.1f);
        swipeDismissBehavior.m3705(0.6f);
        swipeDismissBehavior.m3706(0);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m4584(View view) {
        return view instanceof C1186;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m4585(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (coordinatorLayout.m1317(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                C1188.m4588().m4592(this.f4100);
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            C1188.m4588().m4593(this.f4100);
        }
    }
}
