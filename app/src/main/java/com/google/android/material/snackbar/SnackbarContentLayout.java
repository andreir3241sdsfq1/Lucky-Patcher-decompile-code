package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import p028.C2377;
import p053.C2798;
import p053.C2800;
import p053.C2805;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private TextView f4096;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Button f4097;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f4098;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f4099;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8585);
        this.f4098 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8586, -1);
        this.f4099 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8593, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static void m4582(View view, int i, int i2) {
        if (C2377.m6363(view)) {
            C2377.m6329(view, C2377.m6343(view), i, C2377.m6361(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean m4583(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f4096.getPaddingTop() == i2 && this.f4096.getPaddingBottom() == i3) {
            return z;
        }
        m4582(this.f4096, i2, i3);
        return true;
    }

    public Button getActionView() {
        return this.f4097;
    }

    public TextView getMessageView() {
        return this.f4096;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f4096 = (TextView) findViewById(C2800.f8244);
        this.f4097 = (Button) findViewById(C2800.f8246);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f4098 > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.f4098;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2798.f8197);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C2798.f8195);
        boolean z = this.f4096.getLayout().getLineCount() > 1;
        if (!z || this.f4099 <= 0 || this.f4097.getMeasuredWidth() <= this.f4099) {
            if (!z) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m4583(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m4583(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setMaxInlineActionWidth(int i) {
        this.f4099 = i;
    }
}
