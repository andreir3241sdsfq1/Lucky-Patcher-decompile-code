package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.C1170;
import com.google.android.material.internal.C1171;
import p028.C2377;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p071.C2872;
import p071.C2876;
import p073.C2903;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private static final int f3352 = C2804.f8337;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private boolean f3353;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private boolean f3354;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private Integer f3355;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8153);
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private Pair<Integer, Integer> m3669(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private void m3670(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i += iMax;
            i2 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i, view.getTop(), i2, view.getBottom());
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private void m3671() {
        if (this.f3353 || this.f3354) {
            TextView textViewM4563 = C1171.m4563(this);
            TextView textViewM4561 = C1171.m4561(this);
            if (textViewM4563 == null && textViewM4561 == null) {
                return;
            }
            Pair<Integer, Integer> pairM3669 = m3669(textViewM4563, textViewM4561);
            if (this.f3353 && textViewM4563 != null) {
                m3670(textViewM4563, pairM3669);
            }
            if (!this.f3354 || textViewM4561 == null) {
                return;
            }
            m3670(textViewM4561, pairM3669);
        }
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private void m3672(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            C2872 c2872 = new C2872();
            c2872.m7673(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            c2872.m7667(context);
            c2872.m7682(C2377.m6376(this));
            C2377.m6318(this, c2872);
        }
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private Drawable m3673(Drawable drawable) {
        if (drawable == null || this.f3355 == null) {
            return drawable;
        }
        Drawable drawableM10029 = C4470.m10029(drawable);
        C4470.m10025(drawableM10029, this.f3355.intValue());
        return drawableM10029;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2876.m7694(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m3671();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2876.m7693(this, f);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m3673(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.f3355 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.f3354 != z) {
            this.f3354 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.f3353 != z) {
            this.f3353 = z;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        int i2 = f3352;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayM4559 = C1170.m4559(context2, attributeSet, C2805.f8513, i, i2, new int[0]);
        int i3 = C2805.f8514;
        if (typedArrayM4559.hasValue(i3)) {
            setNavigationIconTint(typedArrayM4559.getColor(i3, -1));
        }
        this.f3353 = typedArrayM4559.getBoolean(C2805.f8516, false);
        this.f3354 = typedArrayM4559.getBoolean(C2805.f8515, false);
        typedArrayM4559.recycle();
        m3672(context2);
    }
}
