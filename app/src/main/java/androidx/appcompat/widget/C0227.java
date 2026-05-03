package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.widget.C0553;
import java.lang.reflect.Field;
import p028.C2417;
import p052.C2785;
import p101.C3962;
import p139.C4470;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0227 extends ListView {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Rect f869;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f870;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f871;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f872;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f873;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f874;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private Field f875;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private C0228 f876;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f877;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f878;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f879;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private C2417 f880;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C0553 f881;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    RunnableC0229 f882;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼˎ$ʻ, reason: contains not printable characters */
    private static class C0228 extends C3962 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f883;

        C0228(Drawable drawable) {
            super(drawable);
            this.f883 = true;
        }

        @Override // p101.C3962, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f883) {
                super.draw(canvas);
            }
        }

        @Override // p101.C3962, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.f883) {
                super.setHotspot(f, f2);
            }
        }

        @Override // p101.C3962, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.f883) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // p101.C3962, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f883) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p101.C3962, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.f883) {
                return super.setVisible(z, z2);
            }
            return false;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m832(boolean z) {
            this.f883 = z;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼˎ$ʼ, reason: contains not printable characters */
    private class RunnableC0229 implements Runnable {
        RunnableC0229() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0227 c0227 = C0227.this;
            c0227.f882 = null;
            c0227.drawableStateChanged();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m833() {
            C0227 c0227 = C0227.this;
            c0227.f882 = null;
            c0227.removeCallbacks(this);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m834() {
            C0227.this.post(this);
        }
    }

    C0227(Context context, boolean z) {
        super(context, null, C2785.f7731);
        this.f869 = new Rect();
        this.f870 = 0;
        this.f871 = 0;
        this.f872 = 0;
        this.f873 = 0;
        this.f878 = z;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f875 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    private void setSelectorEnabled(boolean z) {
        C0228 c0228 = this.f876;
        if (c0228 != null) {
            c0228.m832(z);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m821() {
        this.f879 = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f874 - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C2417 c2417 = this.f880;
        if (c2417 != null) {
            c2417.m6460();
            this.f880 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m822(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m823(Canvas canvas) {
        Drawable selector;
        if (this.f869.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f869);
        selector.draw(canvas);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m824(int i, View view) {
        Rect rect = this.f869;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f870;
        rect.top -= this.f871;
        rect.right += this.f872;
        rect.bottom += this.f873;
        try {
            boolean z = this.f875.getBoolean(this);
            if (view.isEnabled() != z) {
                this.f875.set(this, Boolean.valueOf(!z));
                if (i != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m825(int i, View view) {
        Drawable selector = getSelector();
        boolean z = (selector == null || i == -1) ? false : true;
        if (z) {
            selector.setVisible(false, false);
        }
        m824(i, view);
        if (z) {
            Rect rect = this.f869;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            C4470.m10022(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m826(int i, View view, float f, float f2) {
        m825(i, view);
        Drawable selector = getSelector();
        if (selector == null || i == -1) {
            return;
        }
        C4470.m10022(selector, f, f2);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m827(View view, int i, float f, float f2) {
        View childAt;
        this.f879 = true;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            drawableHotspotChanged(f, f2);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i3 = this.f874;
        if (i3 != -1 && (childAt = getChildAt(i3 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f874 = i;
        float left = f - view.getLeft();
        float top = f2 - view.getTop();
        if (i2 >= 21) {
            view.drawableHotspotChanged(left, top);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m826(i, view, f, f2);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean m828() {
        return this.f879;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m829() {
        Drawable selector = getSelector();
        if (selector != null && m828() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m823(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f882 != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m829();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f878 || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f878 || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f878 || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f878 && this.f877) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f882 = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f882 == null) {
            RunnableC0229 runnableC0229 = new RunnableC0229();
            this.f882 = runnableC0229;
            runnableC0229.m834();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                m829();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f874 = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0229 runnableC0229 = this.f882;
        if (runnableC0229 != null) {
            runnableC0229.m833();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z) {
        this.f877 = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C0228 c0228 = drawable != null ? new C0228(drawable) : null;
        this.f876 = c0228;
        super.setSelector(c0228);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f870 = rect.left;
        this.f871 = rect.top;
        this.f872 = rect.right;
        this.f873 = rect.bottom;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int mo830(int i, int i2, int i3, int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < count) {
            int itemViewType = adapter.getItemViewType(i6);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = adapter.getView(i6, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            view.measure(i, i9 > 0 ? View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i6 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i4) {
                return (i5 < 0 || i6 <= i5 || i8 <= 0 || measuredHeight == i4) ? i4 : i8;
            }
            if (i5 >= 0 && i6 >= i5) {
                i8 = measuredHeight;
            }
            i6++;
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo831(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r9 = 0
            r3 = 1
            goto L46
        L11:
            r9 = 0
            r3 = 0
            goto L46
        L14:
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = 1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.m827(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.m822(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.m821()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.ـ r9 = r7.f881
            if (r9 != 0) goto L5a
            androidx.core.widget.ـ r9 = new androidx.core.widget.ـ
            r9.<init>(r7)
            r7.f881 = r9
        L5a:
            androidx.core.widget.ـ r9 = r7.f881
            r9.m1626(r1)
            androidx.core.widget.ـ r9 = r7.f881
            r9.onTouch(r7, r8)
            goto L6c
        L65:
            androidx.core.widget.ـ r8 = r7.f881
            if (r8 == 0) goto L6c
            r8.m1626(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0227.mo831(android.view.MotionEvent, int):boolean");
    }
}
