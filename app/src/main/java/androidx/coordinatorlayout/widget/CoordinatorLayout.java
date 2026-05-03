package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p028.C2377;
import p028.C2408;
import p028.C2426;
import p028.C2480;
import p028.InterfaceC2368;
import p028.InterfaceC2498;
import p028.InterfaceC2500;
import p055.C2820;
import p055.C2824;
import p055.InterfaceC2822;
import p104.AbstractC4043;
import p127.C4228;
import p127.C4229;
import p127.C4230;
import p131.C4362;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC2498, InterfaceC2500 {

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    static final String f1792;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    static final Class<?>[] f1793;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    static final ThreadLocal<Map<String, Constructor<AbstractC0407>>> f1794;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    static final Comparator<View> f1795;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static final InterfaceC2822<Rect> f1796;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final List<View> f1797;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0416<View> f1798;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final List<View> f1799;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final List<View> f1800;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Paint f1801;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int[] f1802;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int[] f1803;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f1804;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f1805;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int[] f1806;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private View f1807;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private View f1808;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private ViewTreeObserverOnPreDrawListenerC0411 f1809;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f1810;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C2426 f1811;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean f1812;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Drawable f1813;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    ViewGroup.OnHierarchyChangeListener f1814;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private InterfaceC2368 f1815;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private final C2408 f1816;

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ʻ, reason: contains not printable characters */
    class C0405 implements InterfaceC2368 {
        C0405() {
        }

        @Override // p028.InterfaceC2368
        /* JADX INFO: renamed from: ʻ */
        public C2426 mo271(View view, C2426 c2426) {
            return CoordinatorLayout.this.m1314(c2426);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ʼ, reason: contains not printable characters */
    public interface InterfaceC0406 {
        AbstractC0407 getBehavior();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ʽ, reason: contains not printable characters */
    public static abstract class AbstractC0407<V extends View> {
        public AbstractC0407() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean m1323(CoordinatorLayout coordinatorLayout, V v) {
            return m1328(coordinatorLayout, v) > 0.0f;
        }

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        public void mo1324(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
            if (i == 0) {
                m1344(coordinatorLayout, v, view);
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean mo1325(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m1326(CoordinatorLayout coordinatorLayout, V v) {
            return -16777216;
        }

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        public boolean mo1327(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public float m1328(CoordinatorLayout coordinatorLayout, V v) {
            return 0.0f;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public boolean mo1329(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void mo1331(C0410 c0410) {
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public boolean mo1332(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void mo1333(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public void mo1334() {
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public boolean mo1335(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public boolean mo1336(CoordinatorLayout coordinatorLayout, V v, int i) {
            return false;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public boolean mo1337(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public boolean m1338(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2, boolean z) {
            return false;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public boolean mo1339(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
            return false;
        }

        @Deprecated
        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public void m1340(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public void mo1341(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 0) {
                m1340(coordinatorLayout, v, view, i, i2, iArr);
            }
        }

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        public boolean mo1342(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                return m1352(coordinatorLayout, v, view, view2, i);
            }
            return false;
        }

        @Deprecated
        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public void m1343(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public void m1344(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        @Deprecated
        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public void m1345(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                m1343(coordinatorLayout, v, view, i, i2, i3, i4);
            }
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public void mo1346(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            m1345(coordinatorLayout, v, view, i, i2, i3, i4, i5);
        }

        @Deprecated
        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public void m1347(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public void m1348(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
            if (i2 == 0) {
                m1347(coordinatorLayout, v, view, view2, i);
            }
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public boolean mo1349(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z) {
            return false;
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public void mo1350(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public Parcelable mo1351(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        public boolean m1352(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
            return false;
        }

        public AbstractC0407(Context context, AttributeSet attributeSet) {
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public C2426 m1330(CoordinatorLayout coordinatorLayout, V v, C2426 c2426) {
            return c2426;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ʾ, reason: contains not printable characters */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface InterfaceC0408 {
        Class<? extends AbstractC0407> value();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ʿ, reason: contains not printable characters */
    private class ViewGroupOnHierarchyChangeListenerC0409 implements ViewGroup.OnHierarchyChangeListener {
        ViewGroupOnHierarchyChangeListenerC0409() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1814;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m1312(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1814;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ˈ, reason: contains not printable characters */
    class ViewTreeObserverOnPreDrawListenerC0411 implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC0411() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m1312(0);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ˊ, reason: contains not printable characters */
    static class C0414 implements Comparator<View> {
        C0414() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM6353 = C2377.m6353(view);
            float fM63532 = C2377.m6353(view2);
            if (fM6353 > fM63532) {
                return -1;
            }
            return fM6353 < fM63532 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f1792 = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f1795 = new C0414();
        } else {
            f1795 = null;
        }
        f1793 = new Class[]{Context.class, AttributeSet.class};
        f1794 = new ThreadLocal<>();
        f1796 = new C2824(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4228.f11553);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Rect m1279() {
        Rect rectMo7547 = f1796.mo7547();
        return rectMo7547 == null ? new Rect() : rectMo7547;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m1280(View view, int i) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        Rect rectM1279 = m1279();
        rectM1279.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0410).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0410).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0410).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0410).bottomMargin);
        if (this.f1811 != null && C2377.m6381(this) && !C2377.m6381(view)) {
            rectM1279.left += this.f1811.m6480();
            rectM1279.top += this.f1811.m6482();
            rectM1279.right -= this.f1811.m6481();
            rectM1279.bottom -= this.f1811.m6479();
        }
        Rect rectM12792 = m1279();
        C2480.m6576(m1293(c0410.f1821), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM1279, rectM12792, i);
        view.layout(rectM12792.left, rectM12792.top, rectM12792.right, rectM12792.bottom);
        m1290(rectM1279);
        m1290(rectM12792);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m1281(View view, int i, int i2) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        int iM6577 = C2480.m6577(m1295(c0410.f1821), i2);
        int i3 = iM6577 & 7;
        int i4 = iM6577 & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int iM1298 = m1298(i) - measuredWidth;
        if (i3 == 1) {
            iM1298 += measuredWidth / 2;
        } else if (i3 == 5) {
            iM1298 += measuredWidth;
        }
        int i5 = i4 != 16 ? i4 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0410).leftMargin, Math.min(iM1298, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c0410).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0410).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0410).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int m1282(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private void m1283(View view, View view2, int i) {
        Rect rectM1279 = m1279();
        Rect rectM12792 = m1279();
        try {
            m1319(view2, rectM1279);
            m1320(view, i, rectM1279, rectM12792);
            view.layout(rectM12792.left, rectM12792.top, rectM12792.right, rectM12792.bottom);
        } finally {
            m1290(rectM1279);
            m1290(rectM12792);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m1284(C0410 c0410, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0410).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c0410).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0410).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) c0410).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C2426 m1285(C2426 c2426) {
        AbstractC0407 abstractC0407M1361;
        if (c2426.m6485()) {
            return c2426;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (C2377.m6381(childAt) && (abstractC0407M1361 = ((C0410) childAt.getLayoutParams()).m1361()) != null) {
                c2426 = abstractC0407M1361.m1330(this, childAt, c2426);
                if (c2426.m6485()) {
                    break;
                }
            }
        }
        return c2426;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m1286(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int i3;
        int i4;
        int height;
        int i5;
        int i6;
        int i7;
        if (C2377.m6375(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0410 c0410 = (C0410) view.getLayoutParams();
            AbstractC0407 abstractC0407M1361 = c0410.m1361();
            Rect rectM1279 = m1279();
            Rect rectM12792 = m1279();
            rectM12792.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (abstractC0407M1361 == null || !abstractC0407M1361.mo1325(this, view, rectM1279)) {
                rectM1279.set(rectM12792);
            } else if (!rectM12792.contains(rectM1279)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM1279.toShortString() + " | Bounds:" + rectM12792.toShortString());
            }
            m1290(rectM12792);
            if (rectM1279.isEmpty()) {
                m1290(rectM1279);
                return;
            }
            int iM6577 = C2480.m6577(c0410.f1826, i);
            boolean z3 = true;
            if ((iM6577 & 48) != 48 || (i6 = (rectM1279.top - ((ViewGroup.MarginLayoutParams) c0410).topMargin) - c0410.f1828) >= (i7 = rect.top)) {
                z = false;
            } else {
                m1299(view, i7 - i6);
                z = true;
            }
            if ((iM6577 & 80) == 80 && (height = ((getHeight() - rectM1279.bottom) - ((ViewGroup.MarginLayoutParams) c0410).bottomMargin) + c0410.f1828) < (i5 = rect.bottom)) {
                m1299(view, height - i5);
                z = true;
            }
            if (!z) {
                m1299(view, 0);
            }
            if ((iM6577 & 3) != 3 || (i3 = (rectM1279.left - ((ViewGroup.MarginLayoutParams) c0410).leftMargin) - c0410.f1827) >= (i4 = rect.left)) {
                z2 = false;
            } else {
                m1297(view, i4 - i3);
                z2 = true;
            }
            if ((iM6577 & 5) != 5 || (width = ((getWidth() - rectM1279.right) - ((ViewGroup.MarginLayoutParams) c0410).rightMargin) + c0410.f1827) >= (i2 = rect.right)) {
                z3 = z2;
            } else {
                m1297(view, width - i2);
            }
            if (!z3) {
                m1297(view, 0);
            }
            m1290(rectM1279);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    static AbstractC0407 m1287(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f1792;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<AbstractC0407>>> threadLocal = f1794;
            Map<String, Constructor<AbstractC0407>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<AbstractC0407> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f1793);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private void m1288() {
        this.f1797.clear();
        this.f1798.m1383();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0410 c0410M1322 = m1322(childAt);
            c0410M1322.m1359(this, childAt);
            this.f1798.m1382(childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (c0410M1322.m1357(this, childAt, childAt2)) {
                        if (!this.f1798.m1384(childAt2)) {
                            this.f1798.m1382(childAt2);
                        }
                        this.f1798.m1381(childAt2, childAt);
                    }
                }
            }
        }
        this.f1797.addAll(this.f1798.m1387());
        Collections.reverse(this.f1797);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean m1289(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f1799;
        m1301(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zMo1335 = false;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0410 c0410 = (C0410) view.getLayoutParams();
            AbstractC0407 abstractC0407M1361 = c0410.m1361();
            if (!(zMo1335 || z) || actionMasked == 0) {
                if (!zMo1335 && abstractC0407M1361 != null) {
                    if (i == 0) {
                        zMo1335 = abstractC0407M1361.mo1335(this, view, motionEvent);
                    } else if (i == 1) {
                        zMo1335 = abstractC0407M1361.mo1327(this, view, motionEvent);
                    }
                    if (zMo1335) {
                        this.f1807 = view;
                    }
                }
                boolean zM1358 = c0410.m1358();
                boolean zM1364 = c0410.m1364(this, view);
                z = zM1364 && !zM1358;
                if (zM1364 && !z) {
                    break;
                }
            } else if (abstractC0407M1361 != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    abstractC0407M1361.mo1335(this, view, motionEventObtain);
                } else if (i == 1) {
                    abstractC0407M1361.mo1327(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zMo1335;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private static void m1290(Rect rect) {
        rect.setEmpty();
        f1796.mo7546(rect);
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private static int m1291(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private boolean m1292(View view) {
        return this.f1798.m1388(view);
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private static int m1293(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private void m1294(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0407 abstractC0407M1361 = ((C0410) childAt.getLayoutParams()).m1361();
            if (abstractC0407M1361 != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    abstractC0407M1361.mo1335(this, childAt, motionEventObtain);
                } else {
                    abstractC0407M1361.mo1327(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0410) getChildAt(i2).getLayoutParams()).m1368();
        }
        this.f1807 = null;
        this.f1804 = false;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private static int m1295(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private void m1296(View view, int i, Rect rect, Rect rect2, C0410 c0410, int i2, int i3) {
        int iM6577 = C2480.m6577(m1291(c0410.f1821), i);
        int iM65772 = C2480.m6577(m1293(c0410.f1822), i);
        int i4 = iM6577 & 7;
        int i5 = iM6577 & 112;
        int i6 = iM65772 & 7;
        int i7 = iM65772 & 112;
        int iWidth = i6 != 1 ? i6 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i7 != 16 ? i7 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i4 == 1) {
            iWidth -= i2 / 2;
        } else if (i4 != 5) {
            iWidth -= i2;
        }
        if (i5 == 16) {
            iHeight -= i3 / 2;
        } else if (i5 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private void m1297(View view, int i) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        int i2 = c0410.f1827;
        if (i2 != i) {
            C2377.m6299(view, i - i2);
            c0410.f1827 = i;
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int m1298(int i) {
        int[] iArr = this.f1806;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private void m1299(View view, int i) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        int i2 = c0410.f1828;
        if (i2 != i) {
            C2377.m6300(view, i - i2);
            c0410.f1828 = i;
        }
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private void m1300() {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (!C2377.m6381(this)) {
            C2377.m6328(this, null);
            return;
        }
        if (this.f1815 == null) {
            this.f1815 = new C0405();
        }
        C2377.m6328(this, this.f1815);
        setSystemUiVisibility(1280);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m1301(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = f1795;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0410) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        AbstractC0407 abstractC0407 = c0410.f1819;
        if (abstractC0407 != null) {
            float fM1328 = abstractC0407.m1328(this, view);
            if (fM1328 > 0.0f) {
                if (this.f1801 == null) {
                    this.f1801 = new Paint();
                }
                this.f1801.setColor(c0410.f1819.m1326(this, view));
                this.f1801.setAlpha(m1282(Math.round(fM1328 * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1801);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1813;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    final List<View> getDependencySortedChildren() {
        m1288();
        return Collections.unmodifiableList(this.f1797);
    }

    public final C2426 getLastWindowInsets() {
        return this.f1811;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1816.m6439();
    }

    public Drawable getStatusBarBackground() {
        return this.f1813;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m1294(false);
        if (this.f1810) {
            if (this.f1809 == null) {
                this.f1809 = new ViewTreeObserverOnPreDrawListenerC0411();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1809);
        }
        if (this.f1811 == null && C2377.m6381(this)) {
            C2377.m6312(this);
        }
        this.f1805 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1294(false);
        if (this.f1810 && this.f1809 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1809);
        }
        View view = this.f1808;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1805 = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1812 || this.f1813 == null) {
            return;
        }
        C2426 c2426 = this.f1811;
        int iM6482 = c2426 != null ? c2426.m6482() : 0;
        if (iM6482 > 0) {
            this.f1813.setBounds(0, 0, getWidth(), iM6482);
            this.f1813.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m1294(true);
        }
        boolean zM1289 = m1289(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m1294(true);
        }
        return zM1289;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AbstractC0407 abstractC0407M1361;
        int iM6297 = C2377.m6297(this);
        int size = this.f1797.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f1797.get(i5);
            if (view.getVisibility() != 8 && ((abstractC0407M1361 = ((C0410) view.getLayoutParams()).m1361()) == null || !abstractC0407M1361.mo1336(this, view, iM6297))) {
                m1305(view, iM6297);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        AbstractC0407 abstractC0407M1361;
        int childCount = getChildCount();
        boolean zM1338 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0410 c0410 = (C0410) childAt.getLayoutParams();
                if (c0410.m1365(0) && (abstractC0407M1361 = c0410.m1361()) != null) {
                    zM1338 |= abstractC0407M1361.m1338(this, childAt, view, f, f2, z);
                }
            }
        }
        if (zM1338) {
            m1312(1);
        }
        return zM1338;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onNestedPreFling(View view, float f, float f2) {
        AbstractC0407 abstractC0407M1361;
        int childCount = getChildCount();
        boolean zMo1339 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0410 c0410 = (C0410) childAt.getLayoutParams();
                if (c0410.m1365(0) && (abstractC0407M1361 = c0410.m1361()) != null) {
                    zMo1339 |= abstractC0407M1361.mo1339(this, childAt, view, f, f2);
                }
            }
        }
        return zMo1339;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo557(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo561(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo555(view, view2, i, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0412)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0412 c0412 = (C0412) parcelable;
        super.onRestoreInstanceState(c0412.m8868());
        SparseArray<Parcelable> sparseArray = c0412.f1838;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0407 abstractC0407M1361 = m1322(childAt).m1361();
            if (id != -1 && abstractC0407M1361 != null && (parcelable2 = sparseArray.get(id)) != null) {
                abstractC0407M1361.mo1350(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableMo1351;
        C0412 c0412 = new C0412(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0407 abstractC0407M1361 = ((C0410) childAt.getLayoutParams()).m1361();
            if (id != -1 && abstractC0407M1361 != null && (parcelableMo1351 = abstractC0407M1361.mo1351(this, childAt)) != null) {
                sparseArray.append(id, parcelableMo1351);
            }
        }
        c0412.f1838 = sparseArray;
        return c0412;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo562(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p028.InterfaceC2341
    public void onStopNestedScroll(View view) {
        mo556(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f1807
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.m1289(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = 0
            goto L2c
        L17:
            r3 = 0
        L18:
            android.view.View r6 = r0.f1807
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$ˆ r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C0410) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$ʽ r6 = r6.m1361()
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f1807
            boolean r6 = r6.mo1327(r0, r7, r1)
        L2c:
            android.view.View r7 = r0.f1807
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r11 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L54
            r1 = 3
            if (r2 != r1) goto L57
        L54:
            r0.m1294(r5)
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        AbstractC0407 abstractC0407M1361 = ((C0410) view.getLayoutParams()).m1361();
        if (abstractC0407M1361 == null || !abstractC0407M1361.mo1349(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.f1804) {
            return;
        }
        m1294(false);
        this.f1804 = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m1300();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1814 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1813;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1813 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1813.setState(getDrawableState());
                }
                C4470.m10024(this.f1813, C2377.m6297(this));
                this.f1813.setVisible(getVisibility() == 0, false);
                this.f1813.setCallback(this);
            }
            C2377.m6306(this);
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? C4362.m9749(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1813;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.f1813.setVisible(z, false);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1813;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m1302() {
        if (this.f1805) {
            if (this.f1809 == null) {
                this.f1809 = new ViewTreeObserverOnPreDrawListenerC0411();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1809);
        }
        this.f1810 = true;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    void m1303(View view, int i) {
        AbstractC0407 abstractC0407M1361;
        C0410 c0410 = (C0410) view.getLayoutParams();
        if (c0410.f1829 != null) {
            Rect rectM1279 = m1279();
            Rect rectM12792 = m1279();
            Rect rectM12793 = m1279();
            m1319(c0410.f1829, rectM1279);
            m1315(view, false, rectM12792);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m1296(view, i, rectM1279, rectM12793, c0410, measuredWidth, measuredHeight);
            boolean z = (rectM12793.left == rectM12792.left && rectM12793.top == rectM12792.top) ? false : true;
            m1284(c0410, rectM12793, measuredWidth, measuredHeight);
            int i2 = rectM12793.left - rectM12792.left;
            int i3 = rectM12793.top - rectM12792.top;
            if (i2 != 0) {
                C2377.m6299(view, i2);
            }
            if (i3 != 0) {
                C2377.m6300(view, i3);
            }
            if (z && (abstractC0407M1361 = c0410.m1361()) != null) {
                abstractC0407M1361.mo1332(this, view, c0410.f1829);
            }
            m1290(rectM1279);
            m1290(rectM12792);
            m1290(rectM12793);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m1304(View view) {
        List listM1385 = this.f1798.m1385(view);
        if (listM1385 == null || listM1385.isEmpty()) {
            return;
        }
        for (int i = 0; i < listM1385.size(); i++) {
            View view2 = (View) listM1385.get(i);
            AbstractC0407 abstractC0407M1361 = ((C0410) view2.getLayoutParams()).m1361();
            if (abstractC0407M1361 != null) {
                abstractC0407M1361.mo1332(this, view2, view);
            }
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m1305(View view, int i) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        if (c0410.m1356()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c0410.f1829;
        if (view2 != null) {
            m1283(view, view2, i);
            return;
        }
        int i2 = c0410.f1823;
        if (i2 >= 0) {
            m1281(view, i2, i);
        } else {
            m1280(view, i);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m1306() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            if (m1292(getChildAt(i))) {
                z = true;
                break;
            }
            i++;
        }
        if (z != this.f1810) {
            if (z) {
                m1302();
            } else {
                m1311();
            }
        }
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˉ */
    public void mo555(View view, View view2, int i, int i2) {
        AbstractC0407 abstractC0407M1361;
        this.f1816.m6441(view, view2, i, i2);
        this.f1808 = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0410 c0410 = (C0410) childAt.getLayoutParams();
            if (c0410.m1365(i2) && (abstractC0407M1361 = c0410.m1361()) != null) {
                abstractC0407M1361.m1348(this, childAt, view, view2, i, i2);
            }
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m1307(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˊ */
    public void mo556(View view, int i) {
        this.f1816.m6442(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0410 c0410 = (C0410) childAt.getLayoutParams();
            if (c0410.m1365(i)) {
                AbstractC0407 abstractC0407M1361 = c0410.m1361();
                if (abstractC0407M1361 != null) {
                    abstractC0407M1361.mo1324(this, childAt, view, i);
                }
                c0410.m1367(i);
                c0410.m1366();
            }
        }
        this.f1808 = null;
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ˋ */
    public void mo557(View view, int i, int i2, int[] iArr, int i3) {
        AbstractC0407 abstractC0407M1361;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0410 c0410 = (C0410) childAt.getLayoutParams();
                if (c0410.m1365(i3) && (abstractC0407M1361 = c0410.m1361()) != null) {
                    int[] iArr2 = this.f1802;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0407M1361.mo1341(this, childAt, view, i, i2, iArr2, i3);
                    int[] iArr3 = this.f1802;
                    iMax = i > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f1802;
                    iMax2 = i2 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            m1312(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0410 generateDefaultLayoutParams() {
        return new C0410(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0410 generateLayoutParams(AttributeSet attributeSet) {
        return new C0410(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    void m1310(View view, Rect rect) {
        ((C0410) view.getLayoutParams()).m1371(rect);
    }

    @Override // p028.InterfaceC2500
    /* JADX INFO: renamed from: ˑ */
    public void mo560(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        AbstractC0407 abstractC0407M1361;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0410 c0410 = (C0410) childAt.getLayoutParams();
                if (c0410.m1365(i5) && (abstractC0407M1361 = c0410.m1361()) != null) {
                    int[] iArr2 = this.f1802;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0407M1361.mo1346(this, childAt, view, i, i2, i3, i4, i5, iArr2);
                    int[] iArr3 = this.f1802;
                    iMax = i3 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i4 > 0 ? Math.max(iMax2, this.f1802[1]) : Math.min(iMax2, this.f1802[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            m1312(1);
        }
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    void m1311() {
        if (this.f1805 && this.f1809 != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1809);
        }
        this.f1810 = false;
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: י */
    public void mo561(View view, int i, int i2, int i3, int i4, int i5) {
        mo560(view, i, i2, i3, i4, 0, this.f1803);
    }

    @Override // p028.InterfaceC2498
    /* JADX INFO: renamed from: ـ */
    public boolean mo562(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0410 c0410 = (C0410) childAt.getLayoutParams();
                AbstractC0407 abstractC0407M1361 = c0410.m1361();
                if (abstractC0407M1361 != null) {
                    boolean zMo1342 = abstractC0407M1361.mo1342(this, childAt, view, view2, i, i2);
                    z |= zMo1342;
                    c0410.m1372(i2, zMo1342);
                } else {
                    c0410.m1372(i2, false);
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void m1312(int r18) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m1312(int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0410 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0410 ? new C0410((C0410) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0410((ViewGroup.MarginLayoutParams) layoutParams) : new C0410(layoutParams);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    final C2426 m1314(C2426 c2426) {
        if (C2820.m7544(this.f1811, c2426)) {
            return c2426;
        }
        this.f1811 = c2426;
        boolean z = false;
        boolean z2 = c2426 != null && c2426.m6482() > 0;
        this.f1812 = z2;
        if (!z2 && getBackground() == null) {
            z = true;
        }
        setWillNotDraw(z);
        C2426 c2426M1285 = m1285(c2426);
        requestLayout();
        return c2426M1285;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m1315(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m1319(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public List<View> m1316(View view) {
        List<View> listM1386 = this.f1798.m1386(view);
        this.f1800.clear();
        if (listM1386 != null) {
            this.f1800.addAll(listM1386);
        }
        return this.f1800;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public boolean m1317(View view, int i, int i2) {
        Rect rectM1279 = m1279();
        m1319(view, rectM1279);
        try {
            return rectM1279.contains(i, i2);
        } finally {
            m1290(rectM1279);
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public List<View> m1318(View view) {
        List listM1385 = this.f1798.m1385(view);
        this.f1800.clear();
        if (listM1385 != null) {
            this.f1800.addAll(listM1385);
        }
        return this.f1800;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m1319(View view, Rect rect) {
        C0417.m1389(this, view, rect);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m1320(View view, int i, Rect rect, Rect rect2) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m1296(view, i, rect, rect2, c0410, measuredWidth, measuredHeight);
        m1284(c0410, rect2, measuredWidth, measuredHeight);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    void m1321(View view, Rect rect) {
        rect.set(((C0410) view.getLayoutParams()).m1363());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    C0410 m1322(View view) {
        C0410 c0410 = (C0410) view.getLayoutParams();
        if (!c0410.f1820) {
            if (view instanceof InterfaceC0406) {
                AbstractC0407 behavior = ((InterfaceC0406) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c0410.m1369(behavior);
                c0410.f1820 = true;
            } else {
                InterfaceC0408 interfaceC0408 = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    interfaceC0408 = (InterfaceC0408) superclass.getAnnotation(InterfaceC0408.class);
                    if (interfaceC0408 != null) {
                        break;
                    }
                }
                if (interfaceC0408 != null) {
                    try {
                        c0410.m1369(interfaceC0408.value().getDeclaredConstructor(null).newInstance(null));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + interfaceC0408.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                c0410.f1820 = true;
            }
        }
        return c0410;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1797 = new ArrayList();
        this.f1798 = new C0416<>();
        this.f1799 = new ArrayList();
        this.f1800 = new ArrayList();
        this.f1802 = new int[2];
        this.f1803 = new int[2];
        this.f1816 = new C2408(this);
        TypedArray typedArrayObtainStyledAttributes = i == 0 ? context.obtainStyledAttributes(attributeSet, C4230.f11556, 0, C4229.f11554) : context.obtainStyledAttributes(attributeSet, C4230.f11556, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            if (i == 0) {
                saveAttributeDataForStyleable(context, C4230.f11556, attributeSet, typedArrayObtainStyledAttributes, 0, C4229.f11554);
            } else {
                saveAttributeDataForStyleable(context, C4230.f11556, attributeSet, typedArrayObtainStyledAttributes, i, 0);
            }
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4230.f11557, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f1806 = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f1806.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f1806[i2] = (int) (r12[i2] * f);
            }
        }
        this.f1813 = typedArrayObtainStyledAttributes.getDrawable(C4230.f11558);
        typedArrayObtainStyledAttributes.recycle();
        m1300();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0409());
        if (C2377.m6365(this) == 0) {
            C2377.m6326(this, 1);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ˉ, reason: contains not printable characters */
    protected static class C0412 extends AbstractC4043 {
        public static final Parcelable.Creator<C0412> CREATOR = new C0413();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        SparseArray<Parcelable> f1838;

        /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ˉ$ʻ, reason: contains not printable characters */
        static class C0413 implements Parcelable.ClassLoaderCreator<C0412> {
            C0413() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0412 createFromParcel(Parcel parcel) {
                return new C0412(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0412 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0412(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0412[] newArray(int i) {
                return new C0412[i];
            }
        }

        public C0412(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i = parcel.readInt();
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1838 = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.f1838.append(iArr[i2], parcelableArray[i2]);
            }
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.f1838;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f1838.keyAt(i2);
                parcelableArr[i2] = this.f1838.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }

        public C0412(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$ˆ, reason: contains not printable characters */
    public static class C0410 extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        AbstractC0407 f1819;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f1820;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f1821;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f1822;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f1823;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f1824;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public int f1825;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public int f1826;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        int f1827;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        int f1828;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        View f1829;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        View f1830;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private boolean f1831;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private boolean f1832;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        private boolean f1833;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        private boolean f1834;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        final Rect f1835;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        Object f1836;

        public C0410(int i, int i2) {
            super(i, i2);
            this.f1820 = false;
            this.f1821 = 0;
            this.f1822 = 0;
            this.f1823 = -1;
            this.f1824 = -1;
            this.f1825 = 0;
            this.f1826 = 0;
            this.f1835 = new Rect();
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private void m1353(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f1824);
            this.f1829 = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f1830 = null;
                    this.f1829 = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f1824) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f1830 = null;
                this.f1829 = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f1830 = null;
                    this.f1829 = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f1830 = viewFindViewById;
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        private boolean m1354(View view, int i) {
            int iM6577 = C2480.m6577(((C0410) view.getLayoutParams()).f1825, i);
            return iM6577 != 0 && (C2480.m6577(this.f1826, i) & iM6577) == iM6577;
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        private boolean m1355(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f1829.getId() != this.f1824) {
                return false;
            }
            View view2 = this.f1829;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f1830 = null;
                    this.f1829 = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f1830 = view2;
            return true;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean m1356() {
            return this.f1829 == null && this.f1824 != -1;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean m1357(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC0407 abstractC0407;
            return view2 == this.f1830 || m1354(view2, C2377.m6297(coordinatorLayout)) || ((abstractC0407 = this.f1819) != null && abstractC0407.mo1329(coordinatorLayout, view, view2));
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean m1358() {
            if (this.f1819 == null) {
                this.f1831 = false;
            }
            return this.f1831;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        View m1359(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f1824 == -1) {
                this.f1830 = null;
                this.f1829 = null;
                return null;
            }
            if (this.f1829 == null || !m1355(view, coordinatorLayout)) {
                m1353(view, coordinatorLayout);
            }
            return this.f1829;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int m1360() {
            return this.f1824;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public AbstractC0407 m1361() {
            return this.f1819;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        boolean m1362() {
            return this.f1834;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        Rect m1363() {
            return this.f1835;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean m1364(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f1831;
            if (z) {
                return true;
            }
            AbstractC0407 abstractC0407 = this.f1819;
            boolean zM1323 = (abstractC0407 != null ? abstractC0407.m1323(coordinatorLayout, view) : false) | z;
            this.f1831 = zM1323;
            return zM1323;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean m1365(int i) {
            if (i == 0) {
                return this.f1832;
            }
            if (i != 1) {
                return false;
            }
            return this.f1833;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        void m1366() {
            this.f1834 = false;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        void m1367(int i) {
            m1372(i, false);
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        void m1368() {
            this.f1831 = false;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public void m1369(AbstractC0407 abstractC0407) {
            AbstractC0407 abstractC04072 = this.f1819;
            if (abstractC04072 != abstractC0407) {
                if (abstractC04072 != null) {
                    abstractC04072.mo1334();
                }
                this.f1819 = abstractC0407;
                this.f1836 = null;
                this.f1820 = true;
                if (abstractC0407 != null) {
                    abstractC0407.mo1331(this);
                }
            }
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        void m1370(boolean z) {
            this.f1834 = z;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        void m1371(Rect rect) {
            this.f1835.set(rect);
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        void m1372(int i, boolean z) {
            if (i == 0) {
                this.f1832 = z;
            } else {
                if (i != 1) {
                    return;
                }
                this.f1833 = z;
            }
        }

        C0410(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1820 = false;
            this.f1821 = 0;
            this.f1822 = 0;
            this.f1823 = -1;
            this.f1824 = -1;
            this.f1825 = 0;
            this.f1826 = 0;
            this.f1835 = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4230.f11559);
            this.f1821 = typedArrayObtainStyledAttributes.getInteger(C4230.f11560, 0);
            this.f1824 = typedArrayObtainStyledAttributes.getResourceId(C4230.f11561, -1);
            this.f1822 = typedArrayObtainStyledAttributes.getInteger(C4230.f11562, 0);
            this.f1823 = typedArrayObtainStyledAttributes.getInteger(C4230.f11566, -1);
            this.f1825 = typedArrayObtainStyledAttributes.getInt(C4230.f11565, 0);
            this.f1826 = typedArrayObtainStyledAttributes.getInt(C4230.f11564, 0);
            int i = C4230.f11563;
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i);
            this.f1820 = zHasValue;
            if (zHasValue) {
                this.f1819 = CoordinatorLayout.m1287(context, attributeSet, typedArrayObtainStyledAttributes.getString(i));
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC0407 abstractC0407 = this.f1819;
            if (abstractC0407 != null) {
                abstractC0407.mo1331(this);
            }
        }

        public C0410(C0410 c0410) {
            super((ViewGroup.MarginLayoutParams) c0410);
            this.f1820 = false;
            this.f1821 = 0;
            this.f1822 = 0;
            this.f1823 = -1;
            this.f1824 = -1;
            this.f1825 = 0;
            this.f1826 = 0;
            this.f1835 = new Rect();
        }

        public C0410(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1820 = false;
            this.f1821 = 0;
            this.f1822 = 0;
            this.f1823 = -1;
            this.f1824 = -1;
            this.f1825 = 0;
            this.f1826 = 0;
            this.f1835 = new Rect();
        }

        public C0410(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1820 = false;
            this.f1821 = 0;
            this.f1822 = 0;
            this.f1823 = -1;
            this.f1824 = -1;
            this.f1825 = 0;
            this.f1826 = 0;
            this.f1835 = new Rect();
        }
    }
}
