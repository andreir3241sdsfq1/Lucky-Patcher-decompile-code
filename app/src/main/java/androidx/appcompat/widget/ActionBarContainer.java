package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p028.C2377;
import p052.C2790;
import p052.C2794;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f593;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private View f594;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private View f595;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private View f596;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    Drawable f597;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    Drawable f598;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    Drawable f599;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    boolean f600;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    boolean f601;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f602;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C2377.m6318(this, new C0256(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2794.f7888);
        this.f597 = typedArrayObtainStyledAttributes.getDrawable(C2794.f7914);
        this.f598 = typedArrayObtainStyledAttributes.getDrawable(C2794.f7966);
        this.f602 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2794.f8109, -1);
        boolean z = true;
        if (getId() == C2790.f7837) {
            this.f600 = true;
            this.f599 = typedArrayObtainStyledAttributes.getDrawable(C2794.f7940);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f600 ? this.f597 != null || this.f598 != null : this.f599 != null) {
            z = false;
        }
        setWillNotDraw(z);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int m531(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean m532(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f597;
        if (drawable != null && drawable.isStateful()) {
            this.f597.setState(getDrawableState());
        }
        Drawable drawable2 = this.f598;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f598.setState(getDrawableState());
        }
        Drawable drawable3 = this.f599;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f599.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f594;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f597;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f598;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f599;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f595 = findViewById(C2790.f7809);
        this.f596 = findViewById(C2790.f7819);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f593 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f594;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i5 = layoutParams.bottomMargin;
            view.layout(i, measuredHeight2 - i5, i3, measuredHeight - i5);
        }
        if (this.f600) {
            Drawable drawable2 = this.f599;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f597 != null) {
                if (this.f595.getVisibility() == 0) {
                    this.f597.setBounds(this.f595.getLeft(), this.f595.getTop(), this.f595.getRight(), this.f595.getBottom());
                } else {
                    View view2 = this.f596;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f597.setBounds(0, 0, 0, 0);
                    } else {
                        this.f597.setBounds(this.f596.getLeft(), this.f596.getTop(), this.f596.getRight(), this.f596.getBottom());
                    }
                }
                z3 = true;
            }
            this.f601 = z4;
            if (!z4 || (drawable = this.f598) == null) {
                z2 = z3;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (this.f595 == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.f602) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f595 == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view = this.f594;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!m532(this.f595) ? m531(this.f595) : !m532(this.f596) ? m531(this.f596) : 0) + m531(this.f594), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f597;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f597);
        }
        this.f597 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f595;
            if (view != null) {
                this.f597.setBounds(view.getLeft(), this.f595.getTop(), this.f595.getRight(), this.f595.getBottom());
            }
        }
        boolean z = false;
        if (!this.f600 ? !(this.f597 != null || this.f598 != null) : this.f599 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f599;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f599);
        }
        this.f599 = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f600 && (drawable2 = this.f599) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f600 ? !(this.f597 != null || this.f598 != null) : this.f599 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f598;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f598);
        }
        this.f598 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f601 && (drawable2 = this.f598) != null) {
                drawable2.setBounds(this.f594.getLeft(), this.f594.getTop(), this.f594.getRight(), this.f594.getBottom());
            }
        }
        boolean z = false;
        if (!this.f600 ? !(this.f597 != null || this.f598 != null) : this.f599 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(C0284 c0284) {
        View view = this.f594;
        if (view != null) {
            removeView(view);
        }
        this.f594 = c0284;
        if (c0284 != null) {
            addView(c0284);
            ViewGroup.LayoutParams layoutParams = c0284.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            c0284.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.f593 = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f597;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f598;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f599;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f597 && !this.f600) || (drawable == this.f598 && this.f601) || ((drawable == this.f599 && this.f600) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }
}
