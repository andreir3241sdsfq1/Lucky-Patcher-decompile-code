package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.view.menu.InterfaceC0139;
import androidx.appcompat.widget.C0235;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends C0235 implements C0128.InterfaceC0130, InterfaceC0139 {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private C0128 f652;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private int f653;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Context f654;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    InterfaceC0155 f655;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f656;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f657;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private C0313 f658;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f659;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    C0128.InterfaceC0129 f660;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private boolean f661;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private int f662;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private int f663;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$ʻ, reason: contains not printable characters */
    public interface InterfaceC0151 {
        /* JADX INFO: renamed from: ʻ */
        boolean mo352();

        /* JADX INFO: renamed from: ʼ */
        boolean mo353();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$ʼ, reason: contains not printable characters */
    private static class C0152 implements InterfaceC0137.InterfaceC0138 {
        C0152() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʻ */
        public void mo275(C0128 c0128, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʼ */
        public boolean mo276(C0128 c0128) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$ʽ, reason: contains not printable characters */
    public static class C0153 extends C0235.C0236 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public boolean f664;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public int f665;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public int f666;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public boolean f667;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public boolean f668;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean f669;

        public C0153(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0153(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0153(C0153 c0153) {
            super(c0153);
            this.f664 = c0153.f664;
        }

        public C0153(int i, int i2) {
            super(i, i2);
            this.f664 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$ʾ, reason: contains not printable characters */
    private class C0154 implements C0128.InterfaceC0129 {
        C0154() {
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʻ */
        public boolean mo148(C0128 c0128, MenuItem menuItem) {
            InterfaceC0155 interfaceC0155 = ActionMenuView.this.f655;
            return interfaceC0155 != null && interfaceC0155.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʼ */
        public void mo149(C0128 c0128) {
            C0128.InterfaceC0129 interfaceC0129 = ActionMenuView.this.f660;
            if (interfaceC0129 != null) {
                interfaceC0129.mo149(c0128);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$ʿ, reason: contains not printable characters */
    public interface InterfaceC0155 {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private void m568(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int i7 = size - paddingLeft;
        int i8 = this.f663;
        int i9 = i7 / i8;
        int i10 = i7 % i8;
        if (i9 == 0) {
            setMeasuredDimension(i7, 0);
            return;
        }
        int i11 = i8 + (i10 / i9);
        int childCount = getChildCount();
        int iMax = 0;
        int i12 = 0;
        boolean z4 = false;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        long j = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            int i15 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i16 = i13 + 1;
                if (z5) {
                    int i17 = this.f653;
                    i6 = i16;
                    r14 = 0;
                    childAt.setPadding(i17, 0, i17, 0);
                } else {
                    i6 = i16;
                    r14 = 0;
                }
                C0153 c0153 = (C0153) childAt.getLayoutParams();
                c0153.f669 = r14;
                c0153.f666 = r14;
                c0153.f665 = r14;
                c0153.f667 = r14;
                ((LinearLayout.LayoutParams) c0153).leftMargin = r14;
                ((LinearLayout.LayoutParams) c0153).rightMargin = r14;
                c0153.f668 = z5 && ((ActionMenuItemView) childAt).m356();
                int iM569 = m569(childAt, i11, c0153.f664 ? 1 : i9, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM569);
                if (c0153.f667) {
                    i14++;
                }
                if (c0153.f664) {
                    z4 = true;
                }
                i9 -= iM569;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM569 == 1) {
                    j |= (long) (1 << i12);
                    iMax = iMax;
                }
                i13 = i6;
            }
            i12++;
            size2 = i15;
        }
        int i18 = size2;
        boolean z6 = z4 && i13 == 2;
        boolean z7 = false;
        while (i14 > 0 && i9 > 0) {
            int i19 = 0;
            int i20 = 0;
            int i21 = Integer.MAX_VALUE;
            long j2 = 0;
            while (i20 < childCount) {
                boolean z8 = z7;
                C0153 c01532 = (C0153) getChildAt(i20).getLayoutParams();
                int i22 = iMax;
                if (c01532.f667) {
                    int i23 = c01532.f665;
                    if (i23 < i21) {
                        j2 = 1 << i20;
                        i21 = i23;
                        i19 = 1;
                    } else if (i23 == i21) {
                        i19++;
                        j2 |= 1 << i20;
                    }
                }
                i20++;
                iMax = i22;
                z7 = z8;
            }
            z = z7;
            i5 = iMax;
            j |= j2;
            if (i19 > i9) {
                i3 = mode;
                i4 = i7;
                break;
            }
            int i24 = i21 + 1;
            int i25 = 0;
            while (i25 < childCount) {
                View childAt2 = getChildAt(i25);
                C0153 c01533 = (C0153) childAt2.getLayoutParams();
                int i26 = i7;
                int i27 = mode;
                long j3 = 1 << i25;
                if ((j2 & j3) == 0) {
                    if (c01533.f665 == i24) {
                        j |= j3;
                    }
                    z3 = z6;
                } else {
                    if (z6 && c01533.f668 && i9 == 1) {
                        int i28 = this.f653;
                        z3 = z6;
                        childAt2.setPadding(i28 + i11, 0, i28, 0);
                    } else {
                        z3 = z6;
                    }
                    c01533.f665++;
                    c01533.f669 = true;
                    i9--;
                }
                i25++;
                mode = i27;
                i7 = i26;
                z6 = z3;
            }
            iMax = i5;
            z7 = true;
        }
        i3 = mode;
        i4 = i7;
        z = z7;
        i5 = iMax;
        boolean z9 = !z4 && i13 == 1;
        if (i9 <= 0 || j == 0 || (i9 >= i13 - 1 && !z9 && iMax2 <= 1)) {
            z2 = z;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z9) {
                if ((j & 1) != 0 && !((C0153) getChildAt(0).getLayoutParams()).f668) {
                    fBitCount -= 0.5f;
                }
                int i29 = childCount - 1;
                if ((j & ((long) (1 << i29))) != 0 && !((C0153) getChildAt(i29).getLayoutParams()).f668) {
                    fBitCount -= 0.5f;
                }
            }
            int i30 = fBitCount > 0.0f ? (int) ((i9 * i11) / fBitCount) : 0;
            z2 = z;
            for (int i31 = 0; i31 < childCount; i31++) {
                if ((j & ((long) (1 << i31))) != 0) {
                    View childAt3 = getChildAt(i31);
                    C0153 c01534 = (C0153) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c01534.f666 = i30;
                        c01534.f669 = true;
                        if (i31 == 0 && !c01534.f668) {
                            ((LinearLayout.LayoutParams) c01534).leftMargin = (-i30) / 2;
                        }
                    } else if (c01534.f664) {
                        c01534.f666 = i30;
                        c01534.f669 = true;
                        ((LinearLayout.LayoutParams) c01534).rightMargin = (-i30) / 2;
                    } else {
                        if (i31 != 0) {
                            ((LinearLayout.LayoutParams) c01534).leftMargin = i30 / 2;
                        }
                        if (i31 != childCount - 1) {
                            ((LinearLayout.LayoutParams) c01534).rightMargin = i30 / 2;
                        }
                    }
                    z2 = true;
                }
            }
        }
        if (z2) {
            for (int i32 = 0; i32 < childCount; i32++) {
                View childAt4 = getChildAt(i32);
                C0153 c01535 = (C0153) childAt4.getLayoutParams();
                if (c01535.f669) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c01535.f665 * i11) + c01535.f666, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i4, i3 != 1073741824 ? i5 : i18);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int m569(android.view.View r5, int r6, int r7, int r8, int r9) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.appcompat.widget.ActionMenuView$ʽ r0 = (androidx.appcompat.widget.ActionMenuView.C0153) r0
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r1 = r1 - r9
            int r8 = android.view.View.MeasureSpec.getMode(r8)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            boolean r9 = r5 instanceof androidx.appcompat.view.menu.ActionMenuItemView
            if (r9 == 0) goto L1b
            r9 = r5
            androidx.appcompat.view.menu.ActionMenuItemView r9 = (androidx.appcompat.view.menu.ActionMenuItemView) r9
            goto L1c
        L1b:
            r9 = 0
        L1c:
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L28
            boolean r9 = r9.m356()
            if (r9 == 0) goto L28
            r9 = 1
            goto L29
        L28:
            r9 = 0
        L29:
            if (r7 <= 0) goto L4d
            r3 = 2
            if (r9 == 0) goto L30
            if (r7 < r3) goto L4d
        L30:
            int r7 = r7 * r6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
            r5.measure(r7, r8)
            int r7 = r5.getMeasuredWidth()
            int r4 = r7 / r6
            int r7 = r7 % r6
            if (r7 == 0) goto L46
            int r4 = r4 + 1
        L46:
            if (r9 == 0) goto L4b
            if (r4 >= r3) goto L4b
            goto L4e
        L4b:
            r3 = r4
            goto L4e
        L4d:
            r3 = 0
        L4e:
            boolean r7 = r0.f664
            if (r7 != 0) goto L55
            if (r9 == 0) goto L55
            r1 = 1
        L55:
            r0.f667 = r1
            r0.f665 = r3
            int r6 = r6 * r3
            r7 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r7)
            r5.measure(r6, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.m569(android.view.View, int, int, int, int):int");
    }

    @Override // androidx.appcompat.widget.C0235, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0153;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f652 == null) {
            Context context = getContext();
            C0128 c0128 = new C0128(context);
            this.f652 = c0128;
            c0128.mo475(new C0154());
            C0313 c0313 = new C0313(context);
            this.f658 = c0313;
            c0313.m1087(true);
            C0313 c03132 = this.f658;
            InterfaceC0137.InterfaceC0138 c0152 = this.f659;
            if (c0152 == null) {
                c0152 = new C0152();
            }
            c03132.mo375(c0152);
            this.f652.m442(this.f658, this.f654);
            this.f658.m1085(this);
        }
        return this.f652;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f658.m1081();
    }

    public int getPopupTheme() {
        return this.f656;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0313 c0313 = this.f658;
        if (c0313 != null) {
            c0313.mo378(false);
            if (this.f658.m1090()) {
                this.f658.m1080();
                this.f658.m1089();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m585();
    }

    @Override // androidx.appcompat.widget.C0235, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.f661) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zM1068 = C0310.m1068(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0153 c0153 = (C0153) childAt.getLayoutParams();
                if (c0153.f664) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m573(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM1068) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0153).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0153).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0153).leftMargin) + ((LinearLayout.LayoutParams) c0153).rightMargin;
                    m573(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zM1068) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                C0153 c01532 = (C0153) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c01532.f664) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) c01532).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c01532).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            C0153 c01533 = (C0153) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c01533.f664) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) c01533).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = i18 + measuredWidth4 + ((LinearLayout.LayoutParams) c01533).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.C0235, android.view.View
    protected void onMeasure(int i, int i2) {
        C0128 c0128;
        boolean z = this.f661;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f661 = z2;
        if (z != z2) {
            this.f662 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f661 && (c0128 = this.f652) != null && size != this.f662) {
            this.f662 = size;
            c0128.mo452(true);
        }
        int childCount = getChildCount();
        if (this.f661 && childCount > 0) {
            m568(i, i2);
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            C0153 c0153 = (C0153) getChildAt(i3).getLayoutParams();
            ((LinearLayout.LayoutParams) c0153).rightMargin = 0;
            ((LinearLayout.LayoutParams) c0153).leftMargin = 0;
        }
        super.onMeasure(i, i2);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f658.m1086(z);
    }

    public void setOnMenuItemClickListener(InterfaceC0155 interfaceC0155) {
        this.f655 = interfaceC0155;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f658.m1088(drawable);
    }

    public void setOverflowReserved(boolean z) {
        this.f657 = z;
    }

    public void setPopupTheme(int i) {
        if (this.f656 != i) {
            this.f656 = i;
            if (i == 0) {
                this.f654 = getContext();
            } else {
                this.f654 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C0313 c0313) {
        this.f658 = c0313;
        c0313.m1085(this);
    }

    @Override // androidx.appcompat.view.menu.C0128.InterfaceC0130
    /* JADX INFO: renamed from: ʻ */
    public boolean mo360(C0132 c0132) {
        return this.f652.m455(c0132, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.C0235
    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0153 generateDefaultLayoutParams() {
        C0153 c0153 = new C0153(-2, -2);
        ((LinearLayout.LayoutParams) c0153).gravity = 16;
        return c0153;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139
    /* JADX INFO: renamed from: ʼ */
    public void mo361(C0128 c0128) {
        this.f652 = c0128;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.C0235
    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0153 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        C0153 c0153 = layoutParams instanceof C0153 ? new C0153((C0153) layoutParams) : new C0153(layoutParams);
        if (((LinearLayout.LayoutParams) c0153).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0153).gravity = 16;
        }
        return c0153;
    }

    @Override // androidx.appcompat.widget.C0235
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0153 generateLayoutParams(AttributeSet attributeSet) {
        return new C0153(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    protected boolean m573(int i) {
        boolean zMo352 = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC0151)) {
            zMo352 = ((InterfaceC0151) childAt).mo352();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC0151)) ? zMo352 : zMo352 | ((InterfaceC0151) childAt2).mo353();
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public C0153 m574() {
        C0153 c0153GenerateDefaultLayoutParams = generateDefaultLayoutParams();
        c0153GenerateDefaultLayoutParams.f664 = true;
        return c0153GenerateDefaultLayoutParams;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public boolean m575() {
        C0313 c0313 = this.f658;
        return c0313 != null && c0313.m1082();
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public boolean m576() {
        return this.f657;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public boolean m577() {
        C0313 c0313 = this.f658;
        return c0313 != null && c0313.m1090();
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public void m578(InterfaceC0137.InterfaceC0138 interfaceC0138, C0128.InterfaceC0129 interfaceC0129) {
        this.f659 = interfaceC0138;
        this.f660 = interfaceC0129;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public C0128 m579() {
        return this.f652;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public boolean m581() {
        C0313 c0313 = this.f658;
        return c0313 != null && c0313.m1089();
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public boolean m584() {
        C0313 c0313 = this.f658;
        return c0313 != null && c0313.m1080();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m585() {
        C0313 c0313 = this.f658;
        if (c0313 != null) {
            c0313.m1091();
        }
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f663 = (int) (56.0f * f);
        this.f653 = (int) (f * 4.0f);
        this.f654 = context;
        this.f656 = 0;
    }
}
