package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.appbar.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0981<V extends View> extends CoordinatorLayout.AbstractC0407<V> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C0982 f3370;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f3371;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f3372;

    public C0981() {
        this.f3371 = 0;
        this.f3372 = 0;
    }

    /* JADX INFO: renamed from: ʼʼ */
    public int mo3656() {
        C0982 c0982 = this.f3370;
        if (c0982 != null) {
            return c0982.m3686();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʾʾ */
    public boolean mo3657(int i) {
        C0982 c0982 = this.f3370;
        if (c0982 != null) {
            return c0982.m3689(i);
        }
        this.f3371 = i;
        return false;
    }

    /* JADX INFO: renamed from: ʿʿ */
    protected void mo3679(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m1305(v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˏ */
    public boolean mo1336(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo3679(coordinatorLayout, v, i);
        if (this.f3370 == null) {
            this.f3370 = new C0982(v);
        }
        this.f3370.m3687();
        this.f3370.m3685();
        int i2 = this.f3371;
        if (i2 != 0) {
            this.f3370.m3689(i2);
            this.f3371 = 0;
        }
        int i3 = this.f3372;
        if (i3 == 0) {
            return true;
        }
        this.f3370.m3688(i3);
        this.f3372 = 0;
        return true;
    }

    public C0981(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3371 = 0;
        this.f3372 = 0;
    }
}
