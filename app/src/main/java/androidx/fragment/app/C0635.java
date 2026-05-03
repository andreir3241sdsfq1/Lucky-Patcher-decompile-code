package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import p028.C2377;
import p028.C2426;
import p112.C4115;

/* JADX INFO: renamed from: androidx.fragment.app.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0635 extends FrameLayout {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private ArrayList<View> f2287;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ArrayList<View> f2288;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private View.OnApplyWindowInsetsListener f2289;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f2290;

    C0635(Context context, AttributeSet attributeSet, AbstractC0649 abstractC0649) {
        String str;
        super(context, attributeSet);
        this.f2290 = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4115.f11082);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(C4115.f11083) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(C4115.f11084);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        Fragment fragmentM2112 = abstractC0649.m2112(id);
        if (classAttribute != null && fragmentM2112 == null) {
            if (id <= 0) {
                if (string != null) {
                    str = " with tag " + string;
                } else {
                    str = "";
                }
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + str);
            }
            Fragment fragmentMo2046 = abstractC0649.m2117().mo2046(context.getClassLoader(), classAttribute);
            fragmentMo2046.m1824(context, attributeSet, null);
            abstractC0649.m2176().m2317(true).m2312(this, fragmentMo2046, string).mo1944();
        }
        abstractC0649.m2144(this);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m2016(View view) {
        ArrayList<View> arrayList = this.f2288;
        if (arrayList == null || !arrayList.contains(view)) {
            return;
        }
        if (this.f2287 == null) {
            this.f2287 = new ArrayList<>();
        }
        this.f2287.add(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (AbstractC0649.m2081(view) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        if (AbstractC0649.m2081(view) != null) {
            return super.addViewInLayout(view, i, layoutParams, z);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        C2426 c2426M6472 = C2426.m6472(windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f2289;
        C2426 c2426M64722 = onApplyWindowInsetsListener != null ? C2426.m6472(onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets)) : C2377.m6301(this, c2426M6472);
        if (!c2426M64722.m6485()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                C2377.m6346(getChildAt(i), c2426M64722);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f2290 && this.f2287 != null) {
            for (int i = 0; i < this.f2287.size(); i++) {
                super.drawChild(canvas, this.f2287.get(i), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        ArrayList<View> arrayList;
        if (!this.f2290 || (arrayList = this.f2287) == null || arrayList.size() <= 0 || !this.f2287.contains(view)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        ArrayList<View> arrayList = this.f2288;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.f2287;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f2290 = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            m2016(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        if (z) {
            m2016(view);
        }
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        m2016(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        m2016(getChildAt(i));
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        m2016(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            m2016(getChildAt(i3));
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            m2016(getChildAt(i3));
        }
        super.removeViewsInLayout(i, i2);
    }

    void setDrawDisappearingViewsLast(boolean z) {
        this.f2290 = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT >= 18) {
            throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
        }
        super.setLayoutTransition(layoutTransition);
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f2289 = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.f2288 == null) {
                this.f2288 = new ArrayList<>();
            }
            this.f2288.add(view);
        }
        super.startViewTransition(view);
    }
}
