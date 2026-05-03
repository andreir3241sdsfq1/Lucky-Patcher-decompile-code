package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p028.C2377;
import p053.C2796;
import p053.C2798;
import p053.C2804;
import p053.C2805;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private ValueAnimator f4329;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f4330;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float f4331;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float f4332;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f4333;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f4334;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final List<InterfaceC1260> f4335;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f4336;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final float f4337;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final Paint f4338;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final RectF f4339;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private final int f4340;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private float f4341;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f4342;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private double f4343;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f4344;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$ʻ, reason: contains not printable characters */
    class C1258 implements ValueAnimator.AnimatorUpdateListener {
        C1258() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m4827(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$ʼ, reason: contains not printable characters */
    class C1259 extends AnimatorListenerAdapter {
        C1259() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$ʽ, reason: contains not printable characters */
    public interface InterfaceC1260 {
        /* JADX INFO: renamed from: ʻ */
        void mo4819(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8169);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m4823(Canvas canvas) {
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float fCos = (this.f4344 * ((float) Math.cos(this.f4343))) + width;
        float f = height;
        float fSin = (this.f4344 * ((float) Math.sin(this.f4343))) + f;
        this.f4338.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f4336, this.f4338);
        double dSin = Math.sin(this.f4343);
        double dCos = Math.cos(this.f4343);
        Double.isNaN(d);
        Double.isNaN(d);
        this.f4338.setStrokeWidth(this.f4340);
        canvas.drawLine(width, f, r1 + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f4338);
        canvas.drawCircle(width, f, this.f4337, this.f4338);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int m4824(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i = degrees + 90;
        return i < 0 ? degrees + 450 : i;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private Pair<Float, Float> m4825(float f) {
        float fM4830 = m4830();
        if (Math.abs(fM4830 - f) > 180.0f) {
            if (fM4830 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (fM4830 < 180.0f && f > 180.0f) {
                fM4830 += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fM4830), Float.valueOf(f));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean m4826(float f, float f2, boolean z, boolean z2, boolean z3) {
        float fM4824 = m4824(f, f2);
        boolean z4 = false;
        boolean z5 = m4830() != fM4824;
        if (z2 && z5) {
            return true;
        }
        if (!z5 && !z) {
            return false;
        }
        if (z3 && this.f4330) {
            z4 = true;
        }
        m4834(fM4824, z4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m4827(float f, boolean z) {
        float f2 = f % 360.0f;
        this.f4341 = f2;
        this.f4343 = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        float width = (getWidth() / 2) + (this.f4344 * ((float) Math.cos(this.f4343)));
        float fSin = height + (this.f4344 * ((float) Math.sin(this.f4343)));
        RectF rectF = this.f4339;
        int i = this.f4336;
        rectF.set(width - i, fSin - i, width + i, fSin + i);
        Iterator<InterfaceC1260> it = this.f4335.iterator();
        while (it.hasNext()) {
            it.next().mo4819(f2, z);
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m4823(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m4833(m4830());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.f4331 = x;
            this.f4332 = y;
            this.f4333 = true;
            this.f4342 = false;
            z = false;
            z2 = true;
        } else {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.f4331);
                int i2 = (int) (y - this.f4332);
                this.f4333 = (i * i) + (i2 * i2) > this.f4334;
                z = this.f4342;
                z3 = actionMasked == 1;
                z2 = false;
                this.f4342 |= m4826(x, y, z, z2, z3);
                return true;
            }
            z = false;
            z2 = false;
        }
        z3 = false;
        this.f4342 |= m4826(x, y, z, z2, z3);
        return true;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m4828(InterfaceC1260 interfaceC1260) {
        this.f4335.add(interfaceC1260);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public RectF m4829() {
        return this.f4339;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public float m4830() {
        return this.f4341;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m4831() {
        return this.f4336;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m4832(int i) {
        this.f4344 = i;
        invalidate();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m4833(float f) {
        m4834(f, false);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m4834(float f, boolean z) {
        ValueAnimator valueAnimator = this.f4329;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            m4827(f, false);
            return;
        }
        Pair<Float, Float> pairM4825 = m4825(f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pairM4825.first).floatValue(), ((Float) pairM4825.second).floatValue());
        this.f4329 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f4329.addUpdateListener(new C1258());
        this.f4329.addListener(new C1259());
        this.f4329.start();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4335 = new ArrayList();
        Paint paint = new Paint();
        this.f4338 = paint;
        this.f4339 = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8391, i, C2804.f8336);
        this.f4344 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8394, 0);
        this.f4336 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8395, 0);
        this.f4340 = getResources().getDimensionPixelSize(C2798.f8205);
        this.f4337 = r6.getDimensionPixelSize(C2798.f8201);
        int color = typedArrayObtainStyledAttributes.getColor(C2805.f8392, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m4833(0.0f);
        this.f4334 = ViewConfiguration.get(context).getScaledTouchSlop();
        C2377.m6326(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
