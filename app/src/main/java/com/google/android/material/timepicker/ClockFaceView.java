package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import p028.C2377;
import p028.C2447;
import p053.C2796;
import p053.C2797;
import p053.C2798;
import p053.C2800;
import p053.C2802;
import p053.C2804;
import p053.C2805;
import p068.C2852;
import p078.C2966;
import p102.C3968;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends C1270 implements ClockHandView.InterfaceC1260 {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private final Rect f4313;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private final SparseArray<TextView> f4314;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private final RectF f4315;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private final int[] f4316;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private final C2447 f4317;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private final int f4318;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private final int f4319;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private final int f4320;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private String[] f4321;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private final int f4322;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private final ColorStateList f4323;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private float f4324;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private final float[] f4325;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private final ClockHandView f4326;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$ʻ, reason: contains not printable characters */
    class ViewTreeObserverOnPreDrawListenerC1256 implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC1256() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo4821(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f4326.m4831()) - ClockFaceView.this.f4318);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$ʼ, reason: contains not printable characters */
    class C1257 extends C2447 {
        C1257() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            int iIntValue = ((Integer) view.getTag(C2800.f8260)).intValue();
            if (iIntValue > 0) {
                c3968.m8761((View) ClockFaceView.this.f4314.get(iIntValue - 1));
            }
            c3968.m8737(C3968.C3971.m8801(0, 1, iIntValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8169);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m4812() {
        RectF rectFM4829 = this.f4326.m4829();
        for (int i = 0; i < this.f4314.size(); i++) {
            TextView textView = this.f4314.get(i);
            if (textView != null) {
                textView.getDrawingRect(this.f4313);
                this.f4313.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.f4313);
                this.f4315.set(this.f4313);
                textView.getPaint().setShader(m4814(rectFM4829, this.f4315));
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private static float m4813(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private RadialGradient m4814(RectF rectF, RectF rectF2) {
        if (RectF.intersects(rectF, rectF2)) {
            return new RadialGradient(rectF.centerX() - this.f4315.left, rectF.centerY() - this.f4315.top, rectF.width() * 0.5f, this.f4316, this.f4325, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private void m4815(int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f4314.size();
        for (int i2 = 0; i2 < Math.max(this.f4321.length, size); i2++) {
            TextView textView = this.f4314.get(i2);
            if (i2 >= this.f4321.length) {
                removeView(textView);
                this.f4314.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(C2802.f8287, (ViewGroup) this, false);
                    this.f4314.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f4321[i2]);
                textView.setTag(C2800.f8260, Integer.valueOf(i2));
                C2377.m6315(textView, this.f4317);
                textView.setTextColor(this.f4323);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.f4321[i2]));
                }
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C3968.m8714(accessibilityNodeInfo).m8736(C3968.C3970.m8800(1, this.f4321.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m4812();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM4813 = (int) (this.f4322 / m4813(this.f4320 / displayMetrics.heightPixels, this.f4319 / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM4813, 1073741824);
        setMeasuredDimension(iM4813, iM4813);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC1260
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo4819(float f, boolean z) {
        if (Math.abs(this.f4324 - f) > 0.001f) {
            this.f4324 = f;
            m4812();
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m4820(String[] strArr, int i) {
        this.f4321 = strArr;
        m4815(i);
    }

    @Override // com.google.android.material.timepicker.C1270
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public void mo4821(int i) {
        if (i != m4845()) {
            super.mo4821(i);
            this.f4326.m4832(m4845());
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4313 = new Rect();
        this.f4315 = new RectF();
        this.f4314 = new SparseArray<>();
        this.f4325 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8387, i, C2804.f8336);
        Resources resources = getResources();
        ColorStateList colorStateListM7593 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8389);
        this.f4323 = colorStateListM7593;
        LayoutInflater.from(context).inflate(C2802.f8288, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C2800.f8251);
        this.f4326 = clockHandView;
        this.f4318 = resources.getDimensionPixelSize(C2798.f8203);
        int colorForState = colorStateListM7593.getColorForState(new int[]{R.attr.state_selected}, colorStateListM7593.getDefaultColor());
        this.f4316 = new int[]{colorForState, colorForState, colorStateListM7593.getDefaultColor()};
        clockHandView.m4828(this);
        int defaultColor = C2966.m7942(context, C2797.f8178).getDefaultColor();
        ColorStateList colorStateListM75932 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8388);
        setBackgroundColor(colorStateListM75932 != null ? colorStateListM75932.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC1256());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f4317 = new C1257();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m4820(strArr, 0);
        this.f4320 = resources.getDimensionPixelSize(C2798.f8227);
        this.f4319 = resources.getDimensionPixelSize(C2798.f8228);
        this.f4322 = resources.getDimensionPixelSize(C2798.f8207);
    }
}
