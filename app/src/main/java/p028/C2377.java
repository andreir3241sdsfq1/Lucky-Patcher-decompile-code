package p028;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.lingala.zip4j.util.InternalZipConstants;
import p028.C2426;
import p028.C2447;
import p102.C3968;
import p102.InterfaceC3984;
import p129.C4255;

/* JADX INFO: renamed from: ʼʼ.ʼˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C2377 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Field f6624;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean f6625;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Field f6626;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static boolean f6627;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static WeakHashMap<View, String> f6628;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static Field f6630;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static ThreadLocal<Rect> f6632;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final AtomicInteger f6623 = new AtomicInteger(1);

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static WeakHashMap<View, C2417> f6629 = null;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean f6631 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final int[] f6633 = {C4255.f11621, C4255.f11623, C4255.f11645, C4255.f11663, C4255.f11653, C4255.f11620, C4255.f11624, C4255.f11622, C4255.f11628, C4255.f11626, C4255.f11625, C4255.f11627, C4255.f11629, C4255.f11631, C4255.f11633, C4255.f11635, C4255.f11637, C4255.f11639, C4255.f11641, C4255.f11643, C4255.f11647, C4255.f11649, C4255.f11650, C4255.f11652, C4255.f11654, C4255.f11656, C4255.f11658, C4255.f11660, C4255.f11661, C4255.f11662, C4255.f11664, C4255.f11651};

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final InterfaceC2452 f6634 = new C2378();

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static ViewTreeObserverOnGlobalLayoutListenerC2383 f6635 = new ViewTreeObserverOnGlobalLayoutListenerC2383();

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ʼ, reason: contains not printable characters */
    class C2379 extends AbstractC2384<Boolean> {
        C2379(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Boolean mo6382(View view) {
            return Boolean.valueOf(view.isScreenReaderFocusable());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo6383(View view, Boolean bool) {
            view.setScreenReaderFocusable(bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo6384(Boolean bool, Boolean bool2) {
            return !m6401(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ʽ, reason: contains not printable characters */
    class C2380 extends AbstractC2384<CharSequence> {
        C2380(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public CharSequence mo6382(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo6383(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo6384(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ʾ, reason: contains not printable characters */
    class C2381 extends AbstractC2384<CharSequence> {
        C2381(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public CharSequence mo6382(View view) {
            return view.getStateDescription();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo6383(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo6384(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ʿ, reason: contains not printable characters */
    class C2382 extends AbstractC2384<Boolean> {
        C2382(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Boolean mo6382(View view) {
            return Boolean.valueOf(view.isAccessibilityHeading());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo6383(View view, Boolean bool) {
            view.setAccessibilityHeading(bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p028.C2377.AbstractC2384
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo6384(Boolean bool, Boolean bool2) {
            return !m6401(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˈ, reason: contains not printable characters */
    static abstract class AbstractC2384<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final int f6637;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final Class<T> f6638;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f6639;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final int f6640;

        AbstractC2384(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean m6399() {
            return Build.VERSION.SDK_INT >= 19;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean m6400() {
            return Build.VERSION.SDK_INT >= this.f6639;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean m6401(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        /* JADX INFO: renamed from: ʾ */
        abstract T mo6382(View view);

        /* JADX INFO: renamed from: ʿ */
        abstract void mo6383(View view, T t);

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        T m6402(View view) {
            if (m6400()) {
                return mo6382(view);
            }
            if (!m6399()) {
                return null;
            }
            T t = (T) view.getTag(this.f6637);
            if (this.f6638.isInstance(t)) {
                return t;
            }
            return null;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        void m6403(View view, T t) {
            if (m6400()) {
                mo6383(view, t);
            } else if (m6399() && mo6384(m6402(view), t)) {
                C2377.m6339(view);
                view.setTag(this.f6637, t);
                C2377.m6298(view, this.f6640);
            }
        }

        /* JADX INFO: renamed from: ˉ */
        abstract boolean mo6384(T t, T t2);

        AbstractC2384(int i, Class<T> cls, int i2, int i3) {
            this.f6637 = i;
            this.f6638 = cls;
            this.f6640 = i2;
            this.f6639 = i3;
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˉ, reason: contains not printable characters */
    private static class C2385 {

        /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˉ$ʻ, reason: contains not printable characters */
        class ViewOnApplyWindowInsetsListenerC2386 implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            C2426 f6641 = null;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ View f6642;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ InterfaceC2368 f6643;

            ViewOnApplyWindowInsetsListenerC2386(View view, InterfaceC2368 interfaceC2368) {
                this.f6642 = view;
                this.f6643 = interfaceC2368;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C2426 c2426M6473 = C2426.m6473(windowInsets, view);
                int i = Build.VERSION.SDK_INT;
                if (i < 30) {
                    C2385.m6404(windowInsets, this.f6642);
                    if (c2426M6473.equals(this.f6641)) {
                        return this.f6643.mo271(view, c2426M6473).m6491();
                    }
                }
                this.f6641 = c2426M6473;
                C2426 c2426Mo271 = this.f6643.mo271(view, c2426M6473);
                if (i >= 30) {
                    return c2426Mo271.m6491();
                }
                C2377.m6312(view);
                return c2426Mo271.m6491();
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static void m6404(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(C4255.f11659);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static C2426 m6405(View view, C2426 c2426, Rect rect) {
            WindowInsets windowInsetsM6491 = c2426.m6491();
            if (windowInsetsM6491 != null) {
                return C2426.m6473(view.computeSystemWindowInsets(windowInsetsM6491, rect), view);
            }
            rect.setEmpty();
            return c2426;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static C2426 m6406(View view) {
            return C2426.C2427.m6492(view);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        static void m6407(View view, InterfaceC2368 interfaceC2368) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(C4255.f11638, interfaceC2368);
            }
            if (interfaceC2368 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(C4255.f11659));
            } else {
                view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC2386(view, interfaceC2368));
            }
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˊ, reason: contains not printable characters */
    private static class C2387 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static C2426 m6408(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C2426 c2426M6472 = C2426.m6472(rootWindowInsets);
            c2426M6472.m6489(c2426M6472);
            c2426M6472.m6477(view.getRootView());
            return c2426M6472;
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˋ, reason: contains not printable characters */
    private static class C2388 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static void m6409(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˎ, reason: contains not printable characters */
    public interface InterfaceC2389 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean m6410(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˏ, reason: contains not printable characters */
    static class C2390 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private static final ArrayList<WeakReference<View>> f6644 = new ArrayList<>();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private WeakHashMap<View, Boolean> f6645 = null;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private SparseArray<WeakReference<View>> f6646 = null;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private WeakReference<KeyEvent> f6647 = null;

        C2390() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static C2390 m6411(View view) {
            int i = C4255.f11646;
            C2390 c2390 = (C2390) view.getTag(i);
            if (c2390 != null) {
                return c2390;
            }
            C2390 c23902 = new C2390();
            view.setTag(i, c23902);
            return c23902;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private View m6412(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f6645;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewM6412 = m6412(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewM6412 != null) {
                            return viewM6412;
                        }
                    }
                }
                if (m6414(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private SparseArray<WeakReference<View>> m6413() {
            if (this.f6646 == null) {
                this.f6646 = new SparseArray<>();
            }
            return this.f6646;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean m6414(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C4255.f11655);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((InterfaceC2389) arrayList.get(size)).m6410(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private void m6415() {
            WeakHashMap<View, Boolean> weakHashMap = this.f6645;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f6644;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f6645 == null) {
                        this.f6645 = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f6644;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f6645.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f6645.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean m6416(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m6415();
            }
            View viewM6412 = m6412(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM6412 != null && !KeyEvent.isModifierKey(keyCode)) {
                    m6413().put(keyCode, new WeakReference<>(viewM6412));
                }
            }
            return viewM6412 != null;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean m6417(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.f6647;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f6647 = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayM6413 = m6413();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayM6413.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayM6413.valueAt(iIndexOfKey);
                sparseArrayM6413.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayM6413.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && C2377.m6373(view)) {
                m6414(view, keyEvent);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static AbstractC2384<Boolean> m6296() {
        return new C2382(C4255.f11634, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public static int m6297(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getLayoutDirection();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    static void m6298(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = m6362(view) != null && view.getVisibility() == 0;
            if (m6360(view) != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : InternalZipConstants.UFT8_NAMES_FLAG);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(m6362(view));
                    m6332(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m6362(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError e) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public static void m6299(View view, int i) {
        boolean z;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetLeftAndRight(i);
            return;
        }
        if (i2 < 21) {
            m6340(view, i);
            return;
        }
        Rect rectM6378 = m6378();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectM6378.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectM6378.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        m6340(view, i);
        if (z && rectM6378.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectM6378);
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public static void m6300(View view, int i) {
        boolean z;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            view.offsetTopAndBottom(i);
            return;
        }
        if (i2 < 21) {
            m6342(view, i);
            return;
        }
        Rect rectM6378 = m6378();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectM6378.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectM6378.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        m6342(view, i);
        if (z && rectM6378.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectM6378);
        }
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public static C2426 m6301(View view, C2426 c2426) {
        WindowInsets windowInsetsM6491;
        if (Build.VERSION.SDK_INT >= 21 && (windowInsetsM6491 = c2426.m6491()) != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsM6491);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsM6491)) {
                return C2426.m6473(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return c2426;
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public static void m6302(View view, C3968 c3968) {
        view.onInitializeAccessibilityNodeInfo(c3968.m8763());
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private static AbstractC2384<CharSequence> m6303() {
        return new C2380(C4255.f11632, CharSequence.class, 8, 28);
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public static boolean m6304(View view, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public static C2473 m6305(View view, C2473 c2473) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c2473 + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        InterfaceC2472 interfaceC2472 = (InterfaceC2472) view.getTag(C4255.f11636);
        if (interfaceC2472 == null) {
            return m6380(view).mo1138(c2473);
        }
        C2473 c2473Mo1683 = interfaceC2472.mo1683(view, c2473);
        if (c2473Mo1683 == null) {
            return null;
        }
        return m6380(view).mo1138(c2473Mo1683);
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public static void m6306(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidate();
        }
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public static void m6307(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimation(runnable);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay());
        }
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public static void m6308(View view, Runnable runnable, long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postOnAnimationDelayed(runnable, j);
        } else {
            view.postDelayed(runnable, ValueAnimator.getFrameDelay() + j);
        }
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public static void m6309(View view, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            m6310(i, view);
            m6298(view, 0);
        }
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private static void m6310(int i, View view) {
        List<C3968.C3969> listM6364 = m6364(view);
        for (int i2 = 0; i2 < listM6364.size(); i2++) {
            if (listM6364.get(i2).m8796() == i) {
                listM6364.remove(i2);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public static void m6311(View view, C3968.C3969 c3969, CharSequence charSequence, InterfaceC3984 interfaceC3984) {
        if (interfaceC3984 == null && charSequence == null) {
            m6309(view, c3969.m8796());
        } else {
            m6336(view, c3969.m8795(charSequence, interfaceC3984));
        }
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public static void m6312(View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            view.requestApplyInsets();
        } else if (i >= 16) {
            view.requestFitSystemWindows();
        }
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public static void m6313(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            C2388.m6409(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private static AbstractC2384<Boolean> m6314() {
        return new C2379(C4255.f11640, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public static void m6315(View view, C2447 c2447) {
        if (c2447 == null && (m6356(view) instanceof C2447.C2448)) {
            c2447 = new C2447();
        }
        view.setAccessibilityDelegate(c2447 == null ? null : c2447.m6533());
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public static void m6316(View view, boolean z) {
        m6296().m6403(view, Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public static void m6317(View view, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setAccessibilityLiveRegion(i);
        }
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public static void m6318(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public static void m6319(View view, ColorStateList colorStateList) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (view instanceof InterfaceC2475) {
                ((InterfaceC2475) view).setSupportBackgroundTintList(colorStateList);
                return;
            }
            return;
        }
        view.setBackgroundTintList(colorStateList);
        if (i == 21) {
            Drawable background = view.getBackground();
            boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
            if (background == null || !z) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public static void m6320(View view, PorterDuff.Mode mode) {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            if (view instanceof InterfaceC2475) {
                ((InterfaceC2475) view).setSupportBackgroundTintMode(mode);
                return;
            }
            return;
        }
        view.setBackgroundTintMode(mode);
        if (i == 21) {
            Drawable background = view.getBackground();
            boolean z = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
            if (background == null || !z) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    public static void m6321(View view, Rect rect) {
        if (Build.VERSION.SDK_INT >= 18) {
            view.setClipBounds(rect);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m6322(View view, CharSequence charSequence, InterfaceC3984 interfaceC3984) {
        int iM6366 = m6366(view);
        if (iM6366 != -1) {
            m6336(view, new C3968.C3969(iM6366, charSequence, interfaceC3984));
        }
        return iM6366;
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public static void m6323(View view, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(f);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public static int m6324(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumWidth();
        }
        if (!f6625) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinWidth");
                f6624 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6625 = true;
        }
        Field field = f6624;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public static void m6325(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setHasTransientState(z);
        }
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public static void m6326(View view, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            view.setImportantForAccessibility(i);
        } else if (i2 >= 16) {
            if (i == 4) {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public static void m6327(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public static void m6328(View view, InterfaceC2368 interfaceC2368) {
        if (Build.VERSION.SDK_INT >= 21) {
            C2385.m6407(view, interfaceC2368);
        }
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    public static void m6329(View view, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setPaddingRelative(i, i2, i3, i4);
        } else {
            view.setPadding(i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    public static void m6330(View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    public static void m6331(View view, String str) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setTransitionName(str);
            return;
        }
        if (f6628 == null) {
            f6628 = new WeakHashMap<>();
        }
        f6628.put(view, str);
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    private static void m6332(View view) {
        if (m6365(view) == 0) {
            m6326(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (m6365((View) parent) == 4) {
                m6326(view, 2);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    private static AbstractC2384<CharSequence> m6333() {
        return new C2381(C4255.f11644, CharSequence.class, 64, 30);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    public static void m6334(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.stopNestedScroll();
        } else if (view instanceof InterfaceC2513) {
            ((InterfaceC2513) view).stopNestedScroll();
        }
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    private static void m6335(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static void m6336(View view, C3968.C3969 c3969) {
        if (Build.VERSION.SDK_INT >= 21) {
            m6339(view);
            m6310(c3969.m8796(), view);
            m6364(view).add(c3969);
            m6298(view, 0);
        }
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public static int m6337(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getMinimumHeight();
        }
        if (!f6627) {
            try {
                Field declaredField = View.class.getDeclaredField("mMinHeight");
                f6626 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6627 = true;
        }
        Field field = f6626;
        if (field == null) {
            return 0;
        }
        try {
            return ((Integer) field.get(view)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static C2417 m6338(View view) {
        if (f6629 == null) {
            f6629 = new WeakHashMap<>();
        }
        C2417 c2417 = f6629.get(view);
        if (c2417 != null) {
            return c2417;
        }
        C2417 c24172 = new C2417(view);
        f6629.put(view, c24172);
        return c24172;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    static C2447 m6339(View view) {
        C2447 c2447M6354 = m6354(view);
        if (c2447M6354 == null) {
            c2447M6354 = new C2447();
        }
        m6315(view, c2447M6354);
        return c2447M6354;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static void m6340(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            m6335(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m6335((View) parent);
            }
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public static String[] m6341(View view) {
        return (String[]) view.getTag(C4255.f11642);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static void m6342(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            m6335(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m6335((View) parent);
            }
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public static int m6343(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingStart() : view.getPaddingLeft();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static C2426 m6344(View view, C2426 c2426, Rect rect) {
        return Build.VERSION.SDK_INT >= 21 ? C2385.m6405(view, c2426, rect) : c2426;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public static C2426 m6345(View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            return C2387.m6408(view);
        }
        if (i >= 21) {
            return C2385.m6406(view);
        }
        return null;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static C2426 m6346(View view, C2426 c2426) {
        WindowInsets windowInsetsM6491;
        if (Build.VERSION.SDK_INT >= 21 && (windowInsetsM6491 = c2426.m6491()) != null) {
            WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsetsM6491);
            if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsM6491)) {
                return C2426.m6473(windowInsetsDispatchApplyWindowInsets, view);
            }
        }
        return c2426;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public static ViewParent m6347(View view) {
        return Build.VERSION.SDK_INT >= 16 ? view.getParentForAccessibility() : view.getParent();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static boolean m6348(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C2390.m6411(view).m6416(view, keyEvent);
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public static String m6349(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getTransitionName();
        }
        WeakHashMap<View, String> weakHashMap = f6628;
        if (weakHashMap == null) {
            return null;
        }
        return weakHashMap.get(view);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static boolean m6350(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return C2390.m6411(view).m6417(keyEvent);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public static final CharSequence m6351(View view) {
        return m6333().m6402(view);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static int m6352() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        do {
            atomicInteger = f6623;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public static float m6353(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getZ();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static C2447 m6354(View view) {
        View.AccessibilityDelegate accessibilityDelegateM6356 = m6356(view);
        if (accessibilityDelegateM6356 == null) {
            return null;
        }
        return accessibilityDelegateM6356 instanceof C2447.C2448 ? ((C2447.C2448) accessibilityDelegateM6356).f6700 : new C2447(accessibilityDelegateM6356);
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public static int m6355(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getWindowSystemUiVisibility();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static View.AccessibilityDelegate m6356(View view) {
        return Build.VERSION.SDK_INT >= 29 ? view.getAccessibilityDelegate() : m6358(view);
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public static boolean m6357(View view) {
        if (Build.VERSION.SDK_INT >= 15) {
            return view.hasOnClickListeners();
        }
        return false;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static View.AccessibilityDelegate m6358(View view) {
        if (f6631) {
            return null;
        }
        if (f6630 == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f6630 = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f6631 = true;
                return null;
            }
        }
        try {
            Object obj = f6630.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f6631 = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public static boolean m6359(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasTransientState();
        }
        return false;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static int m6360(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.getAccessibilityLiveRegion();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public static int m6361(View view) {
        return Build.VERSION.SDK_INT >= 17 ? view.getPaddingEnd() : view.getPaddingRight();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static CharSequence m6362(View view) {
        return m6303().m6402(view);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public static boolean m6363(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.isPaddingRelative();
        }
        return false;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static List<C3968.C3969> m6364(View view) {
        int i = C4255.f11648;
        ArrayList arrayList = (ArrayList) view.getTag(i);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public static int m6365(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getImportantForAccessibility();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private static int m6366(View view) {
        List<C3968.C3969> listM6364 = m6364(view);
        int i = 0;
        int i2 = -1;
        while (true) {
            int[] iArr = f6633;
            if (i >= iArr.length || i2 != -1) {
                break;
            }
            int i3 = iArr[i];
            boolean z = true;
            for (int i4 = 0; i4 < listM6364.size(); i4++) {
                z &= listM6364.get(i4).m8796() != i3;
            }
            if (z) {
                i2 = i3;
            }
            i++;
        }
        return i2;
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public static int m6367(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static ColorStateList m6368(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintList();
        }
        if (view instanceof InterfaceC2475) {
            return ((InterfaceC2475) view).getSupportBackgroundTintList();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public static boolean m6369(View view) {
        Boolean boolM6402 = m6296().m6402(view);
        if (boolM6402 == null) {
            return false;
        }
        return boolM6402.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static PorterDuff.Mode m6370(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getBackgroundTintMode();
        }
        if (view instanceof InterfaceC2475) {
            return ((InterfaceC2475) view).getSupportBackgroundTintMode();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public static boolean m6371(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.hasOverlappingRendering();
        }
        return true;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static Rect m6372(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return view.getClipBounds();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public static boolean m6373(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isAttachedToWindow() : view.getWindowToken() != null;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public static Display m6374(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            return view.getDisplay();
        }
        if (m6373(view)) {
            return ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        }
        return null;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public static boolean m6375(View view) {
        return Build.VERSION.SDK_INT >= 19 ? view.isLaidOut() : view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public static float m6376(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.getElevation();
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public static boolean m6377(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            return view.isNestedScrollingEnabled();
        }
        if (view instanceof InterfaceC2513) {
            return ((InterfaceC2513) view).isNestedScrollingEnabled();
        }
        return false;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private static Rect m6378() {
        if (f6632 == null) {
            f6632 = new ThreadLocal<>();
        }
        Rect rect = f6632.get();
        if (rect == null) {
            rect = new Rect();
            f6632.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public static boolean m6379(View view) {
        Boolean boolM6402 = m6314().m6402(view);
        if (boolM6402 == null) {
            return false;
        }
        return boolM6402.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private static InterfaceC2452 m6380(View view) {
        return view instanceof InterfaceC2452 ? (InterfaceC2452) view : f6634;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public static boolean m6381(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            return view.getFitsSystemWindows();
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ʻ, reason: contains not printable characters */
    class C2378 implements InterfaceC2452 {
        C2378() {
        }

        @Override // p028.InterfaceC2452
        /* JADX INFO: renamed from: ʻ */
        public C2473 mo1138(C2473 c2473) {
            return c2473;
        }
    }

    /* JADX INFO: renamed from: ʼʼ.ʼˎ$ˆ, reason: contains not printable characters */
    static class ViewTreeObserverOnGlobalLayoutListenerC2383 implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private WeakHashMap<View, Boolean> f6636 = new WeakHashMap<>();

        ViewTreeObserverOnGlobalLayoutListenerC2383() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private void m6397(View view, boolean z) {
            boolean z2 = view.getVisibility() == 0;
            if (z != z2) {
                C2377.m6298(view, z2 ? 16 : 32);
                this.f6636.put(view, Boolean.valueOf(z2));
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private void m6398(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry<View, Boolean> entry : this.f6636.entrySet()) {
                    m6397(entry.getKey(), entry.getValue().booleanValue());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m6398(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
