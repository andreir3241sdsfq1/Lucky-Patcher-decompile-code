package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0037;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.view.menu.SubMenuC0144;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import java.util.List;
import p028.C2377;
import p028.C2480;
import p028.C2495;
import p052.C2785;
import p052.C2794;
import p078.C2966;
import p104.AbstractC4043;
import p105.C4055;
import p105.InterfaceC4049;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private boolean f758;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private ActionMenuView f759;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private final ArrayList<View> f760;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private TextView f761;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean f762;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private TextView f763;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private final int[] f764;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ImageButton f765;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private final ArrayList<View> f766;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private ImageView f767;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private final ActionMenuView.InterfaceC0155 f768;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Drawable f769;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private C0313 f770;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private CharSequence f771;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private C0299 f772;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    ImageButton f773;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f774;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    View f775;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private C0178 f776;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Context f777;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private boolean f778;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f779;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private C0128.InterfaceC0129 f780;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f781;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private final Runnable f782;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int f783;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    int f784;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    InterfaceC0180 f785;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f786;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f787;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private ColorStateList f788;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f789;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private ColorStateList f790;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f791;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int f792;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private C0283 f793;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f794;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int f795;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private int f796;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private CharSequence f797;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private CharSequence f798;

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ʻ, reason: contains not printable characters */
    class C0175 implements ActionMenuView.InterfaceC0155 {
        C0175() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0155
        public boolean onMenuItemClick(MenuItem menuItem) {
            InterfaceC0180 interfaceC0180 = Toolbar.this.f785;
            if (interfaceC0180 != null) {
                return interfaceC0180.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ʼ, reason: contains not printable characters */
    class RunnableC0176 implements Runnable {
        RunnableC0176() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m675();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ʽ, reason: contains not printable characters */
    class ViewOnClickListenerC0177 implements View.OnClickListener {
        ViewOnClickListenerC0177() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m668();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ʾ, reason: contains not printable characters */
    private class C0178 implements InterfaceC0137 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C0128 f802;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C0132 f803;

        C0178() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ʻ */
        public void mo368(C0128 c0128, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ʽ */
        public int mo370() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ʾ */
        public boolean mo393() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ʿ */
        public Parcelable mo394() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ˆ */
        public void mo371(Context context, C0128 c0128) {
            C0132 c0132;
            C0128 c01282 = this.f802;
            if (c01282 != null && (c0132 = this.f803) != null) {
                c01282.mo447(c0132);
            }
            this.f802 = c0128;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ˉ */
        public void mo396(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ˊ */
        public boolean mo373(C0128 c0128, C0132 c0132) {
            KeyEvent.Callback callback = Toolbar.this.f775;
            if (callback instanceof InterfaceC4049) {
                ((InterfaceC4049) callback).mo621();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f775);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f773);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f775 = null;
            toolbar3.m665();
            this.f803 = null;
            Toolbar.this.requestLayout();
            c0132.m500(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ˋ */
        public boolean mo374(C0128 c0128, C0132 c0132) {
            Toolbar.this.m671();
            ViewParent parent = Toolbar.this.f773.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f773);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f773);
            }
            Toolbar.this.f775 = c0132.getActionView();
            this.f803 = c0132;
            ViewParent parent2 = Toolbar.this.f775.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f775);
                }
                C0179 c0179GenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c0179GenerateDefaultLayoutParams.f178 = (toolbar4.f784 & 112) | 8388611;
                c0179GenerateDefaultLayoutParams.f805 = 2;
                toolbar4.f775.setLayoutParams(c0179GenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f775);
            }
            Toolbar.this.m667();
            Toolbar.this.requestLayout();
            c0132.m500(true);
            KeyEvent.Callback callback = Toolbar.this.f775;
            if (callback instanceof InterfaceC4049) {
                ((InterfaceC4049) callback).mo620();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: ˑ */
        public boolean mo377(SubMenuC0144 subMenuC0144) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137
        /* JADX INFO: renamed from: י */
        public void mo378(boolean z) {
            if (this.f803 != null) {
                C0128 c0128 = this.f802;
                if (c0128 != null) {
                    int size = c0128.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f802.getItem(i) == this.f803) {
                            return;
                        }
                    }
                }
                mo373(this.f802, this.f803);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ˆ, reason: contains not printable characters */
    public interface InterfaceC0180 {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7723);
    }

    private MenuInflater getMenuInflater() {
        return new C4055(getContext());
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private int m644(View view, int i, int[] iArr, int i2) {
        C0179 c0179 = (C0179) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0179).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iM658 = m658(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM658, iMax, view.getMeasuredHeight() + iM658);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c0179).leftMargin);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m645(List<View> list, int i) {
        boolean z = C2377.m6297(this) == 1;
        int childCount = getChildCount();
        int iM6577 = C2480.m6577(i, C2377.m6297(this));
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                C0179 c0179 = (C0179) childAt.getLayoutParams();
                if (c0179.f805 == 0 && m656(childAt) && m657(c0179.f178) == iM6577) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            C0179 c01792 = (C0179) childAt2.getLayoutParams();
            if (c01792.f805 == 0 && m656(childAt2) && m657(c01792.f178) == iM6577) {
                list.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m646(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m647(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C0179 c0179GenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C0179) layoutParams;
        c0179GenerateDefaultLayoutParams.f805 = 1;
        if (!z || this.f775 == null) {
            addView(view, c0179GenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(c0179GenerateDefaultLayoutParams);
            this.f766.add(view);
        }
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private int m648(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m649() {
        removeCallbacks(this.f782);
        post(this.f782);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m650() {
        if (this.f793 == null) {
            this.f793 = new C0283();
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m651() {
        if (this.f767 == null) {
            this.f767 = new C0349(getContext());
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private boolean m652() {
        if (!this.f778) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m656(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m653() {
        m654();
        if (this.f759.m579() == null) {
            C0128 c0128 = (C0128) this.f759.getMenu();
            if (this.f776 == null) {
                this.f776 = new C0178();
            }
            this.f759.setExpandedActionViewsExclusive(true);
            c0128.m442(this.f776, this.f777);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m654() {
        if (this.f759 == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f759 = actionMenuView;
            actionMenuView.setPopupTheme(this.f779);
            this.f759.setOnMenuItemClickListener(this.f768);
            this.f759.m578(this.f774, this.f780);
            C0179 c0179GenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0179GenerateDefaultLayoutParams.f178 = (this.f784 & 112) | 8388613;
            this.f759.setLayoutParams(c0179GenerateDefaultLayoutParams);
            m647(this.f759, false);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m655() {
        if (this.f765 == null) {
            this.f765 = new C0343(getContext(), null, C2785.f7719);
            C0179 c0179GenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0179GenerateDefaultLayoutParams.f178 = (this.f784 & 112) | 8388611;
            this.f765.setLayoutParams(c0179GenerateDefaultLayoutParams);
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private boolean m656(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int m657(int i) {
        int iM6297 = C2377.m6297(this);
        int iM6577 = C2480.m6577(i, iM6297) & 7;
        return (iM6577 == 1 || iM6577 == 3 || iM6577 == 5) ? iM6577 : iM6297 == 1 ? 5 : 3;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int m658(View view, int i) {
        C0179 c0179 = (C0179) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int iM659 = m659(c0179.f178);
        if (iM659 == 48) {
            return getPaddingTop() - i2;
        }
        if (iM659 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0179).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i3 = ((ViewGroup.MarginLayoutParams) c0179).topMargin;
        if (iMax < i3) {
            iMax = i3;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i5 = ((ViewGroup.MarginLayoutParams) c0179).bottomMargin;
            if (i4 < i5) {
                iMax = Math.max(0, iMax - (i5 - i4));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int m659(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.f796 & 112;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private int m660(View view, int i, int[] iArr, int i2) {
        C0179 c0179 = (C0179) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0179).leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int iM658 = m658(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM658, iMax + measuredWidth, view.getMeasuredHeight() + iM658);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c0179).rightMargin;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int m661(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return C2495.m6599(marginLayoutParams) + C2495.m6598(marginLayoutParams);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int m662(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int m663(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = list.get(i3);
            C0179 c0179 = (C0179) view.getLayoutParams();
            int i4 = ((ViewGroup.MarginLayoutParams) c0179).leftMargin - i;
            int i5 = ((ViewGroup.MarginLayoutParams) c0179).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private boolean m664(View view) {
        return view.getParent() == this || this.f766.contains(view);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0179);
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f773;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f773;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0283 c0283 = this.f793;
        if (c0283 != null) {
            return c0283.m964();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f795;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0283 c0283 = this.f793;
        if (c0283 != null) {
            return c0283.m965();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0283 c0283 = this.f793;
        if (c0283 != null) {
            return c0283.m966();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0283 c0283 = this.f793;
        if (c0283 != null) {
            return c0283.m967();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f794;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C0128 c0128M579;
        ActionMenuView actionMenuView = this.f759;
        return (actionMenuView == null || (c0128M579 = actionMenuView.m579()) == null || !c0128M579.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f795, 0));
    }

    public int getCurrentContentInsetLeft() {
        return C2377.m6297(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return C2377.m6297(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f794, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f767;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f767;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m653();
        return this.f759.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f765;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f765;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C0313 getOuterActionMenuPresenter() {
        return this.f770;
    }

    public Drawable getOverflowIcon() {
        m653();
        return this.f759.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f777;
    }

    public int getPopupTheme() {
        return this.f779;
    }

    public CharSequence getSubtitle() {
        return this.f798;
    }

    final TextView getSubtitleTextView() {
        return this.f763;
    }

    public CharSequence getTitle() {
        return this.f797;
    }

    public int getTitleMarginBottom() {
        return this.f792;
    }

    public int getTitleMarginEnd() {
        return this.f789;
    }

    public int getTitleMarginStart() {
        return this.f787;
    }

    public int getTitleMarginTop() {
        return this.f791;
    }

    final TextView getTitleTextView() {
        return this.f761;
    }

    public InterfaceC0223 getWrapper() {
        if (this.f772 == null) {
            this.f772 = new C0299(this, true);
        }
        return this.f772;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f782);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f762 = false;
        }
        if (!this.f762) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f762 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f762 = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02a1 A[LOOP:0: B:106:0x029f->B:107:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c3 A[LOOP:1: B:109:0x02c1->B:110:0x02c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02fc A[LOOP:2: B:118:0x02fa->B:119:0x02fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0227  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 785
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr = this.f764;
        boolean zM1068 = C0310.m1068(this);
        int i3 = !zM1068 ? 1 : 0;
        if (m656(this.f765)) {
            m646(this.f765, i, 0, i2, 0, this.f786);
            measuredWidth = this.f765.getMeasuredWidth() + m661(this.f765);
            iMax = Math.max(0, this.f765.getMeasuredHeight() + m662(this.f765));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f765.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m656(this.f773)) {
            m646(this.f773, i, 0, i2, 0, this.f786);
            measuredWidth = this.f773.getMeasuredWidth() + m661(this.f773);
            iMax = Math.max(iMax, this.f773.getMeasuredHeight() + m662(this.f773));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f773.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr[zM1068 ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m656(this.f759)) {
            m646(this.f759, i, iMax3, i2, 0, this.f786);
            measuredWidth2 = this.f759.getMeasuredWidth() + m661(this.f759);
            iMax = Math.max(iMax, this.f759.getMeasuredHeight() + m662(this.f759));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f759.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m656(this.f775)) {
            iMax4 += m648(this.f775, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.f775.getMeasuredHeight() + m662(this.f775));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f775.getMeasuredState());
        }
        if (m656(this.f767)) {
            iMax4 += m648(this.f767, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.f767.getMeasuredHeight() + m662(this.f767));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f767.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((C0179) childAt.getLayoutParams()).f805 == 0 && m656(childAt)) {
                iMax4 += m648(childAt, i, iMax4, i2, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + m662(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i5 = this.f791 + this.f792;
        int i6 = this.f787 + this.f789;
        if (m656(this.f761)) {
            m648(this.f761, i, iMax4 + i6, i2, i5, iArr);
            int measuredWidth3 = this.f761.getMeasuredWidth() + m661(this.f761);
            measuredHeight = this.f761.getMeasuredHeight() + m662(this.f761);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f761.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (m656(this.f763)) {
            iMax2 = Math.max(iMax2, m648(this.f763, i, iMax4 + i6, i2, measuredHeight + i5, iArr));
            measuredHeight += this.f763.getMeasuredHeight() + m662(this.f763);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f763.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2), m652() ? 0 : View.resolveSizeAndState(Math.max(iMax5 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C0181)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0181 c0181 = (C0181) parcelable;
        super.onRestoreInstanceState(c0181.m8868());
        ActionMenuView actionMenuView = this.f759;
        C0128 c0128M579 = actionMenuView != null ? actionMenuView.m579() : null;
        int i = c0181.f806;
        if (i != 0 && this.f776 != null && c0128M579 != null && (menuItemFindItem = c0128M579.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c0181.f807) {
            m649();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        m650();
        this.f793.m969(i == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0132 c0132;
        C0181 c0181 = new C0181(super.onSaveInstanceState());
        C0178 c0178 = this.f776;
        if (c0178 != null && (c0132 = c0178.f803) != null) {
            c0181.f806 = c0132.getItemId();
        }
        c0181.f807 = m680();
        return c0181;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f758 = false;
        }
        if (!this.f758) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f758 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f758 = false;
        }
        return true;
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(C2966.m7943(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.f778 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f795) {
            this.f795 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f794) {
            this.f794 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(C2966.m7943(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(C2966.m7943(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m655();
        this.f765.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC0180 interfaceC0180) {
        this.f785 = interfaceC0180;
    }

    public void setOverflowIcon(Drawable drawable) {
        m653();
        this.f759.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f779 != i) {
            this.f779 = i;
            if (i == 0) {
                this.f777 = getContext();
            } else {
                this.f777 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f792 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f789 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f787 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f791 = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m665() {
        for (int size = this.f766.size() - 1; size >= 0; size--) {
            addView(this.f766.get(size));
        }
        this.f766.clear();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m666() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f759) != null && actionMenuView.m576();
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    void m667() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C0179) childAt.getLayoutParams()).f805 != 2 && childAt != this.f759) {
                removeViewAt(childCount);
                this.f766.add(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m668() {
        C0178 c0178 = this.f776;
        C0132 c0132 = c0178 == null ? null : c0178.f803;
        if (c0132 != null) {
            c0132.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m669() {
        ActionMenuView actionMenuView = this.f759;
        if (actionMenuView != null) {
            actionMenuView.m585();
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m670(C0128 c0128, C0313 c0313) {
        if (c0128 == null && this.f759 == null) {
            return;
        }
        m654();
        C0128 c0128M579 = this.f759.m579();
        if (c0128M579 == c0128) {
            return;
        }
        if (c0128M579 != null) {
            c0128M579.m469(this.f770);
            c0128M579.m469(this.f776);
        }
        if (this.f776 == null) {
            this.f776 = new C0178();
        }
        c0313.m1086(true);
        if (c0128 != null) {
            c0128.m442(c0313, this.f777);
            c0128.m442(this.f776, this.f777);
        } else {
            c0313.mo371(this.f777, null);
            this.f776.mo371(this.f777, null);
            c0313.mo378(true);
            this.f776.mo378(true);
        }
        this.f759.setPopupTheme(this.f779);
        this.f759.setPresenter(c0313);
        this.f770 = c0313;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m671() {
        if (this.f773 == null) {
            C0343 c0343 = new C0343(getContext(), null, C2785.f7719);
            this.f773 = c0343;
            c0343.setImageDrawable(this.f769);
            this.f773.setContentDescription(this.f771);
            C0179 c0179GenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0179GenerateDefaultLayoutParams.f178 = (this.f784 & 112) | 8388611;
            c0179GenerateDefaultLayoutParams.f805 = 2;
            this.f773.setLayoutParams(c0179GenerateDefaultLayoutParams);
            this.f773.setOnClickListener(new ViewOnClickListenerC0177());
        }
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m672(Context context, int i) {
        this.f783 = i;
        TextView textView = this.f763;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m673(InterfaceC0137.InterfaceC0138 interfaceC0138, C0128.InterfaceC0129 interfaceC0129) {
        this.f774 = interfaceC0138;
        this.f780 = interfaceC0129;
        ActionMenuView actionMenuView = this.f759;
        if (actionMenuView != null) {
            actionMenuView.m578(interfaceC0138, interfaceC0129);
        }
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m674(Context context, int i) {
        this.f781 = i;
        TextView textView = this.f761;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public boolean m675() {
        ActionMenuView actionMenuView = this.f759;
        return actionMenuView != null && actionMenuView.m581();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0179 generateDefaultLayoutParams() {
        return new C0179(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0179 generateLayoutParams(AttributeSet attributeSet) {
        return new C0179(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0179 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0179 ? new C0179((C0179) layoutParams) : layoutParams instanceof AbstractC0037.C0038 ? new C0179((AbstractC0037.C0038) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0179((ViewGroup.MarginLayoutParams) layoutParams) : new C0179(layoutParams);
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m679(int i, int i2) {
        m650();
        this.f793.m970(i, i2);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public boolean m680() {
        ActionMenuView actionMenuView = this.f759;
        return actionMenuView != null && actionMenuView.m577();
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public boolean m681() {
        C0178 c0178 = this.f776;
        return (c0178 == null || c0178.f803 == null) ? false : true;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public boolean m682() {
        ActionMenuView actionMenuView = this.f759;
        return actionMenuView != null && actionMenuView.m584();
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void m683(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public boolean m684() {
        ActionMenuView actionMenuView = this.f759;
        return actionMenuView != null && actionMenuView.m575();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ʿ, reason: contains not printable characters */
    public static class C0179 extends AbstractC0037.C0038 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f805;

        public C0179(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f805 = 0;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m685(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C0179(int i, int i2) {
            super(i, i2);
            this.f805 = 0;
            this.f178 = 8388627;
        }

        public C0179(C0179 c0179) {
            super((AbstractC0037.C0038) c0179);
            this.f805 = 0;
            this.f805 = c0179.f805;
        }

        public C0179(AbstractC0037.C0038 c0038) {
            super(c0038);
            this.f805 = 0;
        }

        public C0179(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f805 = 0;
            m685(marginLayoutParams);
        }

        public C0179(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f805 = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f796 = 8388627;
        this.f760 = new ArrayList<>();
        this.f766 = new ArrayList<>();
        this.f764 = new int[2];
        this.f768 = new C0175();
        this.f782 = new RunnableC0176();
        Context context2 = getContext();
        int[] iArr = C2794.f8064;
        C0298 c0298M1016 = C0298.m1016(context2, attributeSet, iArr, i, 0);
        C2377.m6313(this, context, iArr, attributeSet, c0298M1016.m1034(), i, 0);
        this.f781 = c0298M1016.m1030(C2794.f8094, 0);
        this.f783 = c0298M1016.m1030(C2794.f8085, 0);
        this.f796 = c0298M1016.m1028(C2794.f8065, this.f796);
        this.f784 = c0298M1016.m1028(C2794.f8066, 48);
        int iM1021 = c0298M1016.m1021(C2794.f8088, 0);
        int i2 = C2794.f8093;
        iM1021 = c0298M1016.m1035(i2) ? c0298M1016.m1021(i2, iM1021) : iM1021;
        this.f792 = iM1021;
        this.f791 = iM1021;
        this.f789 = iM1021;
        this.f787 = iM1021;
        int iM10212 = c0298M1016.m1021(C2794.f8091, -1);
        if (iM10212 >= 0) {
            this.f787 = iM10212;
        }
        int iM10213 = c0298M1016.m1021(C2794.f8090, -1);
        if (iM10213 >= 0) {
            this.f789 = iM10213;
        }
        int iM10214 = c0298M1016.m1021(C2794.f8092, -1);
        if (iM10214 >= 0) {
            this.f791 = iM10214;
        }
        int iM10215 = c0298M1016.m1021(C2794.f8089, -1);
        if (iM10215 >= 0) {
            this.f792 = iM10215;
        }
        this.f786 = c0298M1016.m1022(C2794.f8079, -1);
        int iM10216 = c0298M1016.m1021(C2794.f8074, Integer.MIN_VALUE);
        int iM10217 = c0298M1016.m1021(C2794.f8069, Integer.MIN_VALUE);
        int iM1022 = c0298M1016.m1022(C2794.f8072, 0);
        int iM10222 = c0298M1016.m1022(C2794.f8073, 0);
        m650();
        this.f793.m968(iM1022, iM10222);
        if (iM10216 != Integer.MIN_VALUE || iM10217 != Integer.MIN_VALUE) {
            this.f793.m970(iM10216, iM10217);
        }
        this.f794 = c0298M1016.m1021(C2794.f8075, Integer.MIN_VALUE);
        this.f795 = c0298M1016.m1021(C2794.f8071, Integer.MIN_VALUE);
        this.f769 = c0298M1016.m1023(C2794.f8068);
        this.f771 = c0298M1016.m1032(C2794.f8067);
        CharSequence charSequenceM1032 = c0298M1016.m1032(C2794.f8087);
        if (!TextUtils.isEmpty(charSequenceM1032)) {
            setTitle(charSequenceM1032);
        }
        CharSequence charSequenceM10322 = c0298M1016.m1032(C2794.f8084);
        if (!TextUtils.isEmpty(charSequenceM10322)) {
            setSubtitle(charSequenceM10322);
        }
        this.f777 = getContext();
        setPopupTheme(c0298M1016.m1030(C2794.f8083, 0));
        Drawable drawableM1023 = c0298M1016.m1023(C2794.f8082);
        if (drawableM1023 != null) {
            setNavigationIcon(drawableM1023);
        }
        CharSequence charSequenceM10323 = c0298M1016.m1032(C2794.f8081);
        if (!TextUtils.isEmpty(charSequenceM10323)) {
            setNavigationContentDescription(charSequenceM10323);
        }
        Drawable drawableM10232 = c0298M1016.m1023(C2794.f8076);
        if (drawableM10232 != null) {
            setLogo(drawableM10232);
        }
        CharSequence charSequenceM10324 = c0298M1016.m1032(C2794.f8077);
        if (!TextUtils.isEmpty(charSequenceM10324)) {
            setLogoDescription(charSequenceM10324);
        }
        int i3 = C2794.f8095;
        if (c0298M1016.m1035(i3)) {
            setTitleTextColor(c0298M1016.m1019(i3));
        }
        int i4 = C2794.f8086;
        if (c0298M1016.m1035(i4)) {
            setSubtitleTextColor(c0298M1016.m1019(i4));
        }
        int i5 = C2794.f8080;
        if (c0298M1016.m1035(i5)) {
            m683(c0298M1016.m1030(i5, 0));
        }
        c0298M1016.m1036();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m671();
        }
        ImageButton imageButton = this.f773;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m671();
            this.f773.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f773;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f769);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m651();
            if (!m664(this.f767)) {
                m647(this.f767, true);
            }
        } else {
            ImageView imageView = this.f767;
            if (imageView != null && m664(imageView)) {
                removeView(this.f767);
                this.f766.remove(this.f767);
            }
        }
        ImageView imageView2 = this.f767;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m651();
        }
        ImageView imageView = this.f767;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m655();
        }
        ImageButton imageButton = this.f765;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m655();
            if (!m664(this.f765)) {
                m647(this.f765, true);
            }
        } else {
            ImageButton imageButton = this.f765;
            if (imageButton != null && m664(imageButton)) {
                removeView(this.f765);
                this.f766.remove(this.f765);
            }
        }
        ImageButton imageButton2 = this.f765;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f763;
            if (textView != null && m664(textView)) {
                removeView(this.f763);
                this.f766.remove(this.f763);
            }
        } else {
            if (this.f763 == null) {
                Context context = getContext();
                C0194 c0194 = new C0194(context);
                this.f763 = c0194;
                c0194.setSingleLine();
                this.f763.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f783;
                if (i != 0) {
                    this.f763.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f790;
                if (colorStateList != null) {
                    this.f763.setTextColor(colorStateList);
                }
            }
            if (!m664(this.f763)) {
                m647(this.f763, true);
            }
        }
        TextView textView2 = this.f763;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f798 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f790 = colorStateList;
        TextView textView = this.f763;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f761;
            if (textView != null && m664(textView)) {
                removeView(this.f761);
                this.f766.remove(this.f761);
            }
        } else {
            if (this.f761 == null) {
                Context context = getContext();
                C0194 c0194 = new C0194(context);
                this.f761 = c0194;
                c0194.setSingleLine();
                this.f761.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f781;
                if (i != 0) {
                    this.f761.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f788;
                if (colorStateList != null) {
                    this.f761.setTextColor(colorStateList);
                }
            }
            if (!m664(this.f761)) {
                m647(this.f761, true);
            }
        }
        TextView textView2 = this.f761;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f797 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f788 = colorStateList;
        TextView textView = this.f761;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ˈ, reason: contains not printable characters */
    public static class C0181 extends AbstractC4043 {
        public static final Parcelable.Creator<C0181> CREATOR = new C0182();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f806;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f807;

        /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$ˈ$ʻ, reason: contains not printable characters */
        class C0182 implements Parcelable.ClassLoaderCreator<C0181> {
            C0182() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0181 createFromParcel(Parcel parcel) {
                return new C0181(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0181 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0181(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0181[] newArray(int i) {
                return new C0181[i];
            }
        }

        public C0181(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f806 = parcel.readInt();
            this.f807 = parcel.readInt() != 0;
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f806);
            parcel.writeInt(this.f807 ? 1 : 0);
        }

        public C0181(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
