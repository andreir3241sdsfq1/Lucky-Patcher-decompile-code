package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0037;
import androidx.appcompat.widget.C0235;
import p052.C2785;
import p105.C4046;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0284 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final Interpolator f1008 = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Runnable f1009;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ViewOnClickListenerC0287 f1010;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    C0235 f1011;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Spinner f1012;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f1013;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f1014;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int f1015;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f1016;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f1017;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽˋ$ʻ, reason: contains not printable characters */
    class RunnableC0285 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f1018;

        RunnableC0285(View view) {
            this.f1018 = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0284.this.smoothScrollTo(this.f1018.getLeft() - ((C0284.this.getWidth() - this.f1018.getWidth()) / 2), 0);
            C0284.this.f1009 = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽˋ$ʼ, reason: contains not printable characters */
    private class C0286 extends BaseAdapter {
        C0286() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C0284.this.f1011.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((C0288) C0284.this.f1011.getChildAt(i)).m978();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return C0284.this.m976((AbstractC0037.AbstractC0040) getItem(i), true);
            }
            ((C0288) view).m977((AbstractC0037.AbstractC0040) getItem(i));
            return view;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽˋ$ʽ, reason: contains not printable characters */
    private class ViewOnClickListenerC0287 implements View.OnClickListener {
        ViewOnClickListenerC0287() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((C0288) view).m978().m99();
            int childCount = C0284.this.f1011.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = C0284.this.f1011.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽˋ$ʾ, reason: contains not printable characters */
    private class C0288 extends LinearLayout {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int[] f1022;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private AbstractC0037.AbstractC0040 f1023;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private TextView f1024;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private ImageView f1025;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private View f1026;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0288(Context context, AbstractC0037.AbstractC0040 abstractC0040, boolean z) {
            int i = C2785.f7704;
            super(context, null, i);
            int[] iArr = {R.attr.background};
            this.f1022 = iArr;
            this.f1023 = abstractC0040;
            C0298 c0298M1016 = C0298.m1016(context, null, iArr, i, 0);
            if (c0298M1016.m1035(0)) {
                setBackgroundDrawable(c0298M1016.m1023(0));
            }
            c0298M1016.m1036();
            if (z) {
                setGravity(8388627);
            }
            m979();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (C0284.this.f1014 > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = C0284.this.f1014;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z) {
                sendAccessibilityEvent(4);
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m977(AbstractC0037.AbstractC0040 abstractC0040) {
            this.f1023 = abstractC0040;
            m979();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public AbstractC0037.AbstractC0040 m978() {
            return this.f1023;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m979() {
            AbstractC0037.AbstractC0040 abstractC0040 = this.f1023;
            View viewM96 = abstractC0040.m96();
            if (viewM96 != null) {
                ViewParent parent = viewM96.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewM96);
                    }
                    addView(viewM96);
                }
                this.f1026 = viewM96;
                TextView textView = this.f1024;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1025;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1025.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1026;
            if (view != null) {
                removeView(view);
                this.f1026 = null;
            }
            Drawable drawableM97 = abstractC0040.m97();
            CharSequence charSequenceM98 = abstractC0040.m98();
            if (drawableM97 != null) {
                if (this.f1025 == null) {
                    C0349 c0349 = new C0349(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    c0349.setLayoutParams(layoutParams);
                    addView(c0349, 0);
                    this.f1025 = c0349;
                }
                this.f1025.setImageDrawable(drawableM97);
                this.f1025.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1025;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1025.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(charSequenceM98);
            if (z) {
                if (this.f1024 == null) {
                    C0194 c0194 = new C0194(getContext(), null, C2785.f7706);
                    c0194.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    c0194.setLayoutParams(layoutParams2);
                    addView(c0194);
                    this.f1024 = c0194;
                }
                this.f1024.setText(charSequenceM98);
                this.f1024.setVisibility(0);
            } else {
                TextView textView2 = this.f1024;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1024.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1025;
            if (imageView3 != null) {
                imageView3.setContentDescription(abstractC0040.m95());
            }
            C0303.m1049(this, z ? null : abstractC0040.m95());
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Spinner m971() {
        C0266 c0266 = new C0266(getContext(), null, C2785.f7712);
        c0266.setLayoutParams(new C0235.C0236(-2, -1));
        c0266.setOnItemSelectedListener(this);
        return c0266;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean m972() {
        Spinner spinner = this.f1012;
        return spinner != null && spinner.getParent() == this;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m973() {
        if (m972()) {
            return;
        }
        if (this.f1012 == null) {
            this.f1012 = m971();
        }
        removeView(this.f1011);
        addView(this.f1012, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1012.getAdapter() == null) {
            this.f1012.setAdapter((SpinnerAdapter) new C0286());
        }
        Runnable runnable = this.f1009;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1009 = null;
        }
        this.f1012.setSelection(this.f1017);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m974() {
        if (!m972()) {
            return false;
        }
        removeView(this.f1012);
        addView(this.f1011, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1012.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1009;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C4046 c4046M8872 = C4046.m8872(getContext());
        setContentHeight(c4046M8872.m8877());
        this.f1015 = c4046M8872.m8876();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1009;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((C0288) view).m978().m99();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = mode == 1073741824;
        setFillViewport(z);
        int childCount = this.f1011.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1014 = -1;
        } else {
            if (childCount > 2) {
                this.f1014 = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f1014 = View.MeasureSpec.getSize(i) / 2;
            }
            this.f1014 = Math.min(this.f1014, this.f1015);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1016, 1073741824);
        if (z || !this.f1013) {
            m974();
        } else {
            this.f1011.measure(0, iMakeMeasureSpec);
            if (this.f1011.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                m973();
            } else {
                m974();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f1017);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z) {
        this.f1013 = z;
    }

    public void setContentHeight(int i) {
        this.f1016 = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.f1017 = i;
        int childCount = this.f1011.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f1011.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                m975(i);
            }
            i2++;
        }
        Spinner spinner = this.f1012;
        if (spinner == null || i < 0) {
            return;
        }
        spinner.setSelection(i);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m975(int i) {
        View childAt = this.f1011.getChildAt(i);
        Runnable runnable = this.f1009;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        RunnableC0285 runnableC0285 = new RunnableC0285(childAt);
        this.f1009 = runnableC0285;
        post(runnableC0285);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    C0288 m976(AbstractC0037.AbstractC0040 abstractC0040, boolean z) {
        C0288 c0288 = new C0288(getContext(), abstractC0040, z);
        if (z) {
            c0288.setBackgroundDrawable(null);
            c0288.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1016));
        } else {
            c0288.setFocusable(true);
            if (this.f1010 == null) {
                this.f1010 = new ViewOnClickListenerC0287();
            }
            c0288.setOnClickListener(this.f1010);
        }
        return c0288;
    }
}
