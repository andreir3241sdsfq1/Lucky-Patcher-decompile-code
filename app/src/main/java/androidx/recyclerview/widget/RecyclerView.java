package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.widget.C0827;
import androidx.recyclerview.widget.C0830;
import androidx.recyclerview.widget.C0863;
import androidx.recyclerview.widget.C0869;
import androidx.recyclerview.widget.C0872;
import androidx.recyclerview.widget.RunnableC0849;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.tukaani.xz.common.Util;
import p028.C2377;
import p028.C2403;
import p028.C2447;
import p028.C2511;
import p028.C2514;
import p028.InterfaceC2513;
import p055.C2825;
import p102.C3968;
import p102.C3995;
import p104.AbstractC4043;
import p126.C4227;
import p132.C4367;
import p132.C4368;
import p132.C4369;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC2513 {

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private static final int[] f2689 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    static final boolean f2690;

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    static final boolean f2691;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    static final boolean f2692;

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    static final boolean f2693;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private static final boolean f2694;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private static final boolean f2695;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private static final Class<?>[] f2696;

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    static final Interpolator f2697;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private List<InterfaceC0802> f2698;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private float f2699;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private float f2700;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private boolean f2701;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    final RunnableC0778 f2702;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    RunnableC0849 f2703;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    RunnableC0849.C0851 f2704;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    final C0803 f2705;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private AbstractC0807 f2706;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private List<AbstractC0807> f2707;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    boolean f2708;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    boolean f2709;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private AbstractC0790.InterfaceC0792 f2710;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    boolean f2711;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    C0863 f2712;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private final int[] f2713;

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    private C2514 f2714;

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private final int[] f2715;

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private final int[] f2716;

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    final int[] f2717;

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    final List<AbstractC0781> f2718;

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    private Runnable f2719;

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    private final C0872.InterfaceC0874 f2720;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0812 f2721;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    boolean f2722;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C0810 f2723;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    boolean f2724;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C0813 f2725;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private int f2726;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C0827 f2727;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private int f2728;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    C0830 f2729;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private EdgeEffect f2730;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final C0872 f2731;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private EdgeEffect f2732;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    boolean f2733;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private EdgeEffect f2734;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final Runnable f2735;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    AbstractC0790 f2736;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final Rect f2737;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private EdgeEffect f2738;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final Rect f2739;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private int f2740;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final RectF f2741;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private int f2742;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    AbstractC0785 f2743;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private VelocityTracker f2744;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    AbstractC0796 f2745;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private int f2746;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    final ArrayList<AbstractC0795> f2747;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private C0789 f2748;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private final ArrayList<InterfaceC0806> f2749;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private final int f2750;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private InterfaceC0806 f2751;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean f2752;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    boolean f2753;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private final AccessibilityManager f2754;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    boolean f2755;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private int f2756;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    boolean f2757;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private int f2758;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    boolean f2759;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private int f2760;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f2761;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private int f2762;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    boolean f2763;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private AbstractC0804 f2764;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    boolean f2765;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private final int f2766;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private boolean f2767;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private int f2768;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ʻ, reason: contains not printable characters */
    class RunnableC0777 implements Runnable {
        RunnableC0777() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f2759 || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f2753) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f2765) {
                recyclerView2.f2763 = true;
            } else {
                recyclerView2.m2742();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ʻʻ, reason: contains not printable characters */
    class RunnableC0778 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int f2770;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f2771;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        OverScroller f2772;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        Interpolator f2773;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f2774;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean f2775;

        RunnableC0778() {
            Interpolator interpolator = RecyclerView.f2697;
            this.f2773 = interpolator;
            this.f2774 = false;
            this.f2775 = false;
            this.f2772 = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int m2747(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i5 = width / 2;
            float f = width;
            float f2 = i5;
            float fM2748 = f2 + (m2748(Math.min(1.0f, (iSqrt2 * 1.0f) / f)) * f2);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fM2748 / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private float m2748(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private void m2749() {
            RecyclerView.this.removeCallbacks(this);
            C2377.m6307(RecyclerView.this, this);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f2745 == null) {
                m2753();
                return;
            }
            this.f2775 = false;
            this.f2774 = true;
            recyclerView.m2742();
            OverScroller overScroller = this.f2772;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f2770;
                int i4 = currY - this.f2771;
                this.f2770 = currX;
                this.f2771 = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f2717;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m2719(i3, i4, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f2717;
                    i3 -= iArr2[0];
                    i4 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m2740(i3, i4);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f2743 != null) {
                    int[] iArr3 = recyclerView3.f2717;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m2703(i3, i4, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f2717;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    i3 -= i2;
                    i4 -= i;
                    AbstractC0815 abstractC0815 = recyclerView4.f2745.f2819;
                    if (abstractC0815 != null && !abstractC0815.m3060() && abstractC0815.m3061()) {
                        int iM2987 = RecyclerView.this.f2705.m2987();
                        if (iM2987 == 0) {
                            abstractC0815.m3071();
                        } else if (abstractC0815.m3059() >= iM2987) {
                            abstractC0815.m3069(iM2987 - 1);
                            abstractC0815.m3063(i2, i);
                        } else {
                            abstractC0815.m3063(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.f2747.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f2717;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m2717(i2, i, i3, i4, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f2717;
                int i5 = i3 - iArr6[0];
                int i6 = i4 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    recyclerView6.m2720(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                AbstractC0815 abstractC08152 = RecyclerView.this.f2745.f2819;
                if ((abstractC08152 == null || !abstractC08152.m3060()) && z) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i7 = i5 < 0 ? -currVelocity : i5 > 0 ? currVelocity : 0;
                        if (i6 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i6 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m2662(i7, currVelocity);
                    }
                    if (RecyclerView.f2693) {
                        RecyclerView.this.f2704.m3281();
                    }
                } else {
                    m2751();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC0849 runnableC0849 = recyclerView7.f2703;
                    if (runnableC0849 != null) {
                        runnableC0849.m3277(recyclerView7, i2, i);
                    }
                }
            }
            AbstractC0815 abstractC08153 = RecyclerView.this.f2745.f2819;
            if (abstractC08153 != null && abstractC08153.m3060()) {
                abstractC08153.m3063(0, 0);
            }
            this.f2774 = false;
            if (this.f2775) {
                m2749();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.m2715(1);
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m2750(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f2771 = 0;
            this.f2770 = 0;
            Interpolator interpolator = this.f2773;
            Interpolator interpolator2 = RecyclerView.f2697;
            if (interpolator != interpolator2) {
                this.f2773 = interpolator2;
                this.f2772 = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f2772.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m2751();
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m2751() {
            if (this.f2774) {
                this.f2775 = true;
            } else {
                m2749();
            }
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void m2752(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = m2747(i, i2, 0, 0);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.f2697;
            }
            if (this.f2773 != interpolator) {
                this.f2773 = interpolator;
                this.f2772 = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f2771 = 0;
            this.f2770 = 0;
            RecyclerView.this.setScrollState(2);
            this.f2772.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.f2772.computeScrollOffset();
            }
            m2751();
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void m2753() {
            RecyclerView.this.removeCallbacks(this);
            this.f2772.abortAnimation();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ʼ, reason: contains not printable characters */
    class RunnableC0779 implements Runnable {
        RunnableC0779() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0790 abstractC0790 = RecyclerView.this.f2736;
            if (abstractC0790 != null) {
                abstractC0790.mo2860();
            }
            RecyclerView.this.f2711 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ʽ, reason: contains not printable characters */
    static class InterpolatorC0780 implements Interpolator {
        InterpolatorC0780() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ʽʽ, reason: contains not printable characters */
    public static abstract class AbstractC0781 {

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        private static final List<Object> f2778 = Collections.emptyList();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final View f2779;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        WeakReference<RecyclerView> f2780;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        int f2788;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        RecyclerView f2796;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2781 = -1;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2782 = -1;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        long f2783 = -1;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2784 = -1;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        int f2785 = -1;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        AbstractC0781 f2786 = null;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        AbstractC0781 f2787 = null;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        List<Object> f2789 = null;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        List<Object> f2790 = null;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private int f2791 = 0;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        C0810 f2792 = null;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        boolean f2793 = false;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        private int f2794 = 0;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        int f2795 = -1;

        public AbstractC0781(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f2779 = view;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private void m2754() {
            if (this.f2789 == null) {
                ArrayList arrayList = new ArrayList();
                this.f2789 = arrayList;
                this.f2790 = Collections.unmodifiableList(arrayList);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f2781 + " id=" + this.f2783 + ", oldPos=" + this.f2782 + ", pLpos:" + this.f2785);
            if (m2788()) {
                sb.append(" scrap ");
                sb.append(this.f2793 ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m2785()) {
                sb.append(" invalid");
            }
            if (!m2784()) {
                sb.append(" unbound");
            }
            if (m2791()) {
                sb.append(" update");
            }
            if (m2787()) {
                sb.append(" removed");
            }
            if (m2769()) {
                sb.append(" ignored");
            }
            if (m2789()) {
                sb.append(" tmpDetached");
            }
            if (!m2786()) {
                sb.append(" not recyclable(" + this.f2791 + ")");
            }
            if (m2780()) {
                sb.append(" undefined adapter position");
            }
            if (this.f2779.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2755(Object obj) {
            if (obj == null) {
                m2757(1024);
            } else if ((1024 & this.f2788) == 0) {
                m2754();
                this.f2789.add(obj);
            }
        }

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        void m2756(RecyclerView recyclerView) {
            recyclerView.m2705(this, this.f2794);
            this.f2794 = 0;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m2757(int i) {
            this.f2788 = i | this.f2788;
        }

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        void m2758() {
            if (this.f2782 == -1) {
                this.f2782 = this.f2781;
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m2759() {
            this.f2782 = -1;
            this.f2785 = -1;
        }

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        void m2760() {
            this.f2788 = 0;
            this.f2781 = -1;
            this.f2782 = -1;
            this.f2783 = -1L;
            this.f2785 = -1;
            this.f2791 = 0;
            this.f2786 = null;
            this.f2787 = null;
            m2761();
            this.f2794 = 0;
            this.f2795 = -1;
            RecyclerView.m2656(this);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m2761() {
            List<Object> list = this.f2789;
            if (list != null) {
                list.clear();
            }
            this.f2788 &= -1025;
        }

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public final void m2762(boolean z) {
            int i = this.f2791;
            int i2 = z ? i - 1 : i + 1;
            this.f2791 = i2;
            if (i2 < 0) {
                this.f2791 = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.f2788 |= 16;
            } else if (z && i2 == 0) {
                this.f2788 &= -17;
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m2763() {
            this.f2788 &= -33;
        }

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        void m2764(int i, int i2) {
            this.f2788 = (i & i2) | (this.f2788 & (i2 ^ (-1)));
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        void m2765() {
            this.f2788 &= -257;
        }

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        boolean m2766() {
            return (this.f2788 & 16) != 0;
        }

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        void m2767() {
            this.f2792.m3029(this);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        boolean m2768() {
            return (this.f2788 & 16) == 0 && C2377.m6359(this.f2779);
        }

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        boolean m2769() {
            return (this.f2788 & Opcode.VOLATILE_FIELD_ACCESSOR) != 0;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        void m2770(int i, int i2, boolean z) {
            m2757(8);
            m2781(i2, z);
            this.f2781 = i;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public final int m2771() {
            RecyclerView recyclerView = this.f2796;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m2666(this);
        }

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        boolean m2772() {
            return (this.f2788 & 32) != 0;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public final long m2773() {
            return this.f2783;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public final int m2774() {
            return this.f2784;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public final int m2775() {
            int i = this.f2785;
            return i == -1 ? this.f2781 : i;
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public final int m2776() {
            return this.f2782;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        List<Object> m2777() {
            if ((this.f2788 & 1024) != 0) {
                return f2778;
            }
            List<Object> list = this.f2789;
            return (list == null || list.size() == 0) ? f2778 : this.f2790;
        }

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        void m2778(C0810 c0810, boolean z) {
            this.f2792 = c0810;
            this.f2793 = z;
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        boolean m2779(int i) {
            return (i & this.f2788) != 0;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        boolean m2780() {
            return (this.f2788 & Opcode.JUMBO_OPCODE) != 0 || m2785();
        }

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        void m2781(int i, boolean z) {
            if (this.f2782 == -1) {
                this.f2782 = this.f2781;
            }
            if (this.f2785 == -1) {
                this.f2785 = this.f2781;
            }
            if (z) {
                this.f2785 += i;
            }
            this.f2781 += i;
            if (this.f2779.getLayoutParams() != null) {
                ((C0801) this.f2779.getLayoutParams()).f2839 = true;
            }
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        boolean m2782() {
            return (this.f2779.getParent() == null || this.f2779.getParent() == this.f2796) ? false : true;
        }

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        void m2783(RecyclerView recyclerView) {
            int i = this.f2795;
            if (i != -1) {
                this.f2794 = i;
            } else {
                this.f2794 = C2377.m6365(this.f2779);
            }
            recyclerView.m2705(this, 4);
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        boolean m2784() {
            return (this.f2788 & 1) != 0;
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        boolean m2785() {
            return (this.f2788 & 4) != 0;
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public final boolean m2786() {
            return (this.f2788 & 16) == 0 && !C2377.m6359(this.f2779);
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        boolean m2787() {
            return (this.f2788 & 8) != 0;
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        boolean m2788() {
            return this.f2792 != null;
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        boolean m2789() {
            return (this.f2788 & 256) != 0;
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        boolean m2790() {
            return (this.f2788 & 2) != 0;
        }

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        boolean m2791() {
            return (this.f2788 & 2) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ʾ, reason: contains not printable characters */
    class C0782 implements C0872.InterfaceC0874 {
        C0782() {
        }

        @Override // androidx.recyclerview.widget.C0872.InterfaceC0874
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo2792(AbstractC0781 abstractC0781) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f2745.m2931(abstractC0781.f2779, recyclerView.f2723);
        }

        @Override // androidx.recyclerview.widget.C0872.InterfaceC0874
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo2793(AbstractC0781 abstractC0781, AbstractC0790.C0793 c0793, AbstractC0790.C0793 c07932) {
            RecyclerView.this.m2729(abstractC0781, c0793, c07932);
        }

        @Override // androidx.recyclerview.widget.C0872.InterfaceC0874
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo2794(AbstractC0781 abstractC0781, AbstractC0790.C0793 c0793, AbstractC0790.C0793 c07932) {
            RecyclerView.this.f2723.m3029(abstractC0781);
            RecyclerView.this.m2732(abstractC0781, c0793, c07932);
        }

        @Override // androidx.recyclerview.widget.C0872.InterfaceC0874
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo2795(AbstractC0781 abstractC0781, AbstractC0790.C0793 c0793, AbstractC0790.C0793 c07932) {
            abstractC0781.m2762(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f2724) {
                if (recyclerView.f2736.mo2842(abstractC0781, abstractC0781, c0793, c07932)) {
                    RecyclerView.this.m2692();
                }
            } else if (recyclerView.f2736.mo2844(abstractC0781, c0793, c07932)) {
                RecyclerView.this.m2692();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ʿ, reason: contains not printable characters */
    class C0783 implements C0830.InterfaceC0832 {
        C0783() {
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public View mo2796(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo2797(View view) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (abstractC0781M2623 != null) {
                abstractC0781M2623.m2783(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo2798(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.m2746(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo2799() {
            int iMo2806 = mo2806();
            for (int i = 0; i < iMo2806; i++) {
                View viewMo2796 = mo2796(i);
                RecyclerView.this.m2746(viewMo2796);
                viewMo2796.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public AbstractC0781 mo2800(View view) {
            return RecyclerView.m2623(view);
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void mo2801(int i) {
            AbstractC0781 abstractC0781M2623;
            View viewMo2796 = mo2796(i);
            if (viewMo2796 != null && (abstractC0781M2623 = RecyclerView.m2623(viewMo2796)) != null) {
                if (abstractC0781M2623.m2789() && !abstractC0781M2623.m2769()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + abstractC0781M2623 + RecyclerView.this.m2731());
                }
                abstractC0781M2623.m2757(256);
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void mo2802(View view) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (abstractC0781M2623 != null) {
                abstractC0781M2623.m2756(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void mo2803(View view, int i, ViewGroup.LayoutParams layoutParams) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (abstractC0781M2623 != null) {
                if (!abstractC0781M2623.m2789() && !abstractC0781M2623.m2769()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC0781M2623 + RecyclerView.this.m2731());
                }
                abstractC0781M2623.m2765();
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void mo2804(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.m2745(view);
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public int mo2805(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C0830.InterfaceC0832
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public int mo2806() {
            return RecyclerView.this.getChildCount();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˆ, reason: contains not printable characters */
    class C0784 implements C0827.InterfaceC0828 {
        C0784() {
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo2807(int i, int i2) {
            RecyclerView.this.m2683(i, i2);
            RecyclerView.this.f2708 = true;
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo2808(C0827.C0829 c0829) {
            m2815(c0829);
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public AbstractC0781 mo2809(int i) {
            AbstractC0781 abstractC0781M2664 = RecyclerView.this.m2664(i, true);
            if (abstractC0781M2664 == null || RecyclerView.this.f2729.m3222(abstractC0781M2664.f2779)) {
                return null;
            }
            return abstractC0781M2664;
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo2810(int i, int i2) {
            RecyclerView.this.m2684(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f2708 = true;
            recyclerView.f2705.f2844 += i2;
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void mo2811(int i, int i2) {
            RecyclerView.this.m2684(i, i2, false);
            RecyclerView.this.f2708 = true;
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void mo2812(C0827.C0829 c0829) {
            m2815(c0829);
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void mo2813(int i, int i2) {
            RecyclerView.this.m2682(i, i2);
            RecyclerView.this.f2708 = true;
        }

        @Override // androidx.recyclerview.widget.C0827.InterfaceC0828
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void mo2814(int i, int i2, Object obj) {
            RecyclerView.this.m2718(i, i2, obj);
            RecyclerView.this.f2709 = true;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        void m2815(C0827.C0829 c0829) {
            int i = c0829.f2953;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f2745.mo2504(recyclerView, c0829.f2954, c0829.f2956);
                return;
            }
            if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f2745.mo2507(recyclerView2, c0829.f2954, c0829.f2956);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f2745.mo2509(recyclerView3, c0829.f2954, c0829.f2956, c0829.f2955);
            } else {
                if (i != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f2745.mo2506(recyclerView4, c0829.f2954, c0829.f2956, 1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˈ, reason: contains not printable characters */
    public static abstract class AbstractC0785<VH extends AbstractC0781> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C0786 f2800 = new C0786();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f2801 = false;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final void m2816(VH vh, int i) {
            vh.f2781 = i;
            if (m2822()) {
                vh.f2783 = mo2819(i);
            }
            vh.m2764(1, 519);
            C4227.m9505("RV OnBindView");
            m2826(vh, i, vh.m2777());
            vh.m2761();
            ViewGroup.LayoutParams layoutParams = vh.f2779.getLayoutParams();
            if (layoutParams instanceof C0801) {
                ((C0801) layoutParams).f2839 = true;
            }
            C4227.m9506();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final VH m2817(ViewGroup viewGroup, int i) {
            try {
                C4227.m9505("RV CreateView");
                VH vh = (VH) mo2827(viewGroup, i);
                if (vh.f2779.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.f2784 = i;
                return vh;
            } finally {
                C4227.m9506();
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public abstract int mo2818();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public long mo2819(int i) {
            return -1L;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int mo2820(int i) {
            return 0;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public final boolean m2821() {
            return this.f2800.m2836();
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public final boolean m2822() {
            return this.f2801;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public final void m2823() {
            this.f2800.m2837();
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void m2824(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public abstract void mo2825(VH vh, int i);

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public void m2826(VH vh, int i, List<Object> list) {
            mo2825(vh, i);
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public abstract VH mo2827(ViewGroup viewGroup, int i);

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public void m2828(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public boolean m2829(VH vh) {
            return false;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public void m2830(VH vh) {
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public void m2831(VH vh) {
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public void mo2832(VH vh) {
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public void m2833(AbstractC0787 abstractC0787) {
            this.f2800.registerObserver(abstractC0787);
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public void m2834(boolean z) {
            if (m2821()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f2801 = z;
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public void m2835(AbstractC0787 abstractC0787) {
            this.f2800.unregisterObserver(abstractC0787);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˉ, reason: contains not printable characters */
    static class C0786 extends Observable<AbstractC0787> {
        C0786() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean m2836() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m2837() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0787) ((Observable) this).mObservers.get(size)).mo2838();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˊ, reason: contains not printable characters */
    public static abstract class AbstractC0787 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo2838() {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˋ, reason: contains not printable characters */
    public interface InterfaceC0788 {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˎ, reason: contains not printable characters */
    public static class C0789 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected EdgeEffect m2839(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˏ, reason: contains not printable characters */
    public static abstract class AbstractC0790 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private InterfaceC0792 f2802 = null;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private ArrayList<InterfaceC0791> f2803 = new ArrayList<>();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private long f2804 = 120;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private long f2805 = 120;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private long f2806 = 250;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private long f2807 = 250;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˏ$ʻ, reason: contains not printable characters */
        public interface InterfaceC0791 {
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            void m2862();
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˏ$ʼ, reason: contains not printable characters */
        interface InterfaceC0792 {
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            void mo2863(AbstractC0781 abstractC0781);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˏ$ʽ, reason: contains not printable characters */
        public static class C0793 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            public int f2808;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public int f2809;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            public int f2810;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            public int f2811;

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            public C0793 m2864(AbstractC0781 abstractC0781) {
                return m2865(abstractC0781, 0);
            }

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public C0793 m2865(AbstractC0781 abstractC0781, int i) {
                View view = abstractC0781.f2779;
                this.f2808 = view.getLeft();
                this.f2809 = view.getTop();
                this.f2810 = view.getRight();
                this.f2811 = view.getBottom();
                return this;
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        static int m2840(AbstractC0781 abstractC0781) {
            int i = abstractC0781.f2788;
            int i2 = i & 14;
            if (abstractC0781.m2785()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i2;
            }
            int iM2776 = abstractC0781.m2776();
            int iM2771 = abstractC0781.m2771();
            return (iM2776 == -1 || iM2771 == -1 || iM2776 == iM2771) ? i2 : i2 | InternalZipConstants.UFT8_NAMES_FLAG;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public abstract boolean mo2841(AbstractC0781 abstractC0781, C0793 c0793, C0793 c07932);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public abstract boolean mo2842(AbstractC0781 abstractC0781, AbstractC0781 abstractC07812, C0793 c0793, C0793 c07932);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public abstract boolean mo2843(AbstractC0781 abstractC0781, C0793 c0793, C0793 c07932);

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public abstract boolean mo2844(AbstractC0781 abstractC0781, C0793 c0793, C0793 c07932);

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public abstract boolean mo2845(AbstractC0781 abstractC0781);

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public boolean mo2846(AbstractC0781 abstractC0781, List<Object> list) {
            return mo2845(abstractC0781);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public final void m2847(AbstractC0781 abstractC0781) {
            m2857(abstractC0781);
            InterfaceC0792 interfaceC0792 = this.f2802;
            if (interfaceC0792 != null) {
                interfaceC0792.mo2863(abstractC0781);
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public final void m2848() {
            int size = this.f2803.size();
            for (int i = 0; i < size; i++) {
                this.f2803.get(i).m2862();
            }
            this.f2803.clear();
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public abstract void mo2849(AbstractC0781 abstractC0781);

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public abstract void mo2850();

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public long m2851() {
            return this.f2804;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public long m2852() {
            return this.f2807;
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public long m2853() {
            return this.f2806;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public long m2854() {
            return this.f2805;
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public abstract boolean mo2855();

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public C0793 m2856() {
            return new C0793();
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public void m2857(AbstractC0781 abstractC0781) {
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public C0793 m2858(C0803 c0803, AbstractC0781 abstractC0781) {
            return m2856().m2864(abstractC0781);
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public C0793 m2859(C0803 c0803, AbstractC0781 abstractC0781, int i, List<Object> list) {
            return m2856().m2864(abstractC0781);
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public abstract void mo2860();

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        void m2861(InterfaceC0792 interfaceC0792) {
            this.f2802 = interfaceC0792;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ˑ, reason: contains not printable characters */
    private class C0794 implements AbstractC0790.InterfaceC0792 {
        C0794() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790.InterfaceC0792
        /* JADX INFO: renamed from: ʻ */
        public void mo2863(AbstractC0781 abstractC0781) {
            abstractC0781.m2762(true);
            if (abstractC0781.f2786 != null && abstractC0781.f2787 == null) {
                abstractC0781.f2786 = null;
            }
            abstractC0781.f2787 = null;
            if (abstractC0781.m2766() || RecyclerView.this.m2696(abstractC0781.f2779) || !abstractC0781.m2789()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC0781.f2779, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$י, reason: contains not printable characters */
    public static abstract class AbstractC0795 {
        @Deprecated
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void m2866(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void m2867(Rect rect, View view, RecyclerView recyclerView, C0803 c0803) {
            m2866(rect, ((C0801) view.getLayoutParams()).m2980(), recyclerView);
        }

        @Deprecated
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void m2868(Canvas canvas, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void mo2869(Canvas canvas, RecyclerView recyclerView, C0803 c0803) {
            m2868(canvas, recyclerView);
        }

        @Deprecated
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void m2870(Canvas canvas, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void mo2871(Canvas canvas, RecyclerView recyclerView, C0803 c0803) {
            m2870(canvas, recyclerView);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ـ, reason: contains not printable characters */
    public static abstract class AbstractC0796 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C0830 f2813;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        RecyclerView f2814;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final C0869.InterfaceC0871 f2815;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final C0869.InterfaceC0871 f2816;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        C0869 f2817;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        C0869 f2818;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        AbstractC0815 f2819;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        boolean f2820;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean f2821;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean f2822;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private boolean f2823;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private boolean f2824;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        int f2825;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        boolean f2826;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        private int f2827;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        private int f2828;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private int f2829;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        private int f2830;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ـ$ʻ, reason: contains not printable characters */
        class C0797 implements C0869.InterfaceC0871 {
            C0797() {
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            public View mo2974(int i) {
                return AbstractC0796.this.m2952(i);
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public int mo2975() {
                return AbstractC0796.this.m2895() - AbstractC0796.this.m2888();
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            public int mo2976() {
                return AbstractC0796.this.m2887();
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            public int mo2977(View view) {
                return AbstractC0796.this.m2967(view) + ((ViewGroup.MarginLayoutParams) ((C0801) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            public int mo2978(View view) {
                return AbstractC0796.this.m2966(view) - ((ViewGroup.MarginLayoutParams) ((C0801) view.getLayoutParams())).leftMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ـ$ʼ, reason: contains not printable characters */
        class C0798 implements C0869.InterfaceC0871 {
            C0798() {
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʻ */
            public View mo2974(int i) {
                return AbstractC0796.this.m2952(i);
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʼ */
            public int mo2975() {
                return AbstractC0796.this.m2962() - AbstractC0796.this.m2886();
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʽ */
            public int mo2976() {
                return AbstractC0796.this.m2889();
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʾ */
            public int mo2977(View view) {
                return AbstractC0796.this.m2958(view) + ((ViewGroup.MarginLayoutParams) ((C0801) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.C0869.InterfaceC0871
            /* JADX INFO: renamed from: ʿ */
            public int mo2978(View view) {
                return AbstractC0796.this.m2968(view) - ((ViewGroup.MarginLayoutParams) ((C0801) view.getLayoutParams())).topMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ـ$ʽ, reason: contains not printable characters */
        public interface InterfaceC0799 {
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            void mo2979(int i, int i2);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ـ$ʾ, reason: contains not printable characters */
        public static class C0800 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            public int f2833;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public int f2834;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            public boolean f2835;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            public boolean f2836;
        }

        public AbstractC0796() {
            C0797 c0797 = new C0797();
            this.f2815 = c0797;
            C0798 c0798 = new C0798();
            this.f2816 = c0798;
            this.f2817 = new C0869(c0797);
            this.f2818 = new C0869(c0798);
            this.f2820 = false;
            this.f2821 = false;
            this.f2822 = false;
            this.f2823 = true;
            this.f2824 = true;
        }

        /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
        public static C0800 m2872(Context context, AttributeSet attributeSet, int i, int i2) {
            C0800 c0800 = new C0800();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4369.f11900, i, i2);
            c0800.f2833 = typedArrayObtainStyledAttributes.getInt(C4369.f11901, 1);
            c0800.f2834 = typedArrayObtainStyledAttributes.getInt(C4369.f11911, 1);
            c0800.f2835 = typedArrayObtainStyledAttributes.getBoolean(C4369.f11910, false);
            c0800.f2836 = typedArrayObtainStyledAttributes.getBoolean(C4369.f11912, false);
            typedArrayObtainStyledAttributes.recycle();
            return c0800;
        }

        /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
        private boolean m2873(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iM2887 = m2887();
            int iM2889 = m2889();
            int iM2895 = m2895() - m2888();
            int iM2962 = m2962() - m2886();
            Rect rect = this.f2814.f2737;
            m2959(focusedChild, rect);
            return rect.left - i < iM2895 && rect.right - i > iM2887 && rect.top - i2 < iM2962 && rect.bottom - i2 > iM2889;
        }

        /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
        private static boolean m2874(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        /* JADX INFO: renamed from: ʾʿ, reason: contains not printable characters */
        private void m2875(C0810 c0810, int i, View view) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (abstractC0781M2623.m2769()) {
                return;
            }
            if (abstractC0781M2623.m2785() && !abstractC0781M2623.m2787() && !this.f2814.f2743.m2822()) {
                m2935(i);
                c0810.m3016(abstractC0781M2623);
            } else {
                m2971(i);
                c0810.m3019(view);
                this.f2814.f2731.m3387(abstractC0781M2623);
            }
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private void m2876(View view, int i, boolean z) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (z || abstractC0781M2623.m2787()) {
                this.f2814.f2731.m3378(abstractC0781M2623);
            } else {
                this.f2814.f2731.m3391(abstractC0781M2623);
            }
            C0801 c0801 = (C0801) view.getLayoutParams();
            if (abstractC0781M2623.m2772() || abstractC0781M2623.m2788()) {
                if (abstractC0781M2623.m2788()) {
                    abstractC0781M2623.m2767();
                } else {
                    abstractC0781M2623.m2763();
                }
                this.f2813.m3213(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f2814) {
                int iM3221 = this.f2813.m3221(view);
                if (i == -1) {
                    i = this.f2813.m3217();
                }
                if (iM3221 == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f2814.indexOfChild(view) + this.f2814.m2731());
                }
                if (iM3221 != i) {
                    this.f2814.f2745.m2906(iM3221, i);
                }
            } else {
                this.f2813.m3211(view, i, false);
                c0801.f2839 = true;
                AbstractC0815 abstractC0815 = this.f2819;
                if (abstractC0815 != null && abstractC0815.m3061()) {
                    this.f2819.m3064(view);
                }
            }
            if (c0801.f2840) {
                abstractC0781M2623.f2779.invalidate();
                c0801.f2840 = false;
            }
        }

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        public static int m2877(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 < 0) {
                    if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                        i2 = 0;
                        i4 = 0;
                    } else {
                        i4 = iMax;
                    }
                }
                i2 = 1073741824;
            } else {
                if (i4 < 0) {
                    if (i4 != -1) {
                        if (i4 == -2) {
                            i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i2 = 0;
                        i4 = 0;
                    }
                    i4 = iMax;
                }
                i2 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        private int[] m2878(View view, Rect rect) {
            int iM2887 = m2887();
            int iM2889 = m2889();
            int iM2895 = m2895() - m2888();
            int iM2962 = m2962() - m2886();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iM2887;
            int iMin = Math.min(0, i);
            int i2 = top - iM2889;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iM2895;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iM2962);
            if (m2882() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public static int m2879(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        private void m2880(int i, View view) {
            this.f2813.m3214(i);
        }

        /* JADX INFO: renamed from: ʻʻ */
        public View mo2571(int i) {
            int iM2954 = m2954();
            for (int i2 = 0; i2 < iM2954; i2++) {
                View viewM2952 = m2952(i2);
                AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(viewM2952);
                if (abstractC0781M2623 != null && abstractC0781M2623.m2775() == i && !abstractC0781M2623.m2769() && (this.f2814.f2705.m2990() || !abstractC0781M2623.m2787())) {
                    return viewM2952;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
        public int m2881() {
            RecyclerView recyclerView = this.f2814;
            AbstractC0785 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo2818();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
        public int m2882() {
            return C2377.m6297(this.f2814);
        }

        /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
        public int m2883(View view) {
            return ((C0801) view.getLayoutParams()).f2838.left;
        }

        /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
        public int m2884() {
            return C2377.m6337(this.f2814);
        }

        /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
        public int m2885() {
            return C2377.m6324(this.f2814);
        }

        /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
        public int m2886() {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
        public int m2887() {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
        public int m2888() {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
        public int m2889() {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
        public int m2890(View view) {
            return ((C0801) view.getLayoutParams()).m2980();
        }

        /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
        public int m2891(View view) {
            return ((C0801) view.getLayoutParams()).f2838.right;
        }

        /* JADX INFO: renamed from: ʻי */
        public int mo2500(C0810 c0810, C0803 c0803) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView == null || recyclerView.f2743 == null || !mo2601()) {
                return 1;
            }
            return this.f2814.f2743.mo2818();
        }

        /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
        public int m2892(C0810 c0810, C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
        public int m2893(View view) {
            return ((C0801) view.getLayoutParams()).f2838.top;
        }

        /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
        public void m2894(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((C0801) view.getLayoutParams()).f2838;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f2814 != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f2814.f2741;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
        public int m2895() {
            return this.f2829;
        }

        /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
        public int m2896() {
            return this.f2827;
        }

        /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
        boolean m2897() {
            int iM2954 = m2954();
            for (int i = 0; i < iM2954; i++) {
                ViewGroup.LayoutParams layoutParams = m2952(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
        public boolean m2898() {
            return this.f2821;
        }

        /* JADX INFO: renamed from: ʻⁱ */
        public boolean mo2572() {
            return this.f2822;
        }

        /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
        public final boolean m2899() {
            return this.f2824;
        }

        /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
        public boolean m2900(C0810 c0810, C0803 c0803) {
            return false;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m2901(View view) {
            m2918(view, -1);
        }

        /* JADX INFO: renamed from: ʼʼ */
        public C0801 mo2501(Context context, AttributeSet attributeSet) {
            return new C0801(context, attributeSet);
        }

        /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
        public boolean m2902() {
            AbstractC0815 abstractC0815 = this.f2819;
            return abstractC0815 != null && abstractC0815.m3061();
        }

        /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
        public boolean m2903(View view, boolean z, boolean z2) {
            boolean z3 = this.f2817.m3370(view, 24579) && this.f2818.m3370(view, 24579);
            return z ? z3 : !z3;
        }

        /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
        public void m2904(View view, int i, int i2, int i3, int i4) {
            C0801 c0801 = (C0801) view.getLayoutParams();
            Rect rect = c0801.f2838;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c0801).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c0801).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c0801).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0801).bottomMargin);
        }

        /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
        public void m2905(View view, int i, int i2) {
            C0801 c0801 = (C0801) view.getLayoutParams();
            Rect rectM2670 = this.f2814.m2670(view);
            int i3 = i + rectM2670.left + rectM2670.right;
            int i4 = i2 + rectM2670.top + rectM2670.bottom;
            int iM2877 = m2877(m2895(), m2896(), m2887() + m2888() + ((ViewGroup.MarginLayoutParams) c0801).leftMargin + ((ViewGroup.MarginLayoutParams) c0801).rightMargin + i3, ((ViewGroup.MarginLayoutParams) c0801).width, mo2600());
            int iM28772 = m2877(m2962(), m2972(), m2889() + m2886() + ((ViewGroup.MarginLayoutParams) c0801).topMargin + ((ViewGroup.MarginLayoutParams) c0801).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) c0801).height, mo2601());
            if (m2947(view, iM2877, iM28772, c0801)) {
                view.measure(iM2877, iM28772);
            }
        }

        /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
        public void m2906(int i, int i2) {
            View viewM2952 = m2952(i);
            if (viewM2952 != null) {
                m2971(i);
                m2953(viewM2952, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f2814.toString());
            }
        }

        /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
        public void mo2907(int i) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                recyclerView.m2680(i);
            }
        }

        /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
        public void mo2908(int i) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                recyclerView.m2681(i);
            }
        }

        /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
        public void m2909(AbstractC0785 abstractC0785, AbstractC0785 abstractC07852) {
        }

        /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
        public boolean m2910(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
        public void m2911(RecyclerView recyclerView) {
        }

        @Deprecated
        /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
        public void m2912(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ʼי */
        public void mo2573(RecyclerView recyclerView, C0810 c0810) {
            m2912(recyclerView);
        }

        /* JADX INFO: renamed from: ʼـ */
        public View mo2502(View view, int i, C0810 c0810, C0803 c0803) {
            return null;
        }

        /* JADX INFO: renamed from: ʼٴ */
        public void mo2574(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f2814;
            m2913(recyclerView.f2723, recyclerView.f2705, accessibilityEvent);
        }

        /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
        public void m2913(C0810 c0810, C0803 c0803, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.f2814.canScrollVertically(-1) && !this.f2814.canScrollHorizontally(-1) && !this.f2814.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            AbstractC0785 abstractC0785 = this.f2814.f2743;
            if (abstractC0785 != null) {
                accessibilityEvent.setItemCount(abstractC0785.mo2818());
            }
        }

        /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
        public void m2914(C0810 c0810, C0803 c0803, C3968 c3968) {
            if (this.f2814.canScrollVertically(-1) || this.f2814.canScrollHorizontally(-1)) {
                c3968.m8730(ItemType.CLASS_DATA_ITEM);
                c3968.m8752(true);
            }
            if (this.f2814.canScrollVertically(1) || this.f2814.canScrollHorizontally(1)) {
                c3968.m8730(4096);
                c3968.m8752(true);
            }
            c3968.m8736(C3968.C3970.m8800(mo2500(c0810, c0803), mo2525(c0810, c0803), m2900(c0810, c0803), m2892(c0810, c0803)));
        }

        /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
        void m2915(C3968 c3968) {
            RecyclerView recyclerView = this.f2814;
            m2914(recyclerView.f2723, recyclerView.f2705, c3968);
        }

        /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
        void m2916(View view, C3968 c3968) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (abstractC0781M2623 == null || abstractC0781M2623.m2787() || this.f2813.m3222(abstractC0781M2623.f2779)) {
                return;
            }
            RecyclerView recyclerView = this.f2814;
            mo2503(recyclerView.f2723, recyclerView.f2705, view, c3968);
        }

        /* JADX INFO: renamed from: ʼᵢ */
        public void mo2503(C0810 c0810, C0803 c0803, View view, C3968 c3968) {
            c3968.m8737(C3968.C3971.m8801(mo2601() ? m2890(view) : 0, 1, mo2600() ? m2890(view) : 0, 1, false, false));
        }

        /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
        public View m2917(View view, int i) {
            return null;
        }

        /* JADX INFO: renamed from: ʼﹳ */
        public void mo2504(RecyclerView recyclerView, int i, int i2) {
        }

        /* JADX INFO: renamed from: ʼﹶ */
        public void mo2505(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ʼﾞ */
        public void mo2506(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m2918(View view, int i) {
            m2876(view, i, true);
        }

        /* JADX INFO: renamed from: ʽʻ */
        public void mo2507(RecyclerView recyclerView, int i, int i2) {
        }

        /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
        public void m2919(RecyclerView recyclerView, int i, int i2) {
        }

        /* JADX INFO: renamed from: ʽʽ */
        public abstract C0801 mo2508();

        /* JADX INFO: renamed from: ʽʾ */
        public void mo2509(RecyclerView recyclerView, int i, int i2, Object obj) {
            m2919(recyclerView, i, i2);
        }

        /* JADX INFO: renamed from: ʽʿ */
        public void mo2510(C0810 c0810, C0803 c0803) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* JADX INFO: renamed from: ʽˆ */
        public void mo2511(C0803 c0803) {
        }

        /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
        public void m2920(C0810 c0810, C0803 c0803, int i, int i2) {
            this.f2814.m2743(i, i2);
        }

        @Deprecated
        /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
        public boolean m2921(RecyclerView recyclerView, View view, View view2) {
            return m2902() || recyclerView.m2676();
        }

        /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
        public boolean m2922(RecyclerView recyclerView, C0803 c0803, View view, View view2) {
            return m2921(recyclerView, view, view2);
        }

        /* JADX INFO: renamed from: ʽˋ */
        public void mo2575(Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: ʽˎ */
        public Parcelable mo2576() {
            return null;
        }

        /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
        public void mo2923(int i) {
        }

        /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
        void m2924(AbstractC0815 abstractC0815) {
            if (this.f2819 == abstractC0815) {
                this.f2819 = null;
            }
        }

        /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
        boolean m2925(int i, Bundle bundle) {
            RecyclerView recyclerView = this.f2814;
            return m2926(recyclerView.f2723, recyclerView.f2705, i, bundle);
        }

        /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
        public boolean m2926(C0810 c0810, C0803 c0803, int i, Bundle bundle) {
            int iM2962;
            int iM2895;
            int i2;
            int i3;
            RecyclerView recyclerView = this.f2814;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                iM2962 = recyclerView.canScrollVertically(1) ? (m2962() - m2889()) - m2886() : 0;
                if (this.f2814.canScrollHorizontally(1)) {
                    iM2895 = (m2895() - m2887()) - m2888();
                    i2 = iM2962;
                    i3 = iM2895;
                }
                i2 = iM2962;
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iM2962 = recyclerView.canScrollVertically(-1) ? -((m2962() - m2889()) - m2886()) : 0;
                if (this.f2814.canScrollHorizontally(-1)) {
                    iM2895 = -((m2895() - m2887()) - m2888());
                    i2 = iM2962;
                    i3 = iM2895;
                }
                i2 = iM2962;
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f2814.m2710(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
        boolean m2927(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.f2814;
            return m2928(recyclerView.f2723, recyclerView.f2705, view, i, bundle);
        }

        /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
        public boolean m2928(C0810 c0810, C0803 c0803, View view, int i, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
        public void m2929(C0810 c0810) {
            for (int iM2954 = m2954() - 1; iM2954 >= 0; iM2954--) {
                if (!RecyclerView.m2623(m2952(iM2954)).m2769()) {
                    m2932(iM2954, c0810);
                }
            }
        }

        /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
        void m2930(C0810 c0810) {
            int iM3032 = c0810.m3032();
            for (int i = iM3032 - 1; i >= 0; i--) {
                View viewM3037 = c0810.m3037(i);
                AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(viewM3037);
                if (!abstractC0781M2623.m2769()) {
                    abstractC0781M2623.m2762(false);
                    if (abstractC0781M2623.m2789()) {
                        this.f2814.removeDetachedView(viewM3037, false);
                    }
                    AbstractC0790 abstractC0790 = this.f2814.f2736;
                    if (abstractC0790 != null) {
                        abstractC0790.mo2849(abstractC0781M2623);
                    }
                    abstractC0781M2623.m2762(true);
                    c0810.m3048(viewM3037);
                }
            }
            c0810.m3022();
            if (iM3032 > 0) {
                this.f2814.invalidate();
            }
        }

        /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
        public void m2931(View view, C0810 c0810) {
            m2934(view);
            c0810.m3041(view);
        }

        /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
        public void m2932(int i, C0810 c0810) {
            View viewM2952 = m2952(i);
            m2935(i);
            c0810.m3041(viewM2952);
        }

        /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
        public boolean m2933(Runnable runnable) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
        public void m2934(View view) {
            this.f2813.m3224(view);
        }

        /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
        public void m2935(int i) {
            if (m2952(i) != null) {
                this.f2813.m3225(i);
            }
        }

        /* JADX INFO: renamed from: ʽﾞ, reason: contains not printable characters */
        public boolean m2936(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return m2938(recyclerView, view, rect, z, false);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void m2937(View view) {
            m2951(view, -1);
        }

        /* JADX INFO: renamed from: ʾʻ, reason: contains not printable characters */
        public boolean m2938(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrM2878 = m2878(view, rect);
            int i = iArrM2878[0];
            int i2 = iArrM2878[1];
            if ((z2 && !m2873(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.m2707(i, i2);
            }
            return true;
        }

        /* JADX INFO: renamed from: ʾʼ, reason: contains not printable characters */
        public void m2939() {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* JADX INFO: renamed from: ʾʽ, reason: contains not printable characters */
        public void m2940() {
            this.f2820 = true;
        }

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public int m2941() {
            return -1;
        }

        /* JADX INFO: renamed from: ʾˆ */
        public int mo2512(int i, C0810 c0810, C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ʾˈ */
        public void mo2577(int i) {
        }

        /* JADX INFO: renamed from: ʾˉ */
        public int mo2513(int i, C0810 c0810, C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ʾˊ, reason: contains not printable characters */
        void m2942(RecyclerView recyclerView) {
            m2943(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: renamed from: ʾˋ, reason: contains not printable characters */
        void m2943(int i, int i2) {
            this.f2829 = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.f2827 = mode;
            if (mode == 0 && !RecyclerView.f2691) {
                this.f2829 = 0;
            }
            this.f2830 = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f2828 = mode2;
            if (mode2 != 0 || RecyclerView.f2691) {
                return;
            }
            this.f2830 = 0;
        }

        /* JADX INFO: renamed from: ʾˎ, reason: contains not printable characters */
        public void m2944(int i, int i2) {
            this.f2814.setMeasuredDimension(i, i2);
        }

        /* JADX INFO: renamed from: ʾˏ */
        public void mo2514(Rect rect, int i, int i2) {
            m2944(m2879(i, rect.width() + m2887() + m2888(), m2885()), m2879(i2, rect.height() + m2889() + m2886(), m2884()));
        }

        /* JADX INFO: renamed from: ʾˑ, reason: contains not printable characters */
        void m2945(int i, int i2) {
            int iM2954 = m2954();
            if (iM2954 == 0) {
                this.f2814.m2743(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iM2954; i7++) {
                View viewM2952 = m2952(i7);
                Rect rect = this.f2814.f2737;
                m2959(viewM2952, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.f2814.f2737.set(i5, i6, i3, i4);
            mo2514(this.f2814.f2737, i, i2);
        }

        /* JADX INFO: renamed from: ʾי, reason: contains not printable characters */
        void m2946(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f2814 = null;
                this.f2813 = null;
                this.f2829 = 0;
                this.f2830 = 0;
            } else {
                this.f2814 = recyclerView;
                this.f2813 = recyclerView.f2729;
                this.f2829 = recyclerView.getWidth();
                this.f2830 = recyclerView.getHeight();
            }
            this.f2827 = 1073741824;
            this.f2828 = 1073741824;
        }

        /* JADX INFO: renamed from: ʾـ, reason: contains not printable characters */
        boolean m2947(View view, int i, int i2, C0801 c0801) {
            return (!view.isLayoutRequested() && this.f2823 && m2874(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c0801).width) && m2874(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c0801).height)) ? false : true;
        }

        /* JADX INFO: renamed from: ʾٴ */
        boolean mo2578() {
            return false;
        }

        /* JADX INFO: renamed from: ʾᐧ, reason: contains not printable characters */
        boolean m2948(View view, int i, int i2, C0801 c0801) {
            return (this.f2823 && m2874(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) c0801).width) && m2874(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) c0801).height)) ? false : true;
        }

        /* JADX INFO: renamed from: ʾᴵ */
        public void mo2579(RecyclerView recyclerView, C0803 c0803, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* JADX INFO: renamed from: ʾᵎ, reason: contains not printable characters */
        public void m2949(AbstractC0815 abstractC0815) {
            AbstractC0815 abstractC08152 = this.f2819;
            if (abstractC08152 != null && abstractC0815 != abstractC08152 && abstractC08152.m3061()) {
                this.f2819.m3071();
            }
            this.f2819 = abstractC0815;
            abstractC0815.m3070(this.f2814, this);
        }

        /* JADX INFO: renamed from: ʾᵔ, reason: contains not printable characters */
        void m2950() {
            AbstractC0815 abstractC0815 = this.f2819;
            if (abstractC0815 != null) {
                abstractC0815.m3071();
            }
        }

        /* JADX INFO: renamed from: ʾᵢ */
        public boolean mo2515() {
            return false;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void m2951(View view, int i) {
            m2876(view, i, false);
        }

        /* JADX INFO: renamed from: ʿʿ */
        public C0801 mo2517(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof C0801 ? new C0801((C0801) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0801((ViewGroup.MarginLayoutParams) layoutParams) : new C0801(layoutParams);
        }

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        public View m2952(int i) {
            C0830 c0830 = this.f2813;
            if (c0830 != null) {
                return c0830.m3216(i);
            }
            return null;
        }

        /* JADX INFO: renamed from: ˈ */
        public void mo2599(String str) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView != null) {
                recyclerView.m2734(str);
            }
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void m2953(View view, int i) {
            m2955(view, i, (C0801) view.getLayoutParams());
        }

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        public int m2954() {
            C0830 c0830 = this.f2813;
            if (c0830 != null) {
                return c0830.m3217();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void m2955(View view, int i, C0801 c0801) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (abstractC0781M2623.m2787()) {
                this.f2814.f2731.m3378(abstractC0781M2623);
            } else {
                this.f2814.f2731.m3391(abstractC0781M2623);
            }
            this.f2813.m3213(view, i, c0801, abstractC0781M2623.m2787());
        }

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        public boolean m2956() {
            RecyclerView recyclerView = this.f2814;
            return recyclerView != null && recyclerView.f2733;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public void m2957(View view, Rect rect) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m2670(view));
            }
        }

        /* JADX INFO: renamed from: ˎ */
        public boolean mo2600() {
            return false;
        }

        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        public int m2958(View view) {
            return view.getBottom() + m2961(view);
        }

        /* JADX INFO: renamed from: ˏ */
        public boolean mo2601() {
            return false;
        }

        /* JADX INFO: renamed from: ˏˏ */
        public int mo2525(C0810 c0810, C0803 c0803) {
            RecyclerView recyclerView = this.f2814;
            if (recyclerView == null || recyclerView.f2743 == null || !mo2600()) {
                return 1;
            }
            return this.f2814.f2743.mo2818();
        }

        /* JADX INFO: renamed from: ˑ */
        public boolean mo2526(C0801 c0801) {
            return c0801 != null;
        }

        /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
        public void m2959(View view, Rect rect) {
            RecyclerView.m2624(view, rect);
        }

        /* JADX INFO: renamed from: יי, reason: contains not printable characters */
        public int m2960(View view) {
            Rect rect = ((C0801) view.getLayoutParams()).f2838;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* JADX INFO: renamed from: ـ */
        public void mo2602(int i, int i2, C0803 c0803, InterfaceC0799 interfaceC0799) {
        }

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        public int m2961(View view) {
            return ((C0801) view.getLayoutParams()).f2838.bottom;
        }

        /* JADX INFO: renamed from: ٴ */
        public void mo2603(int i, InterfaceC0799 interfaceC0799) {
        }

        /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
        public int m2962() {
            return this.f2830;
        }

        /* JADX INFO: renamed from: ᐧ */
        public int mo2604(C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        void m2963(RecyclerView recyclerView, C0810 c0810) {
            this.f2821 = false;
            mo2573(recyclerView, c0810);
        }

        /* JADX INFO: renamed from: ᴵ */
        public int mo2527(C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public View m2964(View view) {
            View viewM2733;
            RecyclerView recyclerView = this.f2814;
            if (recyclerView == null || (viewM2733 = recyclerView.m2733(view)) == null || this.f2813.m3222(viewM2733)) {
                return null;
            }
            return viewM2733;
        }

        /* JADX INFO: renamed from: ᵎ */
        public int mo2528(C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        public int m2965(View view) {
            Rect rect = ((C0801) view.getLayoutParams()).f2838;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* JADX INFO: renamed from: ᵔ */
        public int mo2605(C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
        public int m2966(View view) {
            return view.getLeft() - m2883(view);
        }

        /* JADX INFO: renamed from: ᵢ */
        public int mo2529(C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        public int m2967(View view) {
            return view.getRight() + m2891(view);
        }

        /* JADX INFO: renamed from: ⁱ */
        public int mo2530(C0803 c0803) {
            return 0;
        }

        /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
        public int m2968(View view) {
            return view.getTop() - m2893(view);
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public void m2969(C0810 c0810) {
            for (int iM2954 = m2954() - 1; iM2954 >= 0; iM2954--) {
                m2875(c0810, iM2954, m2952(iM2954));
            }
        }

        /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
        public View m2970() {
            View focusedChild;
            RecyclerView recyclerView = this.f2814;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f2813.m3222(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public void m2971(int i) {
            m2880(i, m2952(i));
        }

        /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
        public int m2972() {
            return this.f2828;
        }

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        void m2973(RecyclerView recyclerView) {
            this.f2821 = true;
            m2911(recyclerView);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᐧ, reason: contains not printable characters */
    public interface InterfaceC0802 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2984(View view);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m2985(View view);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᐧᐧ, reason: contains not printable characters */
    public static class C0803 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private SparseArray<Object> f2842;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        int f2853;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        long f2854;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        int f2855;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        int f2856;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        int f2857;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f2841 = -1;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2843 = 0;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2844 = 0;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f2845 = 1;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2846 = 0;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        boolean f2847 = false;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        boolean f2848 = false;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean f2849 = false;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean f2850 = false;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        boolean f2851 = false;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        boolean f2852 = false;

        public String toString() {
            return "State{mTargetPosition=" + this.f2841 + ", mData=" + this.f2842 + ", mItemCount=" + this.f2846 + ", mIsMeasuring=" + this.f2850 + ", mPreviousLayoutItemCount=" + this.f2843 + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f2844 + ", mStructureChanged=" + this.f2847 + ", mInPreLayout=" + this.f2848 + ", mRunSimpleAnimations=" + this.f2851 + ", mRunPredictiveAnimations=" + this.f2852 + '}';
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2986(int i) {
            if ((this.f2845 & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f2845));
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int m2987() {
            return this.f2848 ? this.f2843 - this.f2844 : this.f2846;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m2988() {
            return this.f2841;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public boolean m2989() {
            return this.f2841 != -1;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public boolean m2990() {
            return this.f2848;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        void m2991(AbstractC0785 abstractC0785) {
            this.f2845 = 1;
            this.f2846 = abstractC0785.mo2818();
            this.f2848 = false;
            this.f2849 = false;
            this.f2850 = false;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public boolean m2992() {
            return this.f2852;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᴵ, reason: contains not printable characters */
    public static abstract class AbstractC0804 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public abstract boolean mo2993(int i, int i2);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᴵᴵ, reason: contains not printable characters */
    public static abstract class AbstractC0805 {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᵎ, reason: contains not printable characters */
    public interface InterfaceC0806 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean mo2994(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void mo2995(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void mo2996(boolean z);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᵔ, reason: contains not printable characters */
    public static abstract class AbstractC0807 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo2997(RecyclerView recyclerView, int i) {
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo2998(RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᵢ, reason: contains not printable characters */
    public static class C0808 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        SparseArray<C0809> f2858 = new SparseArray<>();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f2859 = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ᵢ$ʻ, reason: contains not printable characters */
        static class C0809 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final ArrayList<AbstractC0781> f2860 = new ArrayList<>();

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            int f2861 = 5;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            long f2862 = 0;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            long f2863 = 0;

            C0809() {
            }
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private C0809 m2999(int i) {
            C0809 c0809 = this.f2858.get(i);
            if (c0809 != null) {
                return c0809;
            }
            C0809 c08092 = new C0809();
            this.f2858.put(i, c08092);
            return c08092;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3000() {
            this.f2859++;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m3001() {
            for (int i = 0; i < this.f2858.size(); i++) {
                this.f2858.valueAt(i).f2860.clear();
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m3002() {
            this.f2859--;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m3003(int i, long j) {
            C0809 c0809M2999 = m2999(i);
            c0809M2999.f2863 = m3008(c0809M2999.f2863, j);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m3004(int i, long j) {
            C0809 c0809M2999 = m2999(i);
            c0809M2999.f2862 = m3008(c0809M2999.f2862, j);
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public AbstractC0781 m3005(int i) {
            C0809 c0809 = this.f2858.get(i);
            if (c0809 == null || c0809.f2860.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0781> arrayList = c0809.f2860;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).m2782()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m3006(AbstractC0785 abstractC0785, AbstractC0785 abstractC07852, boolean z) {
            if (abstractC0785 != null) {
                m3002();
            }
            if (!z && this.f2859 == 0) {
                m3001();
            }
            if (abstractC07852 != null) {
                m3000();
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void m3007(AbstractC0781 abstractC0781) {
            int iM2774 = abstractC0781.m2774();
            ArrayList<AbstractC0781> arrayList = m2999(iM2774).f2860;
            if (this.f2858.get(iM2774).f2861 <= arrayList.size()) {
                return;
            }
            abstractC0781.m2760();
            arrayList.add(abstractC0781);
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        long m3008(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        boolean m3009(int i, long j, long j2) {
            long j3 = m2999(i).f2863;
            return j3 == 0 || j + j3 < j2;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        boolean m3010(int i, long j, long j2) {
            long j3 = m2999(i).f2862;
            return j3 == 0 || j + j3 < j2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ⁱ, reason: contains not printable characters */
    public final class C0810 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final ArrayList<AbstractC0781> f2864;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        ArrayList<AbstractC0781> f2865;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final ArrayList<AbstractC0781> f2866;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final List<AbstractC0781> f2867;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private int f2868;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2869;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        C0808 f2870;

        public C0810() {
            ArrayList<AbstractC0781> arrayList = new ArrayList<>();
            this.f2864 = arrayList;
            this.f2865 = null;
            this.f2866 = new ArrayList<>();
            this.f2867 = Collections.unmodifiableList(arrayList);
            this.f2868 = 2;
            this.f2869 = 2;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private void m3011(AbstractC0781 abstractC0781) {
            if (RecyclerView.this.m2675()) {
                View view = abstractC0781.f2779;
                if (C2377.m6365(view) == 0) {
                    C2377.m6326(view, 1);
                }
                C0863 c0863 = RecyclerView.this.f2712;
                if (c0863 == null) {
                    return;
                }
                C2447 c2447M3336 = c0863.m3336();
                if (c2447M3336 instanceof C0863.C0864) {
                    ((C0863.C0864) c2447M3336).m3343(view);
                }
                C2377.m6315(view, c2447M3336);
            }
        }

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        private boolean m3012(AbstractC0781 abstractC0781, int i, int i2, long j) {
            abstractC0781.f2796 = RecyclerView.this;
            int iM2774 = abstractC0781.m2774();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Util.VLI_MAX && !this.f2870.m3009(iM2774, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.f2743.m2816(abstractC0781, i);
            this.f2870.m3003(abstractC0781.m2774(), RecyclerView.this.getNanoTime() - nanoTime);
            m3011(abstractC0781);
            if (!RecyclerView.this.f2705.m2990()) {
                return true;
            }
            abstractC0781.f2785 = i2;
            return true;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private void m3013(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m3013((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        private void m3014(AbstractC0781 abstractC0781) {
            View view = abstractC0781.f2779;
            if (view instanceof ViewGroup) {
                m3013((ViewGroup) view, false);
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3015(AbstractC0781 abstractC0781, boolean z) {
            RecyclerView.m2656(abstractC0781);
            View view = abstractC0781.f2779;
            C0863 c0863 = RecyclerView.this.f2712;
            if (c0863 != null) {
                C2447 c2447M3336 = c0863.m3336();
                C2377.m6315(view, c2447M3336 instanceof C0863.C0864 ? ((C0863.C0864) c2447M3336).m3342(view) : null);
            }
            if (z) {
                m3026(abstractC0781);
            }
            abstractC0781.f2796 = null;
            m3030().m3007(abstractC0781);
        }

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        void m3016(AbstractC0781 abstractC0781) {
            boolean z;
            boolean z2 = true;
            if (abstractC0781.m2788() || abstractC0781.f2779.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(abstractC0781.m2788());
                sb.append(" isAttached:");
                sb.append(abstractC0781.f2779.getParent() != null);
                sb.append(RecyclerView.this.m2731());
                throw new IllegalArgumentException(sb.toString());
            }
            if (abstractC0781.m2789()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC0781 + RecyclerView.this.m2731());
            }
            if (abstractC0781.m2769()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m2731());
            }
            boolean zM2768 = abstractC0781.m2768();
            AbstractC0785 abstractC0785 = RecyclerView.this.f2743;
            if ((abstractC0785 != null && zM2768 && abstractC0785.m2829(abstractC0781)) || abstractC0781.m2786()) {
                if (this.f2869 <= 0 || abstractC0781.m2779(526)) {
                    z = false;
                } else {
                    int size = this.f2866.size();
                    if (size >= this.f2869 && size > 0) {
                        m3040(0);
                        size--;
                    }
                    if (RecyclerView.f2693 && size > 0 && !RecyclerView.this.f2704.m3283(abstractC0781.f2781)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.f2704.m3283(this.f2866.get(i).f2781)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.f2866.add(size, abstractC0781);
                    z = true;
                }
                if (z) {
                    z = z;
                    z2 = false;
                } else {
                    m3015(abstractC0781, true);
                    z = z;
                }
            } else {
                z2 = false;
            }
            RecyclerView.this.f2731.m3392(abstractC0781);
            if (z || z2 || !zM2768) {
                return;
            }
            abstractC0781.f2796 = null;
        }

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        void m3017(C0808 c0808) {
            C0808 c08082 = this.f2870;
            if (c08082 != null) {
                c08082.m3002();
            }
            this.f2870 = c0808;
            if (c0808 == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f2870.m3000();
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m3018() {
            this.f2864.clear();
            m3049();
        }

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        void m3019(View view) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (!abstractC0781M2623.m2779(12) && abstractC0781M2623.m2790() && !RecyclerView.this.m2736(abstractC0781M2623)) {
                if (this.f2865 == null) {
                    this.f2865 = new ArrayList<>();
                }
                abstractC0781M2623.m2778(this, true);
                this.f2865.add(abstractC0781M2623);
                return;
            }
            if (!abstractC0781M2623.m2785() || abstractC0781M2623.m2787() || RecyclerView.this.f2743.m2822()) {
                abstractC0781M2623.m2778(this, false);
                this.f2864.add(abstractC0781M2623);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m2731());
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m3020() {
            int size = this.f2866.size();
            for (int i = 0; i < size; i++) {
                this.f2866.get(i).m2759();
            }
            int size2 = this.f2864.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f2864.get(i2).m2759();
            }
            ArrayList<AbstractC0781> arrayList = this.f2865;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f2865.get(i3).m2759();
                }
            }
        }

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public void m3021(int i) {
            this.f2868 = i;
            m3027();
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m3022() {
            this.f2864.clear();
            ArrayList<AbstractC0781> arrayList = this.f2865;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        void m3023(AbstractC0805 abstractC0805) {
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int m3024(int i) {
            if (i >= 0 && i < RecyclerView.this.f2705.m2987()) {
                return !RecyclerView.this.f2705.m2990() ? i : RecyclerView.this.f2727.m3199(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.f2705.m2987() + RecyclerView.this.m2731());
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00f5 A[PHI: r1 r4
  0x00f5: PHI (r1v12 androidx.recyclerview.widget.RecyclerView$ʽʽ) = (r1v11 androidx.recyclerview.widget.RecyclerView$ʽʽ), (r1v30 androidx.recyclerview.widget.RecyclerView$ʽʽ) binds: [B:28:0x005d, B:45:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00f5: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:45:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x017a  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01aa  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01b8  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x01d4 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:94:0x01d7  */
        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        androidx.recyclerview.widget.RecyclerView.AbstractC0781 m3025(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instruction units count: 533
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C0810.m3025(int, boolean, long):androidx.recyclerview.widget.RecyclerView$ʽʽ");
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        void m3026(AbstractC0781 abstractC0781) {
            RecyclerView.this.getClass();
            AbstractC0785 abstractC0785 = RecyclerView.this.f2743;
            if (abstractC0785 != null) {
                abstractC0785.mo2832(abstractC0781);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f2705 != null) {
                recyclerView.f2731.m3392(abstractC0781);
            }
        }

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        void m3027() {
            AbstractC0796 abstractC0796 = RecyclerView.this.f2745;
            this.f2869 = this.f2868 + (abstractC0796 != null ? abstractC0796.f2825 : 0);
            for (int size = this.f2866.size() - 1; size >= 0 && this.f2866.size() > this.f2869; size--) {
                m3040(size);
            }
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        AbstractC0781 m3028(int i) {
            int size;
            int iM3199;
            ArrayList<AbstractC0781> arrayList = this.f2865;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC0781 abstractC0781 = this.f2865.get(i2);
                    if (!abstractC0781.m2772() && abstractC0781.m2775() == i) {
                        abstractC0781.m2757(32);
                        return abstractC0781;
                    }
                }
                if (RecyclerView.this.f2743.m2822() && (iM3199 = RecyclerView.this.f2727.m3199(i)) > 0 && iM3199 < RecyclerView.this.f2743.mo2818()) {
                    long jMo2819 = RecyclerView.this.f2743.mo2819(iM3199);
                    for (int i3 = 0; i3 < size; i3++) {
                        AbstractC0781 abstractC07812 = this.f2865.get(i3);
                        if (!abstractC07812.m2772() && abstractC07812.m2773() == jMo2819) {
                            abstractC07812.m2757(32);
                            return abstractC07812;
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        void m3029(AbstractC0781 abstractC0781) {
            if (abstractC0781.f2793) {
                this.f2865.remove(abstractC0781);
            } else {
                this.f2864.remove(abstractC0781);
            }
            abstractC0781.f2792 = null;
            abstractC0781.f2793 = false;
            abstractC0781.m2763();
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        C0808 m3030() {
            if (this.f2870 == null) {
                this.f2870 = new C0808();
            }
            return this.f2870;
        }

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        void m3031(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f2866.size() - 1; size >= 0; size--) {
                AbstractC0781 abstractC0781 = this.f2866.get(size);
                if (abstractC0781 != null && (i3 = abstractC0781.f2781) >= i && i3 < i4) {
                    abstractC0781.m2757(2);
                    m3040(size);
                }
            }
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        int m3032() {
            return this.f2864.size();
        }

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        boolean m3033(AbstractC0781 abstractC0781) {
            if (abstractC0781.m2787()) {
                return RecyclerView.this.f2705.m2990();
            }
            int i = abstractC0781.f2781;
            if (i >= 0 && i < RecyclerView.this.f2743.mo2818()) {
                if (RecyclerView.this.f2705.m2990() || RecyclerView.this.f2743.mo2820(abstractC0781.f2781) == abstractC0781.m2774()) {
                    return !RecyclerView.this.f2743.m2822() || abstractC0781.m2773() == RecyclerView.this.f2743.mo2819(abstractC0781.f2781);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC0781 + RecyclerView.this.m2731());
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public List<AbstractC0781> m3034() {
            return this.f2867;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        AbstractC0781 m3035(long j, int i, boolean z) {
            for (int size = this.f2864.size() - 1; size >= 0; size--) {
                AbstractC0781 abstractC0781 = this.f2864.get(size);
                if (abstractC0781.m2773() == j && !abstractC0781.m2772()) {
                    if (i == abstractC0781.m2774()) {
                        abstractC0781.m2757(32);
                        if (abstractC0781.m2787() && !RecyclerView.this.f2705.m2990()) {
                            abstractC0781.m2764(2, 14);
                        }
                        return abstractC0781;
                    }
                    if (!z) {
                        this.f2864.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC0781.f2779, false);
                        m3048(abstractC0781.f2779);
                    }
                }
            }
            int size2 = this.f2866.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC0781 abstractC07812 = this.f2866.get(size2);
                if (abstractC07812.m2773() == j && !abstractC07812.m2782()) {
                    if (i == abstractC07812.m2774()) {
                        if (!z) {
                            this.f2866.remove(size2);
                        }
                        return abstractC07812;
                    }
                    if (!z) {
                        m3040(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        AbstractC0781 m3036(int i, boolean z) {
            View viewM3215;
            int size = this.f2864.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0781 abstractC0781 = this.f2864.get(i2);
                if (!abstractC0781.m2772() && abstractC0781.m2775() == i && !abstractC0781.m2785() && (RecyclerView.this.f2705.f2848 || !abstractC0781.m2787())) {
                    abstractC0781.m2757(32);
                    return abstractC0781;
                }
            }
            if (z || (viewM3215 = RecyclerView.this.f2729.m3215(i)) == null) {
                int size2 = this.f2866.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC0781 abstractC07812 = this.f2866.get(i3);
                    if (!abstractC07812.m2785() && abstractC07812.m2775() == i && !abstractC07812.m2782()) {
                        if (!z) {
                            this.f2866.remove(i3);
                        }
                        return abstractC07812;
                    }
                }
                return null;
            }
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(viewM3215);
            RecyclerView.this.f2729.m3227(viewM3215);
            int iM3221 = RecyclerView.this.f2729.m3221(viewM3215);
            if (iM3221 != -1) {
                RecyclerView.this.f2729.m3214(iM3221);
                m3019(viewM3215);
                abstractC0781M2623.m2757(8224);
                return abstractC0781M2623;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + abstractC0781M2623 + RecyclerView.this.m2731());
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        View m3037(int i) {
            return this.f2864.get(i).f2779;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public View m3038(int i) {
            return m3039(i, false);
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        View m3039(int i, boolean z) {
            return m3025(i, z, Util.VLI_MAX).f2779;
        }

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        void m3040(int i) {
            m3015(this.f2866.get(i), true);
            this.f2866.remove(i);
        }

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public void m3041(View view) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            if (abstractC0781M2623.m2789()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (abstractC0781M2623.m2788()) {
                abstractC0781M2623.m2767();
            } else if (abstractC0781M2623.m2772()) {
                abstractC0781M2623.m2763();
            }
            m3016(abstractC0781M2623);
            if (RecyclerView.this.f2736 == null || abstractC0781M2623.m2786()) {
                return;
            }
            RecyclerView.this.f2736.mo2849(abstractC0781M2623);
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        void m3042() {
            int size = this.f2866.size();
            for (int i = 0; i < size; i++) {
                C0801 c0801 = (C0801) this.f2866.get(i).f2779.getLayoutParams();
                if (c0801 != null) {
                    c0801.f2839 = true;
                }
            }
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        void m3043() {
            int size = this.f2866.size();
            for (int i = 0; i < size; i++) {
                AbstractC0781 abstractC0781 = this.f2866.get(i);
                if (abstractC0781 != null) {
                    abstractC0781.m2757(6);
                    abstractC0781.m2755(null);
                }
            }
            AbstractC0785 abstractC0785 = RecyclerView.this.f2743;
            if (abstractC0785 == null || !abstractC0785.m2822()) {
                m3049();
            }
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        void m3044(int i, int i2) {
            int size = this.f2866.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0781 abstractC0781 = this.f2866.get(i3);
                if (abstractC0781 != null && abstractC0781.f2781 >= i) {
                    abstractC0781.m2781(i2, true);
                }
            }
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        void m3045(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.f2866.size();
            for (int i7 = 0; i7 < size; i7++) {
                AbstractC0781 abstractC0781 = this.f2866.get(i7);
                if (abstractC0781 != null && (i6 = abstractC0781.f2781) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        abstractC0781.m2781(i2 - i, false);
                    } else {
                        abstractC0781.m2781(i3, false);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        void m3046(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f2866.size() - 1; size >= 0; size--) {
                AbstractC0781 abstractC0781 = this.f2866.get(size);
                if (abstractC0781 != null) {
                    int i4 = abstractC0781.f2781;
                    if (i4 >= i3) {
                        abstractC0781.m2781(-i2, z);
                    } else if (i4 >= i) {
                        abstractC0781.m2757(8);
                        m3040(size);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        void m3047(AbstractC0785 abstractC0785, AbstractC0785 abstractC07852, boolean z) {
            m3018();
            m3030().m3006(abstractC0785, abstractC07852, z);
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        void m3048(View view) {
            AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(view);
            abstractC0781M2623.f2792 = null;
            abstractC0781M2623.f2793 = false;
            abstractC0781M2623.m2763();
            m3016(abstractC0781M2623);
        }

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        void m3049() {
            for (int size = this.f2866.size() - 1; size >= 0; size--) {
                m3040(size);
            }
            this.f2866.clear();
            if (RecyclerView.f2693) {
                RecyclerView.this.f2704.m3281();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ﹳ, reason: contains not printable characters */
    public interface InterfaceC0811 {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ﹶ, reason: contains not printable characters */
    private class C0812 extends AbstractC0787 {
        C0812() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0787
        /* JADX INFO: renamed from: ʻ */
        public void mo2838() {
            RecyclerView.this.m2734(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f2705.f2847 = true;
            recyclerView.m2693(true);
            if (RecyclerView.this.f2727.m3202()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ﾞﾞ, reason: contains not printable characters */
    public static abstract class AbstractC0815 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private RecyclerView f2875;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private AbstractC0796 f2876;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean f2877;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f2878;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private View f2879;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private boolean f2881;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int f2874 = -1;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private final C0816 f2880 = new C0816(0, 0);

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ﾞﾞ$ʻ, reason: contains not printable characters */
        public static class C0816 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private int f2882;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private int f2883;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private int f2884;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            private int f2885;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            private Interpolator f2886;

            /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
            private boolean f2887;

            /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
            private int f2888;

            public C0816(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            private void m3072() {
                if (this.f2886 != null && this.f2884 < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f2884 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            boolean m3073() {
                return this.f2885 >= 0;
            }

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public void m3074(int i) {
                this.f2885 = i;
            }

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            void m3075(RecyclerView recyclerView) {
                int i = this.f2885;
                if (i >= 0) {
                    this.f2885 = -1;
                    recyclerView.m2677(i);
                    this.f2887 = false;
                } else {
                    if (!this.f2887) {
                        this.f2888 = 0;
                        return;
                    }
                    m3072();
                    recyclerView.f2702.m2752(this.f2882, this.f2883, this.f2884, this.f2886);
                    int i2 = this.f2888 + 1;
                    this.f2888 = i2;
                    if (i2 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f2887 = false;
                }
            }

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            public void m3076(int i, int i2, int i3, Interpolator interpolator) {
                this.f2882 = i;
                this.f2883 = i2;
                this.f2884 = i3;
                this.f2886 = interpolator;
                this.f2887 = true;
            }

            public C0816(int i, int i2, int i3, Interpolator interpolator) {
                this.f2885 = -1;
                this.f2887 = false;
                this.f2888 = 0;
                this.f2882 = i;
                this.f2883 = i2;
                this.f2884 = i3;
                this.f2886 = interpolator;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ﾞﾞ$ʼ, reason: contains not printable characters */
        public interface InterfaceC0817 {
            /* JADX INFO: renamed from: ʻ */
            PointF mo2570(int i);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public PointF m3054(int i) {
            Object objM3058 = m3058();
            if (objM3058 instanceof InterfaceC0817) {
                return ((InterfaceC0817) objM3058).mo2570(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + InterfaceC0817.class.getCanonicalName());
            return null;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public View m3055(int i) {
            return this.f2875.f2745.mo2571(i);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m3056() {
            return this.f2875.f2745.m2954();
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int m3057(View view) {
            return this.f2875.m2668(view);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public AbstractC0796 m3058() {
            return this.f2876;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int m3059() {
            return this.f2874;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public boolean m3060() {
            return this.f2877;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public boolean m3061() {
            return this.f2878;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        protected void m3062(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        void m3063(int i, int i2) {
            PointF pointFM3054;
            RecyclerView recyclerView = this.f2875;
            if (this.f2874 == -1 || recyclerView == null) {
                m3071();
            }
            if (this.f2877 && this.f2879 == null && this.f2876 != null && (pointFM3054 = m3054(this.f2874)) != null) {
                float f = pointFM3054.x;
                if (f != 0.0f || pointFM3054.y != 0.0f) {
                    recyclerView.m2703((int) Math.signum(f), (int) Math.signum(pointFM3054.y), null);
                }
            }
            this.f2877 = false;
            View view = this.f2879;
            if (view != null) {
                if (m3057(view) == this.f2874) {
                    mo3068(this.f2879, recyclerView.f2705, this.f2880);
                    this.f2880.m3075(recyclerView);
                    m3071();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f2879 = null;
                }
            }
            if (this.f2878) {
                mo3065(i, i2, recyclerView.f2705, this.f2880);
                boolean zM3073 = this.f2880.m3073();
                this.f2880.m3075(recyclerView);
                if (zM3073 && this.f2878) {
                    this.f2877 = true;
                    recyclerView.f2702.m2751();
                }
            }
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        protected void m3064(View view) {
            if (m3057(view) == m3059()) {
                this.f2879 = view;
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        protected abstract void mo3065(int i, int i2, C0803 c0803, C0816 c0816);

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        protected abstract void mo3066();

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        protected abstract void mo3067();

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        protected abstract void mo3068(View view, C0803 c0803, C0816 c0816);

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public void m3069(int i) {
            this.f2874 = i;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        void m3070(RecyclerView recyclerView, AbstractC0796 abstractC0796) {
            recyclerView.f2702.m2753();
            if (this.f2881) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f2875 = recyclerView;
            this.f2876 = abstractC0796;
            int i = this.f2874;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f2705.f2841 = i;
            this.f2878 = true;
            this.f2877 = true;
            this.f2879 = m3055(m3059());
            mo3066();
            this.f2875.f2702.m2751();
            this.f2881 = true;
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        protected final void m3071() {
            if (this.f2878) {
                this.f2878 = false;
                mo3067();
                this.f2875.f2705.f2841 = -1;
                this.f2879 = null;
                this.f2874 = -1;
                this.f2877 = false;
                this.f2876.m2924(this);
                this.f2876 = null;
                this.f2875 = null;
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f2690 = i == 18 || i == 19 || i == 20;
        f2691 = i >= 23;
        f2692 = i >= 16;
        f2693 = i >= 21;
        f2694 = i <= 15;
        f2695 = i <= 15;
        Class<?> cls = Integer.TYPE;
        f2696 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f2697 = new InterpolatorC0780();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4367.f11891);
    }

    private C2514 getScrollingChildHelper() {
        if (this.f2714 == null) {
            this.f2714 = new C2514(this);
        }
        return this.f2714;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m2622() {
        this.f2705.m2986(1);
        m2741(this.f2705);
        this.f2705.f2850 = false;
        m2712();
        this.f2731.m3382();
        m2687();
        m2635();
        m2644();
        C0803 c0803 = this.f2705;
        c0803.f2849 = c0803.f2851 && this.f2709;
        this.f2709 = false;
        this.f2708 = false;
        c0803.f2848 = c0803.f2852;
        c0803.f2846 = this.f2743.mo2818();
        m2659(this.f2713);
        if (this.f2705.f2851) {
            int iM3217 = this.f2729.m3217();
            for (int i = 0; i < iM3217; i++) {
                AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3216(i));
                if (!abstractC0781M2623.m2769() && (!abstractC0781M2623.m2785() || this.f2743.m2822())) {
                    this.f2731.m3381(abstractC0781M2623, this.f2736.m2859(this.f2705, abstractC0781M2623, AbstractC0790.m2840(abstractC0781M2623), abstractC0781M2623.m2777()));
                    if (this.f2705.f2849 && abstractC0781M2623.m2790() && !abstractC0781M2623.m2787() && !abstractC0781M2623.m2769() && !abstractC0781M2623.m2785()) {
                        this.f2731.m3379(m2667(abstractC0781M2623), abstractC0781M2623);
                    }
                }
            }
        }
        if (this.f2705.f2852) {
            m2701();
            C0803 c08032 = this.f2705;
            boolean z = c08032.f2847;
            c08032.f2847 = false;
            this.f2745.mo2510(this.f2723, c08032);
            this.f2705.f2847 = z;
            for (int i2 = 0; i2 < this.f2729.m3217(); i2++) {
                AbstractC0781 abstractC0781M26232 = m2623(this.f2729.m3216(i2));
                if (!abstractC0781M26232.m2769() && !this.f2731.m3385(abstractC0781M26232)) {
                    int iM2840 = AbstractC0790.m2840(abstractC0781M26232);
                    boolean zM2779 = abstractC0781M26232.m2779(ItemType.CLASS_DATA_ITEM);
                    if (!zM2779) {
                        iM2840 |= 4096;
                    }
                    AbstractC0790.C0793 c0793M2859 = this.f2736.m2859(this.f2705, abstractC0781M26232, iM2840, abstractC0781M26232.m2777());
                    if (zM2779) {
                        m2694(abstractC0781M26232, c0793M2859);
                    } else {
                        this.f2731.m3377(abstractC0781M26232, c0793M2859);
                    }
                }
            }
            m2738();
        } else {
            m2738();
        }
        m2688();
        m2714(false);
        this.f2705.f2845 = 2;
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    static AbstractC0781 m2623(View view) {
        if (view == null) {
            return null;
        }
        return ((C0801) view.getLayoutParams()).f2837;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    static void m2624(View view, Rect rect) {
        C0801 c0801 = (C0801) view.getLayoutParams();
        Rect rect2 = c0801.f2838;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0801).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0801).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0801).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0801).bottomMargin);
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private int m2625(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private String m2626(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private void m2627(long j, AbstractC0781 abstractC0781, AbstractC0781 abstractC07812) {
        int iM3217 = this.f2729.m3217();
        for (int i = 0; i < iM3217; i++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3216(i));
            if (abstractC0781M2623 != abstractC0781 && m2667(abstractC0781M2623) == j) {
                AbstractC0785 abstractC0785 = this.f2743;
                if (abstractC0785 == null || !abstractC0785.m2822()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + abstractC0781M2623 + " \n View Holder 2:" + abstractC0781 + m2731());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + abstractC0781M2623 + " \n View Holder 2:" + abstractC0781 + m2731());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC07812 + " cannot be found but it is necessary for " + abstractC0781 + m2731());
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private boolean m2628() {
        int iM3217 = this.f2729.m3217();
        for (int i = 0; i < iM3217; i++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3216(i));
            if (abstractC0781M2623 != null && !abstractC0781M2623.m2769() && abstractC0781M2623.m2790()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private void m2629() {
        if (C2377.m6367(this) == 0) {
            C2377.m6327(this, 8);
        }
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private void m2630() {
        this.f2729 = new C0830(new C0783());
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private boolean m2631(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || m2733(view2) == null) {
            return false;
        }
        if (view == null || m2733(view) == null) {
            return true;
        }
        this.f2737.set(0, 0, view.getWidth(), view.getHeight());
        this.f2739.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f2737);
        offsetDescendantRectToMyCoords(view2, this.f2739);
        byte b = -1;
        int i3 = this.f2745.m2882() == 1 ? -1 : 1;
        Rect rect = this.f2737;
        int i4 = rect.left;
        Rect rect2 = this.f2739;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            b = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                b = 0;
            }
        }
        if (i == 1) {
            return b < 0 || (b == 0 && i2 * i3 <= 0);
        }
        if (i == 2) {
            return b > 0 || (b == 0 && i2 * i3 >= 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return b < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return b > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i + m2731());
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m2632() {
        this.f2705.m2986(4);
        m2712();
        m2687();
        C0803 c0803 = this.f2705;
        c0803.f2845 = 1;
        if (c0803.f2851) {
            for (int iM3217 = this.f2729.m3217() - 1; iM3217 >= 0; iM3217--) {
                AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3216(iM3217));
                if (!abstractC0781M2623.m2769()) {
                    long jM2667 = m2667(abstractC0781M2623);
                    AbstractC0790.C0793 c0793M2858 = this.f2736.m2858(this.f2705, abstractC0781M2623);
                    AbstractC0781 abstractC0781M3383 = this.f2731.m3383(jM2667);
                    if (abstractC0781M3383 == null || abstractC0781M3383.m2769()) {
                        this.f2731.m3380(abstractC0781M2623, c0793M2858);
                    } else {
                        boolean zM3384 = this.f2731.m3384(abstractC0781M3383);
                        boolean zM33842 = this.f2731.m3384(abstractC0781M2623);
                        if (zM3384 && abstractC0781M3383 == abstractC0781M2623) {
                            this.f2731.m3380(abstractC0781M2623, c0793M2858);
                        } else {
                            AbstractC0790.C0793 c0793M3389 = this.f2731.m3389(abstractC0781M3383);
                            this.f2731.m3380(abstractC0781M2623, c0793M2858);
                            AbstractC0790.C0793 c0793M3388 = this.f2731.m3388(abstractC0781M2623);
                            if (c0793M3389 == null) {
                                m2627(jM2667, abstractC0781M2623, abstractC0781M3383);
                            } else {
                                m2652(abstractC0781M3383, abstractC0781M2623, c0793M3389, c0793M3388, zM3384, zM33842);
                            }
                        }
                    }
                }
            }
            this.f2731.m3390(this.f2720);
        }
        this.f2745.m2930(this.f2723);
        C0803 c08032 = this.f2705;
        c08032.f2843 = c08032.f2846;
        this.f2724 = false;
        this.f2722 = false;
        c08032.f2851 = false;
        c08032.f2852 = false;
        this.f2745.f2820 = false;
        ArrayList<AbstractC0781> arrayList = this.f2723.f2865;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796.f2826) {
            abstractC0796.f2825 = 0;
            abstractC0796.f2826 = false;
            this.f2723.m3027();
        }
        this.f2745.mo2511(this.f2705);
        m2688();
        m2714(false);
        this.f2731.m3382();
        int[] iArr = this.f2713;
        if (m2661(iArr[0], iArr[1])) {
            m2720(0, 0);
        }
        m2637();
        m2642();
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    private void m2633(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2740) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f2740 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.f2756 = x;
            this.f2758 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.f2760 = y;
            this.f2746 = y;
        }
    }

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    private boolean m2634() {
        return this.f2736 != null && this.f2745.mo2515();
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    private void m2635() {
        boolean z;
        if (this.f2724) {
            this.f2727.m3206();
            if (this.f2722) {
                this.f2745.mo2505(this);
            }
        }
        if (m2634()) {
            this.f2727.m3204();
        } else {
            this.f2727.m3197();
        }
        boolean z2 = this.f2708 || this.f2709;
        this.f2705.f2851 = this.f2759 && this.f2736 != null && ((z = this.f2724) || z2 || this.f2745.f2820) && (!z || this.f2743.m2822());
        C0803 c0803 = this.f2705;
        c0803.f2852 = c0803.f2851 && z2 && !this.f2724 && m2634();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m2636(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.m2724()
            android.widget.EdgeEffect r3 = r6.f2730
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            androidx.core.widget.C0539.m1665(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.m2730()
            android.widget.EdgeEffect r3 = r6.f2732
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.C0539.m1665(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.m2728()
            android.widget.EdgeEffect r9 = r6.f2734
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.C0539.m1665(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.m2726()
            android.widget.EdgeEffect r9 = r6.f2738
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.C0539.m1665(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7c
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7c
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7f
        L7c:
            p028.C2377.m6306(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m2636(float, float, float, float):void");
    }

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    private void m2637() {
        View viewFindViewById;
        if (!this.f2701 || this.f2743 == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f2695 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f2729.m3222(focusedChild)) {
                    return;
                }
            } else if (this.f2729.m3217() == 0) {
                requestFocus();
                return;
            }
        }
        View viewM2653 = null;
        AbstractC0781 abstractC0781M2663 = (this.f2705.f2854 == -1 || !this.f2743.m2822()) ? null : m2663(this.f2705.f2854);
        if (abstractC0781M2663 != null && !this.f2729.m3222(abstractC0781M2663.f2779) && abstractC0781M2663.f2779.hasFocusable()) {
            viewM2653 = abstractC0781M2663.f2779;
        } else if (this.f2729.m3217() > 0) {
            viewM2653 = m2653();
        }
        if (viewM2653 != null) {
            int i = this.f2705.f2855;
            if (i != -1 && (viewFindViewById = viewM2653.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                viewM2653 = viewFindViewById;
            }
            viewM2653.requestFocus();
        }
    }

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    private void m2638() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f2730;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f2730.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f2734;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f2734.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2732;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f2732.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2738;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f2738.isFinished();
        }
        if (zIsFinished) {
            C2377.m6306(this);
        }
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private void m2640() {
        m2712();
        m2687();
        this.f2705.m2986(6);
        this.f2727.m3197();
        this.f2705.f2846 = this.f2743.mo2818();
        C0803 c0803 = this.f2705;
        c0803.f2844 = 0;
        c0803.f2848 = false;
        this.f2745.mo2510(this.f2723, c0803);
        C0803 c08032 = this.f2705;
        c08032.f2847 = false;
        this.f2725 = null;
        c08032.f2851 = c08032.f2851 && this.f2736 != null;
        c08032.f2845 = 4;
        m2688();
        m2714(false);
    }

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    private void m2641(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f2737.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0801) {
            C0801 c0801 = (C0801) layoutParams;
            if (!c0801.f2839) {
                Rect rect = c0801.f2838;
                Rect rect2 = this.f2737;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f2737);
            offsetRectIntoDescendantCoords(view, this.f2737);
        }
        this.f2745.m2938(this, view, this.f2737, !this.f2759, view2 == null);
    }

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    private void m2642() {
        C0803 c0803 = this.f2705;
        c0803.f2854 = -1L;
        c0803.f2853 = -1;
        c0803.f2855 = -1;
    }

    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    private void m2643() {
        VelocityTracker velocityTracker = this.f2744;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m2715(0);
        m2638();
    }

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    private void m2644() {
        View focusedChild = (this.f2701 && hasFocus() && this.f2743 != null) ? getFocusedChild() : null;
        AbstractC0781 abstractC0781M2739 = focusedChild != null ? m2739(focusedChild) : null;
        if (abstractC0781M2739 == null) {
            m2642();
            return;
        }
        this.f2705.f2854 = this.f2743.m2822() ? abstractC0781M2739.m2773() : -1L;
        this.f2705.f2853 = this.f2724 ? -1 : abstractC0781M2739.m2787() ? abstractC0781M2739.f2782 : abstractC0781M2739.m2771();
        this.f2705.f2855 = m2625(abstractC0781M2739.f2779);
    }

    /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
    private void m2645(AbstractC0785 abstractC0785, boolean z, boolean z2) {
        AbstractC0785 abstractC07852 = this.f2743;
        if (abstractC07852 != null) {
            abstractC07852.m2835(this.f2721);
            this.f2743.m2828(this);
        }
        if (!z || z2) {
            m2695();
        }
        this.f2727.m3206();
        AbstractC0785 abstractC07853 = this.f2743;
        this.f2743 = abstractC0785;
        if (abstractC0785 != null) {
            abstractC0785.m2833(this.f2721);
            abstractC0785.m2824(this);
        }
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            abstractC0796.m2909(abstractC07853, this.f2743);
        }
        this.f2723.m3047(abstractC07853, this.f2743, z);
        this.f2705.f2847 = true;
    }

    /* JADX INFO: renamed from: ʾʽ, reason: contains not printable characters */
    private void m2647() {
        this.f2702.m2753();
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            abstractC0796.m2950();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m2650(AbstractC0781 abstractC0781) {
        View view = abstractC0781.f2779;
        boolean z = view.getParent() == this;
        this.f2723.m3029(m2669(view));
        if (abstractC0781.m2789()) {
            this.f2729.m3213(view, -1, view.getLayoutParams(), true);
        } else if (z) {
            this.f2729.m3220(view);
        } else {
            this.f2729.m3212(view, true);
        }
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean m2651(MotionEvent motionEvent) {
        InterfaceC0806 interfaceC0806 = this.f2751;
        if (interfaceC0806 == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return m2657(motionEvent);
        }
        interfaceC0806.mo2995(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f2751 = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m2652(AbstractC0781 abstractC0781, AbstractC0781 abstractC07812, AbstractC0790.C0793 c0793, AbstractC0790.C0793 c07932, boolean z, boolean z2) {
        abstractC0781.m2762(false);
        if (z) {
            m2650(abstractC0781);
        }
        if (abstractC0781 != abstractC07812) {
            if (z2) {
                m2650(abstractC07812);
            }
            abstractC0781.f2786 = abstractC07812;
            m2650(abstractC0781);
            this.f2723.m3029(abstractC0781);
            abstractC07812.m2762(false);
            abstractC07812.f2787 = abstractC0781;
        }
        if (this.f2736.mo2842(abstractC0781, abstractC07812, c0793, c07932)) {
            m2692();
        }
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private View m2653() {
        AbstractC0781 abstractC0781M2744;
        C0803 c0803 = this.f2705;
        int i = c0803.f2853;
        if (i == -1) {
            i = 0;
        }
        int iM2987 = c0803.m2987();
        for (int i2 = i; i2 < iM2987; i2++) {
            AbstractC0781 abstractC0781M27442 = m2744(i2);
            if (abstractC0781M27442 == null) {
                break;
            }
            if (abstractC0781M27442.f2779.hasFocusable()) {
                return abstractC0781M27442.f2779;
            }
        }
        int iMin = Math.min(iM2987, i);
        do {
            iMin--;
            if (iMin < 0 || (abstractC0781M2744 = m2744(iMin)) == null) {
                return null;
            }
        } while (!abstractC0781M2744.f2779.hasFocusable());
        return abstractC0781M2744.f2779;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m2654() {
        m2643();
        setScrollState(0);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m2655() {
        int i = this.f2768;
        this.f2768 = 0;
        if (i == 0 || !m2675()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(InternalZipConstants.UFT8_NAMES_FLAG);
        C3995.m8822(accessibilityEventObtain, i);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    static void m2656(AbstractC0781 abstractC0781) {
        WeakReference<RecyclerView> weakReference = abstractC0781.f2780;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC0781.f2779) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC0781.f2780 = null;
        }
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private boolean m2657(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f2749.size();
        for (int i = 0; i < size; i++) {
            InterfaceC0806 interfaceC0806 = this.f2749.get(i);
            if (interfaceC0806.mo2994(this, motionEvent) && action != 3) {
                this.f2751 = interfaceC0806;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private void m2658(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strM2626 = m2626(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strM2626, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC0796.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f2696);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strM2626, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC0796) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strM2626, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strM2626, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strM2626, e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM2626, e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM2626, e7);
            }
        }
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private void m2659(int[] iArr) {
        int iM3217 = this.f2729.m3217();
        if (iM3217 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iM3217; i3++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3216(i3));
            if (!abstractC0781M2623.m2769()) {
                int iM2775 = abstractC0781M2623.m2775();
                if (iM2775 < i) {
                    i = iM2775;
                }
                if (iM2775 > i2) {
                    i2 = iM2775;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    static RecyclerView m2660(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewM2660 = m2660(viewGroup.getChildAt(i));
            if (recyclerViewM2660 != null) {
                return recyclerViewM2660;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private boolean m2661(int i, int i2) {
        m2659(this.f2713);
        int[] iArr = this.f2713;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null || !abstractC0796.m2910(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0801) && this.f2745.mo2526((C0801) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null && abstractC0796.mo2600()) {
            return this.f2745.mo2604(this.f2705);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null && abstractC0796.mo2600()) {
            return this.f2745.mo2527(this.f2705);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null && abstractC0796.mo2600()) {
            return this.f2745.mo2528(this.f2705);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null && abstractC0796.mo2601()) {
            return this.f2745.mo2605(this.f2705);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null && abstractC0796.mo2601()) {
            return this.f2745.mo2529(this.f2705);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null && abstractC0796.mo2601()) {
            return this.f2745.mo2530(this.f2705);
        }
        return 0;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m6627(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m6628(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m6629(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m6632(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.f2747.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            this.f2747.get(i).mo2871(canvas, this, this.f2705);
        }
        EdgeEffect edgeEffect = this.f2730;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f2733 ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f2730;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f2734;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f2733) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f2734;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f2732;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f2733 ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f2732;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f2738;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f2733) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f2738;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.f2736 == null || this.f2747.size() <= 0 || !this.f2736.mo2855()) ? z : true) {
            C2377.m6306(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View viewMo2502;
        boolean z;
        View viewM2917 = this.f2745.m2917(view, i);
        if (viewM2917 != null) {
            return viewM2917;
        }
        boolean z2 = (this.f2743 == null || this.f2745 == null || m2676() || this.f2765) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i == 2 || i == 1)) {
            if (this.f2745.mo2601()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (f2694) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.f2745.mo2600()) {
                int i3 = (this.f2745.m2882() == 1) ^ (i == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i3) == null;
                if (f2694) {
                    i = i3;
                }
                z = z3;
            }
            if (z) {
                m2742();
                if (m2733(view) == null) {
                    return null;
                }
                m2712();
                this.f2745.mo2502(view, i, this.f2723, this.f2705);
                m2714(false);
            }
            viewMo2502 = focusFinder.findNextFocus(this, view, i);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null && z2) {
                m2742();
                if (m2733(view) == null) {
                    return null;
                }
                m2712();
                viewMo2502 = this.f2745.mo2502(view, i, this.f2723, this.f2705);
                m2714(false);
            } else {
                viewMo2502 = viewFindNextFocus;
            }
        }
        if (viewMo2502 == null || viewMo2502.hasFocusable()) {
            return m2631(view, viewMo2502, i) ? viewMo2502 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        m2641(viewMo2502, null);
        return view;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            return abstractC0796.mo2508();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m2731());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            return abstractC0796.mo2501(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m2731());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0785 getAdapter() {
        return this.f2743;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0796 abstractC0796 = this.f2745;
        return abstractC0796 != null ? abstractC0796.m2941() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f2733;
    }

    public C0863 getCompatAccessibilityDelegate() {
        return this.f2712;
    }

    public C0789 getEdgeEffectFactory() {
        return this.f2748;
    }

    public AbstractC0790 getItemAnimator() {
        return this.f2736;
    }

    public int getItemDecorationCount() {
        return this.f2747.size();
    }

    public AbstractC0796 getLayoutManager() {
        return this.f2745;
    }

    public int getMaxFlingVelocity() {
        return this.f2766;
    }

    public int getMinFlingVelocity() {
        return this.f2750;
    }

    long getNanoTime() {
        if (f2693) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC0804 getOnFlingListener() {
        return this.f2764;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f2701;
    }

    public C0808 getRecycledViewPool() {
        return this.f2723.m3030();
    }

    public int getScrollState() {
        return this.f2742;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m6633();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f2753;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f2765;
    }

    @Override // android.view.View, p028.InterfaceC2513
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m6635();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f2728 = r0
            r1 = 1
            r5.f2753 = r1
            boolean r2 = r5.f2759
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r5.f2759 = r1
            androidx.recyclerview.widget.RecyclerView$ـ r1 = r5.f2745
            if (r1 == 0) goto L1e
            r1.m2973(r5)
        L1e:
            r5.f2711 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f2693
            if (r0 == 0) goto L61
            java.lang.ThreadLocal<androidx.recyclerview.widget.ʿ> r0 = androidx.recyclerview.widget.RunnableC0849.f3049
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.ʿ r1 = (androidx.recyclerview.widget.RunnableC0849) r1
            r5.f2703 = r1
            if (r1 != 0) goto L5c
            androidx.recyclerview.widget.ʿ r1 = new androidx.recyclerview.widget.ʿ
            r1.<init>()
            r5.f2703 = r1
            android.view.Display r1 = p028.C2377.m6374(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4e
            if (r1 == 0) goto L4e
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4e
            goto L50
        L4e:
            r1 = 1114636288(0x42700000, float:60.0)
        L50:
            androidx.recyclerview.widget.ʿ r2 = r5.f2703
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f3053 = r3
            r0.set(r2)
        L5c:
            androidx.recyclerview.widget.ʿ r0 = r5.f2703
            r0.m3276(r5)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        RunnableC0849 runnableC0849;
        super.onDetachedFromWindow();
        AbstractC0790 abstractC0790 = this.f2736;
        if (abstractC0790 != null) {
            abstractC0790.mo2850();
        }
        m2716();
        this.f2753 = false;
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            abstractC0796.m2963(this, this.f2723);
        }
        this.f2718.clear();
        removeCallbacks(this.f2719);
        this.f2731.m3386();
        if (!f2693 || (runnableC0849 = this.f2703) == null) {
            return;
        }
        runnableC0849.m3279(this);
        this.f2703 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f2747.size();
        for (int i = 0; i < size; i++) {
            this.f2747.get(i).mo2869(canvas, this, this.f2705);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$ـ r0 = r5.f2745
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f2765
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L79
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$ـ r0 = r5.f2745
            boolean r0 = r0.mo2601()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$ـ r3 = r5.f2745
            boolean r3 = r3.mo2600()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = 0
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$ـ r3 = r5.f2745
            boolean r3 = r3.mo2601()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$ـ r3 = r5.f2745
            boolean r3 = r3.mo2600()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = 0
            goto L64
        L62:
            r0 = 0
            goto L3c
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
        L6c:
            float r2 = r5.f2699
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f2700
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.m2702(r2, r0, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f2765) {
            return false;
        }
        this.f2751 = null;
        if (m2657(motionEvent)) {
            m2654();
            return true;
        }
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null) {
            return false;
        }
        boolean zMo2600 = abstractC0796.mo2600();
        boolean zMo2601 = this.f2745.mo2601();
        if (this.f2744 == null) {
            this.f2744 = VelocityTracker.obtain();
        }
        this.f2744.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f2767) {
                this.f2767 = false;
            }
            this.f2740 = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f2756 = x;
            this.f2758 = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f2760 = y;
            this.f2746 = y;
            if (this.f2742 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m2715(1);
            }
            int[] iArr = this.f2716;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zMo2600;
            if (zMo2601) {
                i = (zMo2600 ? 1 : 0) | 2;
            }
            m2713(i, 0);
        } else if (actionMasked == 1) {
            this.f2744.clear();
            m2715(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f2740);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f2740 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f2742 != 1) {
                int i2 = x2 - this.f2758;
                int i3 = y2 - this.f2746;
                if (!zMo2600 || Math.abs(i2) <= this.f2762) {
                    z = false;
                } else {
                    this.f2756 = x2;
                    z = true;
                }
                if (zMo2601 && Math.abs(i3) > this.f2762) {
                    this.f2760 = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m2654();
        } else if (actionMasked == 5) {
            this.f2740 = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f2756 = x3;
            this.f2758 = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f2760 = y3;
            this.f2746 = y3;
        } else if (actionMasked == 6) {
            m2633(motionEvent);
        }
        return this.f2742 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C4227.m9505("RV OnLayout");
        m2737();
        C4227.m9506();
        this.f2759 = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null) {
            m2743(i, i2);
            return;
        }
        if (abstractC0796.mo2572()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f2745.m2920(this.f2723, this.f2705, i, i2);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.f2743 == null) {
                return;
            }
            if (this.f2705.f2845 == 1) {
                m2622();
            }
            this.f2745.m2943(i, i2);
            this.f2705.f2850 = true;
            m2640();
            this.f2745.m2945(i, i2);
            if (this.f2745.mo2578()) {
                this.f2745.m2943(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f2705.f2850 = true;
                m2640();
                this.f2745.m2945(i, i2);
                return;
            }
            return;
        }
        if (this.f2755) {
            this.f2745.m2920(this.f2723, this.f2705, i, i2);
            return;
        }
        if (this.f2752) {
            m2712();
            m2687();
            m2635();
            m2688();
            C0803 c0803 = this.f2705;
            if (c0803.f2852) {
                c0803.f2848 = true;
            } else {
                this.f2727.m3197();
                this.f2705.f2848 = false;
            }
            this.f2752 = false;
            m2714(false);
        } else if (this.f2705.f2852) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC0785 abstractC0785 = this.f2743;
        if (abstractC0785 != null) {
            this.f2705.f2846 = abstractC0785.mo2818();
        } else {
            this.f2705.f2846 = 0;
        }
        m2712();
        this.f2745.m2920(this.f2723, this.f2705, i, i2);
        m2714(false);
        this.f2705.f2848 = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (m2676()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0813)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0813 c0813 = (C0813) parcelable;
        this.f2725 = c0813;
        super.onRestoreInstanceState(c0813.m8868());
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null || (parcelable2 = this.f2725.f2873) == null) {
            return;
        }
        abstractC0796.mo2575(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0813 c0813 = new C0813(super.onSaveInstanceState());
        C0813 c08132 = this.f2725;
        if (c08132 != null) {
            c0813.m3050(c08132);
        } else {
            AbstractC0796 abstractC0796 = this.f2745;
            if (abstractC0796 != null) {
                c0813.f2873 = abstractC0796.mo2576();
            } else {
                c0813.f2873 = null;
            }
        }
        return c0813;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        m2674();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df A[PHI: r0
  0x00df: PHI (r0v36 int) = (r0v26 int), (r0v40 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        AbstractC0781 abstractC0781M2623 = m2623(view);
        if (abstractC0781M2623 != null) {
            if (abstractC0781M2623.m2789()) {
                abstractC0781M2623.m2765();
            } else if (!abstractC0781M2623.m2769()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC0781M2623 + m2731());
            }
        }
        view.clearAnimation();
        m2746(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f2745.m2922(this, this.f2705, view, view2) && view2 != null) {
            m2641(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.f2745.m2936(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.f2749.size();
        for (int i = 0; i < size; i++) {
            this.f2749.get(i).mo2996(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f2761 != 0 || this.f2765) {
            this.f2763 = true;
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2765) {
            return;
        }
        boolean zMo2600 = abstractC0796.mo2600();
        boolean zMo2601 = this.f2745.mo2601();
        if (zMo2600 || zMo2601) {
            if (!zMo2600) {
                i = 0;
            }
            if (!zMo2601) {
                i2 = 0;
            }
            m2702(i, i2, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m2706(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C0863 c0863) {
        this.f2712 = c0863;
        C2377.m6315(this, c0863);
    }

    public void setAdapter(AbstractC0785 abstractC0785) {
        setLayoutFrozen(false);
        m2645(abstractC0785, false, true);
        m2693(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC0788 interfaceC0788) {
        if (interfaceC0788 == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f2733) {
            m2674();
        }
        this.f2733 = z;
        super.setClipToPadding(z);
        if (this.f2759) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C0789 c0789) {
        C2825.m7553(c0789);
        this.f2748 = c0789;
        m2674();
    }

    public void setHasFixedSize(boolean z) {
        this.f2755 = z;
    }

    public void setItemAnimator(AbstractC0790 abstractC0790) {
        AbstractC0790 abstractC07902 = this.f2736;
        if (abstractC07902 != null) {
            abstractC07902.mo2850();
            this.f2736.m2861(null);
        }
        this.f2736 = abstractC0790;
        if (abstractC0790 != null) {
            abstractC0790.m2861(this.f2710);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.f2723.m3021(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(AbstractC0796 abstractC0796) {
        if (abstractC0796 == this.f2745) {
            return;
        }
        m2716();
        if (this.f2745 != null) {
            AbstractC0790 abstractC0790 = this.f2736;
            if (abstractC0790 != null) {
                abstractC0790.mo2850();
            }
            this.f2745.m2929(this.f2723);
            this.f2745.m2930(this.f2723);
            this.f2723.m3018();
            if (this.f2753) {
                this.f2745.m2963(this, this.f2723);
            }
            this.f2745.m2946(null);
            this.f2745 = null;
        } else {
            this.f2723.m3018();
        }
        this.f2729.m3223();
        this.f2745 = abstractC0796;
        if (abstractC0796 != null) {
            if (abstractC0796.f2814 != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC0796 + " is already attached to a RecyclerView:" + abstractC0796.f2814.m2731());
            }
            abstractC0796.m2946(this);
            if (this.f2753) {
                this.f2745.m2973(this);
            }
        }
        this.f2723.m3027();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m6636(z);
    }

    public void setOnFlingListener(AbstractC0804 abstractC0804) {
        this.f2764 = abstractC0804;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0807 abstractC0807) {
        this.f2706 = abstractC0807;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f2701 = z;
    }

    public void setRecycledViewPool(C0808 c0808) {
        this.f2723.m3017(c0808);
    }

    public void setRecyclerListener(InterfaceC0811 interfaceC0811) {
    }

    void setScrollState(int i) {
        if (i == this.f2742) {
            return;
        }
        this.f2742 = i;
        if (i != 2) {
            m2647();
        }
        m2735(i);
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.f2762 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.f2762 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC0805 abstractC0805) {
        this.f2723.m3023(abstractC0805);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m6637(i);
    }

    @Override // android.view.View, p028.InterfaceC2513
    public void stopNestedScroll() {
        getScrollingChildHelper().m6639();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.f2765) {
            m2734("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f2765 = true;
                this.f2767 = true;
                m2716();
                return;
            }
            this.f2765 = false;
            if (this.f2763 && this.f2745 != null && this.f2743 != null) {
                requestLayout();
            }
            this.f2763 = false;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m2662(int i, int i2) {
        if (i < 0) {
            m2724();
            if (this.f2730.isFinished()) {
                this.f2730.onAbsorb(-i);
            }
        } else if (i > 0) {
            m2730();
            if (this.f2732.isFinished()) {
                this.f2732.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            m2728();
            if (this.f2734.isFinished()) {
                this.f2734.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            m2726();
            if (this.f2738.isFinished()) {
                this.f2738.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        C2377.m6306(this);
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public AbstractC0781 m2663(long j) {
        AbstractC0785 abstractC0785 = this.f2743;
        AbstractC0781 abstractC0781 = null;
        if (abstractC0785 != null && abstractC0785.m2822()) {
            int iM3219 = this.f2729.m3219();
            for (int i = 0; i < iM3219; i++) {
                AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i));
                if (abstractC0781M2623 != null && !abstractC0781M2623.m2787() && abstractC0781M2623.m2773() == j) {
                    if (!this.f2729.m3222(abstractC0781M2623.f2779)) {
                        return abstractC0781M2623;
                    }
                    abstractC0781 = abstractC0781M2623;
                }
            }
        }
        return abstractC0781;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.recyclerview.widget.RecyclerView.AbstractC0781 m2664(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.ʼ r0 = r5.f2729
            int r0 = r0.m3219()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.ʼ r3 = r5.f2729
            android.view.View r3 = r3.m3218(r2)
            androidx.recyclerview.widget.RecyclerView$ʽʽ r3 = m2623(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.m2787()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.f2781
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.m2775()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.ʼ r1 = r5.f2729
            android.view.View r4 = r3.f2779
            boolean r1 = r1.m3222(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m2664(int, boolean):androidx.recyclerview.widget.RecyclerView$ʽʽ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public boolean m2665(int i, int i2) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f2765) {
            return false;
        }
        int iMo2600 = abstractC0796.mo2600();
        boolean zMo2601 = this.f2745.mo2601();
        if (iMo2600 == 0 || Math.abs(i) < this.f2750) {
            i = 0;
        }
        if (!zMo2601 || Math.abs(i2) < this.f2750) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        float f = i;
        float f2 = i2;
        if (!dispatchNestedPreFling(f, f2)) {
            boolean z = iMo2600 != 0 || zMo2601;
            dispatchNestedFling(f, f2, z);
            AbstractC0804 abstractC0804 = this.f2764;
            if (abstractC0804 != null && abstractC0804.mo2993(i, i2)) {
                return true;
            }
            if (z) {
                if (zMo2601) {
                    iMo2600 = (iMo2600 == true ? 1 : 0) | 2;
                }
                m2713(iMo2600, 1);
                int i3 = this.f2766;
                int iMax = Math.max(-i3, Math.min(i, i3));
                int i4 = this.f2766;
                this.f2702.m2750(iMax, Math.max(-i4, Math.min(i2, i4)));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    int m2666(AbstractC0781 abstractC0781) {
        if (abstractC0781.m2779(524) || !abstractC0781.m2784()) {
            return -1;
        }
        return this.f2727.m3195(abstractC0781.f2781);
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    long m2667(AbstractC0781 abstractC0781) {
        return this.f2743.m2822() ? abstractC0781.m2773() : abstractC0781.f2781;
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public int m2668(View view) {
        AbstractC0781 abstractC0781M2623 = m2623(view);
        if (abstractC0781M2623 != null) {
            return abstractC0781M2623.m2775();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public AbstractC0781 m2669(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m2623(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    Rect m2670(View view) {
        C0801 c0801 = (C0801) view.getLayoutParams();
        if (!c0801.f2839) {
            return c0801.f2838;
        }
        if (this.f2705.m2990() && (c0801.m2981() || c0801.m2983())) {
            return c0801.f2838;
        }
        Rect rect = c0801.f2838;
        rect.set(0, 0, 0, 0);
        int size = this.f2747.size();
        for (int i = 0; i < size; i++) {
            this.f2737.set(0, 0, 0, 0);
            this.f2747.get(i).m2867(this.f2737, view, this, this.f2705);
            int i2 = rect.left;
            Rect rect2 = this.f2737;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c0801.f2839 = false;
        return rect;
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public boolean m2671() {
        return !this.f2759 || this.f2724 || this.f2727.m3202();
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    void m2672() {
        this.f2727 = new C0827(new C0784());
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    void m2673(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C0844(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C4368.f11892), resources.getDimensionPixelSize(C4368.f11894), resources.getDimensionPixelOffset(C4368.f11893));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m2731());
        }
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    void m2674() {
        this.f2738 = null;
        this.f2734 = null;
        this.f2732 = null;
        this.f2730 = null;
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    boolean m2675() {
        AccessibilityManager accessibilityManager = this.f2754;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public boolean m2676() {
        return this.f2728 > 0;
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    void m2677(int i) {
        if (this.f2745 == null) {
            return;
        }
        setScrollState(2);
        this.f2745.mo2577(i);
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    void m2678() {
        int iM3219 = this.f2729.m3219();
        for (int i = 0; i < iM3219; i++) {
            ((C0801) this.f2729.m3218(i).getLayoutParams()).f2839 = true;
        }
        this.f2723.m3042();
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    void m2679() {
        int iM3219 = this.f2729.m3219();
        for (int i = 0; i < iM3219; i++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i));
            if (abstractC0781M2623 != null && !abstractC0781M2623.m2769()) {
                abstractC0781M2623.m2757(6);
            }
        }
        m2678();
        this.f2723.m3043();
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public void m2680(int i) {
        int iM3217 = this.f2729.m3217();
        for (int i2 = 0; i2 < iM3217; i2++) {
            this.f2729.m3216(i2).offsetLeftAndRight(i);
        }
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public void m2681(int i) {
        int iM3217 = this.f2729.m3217();
        for (int i2 = 0; i2 < iM3217; i2++) {
            this.f2729.m3216(i2).offsetTopAndBottom(i);
        }
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    void m2682(int i, int i2) {
        int iM3219 = this.f2729.m3219();
        for (int i3 = 0; i3 < iM3219; i3++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i3));
            if (abstractC0781M2623 != null && !abstractC0781M2623.m2769() && abstractC0781M2623.f2781 >= i) {
                abstractC0781M2623.m2781(i2, false);
                this.f2705.f2847 = true;
            }
        }
        this.f2723.m3044(i, i2);
        requestLayout();
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    void m2683(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iM3219 = this.f2729.m3219();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < iM3219; i7++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i7));
            if (abstractC0781M2623 != null && (i6 = abstractC0781M2623.f2781) >= i4 && i6 <= i3) {
                if (i6 == i) {
                    abstractC0781M2623.m2781(i2 - i, false);
                } else {
                    abstractC0781M2623.m2781(i5, false);
                }
                this.f2705.f2847 = true;
            }
        }
        this.f2723.m3045(i, i2);
        requestLayout();
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    void m2684(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iM3219 = this.f2729.m3219();
        for (int i4 = 0; i4 < iM3219; i4++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i4));
            if (abstractC0781M2623 != null && !abstractC0781M2623.m2769()) {
                int i5 = abstractC0781M2623.f2781;
                if (i5 >= i3) {
                    abstractC0781M2623.m2781(-i2, z);
                    this.f2705.f2847 = true;
                } else if (i5 >= i) {
                    abstractC0781M2623.m2770(i - 1, -i2, z);
                    this.f2705.f2847 = true;
                }
            }
        }
        this.f2723.m3046(i, i2, z);
        requestLayout();
    }

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    public void m2685(View view) {
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    public void m2686(View view) {
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    void m2687() {
        this.f2728++;
    }

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    void m2688() {
        m2689(true);
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    void m2689(boolean z) {
        int i = this.f2728 - 1;
        this.f2728 = i;
        if (i < 1) {
            this.f2728 = 0;
            if (z) {
                m2655();
                m2722();
            }
        }
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public void m2690(int i) {
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public void m2691(int i, int i2) {
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    void m2692() {
        if (this.f2711 || !this.f2753) {
            return;
        }
        C2377.m6307(this, this.f2719);
        this.f2711 = true;
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    void m2693(boolean z) {
        this.f2722 = z | this.f2722;
        this.f2724 = true;
        m2679();
    }

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    void m2694(AbstractC0781 abstractC0781, AbstractC0790.C0793 c0793) {
        abstractC0781.m2764(0, ItemType.CLASS_DATA_ITEM);
        if (this.f2705.f2849 && abstractC0781.m2790() && !abstractC0781.m2787() && !abstractC0781.m2769()) {
            this.f2731.m3379(m2667(abstractC0781), abstractC0781);
        }
        this.f2731.m3381(abstractC0781, c0793);
    }

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    void m2695() {
        AbstractC0790 abstractC0790 = this.f2736;
        if (abstractC0790 != null) {
            abstractC0790.mo2850();
        }
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            abstractC0796.m2929(this.f2723);
            this.f2745.m2930(this.f2723);
        }
        this.f2723.m3018();
    }

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    boolean m2696(View view) {
        m2712();
        boolean zM3226 = this.f2729.m3226(view);
        if (zM3226) {
            AbstractC0781 abstractC0781M2623 = m2623(view);
            this.f2723.m3029(abstractC0781M2623);
            this.f2723.m3016(abstractC0781M2623);
        }
        m2714(!zM3226);
        return zM3226;
    }

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    public void m2697(AbstractC0795 abstractC0795) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            abstractC0796.mo2599("Cannot remove item decoration during a scroll  or layout");
        }
        this.f2747.remove(abstractC0795);
        if (this.f2747.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m2678();
        requestLayout();
    }

    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    public void m2698(InterfaceC0806 interfaceC0806) {
        this.f2749.remove(interfaceC0806);
        if (this.f2751 == interfaceC0806) {
            this.f2751 = null;
        }
    }

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    public void m2699(AbstractC0807 abstractC0807) {
        List<AbstractC0807> list = this.f2707;
        if (list != null) {
            list.remove(abstractC0807);
        }
    }

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    void m2700() {
        AbstractC0781 abstractC0781;
        int iM3217 = this.f2729.m3217();
        for (int i = 0; i < iM3217; i++) {
            View viewM3216 = this.f2729.m3216(i);
            AbstractC0781 abstractC0781M2669 = m2669(viewM3216);
            if (abstractC0781M2669 != null && (abstractC0781 = abstractC0781M2669.f2787) != null) {
                View view = abstractC0781.f2779;
                int left = viewM3216.getLeft();
                int top = viewM3216.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    void m2701() {
        int iM3219 = this.f2729.m3219();
        for (int i = 0; i < iM3219; i++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i));
            if (!abstractC0781M2623.m2769()) {
                abstractC0781M2623.m2758();
            }
        }
    }

    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    boolean m2702(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        m2742();
        if (this.f2743 != null) {
            int[] iArr = this.f2717;
            iArr[0] = 0;
            iArr[1] = 0;
            m2703(i, i2, iArr);
            int[] iArr2 = this.f2717;
            int i7 = iArr2[0];
            int i8 = iArr2[1];
            i3 = i8;
            i4 = i7;
            i5 = i - i7;
            i6 = i2 - i8;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.f2747.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f2717;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m2717(i4, i3, i5, i6, this.f2715, 0, iArr3);
        int[] iArr4 = this.f2717;
        int i9 = iArr4[0];
        int i10 = i5 - i9;
        int i11 = iArr4[1];
        int i12 = i6 - i11;
        boolean z = (i9 == 0 && i11 == 0) ? false : true;
        int i13 = this.f2756;
        int[] iArr5 = this.f2715;
        int i14 = iArr5[0];
        this.f2756 = i13 - i14;
        int i15 = this.f2760;
        int i16 = iArr5[1];
        this.f2760 = i15 - i16;
        int[] iArr6 = this.f2716;
        iArr6[0] = iArr6[0] + i14;
        iArr6[1] = iArr6[1] + i16;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C2511.m6621(motionEvent, ItemType.STRING_DATA_ITEM)) {
                m2636(motionEvent.getX(), i10, motionEvent.getY(), i12);
            }
            m2740(i, i2);
        }
        if (i4 != 0 || i3 != 0) {
            m2720(i4, i3);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i4 == 0 && i3 == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    void m2703(int i, int i2, int[] iArr) {
        m2712();
        m2687();
        C4227.m9505("RV Scroll");
        m2741(this.f2705);
        int iMo2512 = i != 0 ? this.f2745.mo2512(i, this.f2723, this.f2705) : 0;
        int iMo2513 = i2 != 0 ? this.f2745.mo2513(i2, this.f2723, this.f2705) : 0;
        C4227.m9506();
        m2700();
        m2688();
        m2714(false);
        if (iArr != null) {
            iArr[0] = iMo2512;
            iArr[1] = iMo2513;
        }
    }

    /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
    public void m2704(int i) {
        if (this.f2765) {
            return;
        }
        m2716();
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC0796.mo2577(i);
            awakenScrollBars();
        }
    }

    /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
    boolean m2705(AbstractC0781 abstractC0781, int i) {
        if (!m2676()) {
            C2377.m6326(abstractC0781.f2779, i);
            return true;
        }
        abstractC0781.f2795 = i;
        this.f2718.add(abstractC0781);
        return false;
    }

    /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
    boolean m2706(AccessibilityEvent accessibilityEvent) {
        if (!m2676()) {
            return false;
        }
        int iM8821 = accessibilityEvent != null ? C3995.m8821(accessibilityEvent) : 0;
        this.f2768 |= iM8821 != 0 ? iM8821 : 0;
        return true;
    }

    /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
    public void m2707(int i, int i2) {
        m2708(i, i2, null);
    }

    /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
    public void m2708(int i, int i2, Interpolator interpolator) {
        m2709(i, i2, interpolator, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
    public void m2709(int i, int i2, Interpolator interpolator, int i3) {
        m2710(i, i2, interpolator, i3, false);
    }

    /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
    void m2710(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2765) {
            return;
        }
        if (!abstractC0796.mo2600()) {
            i = 0;
        }
        if (!this.f2745.mo2601()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            m2713(i4, 1);
        }
        this.f2702.m2752(i, i2, i3, interpolator);
    }

    /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
    public void m2711(int i) {
        if (this.f2765) {
            return;
        }
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC0796.mo2579(this, this.f2705, i);
        }
    }

    /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
    void m2712() {
        int i = this.f2761 + 1;
        this.f2761 = i;
        if (i != 1 || this.f2765) {
            return;
        }
        this.f2763 = false;
    }

    /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
    public boolean m2713(int i, int i2) {
        return getScrollingChildHelper().m6638(i, i2);
    }

    /* JADX INFO: renamed from: ʽﾞ, reason: contains not printable characters */
    void m2714(boolean z) {
        if (this.f2761 < 1) {
            this.f2761 = 1;
        }
        if (!z && !this.f2765) {
            this.f2763 = false;
        }
        if (this.f2761 == 1) {
            if (z && this.f2763 && !this.f2765 && this.f2745 != null && this.f2743 != null) {
                m2737();
            }
            if (!this.f2765) {
                this.f2763 = false;
            }
        }
        this.f2761--;
    }

    /* JADX INFO: renamed from: ʾʻ, reason: contains not printable characters */
    public void m2715(int i) {
        getScrollingChildHelper().m6640(i);
    }

    /* JADX INFO: renamed from: ʾʼ, reason: contains not printable characters */
    public void m2716() {
        setScrollState(0);
        m2647();
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public final void m2717(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().m6631(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* JADX INFO: renamed from: ʾʿ, reason: contains not printable characters */
    void m2718(int i, int i2, Object obj) {
        int i3;
        int iM3219 = this.f2729.m3219();
        int i4 = i + i2;
        for (int i5 = 0; i5 < iM3219; i5++) {
            View viewM3218 = this.f2729.m3218(i5);
            AbstractC0781 abstractC0781M2623 = m2623(viewM3218);
            if (abstractC0781M2623 != null && !abstractC0781M2623.m2769() && (i3 = abstractC0781M2623.f2781) >= i && i3 < i4) {
                abstractC0781M2623.m2757(2);
                abstractC0781M2623.m2755(obj);
                ((C0801) viewM3218.getLayoutParams()).f2839 = true;
            }
        }
        this.f2723.m3031(i, i2);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public boolean m2719(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m6630(i, i2, iArr, iArr2, i3);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    void m2720(int i, int i2) {
        this.f2726++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        m2691(i, i2);
        AbstractC0807 abstractC0807 = this.f2706;
        if (abstractC0807 != null) {
            abstractC0807.mo2998(this, i, i2);
        }
        List<AbstractC0807> list = this.f2707;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2707.get(size).mo2998(this, i, i2);
            }
        }
        this.f2726--;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m2721(AbstractC0795 abstractC0795) {
        m2723(abstractC0795, -1);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    void m2722() {
        int i;
        for (int size = this.f2718.size() - 1; size >= 0; size--) {
            AbstractC0781 abstractC0781 = this.f2718.get(size);
            if (abstractC0781.f2779.getParent() == this && !abstractC0781.m2769() && (i = abstractC0781.f2795) != -1) {
                C2377.m6326(abstractC0781.f2779, i);
                abstractC0781.f2795 = -1;
            }
        }
        this.f2718.clear();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m2723(AbstractC0795 abstractC0795, int i) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            abstractC0796.mo2599("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f2747.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.f2747.add(abstractC0795);
        } else {
            this.f2747.add(i, abstractC0795);
        }
        m2678();
        requestLayout();
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    void m2724() {
        if (this.f2730 != null) {
            return;
        }
        EdgeEffect edgeEffectM2839 = this.f2748.m2839(this, 0);
        this.f2730 = edgeEffectM2839;
        if (this.f2733) {
            edgeEffectM2839.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM2839.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m2725(InterfaceC0806 interfaceC0806) {
        this.f2749.add(interfaceC0806);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    void m2726() {
        if (this.f2738 != null) {
            return;
        }
        EdgeEffect edgeEffectM2839 = this.f2748.m2839(this, 3);
        this.f2738 = edgeEffectM2839;
        if (this.f2733) {
            edgeEffectM2839.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM2839.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m2727(AbstractC0807 abstractC0807) {
        if (this.f2707 == null) {
            this.f2707 = new ArrayList();
        }
        this.f2707.add(abstractC0807);
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    void m2728() {
        if (this.f2734 != null) {
            return;
        }
        EdgeEffect edgeEffectM2839 = this.f2748.m2839(this, 1);
        this.f2734 = edgeEffectM2839;
        if (this.f2733) {
            edgeEffectM2839.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM2839.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    void m2729(AbstractC0781 abstractC0781, AbstractC0790.C0793 c0793, AbstractC0790.C0793 c07932) {
        abstractC0781.m2762(false);
        if (this.f2736.mo2841(abstractC0781, c0793, c07932)) {
            m2692();
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    void m2730() {
        if (this.f2732 != null) {
            return;
        }
        EdgeEffect edgeEffectM2839 = this.f2748.m2839(this, 2);
        this.f2732 = edgeEffectM2839;
        if (this.f2733) {
            edgeEffectM2839.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM2839.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    String m2731() {
        return " " + super.toString() + ", adapter:" + this.f2743 + ", layout:" + this.f2745 + ", context:" + getContext();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    void m2732(AbstractC0781 abstractC0781, AbstractC0790.C0793 c0793, AbstractC0790.C0793 c07932) {
        m2650(abstractC0781);
        abstractC0781.m2762(false);
        if (this.f2736.mo2843(abstractC0781, c0793, c07932)) {
            m2692();
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public View m2733(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m2734(String str) {
        if (m2676()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m2731());
        }
        if (this.f2726 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m2731()));
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    void m2735(int i) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            abstractC0796.mo2923(i);
        }
        m2690(i);
        AbstractC0807 abstractC0807 = this.f2706;
        if (abstractC0807 != null) {
            abstractC0807.mo2997(this, i);
        }
        List<AbstractC0807> list = this.f2707;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2707.get(size).mo2997(this, i);
            }
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean m2736(AbstractC0781 abstractC0781) {
        AbstractC0790 abstractC0790 = this.f2736;
        return abstractC0790 == null || abstractC0790.mo2846(abstractC0781, abstractC0781.m2777());
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    void m2737() {
        if (this.f2743 == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f2745 == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        C0803 c0803 = this.f2705;
        c0803.f2850 = false;
        if (c0803.f2845 == 1) {
            m2622();
            this.f2745.m2942(this);
            m2640();
        } else if (!this.f2727.m3203() && this.f2745.m2895() == getWidth() && this.f2745.m2962() == getHeight()) {
            this.f2745.m2942(this);
        } else {
            this.f2745.m2942(this);
            m2640();
        }
        m2632();
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m2738() {
        int iM3219 = this.f2729.m3219();
        for (int i = 0; i < iM3219; i++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i));
            if (!abstractC0781M2623.m2769()) {
                abstractC0781M2623.m2759();
            }
        }
        this.f2723.m3020();
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public AbstractC0781 m2739(View view) {
        View viewM2733 = m2733(view);
        if (viewM2733 == null) {
            return null;
        }
        return m2669(viewM2733);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m2740(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f2730;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.f2730.onRelease();
            zIsFinished = this.f2730.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f2732;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f2732.onRelease();
            zIsFinished |= this.f2732.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2734;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f2734.onRelease();
            zIsFinished |= this.f2734.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2738;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f2738.onRelease();
            zIsFinished |= this.f2738.isFinished();
        }
        if (zIsFinished) {
            C2377.m6306(this);
        }
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    final void m2741(C0803 c0803) {
        if (getScrollState() != 2) {
            c0803.f2856 = 0;
            c0803.f2857 = 0;
        } else {
            OverScroller overScroller = this.f2702.f2772;
            c0803.f2856 = overScroller.getFinalX() - overScroller.getCurrX();
            c0803.f2857 = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m2742() {
        if (!this.f2759 || this.f2724) {
            C4227.m9505("RV FullInvalidate");
            m2737();
            C4227.m9506();
            return;
        }
        if (this.f2727.m3202()) {
            if (!this.f2727.m3201(4) || this.f2727.m3201(11)) {
                if (this.f2727.m3202()) {
                    C4227.m9505("RV FullInvalidate");
                    m2737();
                    C4227.m9506();
                    return;
                }
                return;
            }
            C4227.m9505("RV PartialInvalidate");
            m2712();
            m2687();
            this.f2727.m3204();
            if (!this.f2763) {
                if (m2628()) {
                    m2737();
                } else {
                    this.f2727.m3196();
                }
            }
            m2714(true);
            m2688();
            C4227.m9506();
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    void m2743(int i, int i2) {
        setMeasuredDimension(AbstractC0796.m2879(i, getPaddingLeft() + getPaddingRight(), C2377.m6324(this)), AbstractC0796.m2879(i2, getPaddingTop() + getPaddingBottom(), C2377.m6337(this)));
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public AbstractC0781 m2744(int i) {
        AbstractC0781 abstractC0781 = null;
        if (this.f2724) {
            return null;
        }
        int iM3219 = this.f2729.m3219();
        for (int i2 = 0; i2 < iM3219; i2++) {
            AbstractC0781 abstractC0781M2623 = m2623(this.f2729.m3218(i2));
            if (abstractC0781M2623 != null && !abstractC0781M2623.m2787() && m2666(abstractC0781M2623) == i) {
                if (!this.f2729.m3222(abstractC0781M2623.f2779)) {
                    return abstractC0781M2623;
                }
                abstractC0781 = abstractC0781M2623;
            }
        }
        return abstractC0781;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m2745(View view) {
        AbstractC0781 abstractC0781M2623 = m2623(view);
        m2685(view);
        AbstractC0785 abstractC0785 = this.f2743;
        if (abstractC0785 != null && abstractC0781M2623 != null) {
            abstractC0785.m2830(abstractC0781M2623);
        }
        List<InterfaceC0802> list = this.f2698;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2698.get(size).m2984(view);
            }
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m2746(View view) {
        AbstractC0781 abstractC0781M2623 = m2623(view);
        m2686(view);
        AbstractC0785 abstractC0785 = this.f2743;
        if (abstractC0785 != null && abstractC0781M2623 != null) {
            abstractC0785.m2831(abstractC0781M2623);
        }
        List<InterfaceC0802> list = this.f2698;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2698.get(size).m2985(view);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2721 = new C0812();
        this.f2723 = new C0810();
        this.f2731 = new C0872();
        this.f2735 = new RunnableC0777();
        this.f2737 = new Rect();
        this.f2739 = new Rect();
        this.f2741 = new RectF();
        this.f2747 = new ArrayList<>();
        this.f2749 = new ArrayList<>();
        this.f2761 = 0;
        this.f2724 = false;
        this.f2722 = false;
        this.f2728 = 0;
        this.f2726 = 0;
        this.f2748 = new C0789();
        this.f2736 = new C0833();
        this.f2742 = 0;
        this.f2740 = -1;
        this.f2699 = Float.MIN_VALUE;
        this.f2700 = Float.MIN_VALUE;
        boolean z = true;
        this.f2701 = true;
        this.f2702 = new RunnableC0778();
        this.f2704 = f2693 ? new RunnableC0849.C0851() : null;
        this.f2705 = new C0803();
        this.f2708 = false;
        this.f2709 = false;
        this.f2710 = new C0794();
        this.f2711 = false;
        this.f2713 = new int[2];
        this.f2715 = new int[2];
        this.f2716 = new int[2];
        this.f2717 = new int[2];
        this.f2718 = new ArrayList();
        this.f2719 = new RunnableC0779();
        this.f2720 = new C0782();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2762 = viewConfiguration.getScaledTouchSlop();
        this.f2699 = C2403.m6431(viewConfiguration, context);
        this.f2700 = C2403.m6433(viewConfiguration, context);
        this.f2750 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2766 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f2736.m2861(this.f2710);
        m2672();
        m2630();
        m2629();
        if (C2377.m6365(this) == 0) {
            C2377.m6326(this, 1);
        }
        this.f2754 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0863(this));
        int[] iArr = C4369.f11900;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(C4369.f11909);
        if (typedArrayObtainStyledAttributes.getInt(C4369.f11903, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f2733 = typedArrayObtainStyledAttributes.getBoolean(C4369.f11902, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(C4369.f11904, false);
        this.f2757 = z2;
        if (z2) {
            m2673((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C4369.f11907), typedArrayObtainStyledAttributes.getDrawable(C4369.f11908), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C4369.f11905), typedArrayObtainStyledAttributes.getDrawable(C4369.f11906));
        }
        typedArrayObtainStyledAttributes.recycle();
        m2658(context, string, attributeSet, i, 0);
        if (i2 >= 21) {
            int[] iArr2 = f2689;
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
            if (i2 >= 29) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
            }
            z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
            typedArrayObtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ٴ, reason: contains not printable characters */
    public static class C0801 extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        AbstractC0781 f2837;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Rect f2838;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f2839;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f2840;

        public C0801(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2838 = new Rect();
            this.f2839 = true;
            this.f2840 = false;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int m2980() {
            return this.f2837.m2775();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean m2981() {
            return this.f2837.m2790();
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public boolean m2982() {
            return this.f2837.m2787();
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public boolean m2983() {
            return this.f2837.m2785();
        }

        public C0801(int i, int i2) {
            super(i, i2);
            this.f2838 = new Rect();
            this.f2839 = true;
            this.f2840 = false;
        }

        public C0801(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2838 = new Rect();
            this.f2839 = true;
            this.f2840 = false;
        }

        public C0801(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2838 = new Rect();
            this.f2839 = true;
            this.f2840 = false;
        }

        public C0801(C0801 c0801) {
            super((ViewGroup.LayoutParams) c0801);
            this.f2838 = new Rect();
            this.f2839 = true;
            this.f2840 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ﾞ, reason: contains not printable characters */
    public static class C0813 extends AbstractC4043 {
        public static final Parcelable.Creator<C0813> CREATOR = new C0814();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        Parcelable f2873;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$ﾞ$ʻ, reason: contains not printable characters */
        static class C0814 implements Parcelable.ClassLoaderCreator<C0813> {
            C0814() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0813 createFromParcel(Parcel parcel) {
                return new C0813(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0813 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0813(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0813[] newArray(int i) {
                return new C0813[i];
            }
        }

        C0813(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2873 = parcel.readParcelable(classLoader == null ? AbstractC0796.class.getClassLoader() : classLoader);
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f2873, 0);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m3050(C0813 c0813) {
            this.f2873 = c0813.f2873;
        }

        C0813(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0796 abstractC0796 = this.f2745;
        if (abstractC0796 != null) {
            return abstractC0796.mo2517(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m2731());
    }
}
