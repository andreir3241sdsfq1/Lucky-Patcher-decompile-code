package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.C1172;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p028.C2377;
import p028.C2426;
import p053.C2796;
import p053.C2798;
import p053.C2803;
import p053.C2804;
import p053.C2805;
import p068.C2852;
import p071.C2872;
import p071.C2879;
import p102.C3968;
import p102.InterfaceC3984;
import p104.AbstractC4043;
import p108.C4090;
import p142.C4491;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0407<V> {

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private static final int f3448 = C2804.f8320;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f3449;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    float f3450;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f3451;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private boolean f3452;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f3453;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    boolean f3454;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float f3455;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    int f3456;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f3457;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private boolean f3458;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f3459;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private boolean f3460;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f3461;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean f3462;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f3463;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private int f3464;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f3465;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    int f3466;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private C2872 f3467;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private int f3468;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f3469;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    WeakReference<V> f3470;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f3471;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    int f3472;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f3473;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    WeakReference<View> f3474;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f3475;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private VelocityTracker f3476;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f3477;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    C4090 f3478;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean f3479;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private int f3480;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean f3481;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    float f3482;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f3483;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    int f3484;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f3485;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    int f3486;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private C2879 f3487;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private final ArrayList<AbstractC1008> f3488;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private boolean f3489;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private int f3490;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private BottomSheetBehavior<V>.RunnableC1011 f3491;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    boolean f3492;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private ValueAnimator f3493;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private Map<View, Integer> f3494;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    int f3495;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private final C4090.AbstractC4093 f3496;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    int f3497;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    int f3498;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ʻ, reason: contains not printable characters */
    class RunnableC1002 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f3499;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup.LayoutParams f3500;

        RunnableC1002(View view, ViewGroup.LayoutParams layoutParams) {
            this.f3499 = view;
            this.f3500 = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3499.setLayoutParams(this.f3500);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ʼ, reason: contains not printable characters */
    class RunnableC1003 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f3502;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f3503;

        RunnableC1003(View view, int i) {
            this.f3502 = view;
            this.f3503 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m3818(this.f3502, this.f3503);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ʽ, reason: contains not printable characters */
    class C1004 implements ValueAnimator.AnimatorUpdateListener {
        C1004() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f3467 != null) {
                BottomSheetBehavior.this.f3467.m7684(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ʾ, reason: contains not printable characters */
    class C1005 implements C1172.InterfaceC1175 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f3506;

        C1005(boolean z) {
            this.f3506 = z;
        }

        @Override // com.google.android.material.internal.C1172.InterfaceC1175
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2426 mo3821(View view, C2426 c2426, C1172.C1176 c1176) {
            BottomSheetBehavior.this.f3485 = c2426.m6482();
            boolean zM4567 = C1172.m4567(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f3475) {
                BottomSheetBehavior.this.f3483 = c2426.m6479();
                paddingBottom = c1176.f4081 + BottomSheetBehavior.this.f3483;
            }
            if (BottomSheetBehavior.this.f3477) {
                paddingLeft = (zM4567 ? c1176.f4080 : c1176.f4078) + c2426.m6480();
            }
            if (BottomSheetBehavior.this.f3479) {
                paddingRight = (zM4567 ? c1176.f4078 : c1176.f4080) + c2426.m6481();
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f3506) {
                BottomSheetBehavior.this.f3471 = c2426.m6478().f11965;
            }
            if (BottomSheetBehavior.this.f3475 || this.f3506) {
                BottomSheetBehavior.this.m3781(false);
            }
            return c2426;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ʿ, reason: contains not printable characters */
    class C1006 extends C4090.AbstractC4093 {
        C1006() {
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private boolean m3822(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f3472 + bottomSheetBehavior.m3803()) / 2;
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʻ */
        public int mo1781(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʼ */
        public int mo1782(View view, int i, int i2) {
            int iM3803 = BottomSheetBehavior.this.m3803();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return C4491.m10044(i, iM3803, bottomSheetBehavior.f3454 ? bottomSheetBehavior.f3472 : bottomSheetBehavior.f3484);
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int mo3823(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f3454 ? bottomSheetBehavior.f3472 : bottomSheetBehavior.f3484;
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˋ */
        public void mo1788(int i) {
            if (i == 1 && BottomSheetBehavior.this.f3458) {
                BottomSheetBehavior.this.m3817(1);
            }
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˎ */
        public void mo1789(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m3801(i2);
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˏ */
        public void mo1790(View view, float f, float f2) {
            int iM3803;
            int i = 6;
            if (f2 < 0.0f) {
                if (BottomSheetBehavior.this.f3451) {
                    iM3803 = BottomSheetBehavior.this.f3497;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i2 = bottomSheetBehavior.f3498;
                    if (top > i2) {
                        iM3803 = i2;
                    } else {
                        iM3803 = bottomSheetBehavior.m3803();
                    }
                }
                i = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (bottomSheetBehavior2.f3454 && bottomSheetBehavior2.m3819(view, f2)) {
                    if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !m3822(view)) {
                        if (BottomSheetBehavior.this.f3451) {
                            iM3803 = BottomSheetBehavior.this.f3497;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.m3803()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f3498)) {
                            iM3803 = BottomSheetBehavior.this.m3803();
                        } else {
                            iM3803 = BottomSheetBehavior.this.f3498;
                        }
                        i = 3;
                    } else {
                        iM3803 = BottomSheetBehavior.this.f3472;
                        i = 5;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top2 = view.getTop();
                    if (!BottomSheetBehavior.this.f3451) {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        int i3 = bottomSheetBehavior3.f3498;
                        if (top2 < i3) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior3.f3484)) {
                                iM3803 = BottomSheetBehavior.this.m3803();
                                i = 3;
                            } else {
                                iM3803 = BottomSheetBehavior.this.f3498;
                            }
                        } else if (Math.abs(top2 - i3) < Math.abs(top2 - BottomSheetBehavior.this.f3484)) {
                            iM3803 = BottomSheetBehavior.this.f3498;
                        } else {
                            iM3803 = BottomSheetBehavior.this.f3484;
                            i = 4;
                        }
                    } else if (Math.abs(top2 - BottomSheetBehavior.this.f3497) < Math.abs(top2 - BottomSheetBehavior.this.f3484)) {
                        iM3803 = BottomSheetBehavior.this.f3497;
                        i = 3;
                    } else {
                        iM3803 = BottomSheetBehavior.this.f3484;
                        i = 4;
                    }
                } else {
                    if (BottomSheetBehavior.this.f3451) {
                        iM3803 = BottomSheetBehavior.this.f3484;
                    } else {
                        int top3 = view.getTop();
                        if (Math.abs(top3 - BottomSheetBehavior.this.f3498) < Math.abs(top3 - BottomSheetBehavior.this.f3484)) {
                            iM3803 = BottomSheetBehavior.this.f3498;
                        } else {
                            iM3803 = BottomSheetBehavior.this.f3484;
                        }
                    }
                    i = 4;
                }
            }
            BottomSheetBehavior.this.m3820(view, i, iM3803, true);
        }

        @Override // p108.C4090.AbstractC4093
        /* JADX INFO: renamed from: ˑ */
        public boolean mo1791(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.f3456;
            if (i2 == 1 || bottomSheetBehavior.f3492) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.f3486 == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.f3474;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f3470;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ˆ, reason: contains not printable characters */
    class C1007 implements InterfaceC3984 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f3509;

        C1007(int i) {
            this.f3509 = i;
        }

        @Override // p102.InterfaceC3984
        /* JADX INFO: renamed from: ʻ */
        public boolean mo3652(View view, InterfaceC3984.AbstractC3985 abstractC3985) {
            BottomSheetBehavior.this.m3816(this.f3509);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ˈ, reason: contains not printable characters */
    public static abstract class AbstractC1008 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public abstract void m3824(View view, float f);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public abstract void m3825(View view, int i);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ˊ, reason: contains not printable characters */
    private class RunnableC1011 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final View f3516;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f3517;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f3518;

        RunnableC1011(View view, int i) {
            this.f3516 = view;
            this.f3518 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4090 c4090 = BottomSheetBehavior.this.f3478;
            if (c4090 == null || !c4090.m9017(true)) {
                BottomSheetBehavior.this.m3817(this.f3518);
            } else {
                C2377.m6307(this.f3516, this);
            }
            this.f3517 = false;
        }
    }

    public BottomSheetBehavior() {
        this.f3449 = 0;
        this.f3451 = true;
        this.f3453 = false;
        this.f3469 = -1;
        this.f3491 = null;
        this.f3482 = 0.5f;
        this.f3450 = -1.0f;
        this.f3458 = true;
        this.f3456 = 4;
        this.f3488 = new ArrayList<>();
        this.f3480 = -1;
        this.f3496 = new C1006();
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private void m3770() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3493 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f3493.addUpdateListener(new C1004());
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private float m3771() {
        VelocityTracker velocityTracker = this.f3476;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f3455);
        return this.f3476.getYVelocity(this.f3486);
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private void m3772(V v, C3968.C3969 c3969, int i) {
        C2377.m6311(v, c3969, null, m3799(i));
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private void m3773() {
        this.f3486 = -1;
        VelocityTracker velocityTracker = this.f3476;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3476 = null;
        }
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private void m3774(C1009 c1009) {
        int i = this.f3449;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.f3457 = c1009.f3512;
        }
        if (i == -1 || (i & 2) == 2) {
            this.f3451 = c1009.f3513;
        }
        if (i == -1 || (i & 4) == 4) {
            this.f3454 = c1009.f3514;
        }
        if (i == -1 || (i & 8) == 8) {
            this.f3452 = c1009.f3515;
        }
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private void m3775(View view) {
        boolean z = (Build.VERSION.SDK_INT < 29 || m3804() || this.f3459) ? false : true;
        if (this.f3475 || this.f3477 || this.f3479 || z) {
            C1172.m4564(view, new C1005(z));
        }
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    private void m3776(int i) {
        V v = this.f3470.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && C2377.m6373(v)) {
            v.post(new RunnableC1003(v, i));
        } else {
            m3818(v, i);
        }
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private void m3778() {
        V v;
        WeakReference<V> weakReference = this.f3470;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        C2377.m6309(v, 524288);
        C2377.m6309(v, 262144);
        C2377.m6309(v, 1048576);
        int i = this.f3480;
        if (i != -1) {
            C2377.m6309(v, i);
        }
        if (!this.f3451 && this.f3456 != 6) {
            this.f3480 = m3792(v, C2803.f8301, 6);
        }
        if (this.f3454 && this.f3456 != 5) {
            m3772(v, C3968.C3969.f10851, 5);
        }
        int i2 = this.f3456;
        if (i2 == 3) {
            m3772(v, C3968.C3969.f10850, this.f3451 ? 4 : 6);
            return;
        }
        if (i2 == 4) {
            m3772(v, C3968.C3969.f10849, this.f3451 ? 3 : 6);
        } else {
            if (i2 != 6) {
                return;
            }
            m3772(v, C3968.C3969.f10850, 4);
            m3772(v, C3968.C3969.f10849, 3);
        }
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private void m3779(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.f3489 != z) {
            this.f3489 = z;
            if (this.f3467 == null || (valueAnimator = this.f3493) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f3493.reverse();
                return;
            }
            float f = z ? 0.0f : 1.0f;
            this.f3493.setFloatValues(1.0f - f, f);
            this.f3493.start();
        }
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private void m3780(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f3470;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                if (this.f3494 != null) {
                    return;
                } else {
                    this.f3494 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.f3470.get()) {
                    if (z) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.f3494.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        if (this.f3453) {
                            C2377.m6326(childAt, 4);
                        }
                    } else if (this.f3453 && (map = this.f3494) != null && map.containsKey(childAt)) {
                        C2377.m6326(childAt, this.f3494.get(childAt).intValue());
                    }
                }
            }
            if (!z) {
                this.f3494 = null;
            } else if (this.f3453) {
                this.f3470.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    public void m3781(boolean z) {
        V v;
        if (this.f3470 != null) {
            m3795();
            if (this.f3456 != 4 || (v = this.f3470.get()) == null) {
                return;
            }
            if (z) {
                m3776(this.f3456);
            } else {
                v.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private int m3792(V v, int i, int i2) {
        return C2377.m6322(v, v.getResources().getString(i), m3799(i2));
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private void m3794(Context context, AttributeSet attributeSet, boolean z) {
        m3800(context, attributeSet, z, null);
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private void m3795() {
        int iM3798 = m3798();
        if (this.f3451) {
            this.f3484 = Math.max(this.f3472 - iM3798, this.f3497);
        } else {
            this.f3484 = this.f3472 - iM3798;
        }
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private void m3797() {
        this.f3498 = (int) (this.f3472 * (1.0f - this.f3482));
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private int m3798() {
        int i;
        return this.f3459 ? Math.min(Math.max(this.f3461, this.f3472 - ((this.f3466 * 9) / 16)), this.f3468) + this.f3483 : (this.f3473 || this.f3475 || (i = this.f3471) <= 0) ? this.f3457 + this.f3483 : Math.max(this.f3457, i + this.f3463);
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private InterfaceC3984 m3799(int i) {
        return new C1007(i);
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private void m3800(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.f3465) {
            this.f3487 = C2879.m7700(context, attributeSet, C2796.f8147, f3448).m7738();
            C2872 c2872 = new C2872(this.f3487);
            this.f3467 = c2872;
            c2872.m7667(context);
            if (z && colorStateList != null) {
                this.f3467.m7673(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.f3467.setTint(typedValue.data);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʻʻ */
    public void mo1324(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int iM3803;
        int i2 = 3;
        if (v.getTop() == m3803()) {
            m3817(3);
            return;
        }
        WeakReference<View> weakReference = this.f3474;
        if (weakReference != null && view == weakReference.get() && this.f3462) {
            if (this.f3464 > 0) {
                if (this.f3451) {
                    iM3803 = this.f3497;
                } else {
                    int top = v.getTop();
                    int i3 = this.f3498;
                    if (top > i3) {
                        iM3803 = i3;
                        i2 = 6;
                    } else {
                        iM3803 = m3803();
                    }
                }
            } else if (this.f3454 && m3819(v, m3771())) {
                iM3803 = this.f3472;
                i2 = 5;
            } else if (this.f3464 == 0) {
                int top2 = v.getTop();
                if (!this.f3451) {
                    int i4 = this.f3498;
                    if (top2 < i4) {
                        if (top2 < Math.abs(top2 - this.f3484)) {
                            iM3803 = m3803();
                        } else {
                            iM3803 = this.f3498;
                        }
                    } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.f3484)) {
                        iM3803 = this.f3498;
                    } else {
                        iM3803 = this.f3484;
                        i2 = 4;
                    }
                    i2 = 6;
                } else if (Math.abs(top2 - this.f3497) < Math.abs(top2 - this.f3484)) {
                    iM3803 = this.f3497;
                } else {
                    iM3803 = this.f3484;
                    i2 = 4;
                }
            } else {
                if (this.f3451) {
                    iM3803 = this.f3484;
                } else {
                    int top3 = v.getTop();
                    if (Math.abs(top3 - this.f3498) < Math.abs(top3 - this.f3484)) {
                        iM3803 = this.f3498;
                        i2 = 6;
                    } else {
                        iM3803 = this.f3484;
                    }
                }
                i2 = 4;
            }
            m3820(v, i2, iM3803, false);
            this.f3462 = false;
        }
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    void m3801(int i) {
        float f;
        float fM3803;
        V v = this.f3470.get();
        if (v == null || this.f3488.isEmpty()) {
            return;
        }
        int i2 = this.f3484;
        if (i > i2 || i2 == m3803()) {
            int i3 = this.f3484;
            f = i3 - i;
            fM3803 = this.f3472 - i3;
        } else {
            int i4 = this.f3484;
            f = i4 - i;
            fM3803 = i4 - m3803();
        }
        float f2 = f / fM3803;
        for (int i5 = 0; i5 < this.f3488.size(); i5++) {
            this.f3488.get(i5).m3824(v, f2);
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    View m3802(View view) {
        if (C2377.m6377(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewM3802 = m3802(viewGroup.getChildAt(i));
            if (viewM3802 != null) {
                return viewM3802;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public int m3803() {
        if (this.f3451) {
            return this.f3497;
        }
        return Math.max(this.f3495, this.f3481 ? 0 : this.f3485);
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public boolean m3804() {
        return this.f3473;
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public void m3805(boolean z) {
        this.f3458 = z;
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public void m3806(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f3495 = i;
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public void m3807(boolean z) {
        if (this.f3451 == z) {
            return;
        }
        this.f3451 = z;
        if (this.f3470 != null) {
            m3795();
        }
        m3817((this.f3451 && this.f3456 == 6) ? 3 : this.f3456);
        m3778();
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public void m3808(boolean z) {
        this.f3473 = z;
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public void m3809(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f3482 = f;
        if (this.f3470 != null) {
            m3797();
        }
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public void m3810(boolean z) {
        if (this.f3454 != z) {
            this.f3454 = z;
            if (!z && this.f3456 == 5) {
                m3816(4);
            }
            m3778();
        }
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public void m3811(int i) {
        this.f3469 = i;
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    public void m3812(int i) {
        m3813(i, false);
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public final void m3813(int i, boolean z) {
        if (i == -1) {
            if (this.f3459) {
                return;
            } else {
                this.f3459 = true;
            }
        } else {
            if (!this.f3459 && this.f3457 == i) {
                return;
            }
            this.f3459 = false;
            this.f3457 = Math.max(0, i);
        }
        m3781(z);
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public void m3814(int i) {
        this.f3449 = i;
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public void m3815(boolean z) {
        this.f3452 = z;
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public void m3816(int i) {
        if (i == this.f3456) {
            return;
        }
        if (this.f3470 != null) {
            m3776(i);
            return;
        }
        if (i == 4 || i == 3 || i == 6 || (this.f3454 && i == 5)) {
            this.f3456 = i;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    void m3817(int i) {
        V v;
        if (this.f3456 == i) {
            return;
        }
        this.f3456 = i;
        WeakReference<V> weakReference = this.f3470;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            m3780(true);
        } else if (i == 6 || i == 5 || i == 4) {
            m3780(false);
        }
        m3779(i);
        for (int i2 = 0; i2 < this.f3488.size(); i2++) {
            this.f3488.get(i2).m3825(v, i);
        }
        m3778();
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    void m3818(View view, int i) {
        int iM3803;
        int i2;
        if (i == 4) {
            iM3803 = this.f3484;
        } else if (i == 6) {
            iM3803 = this.f3498;
            if (this.f3451 && iM3803 <= (i2 = this.f3497)) {
                iM3803 = i2;
                i = 3;
            }
        } else if (i == 3) {
            iM3803 = m3803();
        } else {
            if (!this.f3454 || i != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i);
            }
            iM3803 = this.f3472;
        }
        m3820(view, i, iM3803, false);
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    boolean m3819(View view, float f) {
        if (this.f3452) {
            return true;
        }
        if (view.getTop() < this.f3484) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f3484)) / ((float) m3798()) > 0.5f;
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    void m3820(View view, int i, int i2, boolean z) {
        C4090 c4090 = this.f3478;
        if (c4090 == null || (!z ? c4090.m9015(view, view.getLeft(), i2) : c4090.m9013(view.getLeft(), i2))) {
            m3817(i);
            return;
        }
        m3817(2);
        m3779(i);
        if (this.f3491 == null) {
            this.f3491 = new RunnableC1011(view, i);
        }
        if (((RunnableC1011) this.f3491).f3517) {
            this.f3491.f3518 = i;
            return;
        }
        BottomSheetBehavior<V>.RunnableC1011 runnableC1011 = this.f3491;
        runnableC1011.f3518 = i;
        C2377.m6307(view, runnableC1011);
        ((RunnableC1011) this.f3491).f3517 = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʽʽ */
    public boolean mo1327(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3456 == 1 && actionMasked == 0) {
            return true;
        }
        C4090 c4090 = this.f3478;
        if (c4090 != null) {
            c4090.m9007(motionEvent);
        }
        if (actionMasked == 0) {
            m3773();
        }
        if (this.f3476 == null) {
            this.f3476 = VelocityTracker.obtain();
        }
        this.f3476.addMovement(motionEvent);
        if (this.f3478 != null && actionMasked == 2 && !this.f3460 && Math.abs(this.f3490 - motionEvent.getY()) > this.f3478.m9024()) {
            this.f3478.m9006(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f3460;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˈ */
    public void mo1331(CoordinatorLayout.C0410 c0410) {
        super.mo1331(c0410);
        this.f3470 = null;
        this.f3478 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˋ */
    public void mo1334() {
        super.mo1334();
        this.f3470 = null;
        this.f3478 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˎ */
    public boolean mo1335(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C4090 c4090;
        if (!v.isShown() || !this.f3458) {
            this.f3460 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m3773();
        }
        if (this.f3476 == null) {
            this.f3476 = VelocityTracker.obtain();
        }
        this.f3476.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f3490 = (int) motionEvent.getY();
            if (this.f3456 != 2) {
                WeakReference<View> weakReference = this.f3474;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.m1317(view, x, this.f3490)) {
                    this.f3486 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f3492 = true;
                }
            }
            this.f3460 = this.f3486 == -1 && !coordinatorLayout.m1317(v, x, this.f3490);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f3492 = false;
            this.f3486 = -1;
            if (this.f3460) {
                this.f3460 = false;
                return false;
            }
        }
        if (!this.f3460 && (c4090 = this.f3478) != null && c4090.m9016(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f3474;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f3460 || this.f3456 == 1 || coordinatorLayout.m1317(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f3478 == null || Math.abs(((float) this.f3490) - motionEvent.getY()) <= ((float) this.f3478.m9024())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˏ */
    public boolean mo1336(CoordinatorLayout coordinatorLayout, V v, int i) {
        C2872 c2872;
        if (C2377.m6381(coordinatorLayout) && !C2377.m6381(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.f3470 == null) {
            this.f3461 = coordinatorLayout.getResources().getDimensionPixelSize(C2798.f8185);
            m3775(v);
            this.f3470 = new WeakReference<>(v);
            if (this.f3465 && (c2872 = this.f3467) != null) {
                C2377.m6318(v, c2872);
            }
            C2872 c28722 = this.f3467;
            if (c28722 != null) {
                float fM6376 = this.f3450;
                if (fM6376 == -1.0f) {
                    fM6376 = C2377.m6376(v);
                }
                c28722.m7682(fM6376);
                boolean z = this.f3456 == 3;
                this.f3489 = z;
                this.f3467.m7684(z ? 0.0f : 1.0f);
            }
            m3778();
            if (C2377.m6365(v) == 0) {
                C2377.m6326(v, 1);
            }
            int measuredWidth = v.getMeasuredWidth();
            int i2 = this.f3469;
            if (measuredWidth > i2 && i2 != -1) {
                ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
                layoutParams.width = this.f3469;
                v.post(new RunnableC1002(v, layoutParams));
            }
        }
        if (this.f3478 == null) {
            this.f3478 = C4090.m8997(coordinatorLayout, this.f3496);
        }
        int top = v.getTop();
        coordinatorLayout.m1305(v, i);
        this.f3466 = coordinatorLayout.getWidth();
        this.f3472 = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.f3468 = height;
        int i3 = this.f3472;
        int i4 = i3 - height;
        int i5 = this.f3485;
        if (i4 < i5) {
            if (this.f3481) {
                this.f3468 = i3;
            } else {
                this.f3468 = i3 - i5;
            }
        }
        this.f3497 = Math.max(0, i3 - this.f3468);
        m3797();
        m3795();
        int i6 = this.f3456;
        if (i6 == 3) {
            C2377.m6300(v, m3803());
        } else if (i6 == 6) {
            C2377.m6300(v, this.f3498);
        } else if (this.f3454 && i6 == 5) {
            C2377.m6300(v, this.f3472);
        } else if (i6 == 4) {
            C2377.m6300(v, this.f3484);
        } else if (i6 == 1 || i6 == 2) {
            C2377.m6300(v, top - v.getTop());
        }
        this.f3474 = new WeakReference<>(m3802(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ـ */
    public boolean mo1339(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.f3474;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        return this.f3456 != 3 || super.mo1339(coordinatorLayout, v, view, f, f2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ᐧ */
    public void mo1341(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f3474;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < m3803()) {
                int iM3803 = top - m3803();
                iArr[1] = iM3803;
                C2377.m6300(v, -iM3803);
                m3817(3);
            } else {
                if (!this.f3458) {
                    return;
                }
                iArr[1] = i2;
                C2377.m6300(v, -i2);
                m3817(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.f3484;
            if (i4 > i5 && !this.f3454) {
                int i6 = top - i5;
                iArr[1] = i6;
                C2377.m6300(v, -i6);
                m3817(4);
            } else {
                if (!this.f3458) {
                    return;
                }
                iArr[1] = i2;
                C2377.m6300(v, -i2);
                m3817(1);
            }
        }
        m3801(v.getTop());
        this.f3464 = i2;
        this.f3462 = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ᐧᐧ */
    public boolean mo1342(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.f3464 = 0;
        this.f3462 = false;
        return (i & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ᵔ */
    public void mo1346(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ﹶ */
    public void mo1350(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        C1009 c1009 = (C1009) parcelable;
        super.mo1350(coordinatorLayout, v, c1009.m8868());
        m3774(c1009);
        int i = c1009.f3511;
        if (i == 1 || i == 2) {
            this.f3456 = 4;
        } else {
            this.f3456 = i;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ﾞ */
    public Parcelable mo1351(CoordinatorLayout coordinatorLayout, V v) {
        return new C1009(super.mo1351(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ˉ, reason: contains not printable characters */
    protected static class C1009 extends AbstractC4043 {
        public static final Parcelable.Creator<C1009> CREATOR = new C1010();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final int f3511;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f3512;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        boolean f3513;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean f3514;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        boolean f3515;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ˉ$ʻ, reason: contains not printable characters */
        static class C1010 implements Parcelable.ClassLoaderCreator<C1009> {
            C1010() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1009 createFromParcel(Parcel parcel) {
                return new C1009(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1009 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C1009(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1009[] newArray(int i) {
                return new C1009[i];
            }
        }

        public C1009(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3511 = parcel.readInt();
            this.f3512 = parcel.readInt();
            this.f3513 = parcel.readInt() == 1;
            this.f3514 = parcel.readInt() == 1;
            this.f3515 = parcel.readInt() == 1;
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3511);
            parcel.writeInt(this.f3512);
            parcel.writeInt(this.f3513 ? 1 : 0);
            parcel.writeInt(this.f3514 ? 1 : 0);
            parcel.writeInt(this.f3515 ? 1 : 0);
        }

        public C1009(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f3511 = bottomSheetBehavior.f3456;
            this.f3512 = ((BottomSheetBehavior) bottomSheetBehavior).f3457;
            this.f3513 = ((BottomSheetBehavior) bottomSheetBehavior).f3451;
            this.f3514 = bottomSheetBehavior.f3454;
            this.f3515 = ((BottomSheetBehavior) bottomSheetBehavior).f3452;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.f3449 = 0;
        this.f3451 = true;
        this.f3453 = false;
        this.f3469 = -1;
        this.f3491 = null;
        this.f3482 = 0.5f;
        this.f3450 = -1.0f;
        this.f3458 = true;
        this.f3456 = 4;
        this.f3488 = new ArrayList<>();
        this.f3480 = -1;
        this.f3496 = new C1006();
        this.f3463 = context.getResources().getDimensionPixelSize(C2798.f8204);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8724);
        this.f3465 = typedArrayObtainStyledAttributes.hasValue(C2805.f8663);
        int i2 = C2805.f8711;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i2);
        if (zHasValue) {
            m3800(context, attributeSet, zHasValue, C2852.m7593(context, typedArrayObtainStyledAttributes, i2));
        } else {
            m3794(context, attributeSet, zHasValue);
        }
        m3770();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3450 = typedArrayObtainStyledAttributes.getDimension(C2805.f8709, -1.0f);
        }
        int i3 = C2805.f8725;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            m3811(typedArrayObtainStyledAttributes.getDimensionPixelSize(i3, -1));
        }
        int i4 = C2805.f8705;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i4);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            m3812(i);
        } else {
            m3812(typedArrayObtainStyledAttributes.getDimensionPixelSize(i4, -1));
        }
        m3810(typedArrayObtainStyledAttributes.getBoolean(C2805.f8420, false));
        m3808(typedArrayObtainStyledAttributes.getBoolean(C2805.f8501, false));
        m3807(typedArrayObtainStyledAttributes.getBoolean(C2805.f8366, true));
        m3815(typedArrayObtainStyledAttributes.getBoolean(C2805.f8528, false));
        m3805(typedArrayObtainStyledAttributes.getBoolean(C2805.f8339, true));
        m3814(typedArrayObtainStyledAttributes.getInt(C2805.f8474, 0));
        m3809(typedArrayObtainStyledAttributes.getFloat(C2805.f8447, 0.5f));
        int i5 = C2805.f8393;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i5);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            m3806(typedValuePeekValue2.data);
        } else {
            m3806(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i5, 0));
        }
        this.f3475 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8582, false);
        this.f3477 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8555, false);
        this.f3479 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8636, false);
        this.f3481 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8609, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f3455 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
