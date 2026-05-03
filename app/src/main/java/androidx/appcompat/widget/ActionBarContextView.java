package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0128;
import p028.C2377;
import p028.C2417;
import p052.C2785;
import p052.C2790;
import p052.C2791;
import p052.C2794;
import p105.AbstractC4047;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC0184 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private CharSequence f603;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private CharSequence f604;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private View f605;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private View f606;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private View f607;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private LinearLayout f608;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private TextView f609;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private TextView f610;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f611;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f612;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f613;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int f614;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContextView$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC0145 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AbstractC4047 f615;

        ViewOnClickListenerC0145(AbstractC4047 abstractC4047) {
            this.f615 = abstractC4047;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f615.mo150();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m533() {
        if (this.f608 == null) {
            LayoutInflater.from(getContext()).inflate(C2791.f7851, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f608 = linearLayout;
            this.f609 = (TextView) linearLayout.findViewById(C2790.f7817);
            this.f610 = (TextView) this.f608.findViewById(C2790.f7815);
            if (this.f611 != 0) {
                this.f609.setTextAppearance(getContext(), this.f611);
            }
            if (this.f612 != 0) {
                this.f610.setTextAppearance(getContext(), this.f612);
            }
        }
        this.f609.setText(this.f603);
        this.f610.setText(this.f604);
        boolean z = !TextUtils.isEmpty(this.f603);
        boolean z2 = !TextUtils.isEmpty(this.f604);
        this.f610.setVisibility(z2 ? 0 : 8);
        this.f608.setVisibility((z || z2) ? 0 : 8);
        if (this.f608.getParent() == null) {
            addView(this.f608);
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0184
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0184
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f604;
    }

    public CharSequence getTitle() {
        return this.f603;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0313 c0313 = this.f815;
        if (c0313 != null) {
            c0313.m1080();
            this.f815.m1083();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0184, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f603);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean zM1068 = C0310.m1068(this);
        int paddingRight = zM1068 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f605;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f605.getLayoutParams();
            int i5 = zM1068 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = zM1068 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM692 = AbstractC0184.m692(paddingRight, i5, zM1068);
            paddingRight = AbstractC0184.m692(iM692 + m694(this.f605, iM692, paddingTop, paddingTop2, zM1068), i6, zM1068);
        }
        int iM694 = paddingRight;
        LinearLayout linearLayout = this.f608;
        if (linearLayout != null && this.f607 == null && linearLayout.getVisibility() != 8) {
            iM694 += m694(this.f608, iM694, paddingTop, paddingTop2, zM1068);
        }
        int i7 = iM694;
        View view2 = this.f607;
        if (view2 != null) {
            m694(view2, i7, paddingTop, paddingTop2, zM1068);
        }
        int paddingLeft = zM1068 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f814;
        if (actionMenuView != null) {
            m694(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM1068);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.f816;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f605;
        if (view != null) {
            int iM693 = m693(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f605.getLayoutParams();
            paddingLeft = iM693 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f814;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m693(this.f814, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f608;
        if (linearLayout != null && this.f607 == null) {
            if (this.f613) {
                this.f608.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f608.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.f608.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = m693(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f607;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.f607.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.f816 > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // androidx.appcompat.widget.AbstractC0184, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0184
    public void setContentHeight(int i) {
        this.f816 = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f607;
        if (view2 != null) {
            removeView(view2);
        }
        this.f607 = view;
        if (view != null && (linearLayout = this.f608) != null) {
            removeView(linearLayout);
            this.f608 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f604 = charSequence;
        m533();
    }

    public void setTitle(CharSequence charSequence) {
        this.f603 = charSequence;
        m533();
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f613) {
            requestLayout();
        }
        this.f613 = z;
    }

    @Override // androidx.appcompat.widget.AbstractC0184, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.appcompat.widget.AbstractC0184
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ C2417 mo534(int i, long j) {
        return super.mo534(i, j);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m535() {
        if (this.f605 == null) {
            m538();
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m536(AbstractC4047 abstractC4047) {
        View view = this.f605;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f614, (ViewGroup) this, false);
            this.f605 = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f605);
        }
        View viewFindViewById = this.f605.findViewById(C2790.f7825);
        this.f606 = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC0145(abstractC4047));
        C0128 c0128 = (C0128) abstractC4047.mo152();
        C0313 c0313 = this.f815;
        if (c0313 != null) {
            c0313.m1091();
        }
        C0313 c03132 = new C0313(getContext());
        this.f815 = c03132;
        c03132.m1087(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c0128.m442(this.f815, this.f813);
        ActionMenuView actionMenuView = (ActionMenuView) this.f815.mo382(this);
        this.f814 = actionMenuView;
        C2377.m6318(actionMenuView, null);
        addView(this.f814, layoutParams);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m537() {
        return this.f613;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m538() {
        removeAllViews();
        this.f607 = null;
        this.f814 = null;
        this.f815 = null;
        View view = this.f606;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean m539() {
        C0313 c0313 = this.f815;
        if (c0313 != null) {
            return c0313.m1089();
        }
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7716);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, C2794.f8139, i, 0);
        C2377.m6318(this, c0298M1016.m1023(C2794.f8140));
        this.f611 = c0298M1016.m1030(C2794.f7943, 0);
        this.f612 = c0298M1016.m1030(C2794.f7889, 0);
        this.f816 = c0298M1016.m1029(C2794.f8126, 0);
        this.f614 = c0298M1016.m1030(C2794.f8124, C2791.f7854);
        c0298M1016.m1036();
    }
}
