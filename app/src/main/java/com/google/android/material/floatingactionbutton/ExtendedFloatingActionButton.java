package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C1136;
import java.util.Iterator;
import java.util.List;
import p028.C2377;
import p053.C2804;
import p053.C2805;
import p054.C2813;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.InterfaceC0406 {

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private boolean f3818;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    protected ColorStateList f3819;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int f3820;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private final int f3821;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f3822;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int f3823;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private final CoordinatorLayout.AbstractC0407<ExtendedFloatingActionButton> f3824;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private boolean f3825;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean f3826;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private static final int f3813 = C2804.f8333;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    static final Property<View, Float> f3815 = new C1100(Float.class, "width");

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    static final Property<View, Float> f3814 = new C1101(Float.class, "height");

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    static final Property<View, Float> f3817 = new C1102(Float.class, "paddingStart");

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    static final Property<View, Float> f3816 = new C1103(Float.class, "paddingEnd");

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ʻ, reason: contains not printable characters */
    class C1099 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f3830;

        C1099(InterfaceC1127 interfaceC1127, AbstractC1104 abstractC1104) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3830 = true;
            throw null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            throw null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ʼ, reason: contains not printable characters */
    static class C1100 extends Property<View, Float> {
        C1100(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            view.getLayoutParams().width = f.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ʽ, reason: contains not printable characters */
    static class C1101 extends Property<View, Float> {
        C1101(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            view.getLayoutParams().height = f.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ʾ, reason: contains not printable characters */
    static class C1102 extends Property<View, Float> {
        C1102(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C2377.m6343(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            C2377.m6329(view, f.intValue(), view.getPaddingTop(), C2377.m6361(view), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ʿ, reason: contains not printable characters */
    static class C1103 extends Property<View, Float> {
        C1103(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C2377.m6361(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            C2377.m6329(view, C2377.m6343(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ˆ, reason: contains not printable characters */
    public static abstract class AbstractC1104 {
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ InterfaceC1127 m4270(ExtendedFloatingActionButton extendedFloatingActionButton) {
        extendedFloatingActionButton.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    static /* synthetic */ InterfaceC1127 m4271(ExtendedFloatingActionButton extendedFloatingActionButton) {
        extendedFloatingActionButton.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    static /* synthetic */ InterfaceC1127 m4273(ExtendedFloatingActionButton extendedFloatingActionButton) {
        extendedFloatingActionButton.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    static /* synthetic */ InterfaceC1127 m4274(ExtendedFloatingActionButton extendedFloatingActionButton) {
        extendedFloatingActionButton.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean m4275() {
        return getVisibility() != 0 ? this.f3820 == 2 : this.f3820 != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m4276(InterfaceC1127 interfaceC1127, AbstractC1104 abstractC1104) {
        if (interfaceC1127.m4398()) {
            return;
        }
        if (!m4278()) {
            interfaceC1127.m4399();
            interfaceC1127.m4397(abstractC1104);
            return;
        }
        measure(0, 0);
        AnimatorSet animatorSetM4395 = interfaceC1127.m4395();
        animatorSetM4395.addListener(new C1099(interfaceC1127, abstractC1104));
        Iterator<Animator.AnimatorListener> it = interfaceC1127.m4396().iterator();
        while (it.hasNext()) {
            animatorSetM4395.addListener(it.next());
        }
        animatorSetM4395.start();
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private void m4277() {
        this.f3819 = getTextColors();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean m4278() {
        return (C2377.m6375(this) || (!m4275() && this.f3818)) && !isInEditMode();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0406
    public CoordinatorLayout.AbstractC0407<ExtendedFloatingActionButton> getBehavior() {
        return this.f3824;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    int getCollapsedSize() {
        int i = this.f3821;
        return i < 0 ? (Math.min(C2377.m6343(this), C2377.m6361(this)) * 2) + getIconSize() : i;
    }

    public C2813 getExtendMotionSpec() {
        throw null;
    }

    public C2813 getHideMotionSpec() {
        throw null;
    }

    public C2813 getShowMotionSpec() {
        throw null;
    }

    public C2813 getShrinkMotionSpec() {
        throw null;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3825 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f3825 = false;
            throw null;
        }
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.f3818 = z;
    }

    public void setExtendMotionSpec(C2813 c2813) {
        throw null;
    }

    public void setExtendMotionSpecResource(int i) {
        setExtendMotionSpec(C2813.m7526(getContext(), i));
    }

    public void setExtended(boolean z) {
        if (this.f3825 != z) {
            throw null;
        }
    }

    public void setHideMotionSpec(C2813 c2813) {
        throw null;
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2813.m7526(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (!this.f3825 || this.f3826) {
            return;
        }
        this.f3822 = C2377.m6343(this);
        this.f3823 = C2377.m6361(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (!this.f3825 || this.f3826) {
            return;
        }
        this.f3822 = i;
        this.f3823 = i3;
    }

    public void setShowMotionSpec(C2813 c2813) {
        throw null;
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2813.m7526(getContext(), i));
    }

    public void setShrinkMotionSpec(C2813 c2813) {
        throw null;
    }

    public void setShrinkMotionSpecResource(int i) {
        setShrinkMotionSpec(C2813.m7526(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        m4277();
    }

    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC0407<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Rect f3827;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f3828;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f3829;

        public ExtendedFloatingActionButtonBehavior() {
            this.f3828 = false;
            this.f3829 = true;
        }

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        private static boolean m4279(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0410) {
                return ((CoordinatorLayout.C0410) layoutParams).m1361() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        private boolean m4280(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f3828 || this.f3829) && ((CoordinatorLayout.C0410) extendedFloatingActionButton.getLayoutParams()).m1360() == view.getId();
        }

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        private boolean m4281(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m4280(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0410) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m4286(extendedFloatingActionButton);
                return true;
            }
            m4283(extendedFloatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        private boolean m4282(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m4280(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f3827 == null) {
                this.f3827 = new Rect();
            }
            Rect rect = this.f3827;
            C1136.m4472(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m4286(extendedFloatingActionButton);
                return true;
            }
            m4283(extendedFloatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        protected void m4283(ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (this.f3829) {
                ExtendedFloatingActionButton.m4273(extendedFloatingActionButton);
            } else {
                ExtendedFloatingActionButton.m4274(extendedFloatingActionButton);
            }
            extendedFloatingActionButton.m4276(null, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1325(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo1325(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1336(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i) {
            List<View> listM1316 = coordinatorLayout.m1316(extendedFloatingActionButton);
            int size = listM1316.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = listM1316.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m4279(view) && m4281(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m4282(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m1305(extendedFloatingActionButton, i);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˈ */
        public void mo1331(CoordinatorLayout.C0410 c0410) {
            if (c0410.f1826 == 0) {
                c0410.f1826 = 80;
            }
        }

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        protected void m4286(ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (this.f3829) {
                ExtendedFloatingActionButton.m4270(extendedFloatingActionButton);
            } else {
                ExtendedFloatingActionButton.m4271(extendedFloatingActionButton);
            }
            extendedFloatingActionButton.m4276(null, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ــ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1332(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m4282(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!m4279(view)) {
                return false;
            }
            m4281(view, extendedFloatingActionButton);
            return false;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8409);
            this.f3828 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8410, false);
            this.f3829 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8411, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m4277();
    }
}
