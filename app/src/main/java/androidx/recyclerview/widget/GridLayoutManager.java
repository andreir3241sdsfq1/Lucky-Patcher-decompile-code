package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p102.C3968;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    boolean f2633;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    int[] f2634;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    int f2635;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    final SparseIntArray f2636;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    View[] f2637;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    AbstractC0771 f2638;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    final SparseIntArray f2639;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    final Rect f2640;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private boolean f2641;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$ʻ, reason: contains not printable characters */
    public static final class C0769 extends AbstractC0771 {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0771
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int mo2531(int i, int i2) {
            return i % i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0771
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int mo2532(int i) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$ʽ, reason: contains not printable characters */
    public static abstract class AbstractC0771 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final SparseIntArray f2644 = new SparseIntArray();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final SparseIntArray f2645 = new SparseIntArray();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f2646 = false;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean f2647 = false;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static int m2535(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int m2536(int i, int i2) {
            if (!this.f2647) {
                return m2538(i, i2);
            }
            int i3 = this.f2645.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iM2538 = m2538(i, i2);
            this.f2645.put(i, iM2538);
            return iM2538;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int m2537(int i, int i2) {
            if (!this.f2646) {
                return mo2531(i, i2);
            }
            int i3 = this.f2644.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iMo2531 = mo2531(i, i2);
            this.f2644.put(i, iMo2531);
            return iMo2531;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m2538(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f2647
                r1 = 0
                if (r0 == 0) goto L25
                android.util.SparseIntArray r0 = r6.f2645
                int r0 = m2535(r0, r7)
                r2 = -1
                if (r0 == r2) goto L25
                android.util.SparseIntArray r2 = r6.f2645
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.m2537(r0, r8)
                int r0 = r6.mo2532(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L28
                int r2 = r2 + 1
            L23:
                r4 = 0
                goto L28
            L25:
                r2 = 0
                r3 = 0
                goto L23
            L28:
                int r0 = r6.mo2532(r7)
            L2c:
                if (r3 >= r7) goto L41
                int r5 = r6.mo2532(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L39
                int r2 = r2 + 1
                r4 = 0
                goto L3e
            L39:
                if (r4 <= r8) goto L3e
                int r2 = r2 + 1
                r4 = r5
            L3e:
                int r3 = r3 + 1
                goto L2c
            L41:
                int r4 = r4 + r0
                if (r4 <= r8) goto L46
                int r2 = r2 + 1
            L46:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.AbstractC0771.m2538(int, int):int");
        }

        /* JADX INFO: renamed from: ʿ */
        public abstract int mo2531(int i, int i2);

        /* JADX INFO: renamed from: ˆ */
        public abstract int mo2532(int i);

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void m2539() {
            this.f2645.clear();
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void m2540() {
            this.f2644.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f2633 = false;
        this.f2635 = -1;
        this.f2636 = new SparseIntArray();
        this.f2639 = new SparseIntArray();
        this.f2638 = new C0769();
        this.f2640 = new Rect();
        m2524(RecyclerView.AbstractC0796.m2872(context, attributeSet, i, i2).f2834);
    }

    /* JADX INFO: renamed from: ˈʼ, reason: contains not printable characters */
    private void m2484(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i3 = i;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.f2637[i2];
            C0770 c0770 = (C0770) view.getLayoutParams();
            int iM2495 = m2495(c0810, c0803, m2890(view));
            c0770.f2643 = iM2495;
            c0770.f2642 = i5;
            i5 += iM2495;
            i2 += i4;
        }
    }

    /* JADX INFO: renamed from: ˈʽ, reason: contains not printable characters */
    private void m2485() {
        int iM2954 = m2954();
        for (int i = 0; i < iM2954; i++) {
            C0770 c0770 = (C0770) m2952(i).getLayoutParams();
            int iM2980 = c0770.m2980();
            this.f2636.put(iM2980, c0770.m2534());
            this.f2639.put(iM2980, c0770.m2533());
        }
    }

    /* JADX INFO: renamed from: ˈʾ, reason: contains not printable characters */
    private void m2486(int i) {
        this.f2634 = m2487(this.f2634, this.f2635, i);
    }

    /* JADX INFO: renamed from: ˈʿ, reason: contains not printable characters */
    static int[] m2487(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: ˈˆ, reason: contains not printable characters */
    private void m2488() {
        this.f2636.clear();
        this.f2639.clear();
    }

    /* JADX INFO: renamed from: ˈˉ, reason: contains not printable characters */
    private int m2489(RecyclerView.C0803 c0803) {
        if (m2954() != 0 && c0803.m2987() != 0) {
            m2583();
            boolean zM2594 = m2594();
            View viewM2586 = m2586(!zM2594, true);
            View viewM2585 = m2585(!zM2594, true);
            if (viewM2586 != null && viewM2585 != null) {
                int iM2536 = this.f2638.m2536(m2890(viewM2586), this.f2635);
                int iM25362 = this.f2638.m2536(m2890(viewM2585), this.f2635);
                int iMax = this.f2661 ? Math.max(0, ((this.f2638.m2536(c0803.m2987() - 1, this.f2635) + 1) - Math.max(iM2536, iM25362)) - 1) : Math.max(0, Math.min(iM2536, iM25362));
                if (zM2594) {
                    return Math.round((iMax * (Math.abs(this.f2658.mo3308(viewM2585) - this.f2658.mo3311(viewM2586)) / ((this.f2638.m2536(m2890(viewM2585), this.f2635) - this.f2638.m2536(m2890(viewM2586), this.f2635)) + 1))) + (this.f2658.mo3317() - this.f2658.mo3311(viewM2586)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˈˊ, reason: contains not printable characters */
    private int m2490(RecyclerView.C0803 c0803) {
        if (m2954() != 0 && c0803.m2987() != 0) {
            m2583();
            View viewM2586 = m2586(!m2594(), true);
            View viewM2585 = m2585(!m2594(), true);
            if (viewM2586 != null && viewM2585 != null) {
                if (!m2594()) {
                    return this.f2638.m2536(c0803.m2987() - 1, this.f2635) + 1;
                }
                int iMo3308 = this.f2658.mo3308(viewM2585) - this.f2658.mo3311(viewM2586);
                int iM2536 = this.f2638.m2536(m2890(viewM2586), this.f2635);
                return (int) ((iMo3308 / ((this.f2638.m2536(m2890(viewM2585), this.f2635) - iM2536) + 1)) * (this.f2638.m2536(c0803.m2987() - 1, this.f2635) + 1));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˈˋ, reason: contains not printable characters */
    private void m2491(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, LinearLayoutManager.C0772 c0772, int i) {
        boolean z = i == 1;
        int iM2494 = m2494(c0810, c0803, c0772.f2665);
        if (z) {
            while (iM2494 > 0) {
                int i2 = c0772.f2665;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                c0772.f2665 = i3;
                iM2494 = m2494(c0810, c0803, i3);
            }
            return;
        }
        int iM2987 = c0803.m2987() - 1;
        int i4 = c0772.f2665;
        while (i4 < iM2987) {
            int i5 = i4 + 1;
            int iM24942 = m2494(c0810, c0803, i5);
            if (iM24942 <= iM2494) {
                break;
            }
            i4 = i5;
            iM2494 = iM24942;
        }
        c0772.f2665 = i4;
    }

    /* JADX INFO: renamed from: ˈˎ, reason: contains not printable characters */
    private void m2492() {
        View[] viewArr = this.f2637;
        if (viewArr == null || viewArr.length != this.f2635) {
            this.f2637 = new View[this.f2635];
        }
    }

    /* JADX INFO: renamed from: ˈי, reason: contains not printable characters */
    private int m2493(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, int i) {
        if (!c0803.m2990()) {
            return this.f2638.m2536(i, this.f2635);
        }
        int iM3024 = c0810.m3024(i);
        if (iM3024 != -1) {
            return this.f2638.m2536(iM3024, this.f2635);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* JADX INFO: renamed from: ˈـ, reason: contains not printable characters */
    private int m2494(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, int i) {
        if (!c0803.m2990()) {
            return this.f2638.m2537(i, this.f2635);
        }
        int i2 = this.f2639.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iM3024 = c0810.m3024(i);
        if (iM3024 != -1) {
            return this.f2638.m2537(iM3024, this.f2635);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* JADX INFO: renamed from: ˈٴ, reason: contains not printable characters */
    private int m2495(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, int i) {
        if (!c0803.m2990()) {
            return this.f2638.mo2532(i);
        }
        int i2 = this.f2636.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iM3024 = c0810.m3024(i);
        if (iM3024 != -1) {
            return this.f2638.mo2532(iM3024);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    /* JADX INFO: renamed from: ˈᐧ, reason: contains not printable characters */
    private void m2496(float f, int i) {
        m2486(Math.max(Math.round(f * this.f2635), i));
    }

    /* JADX INFO: renamed from: ˈᴵ, reason: contains not printable characters */
    private void m2497(View view, int i, boolean z) {
        int iM2877;
        int iM28772;
        C0770 c0770 = (C0770) view.getLayoutParams();
        Rect rect = c0770.f2838;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0770).topMargin + ((ViewGroup.MarginLayoutParams) c0770).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0770).leftMargin + ((ViewGroup.MarginLayoutParams) c0770).rightMargin;
        int iM2522 = m2522(c0770.f2642, c0770.f2643);
        if (this.f2656 == 1) {
            iM28772 = RecyclerView.AbstractC0796.m2877(iM2522, i, i3, ((ViewGroup.MarginLayoutParams) c0770).width, false);
            iM2877 = RecyclerView.AbstractC0796.m2877(this.f2658.mo3318(), m2972(), i2, ((ViewGroup.MarginLayoutParams) c0770).height, true);
        } else {
            int iM28773 = RecyclerView.AbstractC0796.m2877(iM2522, i, i2, ((ViewGroup.MarginLayoutParams) c0770).height, false);
            int iM28774 = RecyclerView.AbstractC0796.m2877(this.f2658.mo3318(), m2896(), i3, ((ViewGroup.MarginLayoutParams) c0770).width, true);
            iM2877 = iM28773;
            iM28772 = iM28774;
        }
        m2498(view, iM28772, iM2877, z);
    }

    /* JADX INFO: renamed from: ˈᵎ, reason: contains not printable characters */
    private void m2498(View view, int i, int i2, boolean z) {
        RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
        if (z ? m2948(view, i, i2, c0801) : m2947(view, i, i2, c0801)) {
            view.measure(i, i2);
        }
    }

    /* JADX INFO: renamed from: ˈᵢ, reason: contains not printable characters */
    private void m2499() {
        int iM2962;
        int iM2889;
        if (m2592() == 1) {
            iM2962 = m2895() - m2888();
            iM2889 = m2887();
        } else {
            iM2962 = m2962() - m2886();
            iM2889 = m2889();
        }
        m2486(iM2962 - iM2889);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public int mo2500(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        if (this.f2656 == 0) {
            return this.f2635;
        }
        if (c0803.m2987() < 1) {
            return 0;
        }
        return m2493(c0810, c0803, c0803.m2987() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public RecyclerView.C0801 mo2501(Context context, AttributeSet attributeSet) {
        return new C0770(context, attributeSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View mo2502(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.C0810 r26, androidx.recyclerview.widget.RecyclerView.C0803 r27) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo2502(android.view.View, int, androidx.recyclerview.widget.RecyclerView$ⁱ, androidx.recyclerview.widget.RecyclerView$ᐧᐧ):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    public void mo2503(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, View view, C3968 c3968) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0770)) {
            super.m2916(view, c3968);
            return;
        }
        C0770 c0770 = (C0770) layoutParams;
        int iM2493 = m2493(c0810, c0803, c0770.m2980());
        if (this.f2656 == 0) {
            c3968.m8737(C3968.C3971.m8801(c0770.m2533(), c0770.m2534(), iM2493, 1, false, false));
        } else {
            c3968.m8737(C3968.C3971.m8801(iM2493, 1, c0770.m2533(), c0770.m2534(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    public void mo2504(RecyclerView recyclerView, int i, int i2) {
        this.f2638.m2540();
        this.f2638.m2539();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    public void mo2505(RecyclerView recyclerView) {
        this.f2638.m2540();
        this.f2638.m2539();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    public void mo2506(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f2638.m2540();
        this.f2638.m2539();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    public void mo2507(RecyclerView recyclerView, int i, int i2) {
        this.f2638.m2540();
        this.f2638.m2539();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public RecyclerView.C0801 mo2508() {
        return this.f2656 == 0 ? new C0770(-2, -1) : new C0770(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    public void mo2509(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f2638.m2540();
        this.f2638.m2539();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    public void mo2510(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        if (c0803.m2990()) {
            m2485();
        }
        super.mo2510(c0810, c0803);
        m2488();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    public void mo2511(RecyclerView.C0803 c0803) {
        super.mo2511(c0803);
        this.f2633 = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˆ, reason: contains not printable characters */
    public int mo2512(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        m2499();
        m2492();
        return super.mo2512(i, c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˉ, reason: contains not printable characters */
    public int mo2513(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        m2499();
        m2492();
        return super.mo2513(i, c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˏ, reason: contains not printable characters */
    public void mo2514(Rect rect, int i, int i2) {
        int iM2879;
        int iM28792;
        if (this.f2634 == null) {
            super.mo2514(rect, i, i2);
        }
        int iM2887 = m2887() + m2888();
        int iM2889 = m2889() + m2886();
        if (this.f2656 == 1) {
            iM28792 = RecyclerView.AbstractC0796.m2879(i2, rect.height() + iM2889, m2884());
            int[] iArr = this.f2634;
            iM2879 = RecyclerView.AbstractC0796.m2879(i, iArr[iArr.length - 1] + iM2887, m2885());
        } else {
            iM2879 = RecyclerView.AbstractC0796.m2879(i, rect.width() + iM2887, m2885());
            int[] iArr2 = this.f2634;
            iM28792 = RecyclerView.AbstractC0796.m2879(i2, iArr2[iArr2.length - 1] + iM2889, m2884());
        }
        m2944(iM2879, iM28792);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾᵢ, reason: contains not printable characters */
    public boolean mo2515() {
        return this.f2650 == null && !this.f2633;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: ʾﹳ, reason: contains not printable characters */
    void mo2516(RecyclerView.C0803 c0803, LinearLayoutManager.C0774 c0774, RecyclerView.AbstractC0796.InterfaceC0799 interfaceC0799) {
        int iMo2532 = this.f2635;
        for (int i = 0; i < this.f2635 && c0774.m2615(c0803) && iMo2532 > 0; i++) {
            int i2 = c0774.f2676;
            interfaceC0799.mo2979(i2, Math.max(0, c0774.f2679));
            iMo2532 -= this.f2638.mo2532(i2);
            c0774.f2676 += c0774.f2677;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public RecyclerView.C0801 mo2517(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0770((ViewGroup.MarginLayoutParams) layoutParams) : new C0770(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    View mo2518(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, int i, int i2, int i3) {
        m2583();
        int iMo3317 = this.f2658.mo3317();
        int iMo3313 = this.f2658.mo3313();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewM2952 = m2952(i);
            int iM2890 = m2890(viewM2952);
            if (iM2890 >= 0 && iM2890 < i3 && m2494(c0810, c0803, iM2890) == 0) {
                if (((RecyclerView.C0801) viewM2952.getLayoutParams()).m2982()) {
                    if (view2 == null) {
                        view2 = viewM2952;
                    }
                } else {
                    if (this.f2658.mo3311(viewM2952) < iMo3313 && this.f2658.mo3308(viewM2952) >= iMo3317) {
                        return viewM2952;
                    }
                    if (view == null) {
                        view = viewM2952;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0214  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: ˆʿ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo2519(androidx.recyclerview.widget.RecyclerView.C0810 r18, androidx.recyclerview.widget.RecyclerView.C0803 r19, androidx.recyclerview.widget.LinearLayoutManager.C0774 r20, androidx.recyclerview.widget.LinearLayoutManager.C0773 r21) {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo2519(androidx.recyclerview.widget.RecyclerView$ⁱ, androidx.recyclerview.widget.RecyclerView$ᐧᐧ, androidx.recyclerview.widget.LinearLayoutManager$ʽ, androidx.recyclerview.widget.LinearLayoutManager$ʼ):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: ˆˉ, reason: contains not printable characters */
    void mo2520(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, LinearLayoutManager.C0772 c0772, int i) {
        super.mo2520(c0810, c0803, c0772, i);
        m2499();
        if (c0803.m2987() > 0 && !c0803.m2990()) {
            m2491(c0810, c0803, c0772, i);
        }
        m2492();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: ˆᴵ, reason: contains not printable characters */
    public void mo2521(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo2521(false);
    }

    /* JADX INFO: renamed from: ˈˏ, reason: contains not printable characters */
    int m2522(int i, int i2) {
        if (this.f2656 != 1 || !m2593()) {
            int[] iArr = this.f2634;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f2634;
        int i3 = this.f2635;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    /* JADX INFO: renamed from: ˈˑ, reason: contains not printable characters */
    public int m2523() {
        return this.f2635;
    }

    /* JADX INFO: renamed from: ˈᵔ, reason: contains not printable characters */
    public void m2524(int i) {
        if (i == this.f2635) {
            return;
        }
        this.f2633 = true;
        if (i >= 1) {
            this.f2635 = i;
            this.f2638.m2540();
            m2939();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public int mo2525(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        if (this.f2656 == 1) {
            return this.f2635;
        }
        if (c0803.m2987() < 1) {
            return 0;
        }
        return m2493(c0810, c0803, c0803.m2987() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean mo2526(RecyclerView.C0801 c0801) {
        return c0801 instanceof C0770;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public int mo2527(RecyclerView.C0803 c0803) {
        return this.f2641 ? m2489(c0803) : super.mo2527(c0803);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public int mo2528(RecyclerView.C0803 c0803) {
        return this.f2641 ? m2490(c0803) : super.mo2528(c0803);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public int mo2529(RecyclerView.C0803 c0803) {
        return this.f2641 ? m2489(c0803) : super.mo2529(c0803);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public int mo2530(RecyclerView.C0803 c0803) {
        return this.f2641 ? m2490(c0803) : super.mo2530(c0803);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$ʼ, reason: contains not printable characters */
    public static class C0770 extends RecyclerView.C0801 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f2642;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2643;

        public C0770(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2642 = -1;
            this.f2643 = 0;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int m2533() {
            return this.f2642;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int m2534() {
            return this.f2643;
        }

        public C0770(int i, int i2) {
            super(i, i2);
            this.f2642 = -1;
            this.f2643 = 0;
        }

        public C0770(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2642 = -1;
            this.f2643 = 0;
        }

        public C0770(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2642 = -1;
            this.f2643 = 0;
        }
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.f2633 = false;
        this.f2635 = -1;
        this.f2636 = new SparseIntArray();
        this.f2639 = new SparseIntArray();
        this.f2638 = new C0769();
        this.f2640 = new Rect();
        m2524(i);
    }
}
