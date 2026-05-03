package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0391;
import androidx.constraintlayout.widget.ConstraintLayout;
import p028.C2377;
import p053.C2800;
import p053.C2802;
import p053.C2805;
import p071.C2872;
import p071.C2877;

/* JADX INFO: renamed from: com.google.android.material.timepicker.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1270 extends ConstraintLayout {

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private C2872 f4359;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final Runnable f4360;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private int f4361;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ʽ$ʻ, reason: contains not printable characters */
    class RunnableC1271 implements Runnable {
        RunnableC1271() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1270.this.m4846();
        }
    }

    public C1270(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private Drawable m4842() {
        C2872 c2872 = new C2872();
        this.f4359 = c2872;
        c2872.m7680(new C2877(0.5f));
        this.f4359.m7673(ColorStateList.valueOf(-1));
        return this.f4359;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private static boolean m4843(View view) {
        return "skip".equals(view.getTag());
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m4844() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f4360);
            handler.post(this.f4360);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(C2377.m6352());
        }
        m4844();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        m4846();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m4844();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f4359.m7673(ColorStateList.valueOf(i));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public int m4845() {
        return this.f4361;
    }

    /* JADX INFO: renamed from: ⁱ */
    public void mo4821(int i) {
        this.f4361 = i;
        m4846();
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    protected void m4846() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (m4843(getChildAt(i2))) {
                i++;
            }
        }
        C0391 c0391 = new C0391();
        c0391.m1252(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            int i4 = C2800.f8239;
            if (id != i4 && !m4843(childAt)) {
                c0391.m1254(childAt.getId(), i4, this.f4361, f);
                f += 360.0f / (childCount - i);
            }
        }
        c0391.m1248(this);
    }

    public C1270(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C2802.f8289, this);
        C2377.m6318(this, m4842());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8559, i, 0);
        this.f4361 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8560, 0);
        this.f4360 = new RunnableC1271();
        typedArrayObtainStyledAttributes.recycle();
    }
}
