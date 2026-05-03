package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;
import p028.C2377;
import p028.C2424;
import p028.C2447;
import p028.C2480;
import p102.C3968;
import p104.AbstractC4043;
import p108.C4090;
import p131.C4362;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    static final boolean f2043;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private static final boolean f2045;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private CharSequence f2046;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0575 f2047;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private boolean f2048;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float f2049;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private Object f2050;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f2051;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private Drawable f2052;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f2053;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private Drawable f2054;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float f2055;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private Drawable f2056;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Paint f2057;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private Rect f2058;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final C4090 f2059;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private final ArrayList<View> f2060;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final C4090 f2061;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final C0580 f2062;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private Matrix f2063;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final C0580 f2064;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f2065;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f2066;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f2067;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f2068;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private Drawable f2069;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f2070;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f2071;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private Drawable f2072;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f2073;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private CharSequence f2074;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean f2075;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f2076;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private InterfaceC0576 f2077;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private List<InterfaceC0576> f2078;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private float f2079;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private float f2080;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private Drawable f2081;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private Drawable f2082;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private static final int[] f2042 = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    static final int[] f2044 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ʻ, reason: contains not printable characters */
    class ViewOnApplyWindowInsetsListenerC0573 implements View.OnApplyWindowInsetsListener {
        ViewOnApplyWindowInsetsListenerC0573() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).m1768(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ʼ, reason: contains not printable characters */
    class C0574 extends C2447 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final Rect f2084 = new Rect();

        C0574() {
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private void m1773(C3968 c3968, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m1729(childAt)) {
                    c3968.m8764(childAt);
                }
            }
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        private void m1774(C3968 c3968, C3968 c39682) {
            Rect rect = this.f2084;
            c39682.m8777(rect);
            c3968.m8783(rect);
            c39682.m8778(rect);
            c3968.m8794(rect);
            c3968.m8762(c39682.m8774());
            c3968.m8747(c39682.m8790());
            c3968.m8734(c39682.m8782());
            c3968.m8738(c39682.m8785());
            c3968.m8739(c39682.m8758());
            c3968.m8735(c39682.m8765());
            c3968.m8741(c39682.m8768());
            c3968.m8742(c39682.m8767());
            c3968.m8791(c39682.m8784());
            c3968.m8753(c39682.m8771());
            c3968.m8745(c39682.m8781());
            c3968.m8730(c39682.m8776());
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean mo1775(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo1775(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewM1762 = DrawerLayout.this.m1762();
            if (viewM1762 == null) {
                return true;
            }
            CharSequence charSequenceM1767 = DrawerLayout.this.m1767(DrawerLayout.this.m1769(viewM1762));
            if (charSequenceM1767 == null) {
                return true;
            }
            text.add(charSequenceM1767);
            return true;
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˆ */
        public void mo1608(View view, AccessibilityEvent accessibilityEvent) {
            super.mo1608(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            if (DrawerLayout.f2043) {
                super.mo1609(view, c3968);
            } else {
                C3968 c3968M8722 = C3968.m8722(c3968);
                super.mo1609(view, c3968M8722);
                c3968.m8755(view);
                Object objM6347 = C2377.m6347(view);
                if (objM6347 instanceof View) {
                    c3968.m8749((View) objM6347);
                }
                m1774(c3968, c3968M8722);
                c3968M8722.m8779();
                m1773(c3968, (ViewGroup) view);
            }
            c3968.m8734(DrawerLayout.class.getName());
            c3968.m8741(false);
            c3968.m8742(false);
            c3968.m8788(C3968.C3969.f10818);
            c3968.m8788(C3968.C3969.f10820);
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public boolean mo1776(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f2043 || DrawerLayout.m1729(view)) {
                return super.mo1776(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ʽ, reason: contains not printable characters */
    static final class C0575 extends C2447 {
        C0575() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            if (DrawerLayout.m1729(view)) {
                return;
            }
            c3968.m8749(null);
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ʾ, reason: contains not printable characters */
    public interface InterfaceC0576 {
        /* JADX INFO: renamed from: ʻ */
        void mo107(int i);

        /* JADX INFO: renamed from: ʼ */
        void mo108(View view);

        /* JADX INFO: renamed from: ʽ */
        void mo109(View view, float f);

        /* JADX INFO: renamed from: ʾ */
        void mo110(View view);
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ˈ, reason: contains not printable characters */
    private class C0580 extends C4090.AbstractC4093 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final int f2095;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private C4090 f2096;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final Runnable f2097 = new RunnableC0581();

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ˈ$ʻ, reason: contains not printable characters */
        class RunnableC0581 implements Runnable {
            RunnableC0581() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0580.this.m1792();
            }
        }

        C0580(int i) {
            this.f2095 = i;
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private void m1780() {
            View viewM1760 = DrawerLayout.this.m1760(this.f2095 == 3 ? 5 : 3);
            if (viewM1760 != null) {
                DrawerLayout.this.m1747(viewM1760);
            }
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int mo1781(View view, int i, int i2) {
            if (DrawerLayout.this.m1741(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int mo1782(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int mo1783(View view) {
            if (DrawerLayout.this.m1740(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void mo1784(int i, int i2) {
            View viewM1760 = (i & 1) == 1 ? DrawerLayout.this.m1760(3) : DrawerLayout.this.m1760(5);
            if (viewM1760 == null || DrawerLayout.this.m1765(viewM1760) != 0) {
                return;
            }
            this.f2096.m9006(viewM1760, i2);
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public boolean mo1785(int i) {
            return false;
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void mo1786(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f2097, 160L);
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void mo1787(View view, int i) {
            ((C0577) view.getLayoutParams()).f2088 = false;
            m1780();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public void mo1788(int i) {
            DrawerLayout.this.m1763(this.f2095, i, this.f2096.m9022());
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public void mo1789(View view, int i, int i2, int i3, int i4) {
            float width = (DrawerLayout.this.m1741(view, 3) ? i + r3 : DrawerLayout.this.getWidth() - i) / view.getWidth();
            DrawerLayout.this.m1772(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public void mo1790(View view, float f, float f2) {
            int i;
            float fM1770 = DrawerLayout.this.m1770(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m1741(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && fM1770 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && fM1770 > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f2096.m9013(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public boolean mo1791(View view, int i) {
            return DrawerLayout.this.m1740(view) && DrawerLayout.this.m1741(view, this.f2095) && DrawerLayout.this.m1765(view) == 0;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        void m1792() {
            View viewM1760;
            int width;
            int iM9023 = this.f2096.m9023();
            boolean z = this.f2095 == 3;
            if (z) {
                viewM1760 = DrawerLayout.this.m1760(3);
                width = (viewM1760 != null ? -viewM1760.getWidth() : 0) + iM9023;
            } else {
                viewM1760 = DrawerLayout.this.m1760(5);
                width = DrawerLayout.this.getWidth() - iM9023;
            }
            if (viewM1760 != null) {
                if (((!z || viewM1760.getLeft() >= width) && (z || viewM1760.getLeft() <= width)) || DrawerLayout.this.m1765(viewM1760) != 0) {
                    return;
                }
                C0577 c0577 = (C0577) viewM1760.getLayoutParams();
                this.f2096.m9015(viewM1760, width, viewM1760.getTop());
                c0577.f2088 = true;
                DrawerLayout.this.invalidate();
                m1780();
                DrawerLayout.this.m1739();
            }
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public void m1793() {
            DrawerLayout.this.removeCallbacks(this.f2097);
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public void m1794(C4090 c4090) {
            this.f2096 = c4090;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f2043 = i >= 19;
        f2045 = i >= 21;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private boolean m1724(Drawable drawable, int i) {
        if (drawable == null || !C4470.m10019(drawable)) {
            return false;
        }
        C4470.m10024(drawable, i);
        return true;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean m1725(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM1731 = m1731(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM1731);
            motionEventM1731.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private Drawable m1726() {
        int iM6297 = C2377.m6297(this);
        if (iM6297 == 0) {
            Drawable drawable = this.f2054;
            if (drawable != null) {
                m1724(drawable, iM6297);
                return this.f2054;
            }
        } else {
            Drawable drawable2 = this.f2052;
            if (drawable2 != null) {
                m1724(drawable2, iM6297);
                return this.f2052;
            }
        }
        return this.f2069;
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private void m1727() {
        if (f2045) {
            return;
        }
        this.f2082 = m1726();
        this.f2072 = m1730();
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private boolean m1728(float f, float f2, View view) {
        if (this.f2058 == null) {
            this.f2058 = new Rect();
        }
        view.getHitRect(this.f2058);
        return this.f2058.contains((int) f, (int) f2);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    static boolean m1729(View view) {
        return (C2377.m6365(view) == 4 || C2377.m6365(view) == 2) ? false : true;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private Drawable m1730() {
        int iM6297 = C2377.m6297(this);
        if (iM6297 == 0) {
            Drawable drawable = this.f2052;
            if (drawable != null) {
                m1724(drawable, iM6297);
                return this.f2052;
            }
        } else {
            Drawable drawable2 = this.f2054;
            if (drawable2 != null) {
                m1724(drawable2, iM6297);
                return this.f2054;
            }
        }
        return this.f2056;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private MotionEvent m1731(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f2063 == null) {
                this.f2063 = new Matrix();
            }
            matrix.invert(this.f2063);
            motionEventObtain.transform(this.f2063);
        }
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    static String m1732(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private void m1733(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m1740(childAt)) && !(z && childAt == view)) {
                C2377.m6326(childAt, 4);
            } else {
                C2377.m6326(childAt, 1);
            }
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private static boolean m1734(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private boolean m1735() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0577) getChildAt(i).getLayoutParams()).f2088) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean m1736() {
        return m1762() != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!m1740(childAt)) {
                this.f2060.add(childAt);
            } else if (m1742(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
        }
        if (!z) {
            int size = this.f2060.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = this.f2060.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.f2060.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m1761() != null || m1740(view)) {
            C2377.m6326(view, 4);
        } else {
            C2377.m6326(view, 1);
        }
        if (f2043) {
            return;
        }
        C2377.m6315(view, this.f2047);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0577) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((C0577) getChildAt(i).getLayoutParams()).f2087);
        }
        this.f2055 = fMax;
        boolean zM9017 = this.f2059.m9017(true);
        boolean zM90172 = this.f2061.m9017(true);
        if (zM9017 || zM90172) {
            C2377.m6306(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f2055 <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (m1728(x, y, childAt) && !m1766(childAt) && m1725(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int height = getHeight();
        boolean zM1766 = m1766(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zM1766) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && m1734(childAt) && m1740(childAt) && childAt.getHeight() >= height) {
                    if (m1741(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.f2055;
        if (f > 0.0f && zM1766) {
            this.f2057.setColor((this.f2053 & 16777215) | (((int) ((((-16777216) & r2) >>> 24) * f)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.f2057);
        } else if (this.f2082 != null && m1741(view, 3)) {
            int intrinsicWidth = this.f2082.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f2059.m9023(), 1.0f));
            this.f2082.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f2082.setAlpha((int) (fMax * 255.0f));
            this.f2082.draw(canvas);
        } else if (this.f2072 != null && m1741(view, 5)) {
            int intrinsicWidth2 = this.f2072.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f2061.m9023(), 1.0f));
            this.f2072.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f2072.setAlpha((int) (fMax2 * 255.0f));
            this.f2072.draw(canvas);
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0577(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0577 ? new C0577((C0577) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0577((ViewGroup.MarginLayoutParams) layoutParams) : new C0577(layoutParams);
    }

    public float getDrawerElevation() {
        if (f2045) {
            return this.f2049;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f2081;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2067 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2067 = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object obj;
        super.onDraw(canvas);
        if (!this.f2048 || this.f2081 == null) {
            return;
        }
        int systemWindowInsetTop = (Build.VERSION.SDK_INT < 21 || (obj = this.f2050) == null) ? 0 : C2424.m6469(obj).getSystemWindowInsetTop();
        if (systemWindowInsetTop > 0) {
            this.f2081.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f2081.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            ˉˉ.ʽ r1 = r6.f2059
            boolean r1 = r1.m9016(r7)
            ˉˉ.ʽ r2 = r6.f2061
            boolean r2 = r2.m9016(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L38
        L1e:
            ˉˉ.ʽ r7 = r6.f2059
            boolean r7 = r7.m9009(r4)
            if (r7 == 0) goto L38
            androidx.drawerlayout.widget.DrawerLayout$ˈ r7 = r6.f2062
            r7.m1793()
            androidx.drawerlayout.widget.DrawerLayout$ˈ r7 = r6.f2064
            r7.m1793()
            goto L38
        L31:
            r6.m1752(r2)
            r6.f2075 = r3
            r6.f2076 = r3
        L38:
            r7 = 0
            goto L64
        L3a:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f2079 = r0
            r6.f2080 = r7
            float r4 = r6.f2055
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5f
            ˉˉ.ʽ r4 = r6.f2059
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.m9021(r0, r7)
            if (r7 == 0) goto L5f
            boolean r7 = r6.m1766(r7)
            if (r7 == 0) goto L5f
            r7 = 1
            goto L60
        L5f:
            r7 = 0
        L60:
            r6.f2075 = r3
            r6.f2076 = r3
        L64:
            if (r1 != 0) goto L74
            if (r7 != 0) goto L74
            boolean r7 = r6.m1735()
            if (r7 != 0) goto L74
            boolean r7 = r6.f2076
            if (r7 == 0) goto L73
            goto L74
        L73:
            r2 = 0
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m1736()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewM1762 = m1762();
        if (viewM1762 != null && m1765(viewM1762) == 0) {
            m1750();
        }
        return viewM1762 != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        this.f2066 = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                C0577 c0577 = (C0577) childAt.getLayoutParams();
                if (m1766(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) c0577).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) c0577).topMargin, childAt.getMeasuredWidth() + i8, ((ViewGroup.MarginLayoutParams) c0577).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m1741(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (c0577.f2087 * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i6 - r11) / f3;
                        i5 = i6 - ((int) (c0577.f2087 * f3));
                    }
                    boolean z2 = f != c0577.f2087;
                    int i9 = c0577.f2086 & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        int i12 = ((ViewGroup.MarginLayoutParams) c0577).topMargin;
                        if (i11 < i12) {
                            i11 = i12;
                        } else {
                            int i13 = i11 + measuredHeight;
                            int i14 = ((ViewGroup.MarginLayoutParams) c0577).bottomMargin;
                            if (i13 > i10 - i14) {
                                i11 = (i10 - i14) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        int i15 = ((ViewGroup.MarginLayoutParams) c0577).topMargin;
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight + i15);
                    } else {
                        int i16 = i4 - i2;
                        childAt.layout(i5, (i16 - ((ViewGroup.MarginLayoutParams) c0577).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i16 - ((ViewGroup.MarginLayoutParams) c0577).bottomMargin);
                    }
                    if (z2) {
                        m1772(childAt, f);
                    }
                    int i17 = c0577.f2087 > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i17) {
                        childAt.setVisibility(i17);
                    }
                }
            }
        }
        this.f2066 = false;
        this.f2067 = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z = this.f2050 != null && C2377.m6381(this);
        int iM6297 = C2377.m6297(this);
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0577 c0577 = (C0577) childAt.getLayoutParams();
                if (z) {
                    int iM6577 = C2480.m6577(c0577.f2086, iM6297);
                    if (C2377.m6381(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsetsM6469 = C2424.m6469(this.f2050);
                            if (iM6577 == 3) {
                                windowInsetsM6469 = windowInsetsM6469.replaceSystemWindowInsets(windowInsetsM6469.getSystemWindowInsetLeft(), windowInsetsM6469.getSystemWindowInsetTop(), 0, windowInsetsM6469.getSystemWindowInsetBottom());
                            } else if (iM6577 == 5) {
                                windowInsetsM6469 = windowInsetsM6469.replaceSystemWindowInsets(0, windowInsetsM6469.getSystemWindowInsetTop(), windowInsetsM6469.getSystemWindowInsetRight(), windowInsetsM6469.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsetsM6469);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsetsM64692 = C2424.m6469(this.f2050);
                        if (iM6577 == 3) {
                            windowInsetsM64692 = windowInsetsM64692.replaceSystemWindowInsets(windowInsetsM64692.getSystemWindowInsetLeft(), windowInsetsM64692.getSystemWindowInsetTop(), 0, windowInsetsM64692.getSystemWindowInsetBottom());
                        } else if (iM6577 == 5) {
                            windowInsetsM64692 = windowInsetsM64692.replaceSystemWindowInsets(0, windowInsetsM64692.getSystemWindowInsetTop(), windowInsetsM64692.getSystemWindowInsetRight(), windowInsetsM64692.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c0577).leftMargin = windowInsetsM64692.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c0577).topMargin = windowInsetsM64692.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c0577).rightMargin = windowInsetsM64692.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c0577).bottomMargin = windowInsetsM64692.getSystemWindowInsetBottom();
                    }
                }
                if (m1766(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c0577).leftMargin) - ((ViewGroup.MarginLayoutParams) c0577).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c0577).topMargin) - ((ViewGroup.MarginLayoutParams) c0577).bottomMargin, 1073741824));
                } else {
                    if (!m1740(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f2045) {
                        float fM6376 = C2377.m6376(childAt);
                        float f = this.f2049;
                        if (fM6376 != f) {
                            C2377.m6323(childAt, f);
                        }
                    }
                    int iM1769 = m1769(childAt) & 7;
                    boolean z4 = iM1769 == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m1732(iM1769) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.f2051 + ((ViewGroup.MarginLayoutParams) c0577).leftMargin + ((ViewGroup.MarginLayoutParams) c0577).rightMargin, ((ViewGroup.MarginLayoutParams) c0577).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) c0577).topMargin + ((ViewGroup.MarginLayoutParams) c0577).bottomMargin, ((ViewGroup.MarginLayoutParams) c0577).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewM1760;
        if (!(parcelable instanceof C0578)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0578 c0578 = (C0578) parcelable;
        super.onRestoreInstanceState(c0578.m8868());
        int i = c0578.f2090;
        if (i != 0 && (viewM1760 = m1760(i)) != null) {
            m1753(viewM1760);
        }
        int i2 = c0578.f2091;
        if (i2 != 3) {
            m1771(i2, 3);
        }
        int i3 = c0578.f2092;
        if (i3 != 3) {
            m1771(i3, 5);
        }
        int i4 = c0578.f2093;
        if (i4 != 3) {
            m1771(i4, 8388611);
        }
        int i5 = c0578.f2094;
        if (i5 != 3) {
            m1771(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m1727();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0578 c0578 = new C0578(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0577 c0577 = (C0577) getChildAt(i).getLayoutParams();
            int i2 = c0577.f2089;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                c0578.f2090 = c0577.f2086;
                break;
            }
        }
        c0578.f2091 = this.f2068;
        c0578.f2092 = this.f2070;
        c0578.f2093 = this.f2071;
        c0578.f2094 = this.f2073;
        return c0578;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            ˉˉ.ʽ r0 = r6.f2059
            r0.m9007(r7)
            ˉˉ.ʽ r0 = r6.f2061
            r0.m9007(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L69
            if (r0 == r2) goto L22
            r7 = 3
            if (r0 == r7) goto L1a
            goto L79
        L1a:
            r6.m1752(r2)
            r6.f2075 = r1
            r6.f2076 = r1
            goto L79
        L22:
            float r0 = r7.getX()
            float r7 = r7.getY()
            ˉˉ.ʽ r3 = r6.f2059
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.m9021(r4, r5)
            if (r3 == 0) goto L62
            boolean r3 = r6.m1766(r3)
            if (r3 == 0) goto L62
            float r3 = r6.f2079
            float r0 = r0 - r3
            float r3 = r6.f2080
            float r7 = r7 - r3
            ˉˉ.ʽ r3 = r6.f2059
            int r3 = r3.m9024()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L62
            android.view.View r7 = r6.m1761()
            if (r7 == 0) goto L62
            int r7 = r6.m1765(r7)
            r0 = 2
            if (r7 != r0) goto L60
            goto L62
        L60:
            r7 = 0
            goto L63
        L62:
            r7 = 1
        L63:
            r6.m1752(r7)
            r6.f2075 = r1
            goto L79
        L69:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f2079 = r0
            r6.f2080 = r7
            r6.f2075 = r1
            r6.f2076 = r1
        L79:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f2075 = z;
        if (z) {
            m1752(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f2066) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.f2049 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m1740(childAt)) {
                C2377.m6323(childAt, this.f2049);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC0576 interfaceC0576) {
        InterfaceC0576 interfaceC05762 = this.f2077;
        if (interfaceC05762 != null) {
            m1757(interfaceC05762);
        }
        if (interfaceC0576 != null) {
            m1737(interfaceC0576);
        }
        this.f2077 = interfaceC0576;
    }

    public void setDrawerLockMode(int i) {
        m1771(i, 3);
        m1771(i, 5);
    }

    public void setScrimColor(int i) {
        this.f2053 = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f2081 = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.f2081 = new ColorDrawable(i);
        invalidate();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m1737(InterfaceC0576 interfaceC0576) {
        if (interfaceC0576 == null) {
            return;
        }
        if (this.f2078 == null) {
            this.f2078 = new ArrayList();
        }
        this.f2078.add(interfaceC0576);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public boolean m1738(int i) {
        View viewM1760 = m1760(i);
        if (viewM1760 != null) {
            return m1742(viewM1760);
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m1739() {
        if (this.f2076) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f2076 = true;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    boolean m1740(View view) {
        int iM6577 = C2480.m6577(((C0577) view.getLayoutParams()).f2086, C2377.m6297(view));
        return ((iM6577 & 3) == 0 && (iM6577 & 5) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean m1741(View view, int i) {
        return (m1769(view) & i) == i;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public boolean m1742(View view) {
        if (m1740(view)) {
            return (((C0577) view.getLayoutParams()).f2089 & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m1743(int i) {
        m1745(i, true);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public boolean m1744(View view) {
        if (m1740(view)) {
            return ((C0577) view.getLayoutParams()).f2087 > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m1745(int i, boolean z) {
        View viewM1760 = m1760(i);
        if (viewM1760 != null) {
            m1748(viewM1760, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m1732(i));
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public boolean m1746(int i) {
        View viewM1760 = m1760(i);
        if (viewM1760 != null) {
            return m1744(viewM1760);
        }
        return false;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m1747(View view) {
        m1748(view, true);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m1748(View view, boolean z) {
        if (!m1740(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0577 c0577 = (C0577) view.getLayoutParams();
        if (this.f2067) {
            c0577.f2087 = 0.0f;
            c0577.f2089 = 0;
        } else if (z) {
            c0577.f2089 |= 4;
            if (m1741(view, 3)) {
                this.f2059.m9015(view, -view.getWidth(), view.getTop());
            } else {
                this.f2061.m9015(view, getWidth(), view.getTop());
            }
        } else {
            m1751(view, 0.0f);
            m1763(c0577.f2086, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m1749(int i) {
        m1755(i, true);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m1750() {
        m1752(false);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    void m1751(View view, float f) {
        float fM1770 = m1770(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (fM1770 * width));
        if (!m1741(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m1772(view, f);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m1752(boolean z) {
        int childCount = getChildCount();
        boolean zM9015 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0577 c0577 = (C0577) childAt.getLayoutParams();
            if (m1740(childAt) && (!z || c0577.f2088)) {
                zM9015 |= m1741(childAt, 3) ? this.f2059.m9015(childAt, -childAt.getWidth(), childAt.getTop()) : this.f2061.m9015(childAt, getWidth(), childAt.getTop());
                c0577.f2088 = false;
            }
        }
        this.f2062.m1793();
        this.f2064.m1793();
        if (zM9015) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m1753(View view) {
        m1759(view, true);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m1754(View view) {
        View rootView;
        C0577 c0577 = (C0577) view.getLayoutParams();
        if ((c0577.f2089 & 1) == 1) {
            c0577.f2089 = 0;
            List<InterfaceC0576> list = this.f2078;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2078.get(size).mo110(view);
                }
            }
            m1733(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m1755(int i, boolean z) {
        View viewM1760 = m1760(i);
        if (viewM1760 != null) {
            m1759(viewM1760, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m1732(i));
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m1756(View view) {
        C0577 c0577 = (C0577) view.getLayoutParams();
        if ((c0577.f2089 & 1) == 0) {
            c0577.f2089 = 1;
            List<InterfaceC0576> list = this.f2078;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2078.get(size).mo108(view);
                }
            }
            m1733(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public void m1757(InterfaceC0576 interfaceC0576) {
        List<InterfaceC0576> list;
        if (interfaceC0576 == null || (list = this.f2078) == null) {
            return;
        }
        list.remove(interfaceC0576);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    void m1758(View view, float f) {
        List<InterfaceC0576> list = this.f2078;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2078.get(size).mo109(view, f);
            }
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public void m1759(View view, boolean z) {
        if (!m1740(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0577 c0577 = (C0577) view.getLayoutParams();
        if (this.f2067) {
            c0577.f2087 = 1.0f;
            c0577.f2089 = 1;
            m1733(view, true);
        } else if (z) {
            c0577.f2089 |= 2;
            if (m1741(view, 3)) {
                this.f2059.m9015(view, 0, view.getTop());
            } else {
                this.f2061.m9015(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m1751(view, 1.0f);
            m1763(c0577.f2086, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    View m1760(int i) {
        int iM6577 = C2480.m6577(i, C2377.m6297(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m1769(childAt) & 7) == iM6577) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    View m1761() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((C0577) childAt.getLayoutParams()).f2089 & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    View m1762() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m1740(childAt) && m1744(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    void m1763(int i, int i2, View view) {
        int i3;
        int iM9025 = this.f2059.m9025();
        int iM90252 = this.f2061.m9025();
        if (iM9025 == 1 || iM90252 == 1) {
            i3 = 1;
        } else {
            i3 = 2;
            if (iM9025 != 2 && iM90252 != 2) {
                i3 = 0;
            }
        }
        if (view != null && i2 == 0) {
            float f = ((C0577) view.getLayoutParams()).f2087;
            if (f == 0.0f) {
                m1754(view);
            } else if (f == 1.0f) {
                m1756(view);
            }
        }
        if (i3 != this.f2065) {
            this.f2065 = i3;
            List<InterfaceC0576> list = this.f2078;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2078.get(size).mo107(i3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public int m1764(int i) {
        int iM6297 = C2377.m6297(this);
        if (i == 3) {
            int i2 = this.f2068;
            if (i2 != 3) {
                return i2;
            }
            int i3 = iM6297 == 0 ? this.f2071 : this.f2073;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.f2070;
            if (i4 != 3) {
                return i4;
            }
            int i5 = iM6297 == 0 ? this.f2073 : this.f2071;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.f2071;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iM6297 == 0 ? this.f2068 : this.f2070;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.f2073;
        if (i8 != 3) {
            return i8;
        }
        int i9 = iM6297 == 0 ? this.f2070 : this.f2068;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public int m1765(View view) {
        if (m1740(view)) {
            return m1764(((C0577) view.getLayoutParams()).f2086);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    boolean m1766(View view) {
        return ((C0577) view.getLayoutParams()).f2086 == 0;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public CharSequence m1767(int i) {
        int iM6577 = C2480.m6577(i, C2377.m6297(this));
        if (iM6577 == 3) {
            return this.f2074;
        }
        if (iM6577 == 5) {
            return this.f2046;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public void m1768(Object obj, boolean z) {
        this.f2050 = obj;
        this.f2048 = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    int m1769(View view) {
        return C2480.m6577(((C0577) view.getLayoutParams()).f2086, C2377.m6297(this));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    float m1770(View view) {
        return ((C0577) view.getLayoutParams()).f2087;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public void m1771(int i, int i2) {
        View viewM1760;
        int iM6577 = C2480.m6577(i2, C2377.m6297(this));
        if (i2 == 3) {
            this.f2068 = i;
        } else if (i2 == 5) {
            this.f2070 = i;
        } else if (i2 == 8388611) {
            this.f2071 = i;
        } else if (i2 == 8388613) {
            this.f2073 = i;
        }
        if (i != 0) {
            (iM6577 == 3 ? this.f2059 : this.f2061).m9005();
        }
        if (i != 1) {
            if (i == 2 && (viewM1760 = m1760(iM6577)) != null) {
                m1753(viewM1760);
                return;
            }
            return;
        }
        View viewM17602 = m1760(iM6577);
        if (viewM17602 != null) {
            m1747(viewM17602);
        }
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    void m1772(View view, float f) {
        C0577 c0577 = (C0577) view.getLayoutParams();
        if (f == c0577.f2087) {
            return;
        }
        c0577.f2087 = f;
        m1758(view, f);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2047 = new C0575();
        this.f2053 = -1728053248;
        this.f2057 = new Paint();
        this.f2067 = true;
        this.f2068 = 3;
        this.f2070 = 3;
        this.f2071 = 3;
        this.f2073 = 3;
        this.f2054 = null;
        this.f2052 = null;
        this.f2069 = null;
        this.f2056 = null;
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.f2051 = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        C0580 c0580 = new C0580(3);
        this.f2062 = c0580;
        C0580 c05802 = new C0580(5);
        this.f2064 = c05802;
        C4090 c4090M8996 = C4090.m8996(this, 1.0f, c0580);
        this.f2059 = c4090M8996;
        c4090M8996.m9011(1);
        c4090M8996.m9014(f2);
        c0580.m1794(c4090M8996);
        C4090 c4090M89962 = C4090.m8996(this, 1.0f, c05802);
        this.f2061 = c4090M89962;
        c4090M89962.m9011(2);
        c4090M89962.m9014(f2);
        c05802.m1794(c4090M89962);
        setFocusableInTouchMode(true);
        C2377.m6326(this, 1);
        C2377.m6315(this, new C0574());
        setMotionEventSplittingEnabled(false);
        if (C2377.m6381(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0573());
                setSystemUiVisibility(1280);
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f2042);
                try {
                    this.f2081 = typedArrayObtainStyledAttributes.getDrawable(0);
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            } else {
                this.f2081 = null;
            }
        }
        this.f2049 = f * 10.0f;
        this.f2060 = new ArrayList<>();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0577(getContext(), attributeSet);
    }

    public void setStatusBarBackground(int i) {
        this.f2081 = i != 0 ? C4362.m9749(getContext(), i) : null;
        invalidate();
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ʿ, reason: contains not printable characters */
    public static class C0577 extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int f2086;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        float f2087;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f2088;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2089;

        public C0577(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2086 = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f2044);
            this.f2086 = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0577(int i, int i2) {
            super(i, i2);
            this.f2086 = 0;
        }

        public C0577(C0577 c0577) {
            super((ViewGroup.MarginLayoutParams) c0577);
            this.f2086 = 0;
            this.f2086 = c0577.f2086;
        }

        public C0577(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2086 = 0;
        }

        public C0577(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2086 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ˆ, reason: contains not printable characters */
    protected static class C0578 extends AbstractC4043 {
        public static final Parcelable.Creator<C0578> CREATOR = new C0579();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2090;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2091;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f2092;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2093;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        int f2094;

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ˆ$ʻ, reason: contains not printable characters */
        static class C0579 implements Parcelable.ClassLoaderCreator<C0578> {
            C0579() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0578 createFromParcel(Parcel parcel) {
                return new C0578(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0578 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0578(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0578[] newArray(int i) {
                return new C0578[i];
            }
        }

        public C0578(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2090 = 0;
            this.f2090 = parcel.readInt();
            this.f2091 = parcel.readInt();
            this.f2092 = parcel.readInt();
            this.f2093 = parcel.readInt();
            this.f2094 = parcel.readInt();
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f2090);
            parcel.writeInt(this.f2091);
            parcel.writeInt(this.f2092);
            parcel.writeInt(this.f2093);
            parcel.writeInt(this.f2094);
        }

        public C0578(Parcelable parcelable) {
            super(parcelable);
            this.f2090 = 0;
        }
    }
}
