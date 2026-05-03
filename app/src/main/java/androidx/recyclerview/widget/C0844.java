package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import p028.C2377;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0844 extends RecyclerView.AbstractC0795 implements RecyclerView.InterfaceC0806 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f3015;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private final RecyclerView.AbstractC0807 f3016;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f3017;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final StateListDrawable f3018;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final Drawable f3019;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f3020;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int f3021;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final StateListDrawable f3022;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final Drawable f3023;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f3024;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final int f3025;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int f3026;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int f3027;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    float f3028;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int f3029;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    int f3030;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    float f3031;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    int f3033;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private final Runnable f3035;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private RecyclerView f3036;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    final ValueAnimator f3043;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private static final int[] f3014 = {R.attr.state_pressed};

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private static final int[] f3013 = new int[0];

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f3032 = 0;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f3034 = 0;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f3037 = false;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private boolean f3038 = false;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f3039 = 0;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int f3040 = 0;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private final int[] f3041 = new int[2];

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final int[] f3042 = new int[2];

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʾ$ʻ, reason: contains not printable characters */
    class RunnableC0845 implements Runnable {
        RunnableC0845() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0844.this.m3263(500);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʾ$ʼ, reason: contains not printable characters */
    class C0846 extends RecyclerView.AbstractC0807 {
        C0846() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807
        /* JADX INFO: renamed from: ʼ */
        public void mo2998(RecyclerView recyclerView, int i, int i2) {
            C0844.this.m3265(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʾ$ʽ, reason: contains not printable characters */
    private class C0847 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f3046 = false;

        C0847() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3046 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3046) {
                this.f3046 = false;
                return;
            }
            if (((Float) C0844.this.f3043.getAnimatedValue()).floatValue() == 0.0f) {
                C0844 c0844 = C0844.this;
                c0844.f3033 = 0;
                c0844.m3269(0);
            } else {
                C0844 c08442 = C0844.this;
                c08442.f3033 = 2;
                c08442.m3268();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʾ$ʾ, reason: contains not printable characters */
    private class C0848 implements ValueAnimator.AnimatorUpdateListener {
        C0848() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C0844.this.f3018.setAlpha(iFloatValue);
            C0844.this.f3019.setAlpha(iFloatValue);
            C0844.this.m3268();
        }
    }

    C0844(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3043 = valueAnimatorOfFloat;
        this.f3033 = 0;
        this.f3035 = new RunnableC0845();
        this.f3016 = new C0846();
        this.f3018 = stateListDrawable;
        this.f3019 = drawable;
        this.f3022 = stateListDrawable2;
        this.f3023 = drawable2;
        this.f3020 = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f3021 = Math.max(i, drawable.getIntrinsicWidth());
        this.f3024 = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f3025 = Math.max(i, drawable2.getIntrinsicWidth());
        this.f3015 = i2;
        this.f3017 = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C0847());
        valueAnimatorOfFloat.addUpdateListener(new C0848());
        m3262(recyclerView);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m3250(float f) {
        int[] iArrM3256 = m3256();
        float fMax = Math.max(iArrM3256[0], Math.min(iArrM3256[1], f));
        if (Math.abs(this.f3027 - fMax) < 2.0f) {
            return;
        }
        int iM3260 = m3260(this.f3028, fMax, iArrM3256, this.f3036.computeVerticalScrollRange(), this.f3036.computeVerticalScrollOffset(), this.f3034);
        if (iM3260 != 0) {
            this.f3036.scrollBy(0, iM3260);
        }
        this.f3028 = fMax;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m3251() {
        this.f3036.removeCallbacks(this.f3035);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m3252() {
        this.f3036.m2697(this);
        this.f3036.m2698(this);
        this.f3036.m2699(this.f3016);
        m3251();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m3253(Canvas canvas) {
        int i = this.f3034;
        int i2 = this.f3024;
        int i3 = this.f3030;
        int i4 = this.f3029;
        this.f3022.setBounds(0, 0, i4, i2);
        this.f3023.setBounds(0, 0, this.f3032, this.f3025);
        canvas.translate(0.0f, i - i2);
        this.f3023.draw(canvas);
        canvas.translate(i3 - (i4 / 2), 0.0f);
        this.f3022.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m3254(Canvas canvas) {
        int i = this.f3032;
        int i2 = this.f3020;
        int i3 = i - i2;
        int i4 = this.f3027;
        int i5 = this.f3026;
        int i6 = i4 - (i5 / 2);
        this.f3018.setBounds(0, 0, i2, i5);
        this.f3019.setBounds(0, 0, this.f3021, this.f3034);
        if (!m3258()) {
            canvas.translate(i3, 0.0f);
            this.f3019.draw(canvas);
            canvas.translate(0.0f, i6);
            this.f3018.draw(canvas);
            canvas.translate(-i3, -i6);
            return;
        }
        this.f3019.draw(canvas);
        canvas.translate(this.f3020, i6);
        canvas.scale(-1.0f, 1.0f);
        this.f3018.draw(canvas);
        canvas.scale(1.0f, 1.0f);
        canvas.translate(-this.f3020, -i6);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int[] m3255() {
        int[] iArr = this.f3042;
        int i = this.f3017;
        iArr[0] = i;
        iArr[1] = this.f3032 - i;
        return iArr;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int[] m3256() {
        int[] iArr = this.f3041;
        int i = this.f3017;
        iArr[0] = i;
        iArr[1] = this.f3034 - i;
        return iArr;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m3257(float f) {
        int[] iArrM3255 = m3255();
        float fMax = Math.max(iArrM3255[0], Math.min(iArrM3255[1], f));
        if (Math.abs(this.f3030 - fMax) < 2.0f) {
            return;
        }
        int iM3260 = m3260(this.f3031, fMax, iArrM3255, this.f3036.computeHorizontalScrollRange(), this.f3036.computeHorizontalScrollOffset(), this.f3032);
        if (iM3260 != 0) {
            this.f3036.scrollBy(iM3260, 0);
        }
        this.f3031 = fMax;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean m3258() {
        return C2377.m6297(this.f3036) == 1;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m3259(int i) {
        m3251();
        this.f3036.postDelayed(this.f3035, i);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private int m3260(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m3261() {
        this.f3036.m2721(this);
        this.f3036.m2725(this);
        this.f3036.m2727(this.f3016);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0806
    /* JADX INFO: renamed from: ʻ */
    public boolean mo2994(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.f3039;
        if (i == 1) {
            boolean zM3267 = m3267(motionEvent.getX(), motionEvent.getY());
            boolean zM3266 = m3266(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zM3267 && !zM3266) {
                return false;
            }
            if (zM3266) {
                this.f3040 = 1;
                this.f3031 = (int) motionEvent.getX();
            } else if (zM3267) {
                this.f3040 = 2;
                this.f3028 = (int) motionEvent.getY();
            }
            m3269(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0806
    /* JADX INFO: renamed from: ʼ */
    public void mo2995(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f3039 == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM3267 = m3267(motionEvent.getX(), motionEvent.getY());
            boolean zM3266 = m3266(motionEvent.getX(), motionEvent.getY());
            if (zM3267 || zM3266) {
                if (zM3266) {
                    this.f3040 = 1;
                    this.f3031 = (int) motionEvent.getX();
                } else if (zM3267) {
                    this.f3040 = 2;
                    this.f3028 = (int) motionEvent.getY();
                }
                m3269(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f3039 == 2) {
            this.f3028 = 0.0f;
            this.f3031 = 0.0f;
            m3269(1);
            this.f3040 = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f3039 == 2) {
            m3264();
            if (this.f3040 == 1) {
                m3257(motionEvent.getX());
            }
            if (this.f3040 == 2) {
                m3250(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0806
    /* JADX INFO: renamed from: ʽ */
    public void mo2996(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0795
    /* JADX INFO: renamed from: ˊ */
    public void mo2871(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0803 c0803) {
        if (this.f3032 != this.f3036.getWidth() || this.f3034 != this.f3036.getHeight()) {
            this.f3032 = this.f3036.getWidth();
            this.f3034 = this.f3036.getHeight();
            m3269(0);
        } else if (this.f3033 != 0) {
            if (this.f3037) {
                m3254(canvas);
            }
            if (this.f3038) {
                m3253(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m3262(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3036;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m3252();
        }
        this.f3036 = recyclerView;
        if (recyclerView != null) {
            m3261();
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m3263(int i) {
        int i2 = this.f3033;
        if (i2 == 1) {
            this.f3043.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.f3033 = 3;
        ValueAnimator valueAnimator = this.f3043;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f3043.setDuration(i);
        this.f3043.start();
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public void m3264() {
        int i = this.f3033;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.f3043.cancel();
            }
        }
        this.f3033 = 1;
        ValueAnimator valueAnimator = this.f3043;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f3043.setDuration(500L);
        this.f3043.setStartDelay(0L);
        this.f3043.start();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    void m3265(int i, int i2) {
        int iComputeVerticalScrollRange = this.f3036.computeVerticalScrollRange();
        int i3 = this.f3034;
        this.f3037 = iComputeVerticalScrollRange - i3 > 0 && i3 >= this.f3015;
        int iComputeHorizontalScrollRange = this.f3036.computeHorizontalScrollRange();
        int i4 = this.f3032;
        boolean z = iComputeHorizontalScrollRange - i4 > 0 && i4 >= this.f3015;
        this.f3038 = z;
        boolean z2 = this.f3037;
        if (!z2 && !z) {
            if (this.f3039 != 0) {
                m3269(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i3;
            this.f3027 = (int) ((f * (i2 + (f / 2.0f))) / iComputeVerticalScrollRange);
            this.f3026 = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (this.f3038) {
            float f2 = i4;
            this.f3030 = (int) ((f2 * (i + (f2 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f3029 = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
        }
        int i5 = this.f3039;
        if (i5 == 0 || i5 == 1) {
            m3269(1);
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    boolean m3266(float f, float f2) {
        if (f2 >= this.f3034 - this.f3024) {
            int i = this.f3030;
            int i2 = this.f3029;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    boolean m3267(float f, float f2) {
        if (!m3258() ? f >= this.f3032 - this.f3020 : f <= this.f3020 / 2) {
            int i = this.f3027;
            int i2 = this.f3026;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m3268() {
        this.f3036.invalidate();
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m3269(int i) {
        if (i == 2 && this.f3039 != 2) {
            this.f3018.setState(f3014);
            m3251();
        }
        if (i == 0) {
            m3268();
        } else {
            m3264();
        }
        if (this.f3039 == 2 && i != 2) {
            this.f3018.setState(f3013);
            m3259(1200);
        } else if (i == 1) {
            m3259(1500);
        }
        this.f3039 = i;
    }
}
