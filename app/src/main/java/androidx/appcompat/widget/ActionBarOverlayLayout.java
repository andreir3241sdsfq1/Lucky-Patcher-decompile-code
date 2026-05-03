package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.InterfaceC0137;
import p028.C2377;
import p028.C2408;
import p028.C2426;
import p028.InterfaceC2341;
import p028.InterfaceC2498;
import p028.InterfaceC2500;
import p052.C2785;
import p052.C2790;
import p137.C4422;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0222, InterfaceC2341, InterfaceC2498, InterfaceC2500 {

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    static final int[] f617 = {C2785.f7700, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    final AnimatorListenerAdapter f618;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f619;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private final Runnable f620;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f621;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private final Runnable f622;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private ContentFrameLayout f623;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    ActionBarContainer f624;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private final C2408 f625;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private InterfaceC0223 f626;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Drawable f627;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f628;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f629;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f630;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f631;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    boolean f632;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f633;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int f634;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private final Rect f635;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private final Rect f636;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private final Rect f637;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private OverScroller f638;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private final Rect f639;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    ViewPropertyAnimator f640;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private final Rect f641;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private final Rect f642;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private final Rect f643;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private C2426 f644;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private C2426 f645;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private C2426 f646;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private C2426 f647;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private InterfaceC0149 f648;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$ʻ, reason: contains not printable characters */
    class C0146 extends AnimatorListenerAdapter {
        C0146() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f640 = null;
            actionBarOverlayLayout.f632 = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f640 = null;
            actionBarOverlayLayout.f632 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$ʼ, reason: contains not printable characters */
    class RunnableC0147 implements Runnable {
        RunnableC0147() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m565();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f640 = actionBarOverlayLayout.f624.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f618);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$ʽ, reason: contains not printable characters */
    class RunnableC0148 implements Runnable {
        RunnableC0148() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m565();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f640 = actionBarOverlayLayout.f624.animate().translationY(-ActionBarOverlayLayout.this.f624.getHeight()).setListener(ActionBarOverlayLayout.this.f618);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$ʾ, reason: contains not printable characters */
    public interface InterfaceC0149 {
        /* JADX INFO: renamed from: ʻ */
        void mo130(boolean z);

        /* JADX INFO: renamed from: ʼ */
        void mo131();

        /* JADX INFO: renamed from: ʽ */
        void mo132();

        /* JADX INFO: renamed from: ʾ */
        void mo134(int i);

        /* JADX INFO: renamed from: ʿ */
        void mo136();

        /* JADX INFO: renamed from: ˆ */
        void mo137();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$ʿ, reason: contains not printable characters */
    public static class C0150 extends ViewGroup.MarginLayoutParams {
        public C0150(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0150(int i, int i2) {
            super(i, i2);
        }

        public C0150(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f621 = 0;
        this.f635 = new Rect();
        this.f636 = new Rect();
        this.f637 = new Rect();
        this.f639 = new Rect();
        this.f641 = new Rect();
        this.f642 = new Rect();
        this.f643 = new Rect();
        C2426 c2426 = C2426.f6663;
        this.f644 = c2426;
        this.f645 = c2426;
        this.f646 = c2426;
        this.f647 = c2426;
        this.f618 = new C0146();
        this.f622 = new RunnableC0147();
        this.f620 = new RunnableC0148();
        m545(context);
        this.f625 = new C2408(this);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m540() {
        m565();
        this.f620.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m541(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$ʿ r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.C0150) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = 1
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = 1
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = 1
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            goto L36
        L35:
            r0 = r5
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.m541(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m542() {
        m565();
        this.f622.run();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private boolean m543(float f) {
        this.f638.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f638.getFinalY() > this.f624.getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private InterfaceC0223 m544(View view) {
        if (view instanceof InterfaceC0223) {
            return (InterfaceC0223) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private void m545(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f617);
        this.f619 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f627 = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f628 = context.getApplicationInfo().targetSdkVersion < 19;
        this.f638 = new OverScroller(context);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m546() {
        m565();
        postDelayed(this.f620, 600L);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m547() {
        m565();
        postDelayed(this.f622, 600L);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0150;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f627 == null || this.f628) {
            return;
        }
        int bottom = this.f624.getVisibility() == 0 ? (int) (this.f624.getBottom() + this.f624.getTranslationY() + 0.5f) : 0;
        this.f627.setBounds(0, bottom, getWidth(), this.f627.getIntrinsicHeight() + bottom);
        this.f627.draw(canvas);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        m567();
        boolean zM541 = m541(this.f624, rect, true, true, false, true);
        this.f639.set(rect);
        C0310.m1067(this, this.f639, this.f635);
        if (!this.f641.equals(this.f639)) {
            this.f641.set(this.f639);
            zM541 = true;
        }
        if (!this.f636.equals(this.f635)) {
            this.f636.set(this.f635);
            zM541 = true;
        }
        if (zM541) {
            requestLayout();
        }
        return true;
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f624;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f625.m6439();
    }

    public CharSequence getTitle() {
        m567();
        return this.f626.getTitle();
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m567();
        C2426 c2426M6473 = C2426.m6473(windowInsets, this);
        boolean zM541 = m541(this.f624, new Rect(c2426M6473.m6480(), c2426M6473.m6482(), c2426M6473.m6481(), c2426M6473.m6479()), true, true, false, true);
        C2377.m6344(this, c2426M6473, this.f635);
        Rect rect = this.f635;
        C2426 c2426M6484 = c2426M6473.m6484(rect.left, rect.top, rect.right, rect.bottom);
        this.f644 = c2426M6484;
        boolean z = true;
        if (!this.f645.equals(c2426M6484)) {
            this.f645 = this.f644;
            zM541 = true;
        }
        if (this.f636.equals(this.f635)) {
            z = zM541;
        } else {
            this.f636.set(this.f635);
        }
        if (z) {
            requestLayout();
        }
        return c2426M6473.m6474().m6476().m6475().m6491();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m545(getContext());
        C2377.m6312(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m565();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0150 c0150 = (C0150) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0150).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0150).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredHeight;
        m567();
        measureChildWithMargins(this.f624, i, 0, i2, 0);
        C0150 c0150 = (C0150) this.f624.getLayoutParams();
        int iMax = Math.max(0, this.f624.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0150).leftMargin + ((ViewGroup.MarginLayoutParams) c0150).rightMargin);
        int iMax2 = Math.max(0, this.f624.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0150).topMargin + ((ViewGroup.MarginLayoutParams) c0150).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f624.getMeasuredState());
        boolean z = (C2377.m6355(this) & 256) != 0;
        if (z) {
            measuredHeight = this.f619;
            if (this.f630 && this.f624.getTabContainer() != null) {
                measuredHeight += this.f619;
            }
        } else {
            measuredHeight = this.f624.getVisibility() != 8 ? this.f624.getMeasuredHeight() : 0;
        }
        this.f637.set(this.f635);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            this.f646 = this.f644;
        } else {
            this.f642.set(this.f639);
        }
        if (!this.f629 && !z) {
            Rect rect = this.f637;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            if (i3 >= 21) {
                this.f646 = this.f646.m6484(0, measuredHeight, 0, 0);
            }
        } else if (i3 >= 21) {
            this.f646 = new C2426.C2428(this.f646).m6495(C4422.m9890(this.f646.m6480(), this.f646.m6482() + measuredHeight, this.f646.m6481(), this.f646.m6479())).m6493();
        } else {
            Rect rect2 = this.f642;
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
        }
        m541(this.f623, this.f637, true, true, true, true);
        if (i3 >= 21 && !this.f647.equals(this.f646)) {
            C2426 c2426 = this.f646;
            this.f647 = c2426;
            C2377.m6346(this.f623, c2426);
        } else if (i3 < 21 && !this.f643.equals(this.f642)) {
            this.f643.set(this.f642);
            this.f623.m592(this.f642);
        }
        measureChildWithMargins(this.f623, i, 0, i2, 0);
        C0150 c01502 = (C0150) this.f623.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f623.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c01502).leftMargin + ((ViewGroup.MarginLayoutParams) c01502).rightMargin);
        int iMax4 = Math.max(iMax2, this.f623.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c01502).topMargin + ((ViewGroup.MarginLayoutParams) c01502).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f623.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f631 || !z) {
            return false;
        }
        if (m543(f2)) {
            m540();
        } else {
            m542();
        }
        this.f632 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f633 + i2;
        this.f633 = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f625.m6440(view, view2, i);
        this.f633 = getActionBarHideOffset();
        m565();
        InterfaceC0149 interfaceC0149 = this.f648;
        if (interfaceC0149 != null) {
            interfaceC0149.mo132();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f624.getVisibility() != 0) {
            return false;
        }
        return this.f631;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onStopNestedScroll(View view) {
        if (this.f631 && !this.f632) {
            if (this.f633 <= this.f624.getHeight()) {
                m547();
            } else {
                m546();
            }
        }
        InterfaceC0149 interfaceC0149 = this.f648;
        if (interfaceC0149 != null) {
            interfaceC0149.mo137();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        m567();
        int i2 = this.f634 ^ i;
        this.f634 = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        InterfaceC0149 interfaceC0149 = this.f648;
        if (interfaceC0149 != null) {
            interfaceC0149.mo130(!z2);
            if (z || !z2) {
                this.f648.mo131();
            } else {
                this.f648.mo136();
            }
        }
        if ((i2 & 256) == 0 || this.f648 == null) {
            return;
        }
        C2377.m6312(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f621 = i;
        InterfaceC0149 interfaceC0149 = this.f648;
        if (interfaceC0149 != null) {
            interfaceC0149.mo134(i);
        }
    }

    public void setActionBarHideOffset(int i) {
        m565();
        this.f624.setTranslationY(-Math.max(0, Math.min(i, this.f624.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0149 interfaceC0149) {
        this.f648 = interfaceC0149;
        if (getWindowToken() != null) {
            this.f648.mo134(this.f621);
            int i = this.f634;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                C2377.m6312(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f630 = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f631) {
            this.f631 = z;
            if (z) {
                return;
            }
            m565();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        m567();
        this.f626.setIcon(i);
    }

    public void setLogo(int i) {
        m567();
        this.f626.mo801(i);
    }

    public void setOverlayMode(boolean z) {
        this.f629 = z;
        this.f628 = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    public void setWindowCallback(Window.Callback callback) {
        m567();
        this.f626.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    public void setWindowTitle(CharSequence charSequence) {
        m567();
        this.f626.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo548(Menu menu, InterfaceC0137.InterfaceC0138 interfaceC0138) {
        m567();
        this.f626.mo789(menu, interfaceC0138);
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean mo549() {
        m567();
        return this.f626.mo790();
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean mo550() {
        m567();
        return this.f626.mo791();
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean mo551() {
        m567();
        return this.f626.mo792();
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean mo552() {
        m567();
        return this.f626.mo793();
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo553() {
        m567();
        this.f626.mo794();
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean mo554() {
        m567();
        return this.f626.mo795();
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void mo555(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void mo556(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void mo557(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void mo558(int i) {
        m567();
        if (i == 2) {
            this.f626.mo809();
        } else if (i == 5) {
            this.f626.mo811();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0222
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void mo559() {
        m567();
        this.f626.mo796();
    }

    @Override // p028.InterfaceC2500
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void mo560(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo561(view, i, i2, i3, i4, i5);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void mo561(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean mo562(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0150 generateDefaultLayoutParams() {
        return new C0150(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0150 generateLayoutParams(AttributeSet attributeSet) {
        return new C0150(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m565() {
        removeCallbacks(this.f622);
        removeCallbacks(this.f620);
        ViewPropertyAnimator viewPropertyAnimator = this.f640;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public boolean m566() {
        return this.f629;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m567() {
        if (this.f623 == null) {
            this.f623 = (ContentFrameLayout) findViewById(C2790.f7811);
            this.f624 = (ActionBarContainer) findViewById(C2790.f7813);
            this.f626 = m544(findViewById(C2790.f7809));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0150(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m567();
        this.f626.setIcon(drawable);
    }
}
