package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import p028.C2377;
import p028.C2417;
import p028.InterfaceC2421;
import p052.C2785;
import p052.C2794;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0184 extends ViewGroup {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final C0185 f812;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final Context f813;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected ActionMenuView f814;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected C0313 f815;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected int f816;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected C2417 f817;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f818;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f819;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʻ$ʻ, reason: contains not printable characters */
    protected class C0185 implements InterfaceC2421 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f820 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f821;

        protected C0185() {
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʻ */
        public void mo146(View view) {
            if (this.f820) {
                return;
            }
            AbstractC0184 abstractC0184 = AbstractC0184.this;
            abstractC0184.f817 = null;
            AbstractC0184.super.setVisibility(this.f821);
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʼ */
        public void mo274(View view) {
            AbstractC0184.super.setVisibility(0);
            this.f820 = false;
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo695(View view) {
            this.f820 = true;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public C0185 m696(C2417 c2417, int i) {
            AbstractC0184.this.f817 = c2417;
            this.f821 = i;
            return this;
        }
    }

    AbstractC0184(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected static int m692(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    public int getAnimatedVisibility() {
        return this.f817 != null ? this.f812.f821 : getVisibility();
    }

    public int getContentHeight() {
        return this.f816;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C2794.f7888, C2785.f7702, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(C2794.f8109, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0313 c0313 = this.f815;
        if (c0313 != null) {
            c0313.m1084(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f819 = false;
        }
        if (!this.f819) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f819 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f819 = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f818 = false;
        }
        if (!this.f818) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f818 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f818 = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.f816 = i;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            C2417 c2417 = this.f817;
            if (c2417 != null) {
                c2417.m6460();
            }
            super.setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected int m693(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected int m694(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: ˆ */
    public C2417 mo534(int i, long j) {
        C2417 c2417 = this.f817;
        if (c2417 != null) {
            c2417.m6460();
        }
        if (i != 0) {
            C2417 c2417M6459 = C2377.m6338(this).m6459(0.0f);
            c2417M6459.m6462(j);
            c2417M6459.m6464(this.f812.m696(c2417M6459, i));
            return c2417M6459;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C2417 c2417M64592 = C2377.m6338(this).m6459(1.0f);
        c2417M64592.m6462(j);
        c2417M64592.m6464(this.f812.m696(c2417M64592, i));
        return c2417M64592;
    }

    AbstractC0184(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f812 = new C0185();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C2785.f7698, typedValue, true) || typedValue.resourceId == 0) {
            this.f813 = context;
        } else {
            this.f813 = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
