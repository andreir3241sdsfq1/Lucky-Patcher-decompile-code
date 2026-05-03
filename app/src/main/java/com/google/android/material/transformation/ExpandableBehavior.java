package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p028.C2377;
import p064.InterfaceC2845;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0407<View> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f4370;

    /* JADX INFO: renamed from: com.google.android.material.transformation.ExpandableBehavior$ʻ, reason: contains not printable characters */
    class ViewTreeObserverOnPreDrawListenerC1274 implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f4371;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f4372;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2845 f4373;

        ViewTreeObserverOnPreDrawListenerC1274(View view, int i, InterfaceC2845 interfaceC2845) {
            this.f4371 = view;
            this.f4372 = i;
            this.f4373 = interfaceC2845;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f4371.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f4370 == this.f4372) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                InterfaceC2845 interfaceC2845 = this.f4373;
                expandableBehavior.mo4855((View) interfaceC2845, this.f4371, interfaceC2845.mo4304(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f4370 = 0;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private boolean m4853(boolean z) {
        if (!z) {
            return this.f4370 == 1;
        }
        int i = this.f4370;
        return i == 0 || i == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    protected InterfaceC2845 m4854(CoordinatorLayout coordinatorLayout, View view) {
        List<View> listM1316 = coordinatorLayout.m1316(view);
        int size = listM1316.size();
        for (int i = 0; i < size; i++) {
            View view2 = listM1316.get(i);
            if (mo1329(coordinatorLayout, view, view2)) {
                return (InterfaceC2845) view2;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʿ */
    public abstract boolean mo1329(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˉ */
    public boolean mo1332(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC2845 interfaceC2845 = (InterfaceC2845) view2;
        if (!m4853(interfaceC2845.mo4304())) {
            return false;
        }
        this.f4370 = interfaceC2845.mo4304() ? 1 : 2;
        return mo4855((View) interfaceC2845, view, interfaceC2845.mo4304(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˏ */
    public boolean mo1336(CoordinatorLayout coordinatorLayout, View view, int i) {
        InterfaceC2845 interfaceC2845M4854;
        if (C2377.m6375(view) || (interfaceC2845M4854 = m4854(coordinatorLayout, view)) == null || !m4853(interfaceC2845M4854.mo4304())) {
            return false;
        }
        int i2 = interfaceC2845M4854.mo4304() ? 1 : 2;
        this.f4370 = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC1274(view, i2, interfaceC2845M4854));
        return false;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    protected abstract boolean mo4855(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4370 = 0;
    }
}
