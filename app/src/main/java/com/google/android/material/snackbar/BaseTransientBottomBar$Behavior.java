package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final C1183 f4095 = new C1183(this);

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    /* JADX INFO: renamed from: ʼʼ */
    public boolean mo3703(View view) {
        return this.f4095.m4584(view);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˎ */
    public boolean mo1335(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f4095.m4585(coordinatorLayout, view, motionEvent);
        return super.mo1335(coordinatorLayout, view, motionEvent);
    }
}
