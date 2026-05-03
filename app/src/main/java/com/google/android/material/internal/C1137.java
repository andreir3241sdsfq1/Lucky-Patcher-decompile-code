package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import p028.C2377;
import p028.C2495;
import p053.C2800;
import p053.C2805;

/* JADX INFO: renamed from: com.google.android.material.internal.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1137 extends ViewGroup {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f3995;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f3996;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f3997;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f3998;

    public C1137(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int m4475(int i, int i2, int i3) {
        return i2 != Integer.MIN_VALUE ? i2 != 1073741824 ? i3 : i : Math.min(i3, i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m4476(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2805.f8415, 0, 0);
        this.f3995 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8418, 0);
        this.f3996 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8417, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    protected int getItemSpacing() {
        return this.f3996;
    }

    protected int getLineSpacing() {
        return this.f3995;
    }

    protected int getRowCount() {
        return this.f3998;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iM6598;
        int iM6599;
        if (getChildCount() == 0) {
            this.f3998 = 0;
            return;
        }
        this.f3998 = 1;
        boolean z2 = C2377.m6297(this) == 1;
        int paddingRight = z2 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z2 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i5 = (i3 - i) - paddingLeft;
        int measuredWidth = paddingRight;
        int i6 = paddingTop;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(C2800.f8242, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM6599 = C2495.m6599(marginLayoutParams);
                    iM6598 = C2495.m6598(marginLayoutParams);
                } else {
                    iM6598 = 0;
                    iM6599 = 0;
                }
                int measuredWidth2 = measuredWidth + iM6599 + childAt.getMeasuredWidth();
                if (!this.f3997 && measuredWidth2 > i5) {
                    i6 = this.f3995 + paddingTop;
                    this.f3998++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(C2800.f8242, Integer.valueOf(this.f3998 - 1));
                int i8 = measuredWidth + iM6599;
                int measuredWidth3 = childAt.getMeasuredWidth() + i8;
                int measuredHeight = childAt.getMeasuredHeight() + i6;
                if (z2) {
                    childAt.layout(i5 - measuredWidth3, i6, (i5 - measuredWidth) - iM6599, measuredHeight);
                } else {
                    childAt.layout(i8, i6, measuredWidth3, measuredHeight);
                }
                measuredWidth += iM6599 + iM6598 + childAt.getMeasuredWidth() + this.f3996;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i5 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i5 - getPaddingRight();
        int i6 = paddingTop;
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i3 = marginLayoutParams.leftMargin;
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                int i9 = paddingLeft2;
                if (paddingLeft2 + i3 + childAt.getMeasuredWidth() <= paddingRight || mo3969()) {
                    paddingLeft = i9;
                } else {
                    paddingLeft = getPaddingLeft();
                    i6 = this.f3995 + paddingTop;
                }
                int measuredWidth = paddingLeft + i3 + childAt.getMeasuredWidth();
                int measuredHeight = i6 + childAt.getMeasuredHeight();
                if (measuredWidth > i7) {
                    i7 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i3 + i4 + childAt.getMeasuredWidth() + this.f3996;
                if (i8 == getChildCount() - 1) {
                    i7 += i4;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(m4475(size, mode, i7 + getPaddingRight()), m4475(size2, mode2, paddingTop + getPaddingBottom()));
    }

    protected void setItemSpacing(int i) {
        this.f3996 = i;
    }

    protected void setLineSpacing(int i) {
        this.f3995 = i;
    }

    public void setSingleLine(boolean z) {
        this.f3997 = z;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m4477(View view) {
        Object tag = view.getTag(C2800.f8242);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʽ */
    public boolean mo3969() {
        return this.f3997;
    }

    public C1137(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3997 = false;
        m4476(context, attributeSet);
    }
}
