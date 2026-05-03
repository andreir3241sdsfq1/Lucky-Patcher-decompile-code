package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import p028.C2377;
import p052.C2794;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼי, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0235 extends ViewGroup {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f896;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f897;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f898;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f899;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f900;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f901;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private float f902;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f903;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int[] f904;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int[] f905;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Drawable f906;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f907;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int f908;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f909;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f910;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼי$ʻ, reason: contains not printable characters */
    public static class C0236 extends LinearLayout.LayoutParams {
        public C0236(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0236(int i, int i2) {
            super(i, i2);
        }

        public C0236(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public C0235(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m843(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewM853 = m853(i3);
            if (viewM853.getVisibility() != 8) {
                C0236 c0236 = (C0236) viewM853.getLayoutParams();
                if (((LinearLayout.LayoutParams) c0236).height == -1) {
                    int i4 = ((LinearLayout.LayoutParams) c0236).width;
                    ((LinearLayout.LayoutParams) c0236).width = viewM853.getMeasuredWidth();
                    measureChildWithMargins(viewM853, i2, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) c0236).width = i4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m844(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewM853 = m853(i3);
            if (viewM853.getVisibility() != 8) {
                C0236 c0236 = (C0236) viewM853.getLayoutParams();
                if (((LinearLayout.LayoutParams) c0236).width == -1) {
                    int i4 = ((LinearLayout.LayoutParams) c0236).height;
                    ((LinearLayout.LayoutParams) c0236).height = viewM853.getMeasuredHeight();
                    measureChildWithMargins(viewM853, iMakeMeasureSpec, 0, i2, 0);
                    ((LinearLayout.LayoutParams) c0236).height = i4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m845(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0236;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f897 < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f897;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f897 == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f898;
        if (this.f899 == 1 && (i = this.f900 & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f901) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f901;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((C0236) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f897;
    }

    public Drawable getDividerDrawable() {
        return this.f906;
    }

    public int getDividerPadding() {
        return this.f910;
    }

    public int getDividerWidth() {
        return this.f907;
    }

    public int getGravity() {
        return this.f900;
    }

    public int getOrientation() {
        return this.f899;
    }

    public int getShowDividers() {
        return this.f909;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f902;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f906 == null) {
            return;
        }
        if (this.f899 == 1) {
            m847(canvas);
        } else {
            m846(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f899 == 1) {
            m856(i, i2, i3, i4);
        } else {
            m855(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f899 == 1) {
            m860(i, i2);
        } else {
            m858(i, i2);
        }
    }

    public void setBaselineAligned(boolean z) {
        this.f896 = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f897 = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f906) {
            return;
        }
        this.f906 = drawable;
        if (drawable != null) {
            this.f907 = drawable.getIntrinsicWidth();
            this.f908 = drawable.getIntrinsicHeight();
        } else {
            this.f907 = 0;
            this.f908 = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.f910 = i;
    }

    public void setGravity(int i) {
        if (this.f900 != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f900 = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f900;
        if ((8388615 & i3) != i2) {
            this.f900 = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.f903 = z;
    }

    public void setOrientation(int i) {
        if (this.f899 != i) {
            this.f899 = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f909) {
            requestLayout();
        }
        this.f909 = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f900;
        if ((i3 & 112) != i2) {
            this.f900 = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f902 = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m846(Canvas canvas) {
        int right;
        int left;
        int i;
        int virtualChildCount = getVirtualChildCount();
        boolean zM1068 = C0310.m1068(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View viewM853 = m853(i2);
            if (viewM853 != null && viewM853.getVisibility() != 8 && m854(i2)) {
                C0236 c0236 = (C0236) viewM853.getLayoutParams();
                m849(canvas, zM1068 ? viewM853.getRight() + ((LinearLayout.LayoutParams) c0236).rightMargin : (viewM853.getLeft() - ((LinearLayout.LayoutParams) c0236).leftMargin) - this.f907);
            }
        }
        if (m854(virtualChildCount)) {
            View viewM8532 = m853(virtualChildCount - 1);
            if (viewM8532 != null) {
                C0236 c02362 = (C0236) viewM8532.getLayoutParams();
                if (zM1068) {
                    left = viewM8532.getLeft() - ((LinearLayout.LayoutParams) c02362).leftMargin;
                    i = this.f907;
                    right = left - i;
                } else {
                    right = viewM8532.getRight() + ((LinearLayout.LayoutParams) c02362).rightMargin;
                }
            } else if (zM1068) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.f907;
                right = left - i;
            }
            m849(canvas, right);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m847(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View viewM853 = m853(i);
            if (viewM853 != null && viewM853.getVisibility() != 8 && m854(i)) {
                m848(canvas, (viewM853.getTop() - ((LinearLayout.LayoutParams) ((C0236) viewM853.getLayoutParams())).topMargin) - this.f908);
            }
        }
        if (m854(virtualChildCount)) {
            View viewM8532 = m853(virtualChildCount - 1);
            m848(canvas, viewM8532 == null ? (getHeight() - getPaddingBottom()) - this.f908 : viewM8532.getBottom() + ((LinearLayout.LayoutParams) ((C0236) viewM8532.getLayoutParams())).bottomMargin);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m848(Canvas canvas, int i) {
        this.f906.setBounds(getPaddingLeft() + this.f910, i, (getWidth() - getPaddingRight()) - this.f910, this.f908 + i);
        this.f906.draw(canvas);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m849(Canvas canvas, int i) {
        this.f906.setBounds(i, getPaddingTop() + this.f910, this.f907 + i, (getHeight() - getPaddingBottom()) - this.f910);
        this.f906.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ˑ, reason: merged with bridge method [inline-methods] */
    public C0236 generateDefaultLayoutParams() {
        int i = this.f899;
        if (i == 0) {
            return new C0236(-2, -2);
        }
        if (i == 1) {
            return new C0236(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: י, reason: merged with bridge method [inline-methods] */
    public C0236 generateLayoutParams(AttributeSet attributeSet) {
        return new C0236(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ـ, reason: merged with bridge method [inline-methods] */
    public C0236 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0236(layoutParams);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    int m850(View view, int i) {
        return 0;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    int m851(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    int m852(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    View m853(int i) {
        return getChildAt(i);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    protected boolean m854(int i) {
        if (i == 0) {
            return (this.f909 & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f909 & 4) != 0;
        }
        if ((this.f909 & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m855(int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0235.m855(int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m856(int r18, int r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0235.m856(int, int, int, int):void");
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    void m857(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d5  */
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m858(int r39, int r40) {
        /*
            Method dump skipped, instruction units count: 1287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0235.m858(int, int):void");
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    int m859(int i) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x032d  */
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m860(int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0235.m860(int, int):void");
    }

    public C0235(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C0235(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f896 = true;
        this.f897 = -1;
        this.f898 = 0;
        this.f900 = 8388659;
        int[] iArr = C2794.f7959;
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, iArr, i, 0);
        C2377.m6313(this, context, iArr, attributeSet, c0298M1016.m1034(), i, 0);
        int iM1027 = c0298M1016.m1027(C2794.f7961, -1);
        if (iM1027 >= 0) {
            setOrientation(iM1027);
        }
        int iM10272 = c0298M1016.m1027(C2794.f7960, -1);
        if (iM10272 >= 0) {
            setGravity(iM10272);
        }
        boolean zM1017 = c0298M1016.m1017(C2794.f7962, true);
        if (!zM1017) {
            setBaselineAligned(zM1017);
        }
        this.f902 = c0298M1016.m1025(C2794.f7964, -1.0f);
        this.f897 = c0298M1016.m1027(C2794.f7963, -1);
        this.f903 = c0298M1016.m1017(C2794.f7968, false);
        setDividerDrawable(c0298M1016.m1023(C2794.f7965));
        this.f909 = c0298M1016.m1027(C2794.f7969, 0);
        this.f910 = c0298M1016.m1022(C2794.f7967, 0);
        c0298M1016.m1036();
    }
}
