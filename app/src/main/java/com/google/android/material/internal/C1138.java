package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.C0235;
import p053.C2805;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: com.google.android.material.internal.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1138 extends C0235 {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private Drawable f3999;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private final Rect f4000;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private final Rect f4001;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int f4002;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    protected boolean f4003;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    boolean f4004;

    public C1138(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f3999;
        if (drawable != null) {
            if (this.f4004) {
                this.f4004 = false;
                Rect rect = this.f4000;
                Rect rect2 = this.f4001;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f4003) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f4002, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f3999;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3999;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f3999.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f3999;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f4002;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3999;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.C0235, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f4004 = z | this.f4004;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f4004 = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f3999;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f3999);
            }
            this.f3999 = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f4002 == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.f4002 != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f4002 = i;
            if (i == 119 && this.f3999 != null) {
                this.f3999.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3999;
    }

    public C1138(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4000 = new Rect();
        this.f4001 = new Rect();
        this.f4002 = R.styleable.AppCompatTheme_windowActionModeOverlay;
        this.f4003 = true;
        this.f4004 = false;
        TypedArray typedArrayM4559 = C1170.m4559(context, attributeSet, C2805.f8422, i, 0, new int[0]);
        this.f4002 = typedArrayM4559.getInt(C2805.f8424, this.f4002);
        Drawable drawable = typedArrayM4559.getDrawable(C2805.f8423);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f4003 = typedArrayM4559.getBoolean(C2805.f8425, true);
        typedArrayM4559.recycle();
    }
}
