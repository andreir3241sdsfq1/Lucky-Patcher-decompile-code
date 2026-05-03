package p130;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p028.C2377;

/* JADX INFO: renamed from: ᵎᵎ.ˊˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4309 implements InterfaceC4321 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected C4310 f11795;

    C4309(Context context, ViewGroup viewGroup, View view) {
        this.f11795 = new C4310(context, viewGroup, view, this);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static C4309 m9621(View view) {
        ViewGroup viewGroupM9622 = m9622(view);
        if (viewGroupM9622 == null) {
            return null;
        }
        int childCount = viewGroupM9622.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroupM9622.getChildAt(i);
            if (childAt instanceof C4310) {
                return ((C4310) childAt).f11800;
            }
        }
        return new C4277(viewGroupM9622.getContext(), viewGroupM9622, view);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static ViewGroup m9622(View view) {
        while (view != null) {
            if (view.getId() == 16908290 && (view instanceof ViewGroup)) {
                return (ViewGroup) view;
            }
            if (view.getParent() instanceof ViewGroup) {
                view = (ViewGroup) view.getParent();
            }
        }
        return null;
    }

    @Override // p130.InterfaceC4321
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo9623(Drawable drawable) {
        this.f11795.m9628(drawable);
    }

    @Override // p130.InterfaceC4321
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void mo9624(Drawable drawable) {
        this.f11795.m9630(drawable);
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˊˊ$ʻ, reason: contains not printable characters */
    static class C4310 extends ViewGroup {

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        static Method f11796;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        ViewGroup f11797;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        View f11798;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        ArrayList<Drawable> f11799;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        C4309 f11800;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean f11801;

        static {
            try {
                Class cls = Integer.TYPE;
                f11796 = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        C4310(Context context, ViewGroup viewGroup, View view, C4309 c4309) {
            super(context);
            this.f11799 = null;
            this.f11797 = viewGroup;
            this.f11798 = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f11800 = c4309;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private void m9625() {
            if (this.f11801) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private void m9626() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f11799;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f11801 = true;
                    this.f11797.removeView(this);
                }
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private void m9627(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f11797.getLocationOnScreen(iArr2);
            this.f11798.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            this.f11797.getLocationOnScreen(new int[2]);
            this.f11798.getLocationOnScreen(new int[2]);
            canvas.translate(r0[0] - r1[0], r0[1] - r1[1]);
            canvas.clipRect(new Rect(0, 0, this.f11798.getWidth(), this.f11798.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f11799;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f11799.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f11797 == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (!(this.f11797 instanceof ViewGroup)) {
                invalidate(rect);
                return null;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            int[] iArr2 = new int[2];
            m9627(iArr2);
            rect.offset(iArr2[0], iArr2[1]);
            return super.invalidateChildInParent(iArr, rect);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f11799) != null && arrayList.contains(drawable));
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m9628(Drawable drawable) {
            m9625();
            if (this.f11799 == null) {
                this.f11799 = new ArrayList<>();
            }
            if (this.f11799.contains(drawable)) {
                return;
            }
            this.f11799.add(drawable);
            invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m9629(View view) {
            m9625();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.f11797 && viewGroup.getParent() != null && C2377.m6373(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f11797.getLocationOnScreen(iArr2);
                    C2377.m6299(view, iArr[0] - iArr2[0]);
                    C2377.m6300(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void m9630(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f11799;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m9626();
            }
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void m9631(View view) {
            super.removeView(view);
            m9626();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }
    }
}
