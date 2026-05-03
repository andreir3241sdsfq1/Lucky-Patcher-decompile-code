package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p028.C2377;
import p028.C2426;
import p028.C2480;
import p142.C4491;

/* JADX INFO: renamed from: com.google.android.material.appbar.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0980 extends C0981<View> {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final Rect f3366;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final Rect f3367;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f3368;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f3369;

    public AbstractC0980() {
        this.f3366 = new Rect();
        this.f3367 = new Rect();
        this.f3368 = 0;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private static int m3678(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    @Override // com.google.android.material.appbar.C0981
    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    protected void mo3679(CoordinatorLayout coordinatorLayout, View view, int i) {
        View viewMo3663 = mo3663(coordinatorLayout.m1316(view));
        if (viewMo3663 == null) {
            super.mo3679(coordinatorLayout, view, i);
            this.f3368 = 0;
            return;
        }
        CoordinatorLayout.C0410 c0410 = (CoordinatorLayout.C0410) view.getLayoutParams();
        Rect rect = this.f3366;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0410).leftMargin, viewMo3663.getBottom() + ((ViewGroup.MarginLayoutParams) c0410).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0410).rightMargin, ((coordinatorLayout.getHeight() + viewMo3663.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0410).bottomMargin);
        C2426 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && C2377.m6381(coordinatorLayout) && !C2377.m6381(view)) {
            rect.left += lastWindowInsets.m6480();
            rect.right -= lastWindowInsets.m6481();
        }
        Rect rect2 = this.f3367;
        C2480.m6576(m3678(c0410.f1821), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
        int iM3680 = m3680(viewMo3663);
        view.layout(rect2.left, rect2.top - iM3680, rect2.right, rect2.bottom - iM3680);
        this.f3368 = rect2.top - viewMo3663.getBottom();
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    final int m3680(View view) {
        if (this.f3369 == 0) {
            return 0;
        }
        float fMo3661 = mo3661(view);
        int i = this.f3369;
        return C4491.m10044((int) (fMo3661 * i), 0, i);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public final int m3681() {
        return this.f3369;
    }

    /* JADX INFO: renamed from: ˉˉ */
    float mo3661(View view) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    final int m3682() {
        return this.f3368;
    }

    /* JADX INFO: renamed from: ˋˋ */
    int mo3662(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public final void m3683(int i) {
        this.f3369 = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˑ */
    public boolean mo1337(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View viewMo3663;
        C2426 lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (viewMo3663 = mo3663(coordinatorLayout.m1316(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (C2377.m6381(viewMo3663) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m6482() + lastWindowInsets.m6479();
        }
        int iMo3662 = size + mo3662(viewMo3663);
        int measuredHeight = viewMo3663.getMeasuredHeight();
        if (m3684()) {
            view.setTranslationY(-measuredHeight);
        } else {
            iMo3662 -= measuredHeight;
        }
        coordinatorLayout.m1307(view, i, i2, View.MeasureSpec.makeMeasureSpec(iMo3662, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    protected boolean m3684() {
        return false;
    }

    /* JADX INFO: renamed from: ــ */
    abstract View mo3663(List<View> list);

    public AbstractC0980(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3366 = new Rect();
        this.f3367 = new Rect();
        this.f3368 = 0;
    }
}
