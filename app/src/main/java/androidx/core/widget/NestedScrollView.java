package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import p028.C2377;
import p028.C2408;
import p028.C2447;
import p028.C2514;
import p028.InterfaceC2500;
import p028.InterfaceC2513;
import p102.C3968;
import p102.C3983;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC2500, InterfaceC2513 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long f1971;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Rect f1972;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private OverScroller f1973;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private EdgeEffect f1974;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private EdgeEffect f1975;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f1976;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f1977;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f1978;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private View f1979;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f1980;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private VelocityTracker f1981;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f1982;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f1983;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f1984;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f1985;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f1986;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private InterfaceC0518 f1987;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f1988;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private final int[] f1989;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private final int[] f1990;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int f1991;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f1992;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private C0519 f1993;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private final C2408 f1994;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final C2514 f1995;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private float f1996;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private static final C0517 f1970 = new C0517();

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private static final int[] f1969 = {R.attr.fillViewport};

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$ʻ, reason: contains not printable characters */
    static class C0517 extends C2447 {
        C0517() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void mo1608(View view, AccessibilityEvent accessibilityEvent) {
            super.mo1608(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            C3983.m8815(accessibilityEvent, nestedScrollView.getScrollX());
            C3983.m8816(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void mo1609(View view, C3968 c3968) {
            int scrollRange;
            super.mo1609(view, c3968);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c3968.m8734(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c3968.m8752(true);
            if (nestedScrollView.getScrollY() > 0) {
                c3968.m8756(C3968.C3969.f10842);
                c3968.m8756(C3968.C3969.f10814);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                c3968.m8756(C3968.C3969.f10840);
                c3968.m8756(C3968.C3969.f10815);
            }
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public boolean mo1610(View view, int i, Bundle bundle) {
            if (super.mo1610(view, i, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i != 4096) {
                if (i == 8192 || i == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m1600(0, iMax, true);
                    return true;
                }
                if (i != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m1600(0, iMin, true);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$ʼ, reason: contains not printable characters */
    public interface InterfaceC0518 {
        /* JADX INFO: renamed from: ʻ */
        void mo74(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$ʽ, reason: contains not printable characters */
    static class C0519 extends View.BaseSavedState {
        public static final Parcelable.Creator<C0519> CREATOR = new C0520();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int f1997;

        /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$ʽ$ʻ, reason: contains not printable characters */
        class C0520 implements Parcelable.Creator<C0519> {
            C0520() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0519 createFromParcel(Parcel parcel) {
                return new C0519(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0519[] newArray(int i) {
                return new C0519[i];
            }
        }

        C0519(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f1997 + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1997);
        }

        C0519(Parcel parcel) {
            super(parcel);
            this.f1997 = parcel.readInt();
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f1996 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f1996 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f1996;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m1571() {
        this.f1973.abortAnimation();
        m1606(1);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m1572(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f1995.m6631(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean m1573() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private void m1574(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1988) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f1976 = (int) motionEvent.getY(i);
            this.f1988 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f1981;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static int m1575(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private void m1576() {
        VelocityTracker velocityTracker = this.f1981;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1981 = null;
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private boolean m1577(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View viewM1586 = m1586(z2, i2, i3);
        if (viewM1586 == null) {
            viewM1586 = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m1581(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (viewM1586 != findFocus()) {
            viewM1586.requestFocus(i);
        }
        return z;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean m1578(Rect rect, boolean z) {
        int iM1595 = m1595(rect);
        boolean z2 = iM1595 != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iM1595);
            } else {
                m1599(0, iM1595);
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private void m1579(View view) {
        view.getDrawingRect(this.f1972);
        offsetDescendantRectToMyCoords(view, this.f1972);
        int iM1595 = m1595(this.f1972);
        if (iM1595 != 0) {
            scrollBy(0, iM1595);
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private void m1580(int i, int i2, int i3, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1971 > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f1973.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY, i3);
            m1583(z);
        } else {
            if (!this.f1973.isFinished()) {
                m1571();
            }
            scrollBy(i, i2);
        }
        this.f1971 = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1581(int i) {
        if (i != 0) {
            if (this.f1983) {
                m1599(0, i);
            } else {
                scrollBy(0, i);
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1582() {
        this.f1980 = false;
        m1576();
        m1606(0);
        EdgeEffect edgeEffect = this.f1974;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f1975.onRelease();
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private void m1583(boolean z) {
        if (z) {
            m1602(2, 1);
        } else {
            m1606(1);
        }
        this.f1992 = getScrollY();
        C2377.m6306(this);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m1584() {
        if (getOverScrollMode() == 2) {
            this.f1974 = null;
            this.f1975 = null;
        } else if (this.f1974 == null) {
            Context context = getContext();
            this.f1974 = new EdgeEffect(context);
            this.f1975 = new EdgeEffect(context);
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private static boolean m1585(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m1585((View) parent, view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View m1586(boolean r13, int r14, int r15) {
        /*
            r12 = this;
            r0 = 2
            java.util.ArrayList r0 = r12.getFocusables(r0)
            int r1 = r0.size()
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        Ld:
            if (r4 >= r1) goto L53
            java.lang.Object r6 = r0.get(r4)
            android.view.View r6 = (android.view.View) r6
            int r7 = r6.getTop()
            int r8 = r6.getBottom()
            if (r14 >= r8) goto L50
            if (r7 >= r15) goto L50
            r9 = 1
            if (r14 >= r7) goto L28
            if (r8 >= r15) goto L28
            r10 = 1
            goto L29
        L28:
            r10 = 0
        L29:
            if (r2 != 0) goto L2e
            r2 = r6
            r5 = r10
            goto L50
        L2e:
            if (r13 == 0) goto L36
            int r11 = r2.getTop()
            if (r7 < r11) goto L3e
        L36:
            if (r13 != 0) goto L40
            int r7 = r2.getBottom()
            if (r8 <= r7) goto L40
        L3e:
            r7 = 1
            goto L41
        L40:
            r7 = 0
        L41:
            if (r5 == 0) goto L48
            if (r10 == 0) goto L50
            if (r7 == 0) goto L50
            goto L4f
        L48:
            if (r10 == 0) goto L4d
            r2 = r6
            r5 = 1
            goto L50
        L4d:
            if (r7 == 0) goto L50
        L4f:
            r2 = r6
        L50:
            int r4 = r4 + 1
            goto Ld
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m1586(boolean, int, int):android.view.View");
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private boolean m1587(View view, int i, int i2) {
        view.getDrawingRect(this.f1972);
        offsetDescendantRectToMyCoords(view, this.f1972);
        return this.f1972.bottom + i >= getScrollY() && this.f1972.top - i <= getScrollY() + i2;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean m1588(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m1589() {
        VelocityTracker velocityTracker = this.f1981;
        if (velocityTracker == null) {
            this.f1981 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m1590() {
        this.f1973 = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f1984 = viewConfiguration.getScaledTouchSlop();
        this.f1985 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1986 = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m1591() {
        if (this.f1981 == null) {
            this.f1981 = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean m1592(View view) {
        return !m1587(view, 0, getHeight());
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f1973.isFinished()) {
            return;
        }
        this.f1973.computeScrollOffset();
        int currY = this.f1973.getCurrY();
        int i = currY - this.f1992;
        this.f1992 = currY;
        int[] iArr = this.f1990;
        iArr[1] = 0;
        m1597(0, i, iArr, null, 1);
        int i2 = i - this.f1990[1];
        int scrollRange = getScrollRange();
        if (i2 != 0) {
            int scrollY = getScrollY();
            m1594(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i3 = i2 - scrollY2;
            int[] iArr2 = this.f1990;
            iArr2[1] = 0;
            m1598(0, scrollY2, 0, i3, this.f1989, 1, iArr2);
            i2 = i3 - this.f1990[1];
        }
        if (i2 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                m1584();
                if (i2 < 0) {
                    if (this.f1974.isFinished()) {
                        this.f1974.onAbsorb((int) this.f1973.getCurrVelocity());
                    }
                } else if (this.f1975.isFinished()) {
                    this.f1975.onAbsorb((int) this.f1973.getCurrVelocity());
                }
            }
            m1571();
        }
        if (this.f1973.isFinished()) {
            m1606(1);
        } else {
            C2377.m6306(this);
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m1603(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f1995.m6627(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f1995.m6628(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return m1597(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f1995.m6632(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.f1974 != null) {
            int scrollY = getScrollY();
            int paddingLeft2 = 0;
            if (!this.f1974.isFinished()) {
                int iSave = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int iMin = Math.min(0, scrollY);
                int i = Build.VERSION.SDK_INT;
                if (i < 21 || getClipToPadding()) {
                    width -= getPaddingLeft() + getPaddingRight();
                    paddingLeft = getPaddingLeft();
                } else {
                    paddingLeft = 0;
                }
                if (i >= 21 && getClipToPadding()) {
                    height -= getPaddingTop() + getPaddingBottom();
                    iMin += getPaddingTop();
                }
                canvas.translate(paddingLeft, iMin);
                this.f1974.setSize(width, height);
                if (this.f1974.draw(canvas)) {
                    C2377.m6306(this);
                }
                canvas.restoreToCount(iSave);
            }
            if (this.f1975.isFinished()) {
                return;
            }
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int iMax = Math.max(getScrollRange(), scrollY) + height2;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 21 || getClipToPadding()) {
                width2 -= getPaddingLeft() + getPaddingRight();
                paddingLeft2 = getPaddingLeft();
            }
            if (i2 >= 21 && getClipToPadding()) {
                height2 -= getPaddingTop() + getPaddingBottom();
                iMax -= getPaddingBottom();
            }
            canvas.translate(paddingLeft2 - width2, iMax);
            canvas.rotate(180.0f, width2, 0.0f);
            this.f1975.setSize(width2, height2);
            if (this.f1975.draw(canvas)) {
                C2377.m6306(this);
            }
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1994.m6439();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m1607(0);
    }

    @Override // android.view.View, p028.InterfaceC2513
    public boolean isNestedScrollingEnabled() {
        return this.f1995.m6635();
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i, int i2) {
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1978 = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f1980) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i = scrollY - verticalScrollFactorCompat;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = 0;
        this.f1977 = false;
        View view = this.f1979;
        if (view != null && m1585(view, this)) {
            m1579(this.f1979);
        }
        this.f1979 = null;
        if (!this.f1978) {
            if (this.f1993 != null) {
                scrollTo(getScrollX(), this.f1993.f1997);
                this.f1993 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iM1575 = m1575(scrollY, paddingTop, measuredHeight);
            if (iM1575 != scrollY) {
                scrollTo(getScrollX(), iM1575);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1978 = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f1982 && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m1604((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo557(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m1572(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo555(view, view2, i, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || m1592(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0519)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0519 c0519 = (C0519) parcelable;
        super.onRestoreInstanceState(c0519.getSuperState());
        this.f1993 = c0519;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0519 c0519 = new C0519(super.onSaveInstanceState());
        c0519.f1997 = getScrollY();
        return c0519;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        InterfaceC0518 interfaceC0518 = this.f1987;
        if (interfaceC0518 != null) {
            interfaceC0518.mo74(this, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m1587(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f1972);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f1972);
        m1581(m1595(this.f1972));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo562(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onStopNestedScroll(View view) {
        mo556(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        m1591();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1991 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f1991);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1981;
                velocityTracker.computeCurrentVelocity(1000, this.f1986);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f1988);
                if (Math.abs(yVelocity) >= this.f1985) {
                    int i = -yVelocity;
                    float f = i;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        m1604(i);
                    }
                } else if (this.f1973.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    C2377.m6306(this);
                }
                this.f1988 = -1;
                m1582();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1988);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f1988 + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i2 = this.f1976 - y;
                    if (!this.f1980 && Math.abs(i2) > this.f1984) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f1980 = true;
                        i2 = i2 > 0 ? i2 - this.f1984 : i2 + this.f1984;
                    }
                    int i3 = i2;
                    if (this.f1980) {
                        if (m1597(0, i3, this.f1990, this.f1989, 0)) {
                            i3 -= this.f1990[1];
                            this.f1991 += this.f1989[1];
                        }
                        int i4 = i3;
                        this.f1976 = y - this.f1989[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (m1594(0, i4, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !m1607(0)) {
                            this.f1981.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f1990;
                        iArr[1] = 0;
                        m1598(0, scrollY2, 0, i4 - scrollY2, this.f1989, 0, iArr);
                        int i5 = this.f1976;
                        int i6 = this.f1989[1];
                        this.f1976 = i5 - i6;
                        this.f1991 += i6;
                        if (z) {
                            int i7 = i4 - this.f1990[1];
                            m1584();
                            int i8 = scrollY + i7;
                            if (i8 < 0) {
                                C0539.m1665(this.f1974, i7 / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!this.f1975.isFinished()) {
                                    this.f1975.onRelease();
                                }
                            } else if (i8 > scrollRange) {
                                C0539.m1665(this.f1975, i7 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!this.f1974.isFinished()) {
                                    this.f1974.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect = this.f1974;
                            if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f1975.isFinished())) {
                                C2377.m6306(this);
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1980 && getChildCount() > 0 && this.f1973.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    C2377.m6306(this);
                }
                this.f1988 = -1;
                m1582();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1976 = (int) motionEvent.getY(actionIndex);
                this.f1988 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m1574(motionEvent);
                this.f1976 = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1988));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            boolean z2 = !this.f1973.isFinished();
            this.f1980 = z2;
            if (z2 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f1973.isFinished()) {
                m1571();
            }
            this.f1976 = (int) motionEvent.getY();
            this.f1988 = motionEvent.getPointerId(0);
            m1602(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f1981;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f1977) {
            this.f1979 = view2;
        } else {
            m1579(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m1578(rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m1576();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f1977 = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iM1575 = m1575(i, width, width2);
            int iM15752 = m1575(i2, height, height2);
            if (iM1575 == getScrollX() && iM15752 == getScrollY()) {
                return;
            }
            super.scrollTo(iM1575, iM15752);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f1982) {
            this.f1982 = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f1995.m6636(z);
    }

    public void setOnScrollChangeListener(InterfaceC0518 interfaceC0518) {
        this.f1987 = interfaceC0518;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f1983 = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return m1602(i, 0);
    }

    @Override // android.view.View, p028.InterfaceC2513
    public void stopNestedScroll() {
        m1606(0);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m1593(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m1587(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m1581(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.f1972);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f1972);
            m1581(m1595(this.f1972));
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || !m1592(viewFindFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m1594(int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, boolean r21) {
        /*
            r12 = this;
            r0 = r12
            int r1 = r12.getOverScrollMode()
            int r2 = r12.computeHorizontalScrollRange()
            int r3 = r12.computeHorizontalScrollExtent()
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            int r3 = r12.computeVerticalScrollRange()
            int r6 = r12.computeVerticalScrollExtent()
            if (r3 <= r6) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            if (r1 == 0) goto L2a
            if (r1 != r5) goto L28
            if (r2 == 0) goto L28
            goto L2a
        L28:
            r2 = 0
            goto L2b
        L2a:
            r2 = 1
        L2b:
            if (r1 == 0) goto L34
            if (r1 != r5) goto L32
            if (r3 == 0) goto L32
            goto L34
        L32:
            r1 = 0
            goto L35
        L34:
            r1 = 1
        L35:
            int r3 = r15 + r13
            if (r2 != 0) goto L3b
            r2 = 0
            goto L3d
        L3b:
            r2 = r19
        L3d:
            int r6 = r16 + r14
            if (r1 != 0) goto L43
            r1 = 0
            goto L45
        L43:
            r1 = r20
        L45:
            int r7 = -r2
            int r2 = r2 + r17
            int r8 = -r1
            int r1 = r1 + r18
            if (r3 <= r2) goto L50
            r3 = r2
        L4e:
            r2 = 1
            goto L55
        L50:
            if (r3 >= r7) goto L54
            r3 = r7
            goto L4e
        L54:
            r2 = 0
        L55:
            if (r6 <= r1) goto L5a
            r6 = r1
        L58:
            r1 = 1
            goto L5f
        L5a:
            if (r6 >= r8) goto L5e
            r6 = r8
            goto L58
        L5e:
            r1 = 0
        L5f:
            if (r1 == 0) goto L7e
            boolean r7 = r12.m1607(r5)
            if (r7 != 0) goto L7e
            android.widget.OverScroller r7 = r0.f1973
            r8 = 0
            int r9 = r12.getScrollRange()
            r10 = 0
            r11 = 0
            r13 = r7
            r14 = r3
            r15 = r6
            r16 = r10
            r17 = r11
            r18 = r8
            r19 = r9
            r13.springBack(r14, r15, r16, r17, r18, r19)
        L7e:
            r12.onOverScrolled(r3, r6, r2, r1)
            if (r2 != 0) goto L85
            if (r1 == 0) goto L86
        L85:
            r4 = 1
        L86:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m1594(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected int m1595(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public boolean m1596(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f1972.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f1972;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f1972.top = getScrollY() - height;
            Rect rect2 = this.f1972;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f1972;
        int i2 = rect3.top;
        int i3 = height + i2;
        rect3.bottom = i3;
        return m1577(i, i2, i3);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m1597(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f1995.m6630(i, i2, iArr, iArr2, i3);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m1598(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        this.f1995.m6631(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˉ */
    public void mo555(View view, View view2, int i, int i2) {
        this.f1994.m6441(view, view2, i, i2);
        m1602(2, i2);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˊ */
    public void mo556(View view, int i) {
        this.f1994.m6442(view, i);
        m1606(i);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˋ */
    public void mo557(View view, int i, int i2, int[] iArr, int i3) {
        m1597(i, i2, iArr, null, i3);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public final void m1599(int i, int i2) {
        m1580(i, i2, 250, false);
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    void m1600(int i, int i2, boolean z) {
        m1601(i, i2, 250, z);
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    void m1601(int i, int i2, int i3, boolean z) {
        m1580(i - getScrollX(), i2 - getScrollY(), i3, z);
    }

    @Override // p028.InterfaceC2500
    /* JADX INFO: renamed from: ˑ */
    public void mo560(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m1572(i4, i5, iArr);
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public boolean m1602(int i, int i2) {
        return this.f1995.m6638(i, i2);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: י */
    public void mo561(View view, int i, int i2, int i3, int i4, int i5) {
        m1572(i4, i5, null);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ـ */
    public boolean mo562(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public boolean m1603(KeyEvent keyEvent) {
        this.f1972.setEmpty();
        if (!m1573()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? m1593(33) : m1605(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? m1593(130) : m1605(130);
        }
        if (keyCode != 62) {
            return false;
        }
        m1596(keyEvent.isShiftPressed() ? 33 : 130);
        return false;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m1604(int i) {
        if (getChildCount() > 0) {
            this.f1973.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m1583(true);
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public boolean m1605(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f1972;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f1972.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f1972;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f1972;
        return m1577(i, rect3.top, rect3.bottom);
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public void m1606(int i) {
        this.f1995.m6640(i);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public boolean m1607(int i) {
        return this.f1995.m6634(i);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1972 = new Rect();
        this.f1977 = true;
        this.f1978 = false;
        this.f1979 = null;
        this.f1980 = false;
        this.f1983 = true;
        this.f1988 = -1;
        this.f1989 = new int[2];
        this.f1990 = new int[2];
        m1590();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1969, i, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f1994 = new C2408(this);
        this.f1995 = new C2514(this);
        setNestedScrollingEnabled(true);
        C2377.m6315(this, f1970);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
