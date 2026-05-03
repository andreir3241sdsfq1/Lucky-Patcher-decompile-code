package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import org.jf.dexlib2.dexbacked.raw.ItemType;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC0796 implements RecyclerView.AbstractC0815.InterfaceC0817 {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private boolean f2648;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    final C0772 f2649;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    C0775 f2650;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private int f2651;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private final C0773 f2652;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private int[] f2653;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    int f2654;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    int f2655;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    int f2656;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private C0774 f2657;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    AbstractC0857 f2658;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean f2659;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private boolean f2660;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    boolean f2661;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private boolean f2662;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean f2663;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$ʻ, reason: contains not printable characters */
    static class C0772 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        AbstractC0857 f2664;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2665;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2666;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f2667;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        boolean f2668;

        C0772() {
            m2610();
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f2665 + ", mCoordinate=" + this.f2666 + ", mLayoutFromEnd=" + this.f2667 + ", mValid=" + this.f2668 + '}';
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2606() {
            this.f2666 = this.f2667 ? this.f2664.mo3313() : this.f2664.mo3317();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m2607(View view, int i) {
            if (this.f2667) {
                this.f2666 = this.f2664.mo3308(view) + this.f2664.m3319();
            } else {
                this.f2666 = this.f2664.mo3311(view);
            }
            this.f2665 = i;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m2608(View view, int i) {
            int iM3319 = this.f2664.m3319();
            if (iM3319 >= 0) {
                m2607(view, i);
                return;
            }
            this.f2665 = i;
            if (this.f2667) {
                int iMo3313 = (this.f2664.mo3313() - iM3319) - this.f2664.mo3308(view);
                this.f2666 = this.f2664.mo3313() - iMo3313;
                if (iMo3313 > 0) {
                    int iMo3309 = this.f2666 - this.f2664.mo3309(view);
                    int iMo3317 = this.f2664.mo3317();
                    int iMin = iMo3309 - (iMo3317 + Math.min(this.f2664.mo3311(view) - iMo3317, 0));
                    if (iMin < 0) {
                        this.f2666 += Math.min(iMo3313, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo3311 = this.f2664.mo3311(view);
            int iMo33172 = iMo3311 - this.f2664.mo3317();
            this.f2666 = iMo3311;
            if (iMo33172 > 0) {
                int iMo33132 = (this.f2664.mo3313() - Math.min(0, (this.f2664.mo3313() - iM3319) - this.f2664.mo3308(view))) - (iMo3311 + this.f2664.mo3309(view));
                if (iMo33132 < 0) {
                    this.f2666 -= Math.min(iMo33172, -iMo33132);
                }
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean m2609(View view, RecyclerView.C0803 c0803) {
            RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
            return !c0801.m2982() && c0801.m2980() >= 0 && c0801.m2980() < c0803.m2987();
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m2610() {
            this.f2665 = -1;
            this.f2666 = Integer.MIN_VALUE;
            this.f2667 = false;
            this.f2668 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$ʼ, reason: contains not printable characters */
    protected static class C0773 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int f2669;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean f2670;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public boolean f2671;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public boolean f2672;

        protected C0773() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2611() {
            this.f2669 = 0;
            this.f2670 = false;
            this.f2671 = false;
            this.f2672 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$ʽ, reason: contains not printable characters */
    static class C0774 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2674;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2675;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2676;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f2677;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2678;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        int f2679;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        int f2683;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        boolean f2685;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f2673 = true;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        int f2680 = 0;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        int f2681 = 0;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean f2682 = false;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        List<RecyclerView.AbstractC0781> f2684 = null;

        C0774() {
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private View m2612() {
            int size = this.f2684.size();
            for (int i = 0; i < size; i++) {
                View view = this.f2684.get(i).f2779;
                RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
                if (!c0801.m2982() && this.f2676 == c0801.m2980()) {
                    m2614(view);
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m2613() {
            m2614(null);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m2614(View view) {
            View viewM2617 = m2617(view);
            if (viewM2617 == null) {
                this.f2676 = -1;
            } else {
                this.f2676 = ((RecyclerView.C0801) viewM2617.getLayoutParams()).m2980();
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean m2615(RecyclerView.C0803 c0803) {
            int i = this.f2676;
            return i >= 0 && i < c0803.m2987();
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        View m2616(RecyclerView.C0810 c0810) {
            if (this.f2684 != null) {
                return m2612();
            }
            View viewM3038 = c0810.m3038(this.f2676);
            this.f2676 += this.f2677;
            return viewM3038;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public View m2617(View view) {
            int iM2980;
            int size = this.f2684.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f2684.get(i2).f2779;
                RecyclerView.C0801 c0801 = (RecyclerView.C0801) view3.getLayoutParams();
                if (view3 != view && !c0801.m2982() && (iM2980 = (c0801.m2980() - this.f2676) * this.f2677) >= 0 && iM2980 < i) {
                    view2 = view3;
                    if (iM2980 == 0) {
                        break;
                    }
                    i = iM2980;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$ʾ, reason: contains not printable characters */
    @SuppressLint({"BanParcelableUsage"})
    public static class C0775 implements Parcelable {
        public static final Parcelable.Creator<C0775> CREATOR = new C0776();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f2686;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2687;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f2688;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$ʾ$ʻ, reason: contains not printable characters */
        static class C0776 implements Parcelable.Creator<C0775> {
            C0776() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0775 createFromParcel(Parcel parcel) {
                return new C0775(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0775[] newArray(int i) {
                return new C0775[i];
            }
        }

        public C0775() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f2686);
            parcel.writeInt(this.f2687);
            parcel.writeInt(this.f2688 ? 1 : 0);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean m2618() {
            return this.f2686 >= 0;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m2619() {
            this.f2686 = -1;
        }

        C0775(Parcel parcel) {
            this.f2686 = parcel.readInt();
            this.f2687 = parcel.readInt();
            this.f2688 = parcel.readInt() == 1;
        }

        public C0775(C0775 c0775) {
            this.f2686 = c0775.f2686;
            this.f2687 = c0775.f2687;
            this.f2688 = c0775.f2688;
        }
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.f2656 = 1;
        this.f2660 = false;
        this.f2661 = false;
        this.f2662 = false;
        this.f2663 = true;
        this.f2654 = -1;
        this.f2655 = Integer.MIN_VALUE;
        this.f2650 = null;
        this.f2649 = new C0772();
        this.f2652 = new C0773();
        this.f2651 = 2;
        this.f2653 = new int[2];
        m2597(i);
        m2598(z);
    }

    /* JADX INFO: renamed from: ʾﹶ, reason: contains not printable characters */
    private int m2541(RecyclerView.C0803 c0803) {
        if (m2954() == 0) {
            return 0;
        }
        m2583();
        return C0865.m3344(c0803, this.f2658, m2586(!this.f2663, true), m2585(!this.f2663, true), this, this.f2663);
    }

    /* JADX INFO: renamed from: ʾﾞ, reason: contains not printable characters */
    private int m2542(RecyclerView.C0803 c0803) {
        if (m2954() == 0) {
            return 0;
        }
        m2583();
        return C0865.m3345(c0803, this.f2658, m2586(!this.f2663, true), m2585(!this.f2663, true), this, this.f2663, this.f2661);
    }

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    private int m2543(RecyclerView.C0803 c0803) {
        if (m2954() == 0) {
            return 0;
        }
        m2583();
        return C0865.m3346(c0803, this.f2658, m2586(!this.f2663, true), m2585(!this.f2663, true), this, this.f2663);
    }

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    private View m2544() {
        return m2589(0, m2954());
    }

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    private View m2545(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return mo2518(c0810, c0803, 0, m2954(), c0803.m2987());
    }

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    private View m2546() {
        return m2589(m2954() - 1, -1);
    }

    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    private View m2547(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return mo2518(c0810, c0803, m2954() - 1, -1, c0803.m2987());
    }

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    private View m2548() {
        return this.f2661 ? m2544() : m2546();
    }

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    private View m2549() {
        return this.f2661 ? m2546() : m2544();
    }

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    private View m2550(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return this.f2661 ? m2545(c0810, c0803) : m2547(c0810, c0803);
    }

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    private View m2551(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return this.f2661 ? m2547(c0810, c0803) : m2545(c0810, c0803);
    }

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    private int m2552(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, boolean z) {
        int iMo3313;
        int iMo33132 = this.f2658.mo3313() - i;
        if (iMo33132 <= 0) {
            return 0;
        }
        int i2 = -m2596(-iMo33132, c0810, c0803);
        int i3 = i + i2;
        if (!z || (iMo3313 = this.f2658.mo3313() - i3) <= 0) {
            return i2;
        }
        this.f2658.mo3322(iMo3313);
        return iMo3313 + i2;
    }

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    private int m2553(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, boolean z) {
        int iMo3317;
        int iMo33172 = i - this.f2658.mo3317();
        if (iMo33172 <= 0) {
            return 0;
        }
        int i2 = -m2596(iMo33172, c0810, c0803);
        int i3 = i + i2;
        if (!z || (iMo3317 = i3 - this.f2658.mo3317()) <= 0) {
            return i2;
        }
        this.f2658.mo3322(-iMo3317);
        return i2 - iMo3317;
    }

    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    private View m2554() {
        return m2952(this.f2661 ? 0 : m2954() - 1);
    }

    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    private View m2555() {
        return m2952(this.f2661 ? m2954() - 1 : 0);
    }

    /* JADX INFO: renamed from: ˆˈ, reason: contains not printable characters */
    private void m2556(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, int i, int i2) {
        if (!c0803.m2992() || m2954() == 0 || c0803.m2990() || !mo2515()) {
            return;
        }
        List<RecyclerView.AbstractC0781> listM3034 = c0810.m3034();
        int size = listM3034.size();
        int iM2890 = m2890(m2952(0));
        int iMo3309 = 0;
        int iMo33092 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.AbstractC0781 abstractC0781 = listM3034.get(i3);
            if (!abstractC0781.m2787()) {
                if ((abstractC0781.m2775() < iM2890) != this.f2661) {
                    iMo3309 += this.f2658.mo3309(abstractC0781.f2779);
                } else {
                    iMo33092 += this.f2658.mo3309(abstractC0781.f2779);
                }
            }
        }
        this.f2657.f2684 = listM3034;
        if (iMo3309 > 0) {
            m2568(m2890(m2555()), i);
            C0774 c0774 = this.f2657;
            c0774.f2680 = iMo3309;
            c0774.f2675 = 0;
            c0774.m2613();
            m2584(c0810, this.f2657, c0803, false);
        }
        if (iMo33092 > 0) {
            m2566(m2890(m2554()), i2);
            C0774 c07742 = this.f2657;
            c07742.f2680 = iMo33092;
            c07742.f2675 = 0;
            c07742.m2613();
            m2584(c0810, this.f2657, c0803, false);
        }
        this.f2657.f2684 = null;
    }

    /* JADX INFO: renamed from: ˆˊ, reason: contains not printable characters */
    private void m2557(RecyclerView.C0810 c0810, C0774 c0774) {
        if (!c0774.f2673 || c0774.f2685) {
            return;
        }
        int i = c0774.f2679;
        int i2 = c0774.f2681;
        if (c0774.f2678 == -1) {
            m2559(c0810, i, i2);
        } else {
            m2560(c0810, i, i2);
        }
    }

    /* JADX INFO: renamed from: ˆˋ, reason: contains not printable characters */
    private void m2558(RecyclerView.C0810 c0810, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                m2932(i, c0810);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                m2932(i3, c0810);
            }
        }
    }

    /* JADX INFO: renamed from: ˆˎ, reason: contains not printable characters */
    private void m2559(RecyclerView.C0810 c0810, int i, int i2) {
        int iM2954 = m2954();
        if (i < 0) {
            return;
        }
        int iMo3312 = (this.f2658.mo3312() - i) + i2;
        if (this.f2661) {
            for (int i3 = 0; i3 < iM2954; i3++) {
                View viewM2952 = m2952(i3);
                if (this.f2658.mo3311(viewM2952) < iMo3312 || this.f2658.mo3321(viewM2952) < iMo3312) {
                    m2558(c0810, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = iM2954 - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View viewM29522 = m2952(i5);
            if (this.f2658.mo3311(viewM29522) < iMo3312 || this.f2658.mo3321(viewM29522) < iMo3312) {
                m2558(c0810, i4, i5);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ˆˏ, reason: contains not printable characters */
    private void m2560(RecyclerView.C0810 c0810, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int iM2954 = m2954();
        if (!this.f2661) {
            for (int i4 = 0; i4 < iM2954; i4++) {
                View viewM2952 = m2952(i4);
                if (this.f2658.mo3308(viewM2952) > i3 || this.f2658.mo3320(viewM2952) > i3) {
                    m2558(c0810, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = iM2954 - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View viewM29522 = m2952(i6);
            if (this.f2658.mo3308(viewM29522) > i3 || this.f2658.mo3320(viewM29522) > i3) {
                m2558(c0810, i5, i6);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ˆי, reason: contains not printable characters */
    private void m2561() {
        if (this.f2656 == 1 || !m2593()) {
            this.f2661 = this.f2660;
        } else {
            this.f2661 = !this.f2660;
        }
    }

    /* JADX INFO: renamed from: ˆᵎ, reason: contains not printable characters */
    private boolean m2562(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, C0772 c0772) {
        if (m2954() == 0) {
            return false;
        }
        View viewM2970 = m2970();
        if (viewM2970 != null && c0772.m2609(viewM2970, c0803)) {
            c0772.m2608(viewM2970, m2890(viewM2970));
            return true;
        }
        if (this.f2659 != this.f2662) {
            return false;
        }
        View viewM2550 = c0772.f2667 ? m2550(c0810, c0803) : m2551(c0810, c0803);
        if (viewM2550 == null) {
            return false;
        }
        c0772.m2607(viewM2550, m2890(viewM2550));
        if (!c0803.m2990() && mo2515() && (this.f2658.mo3311(viewM2550) >= this.f2658.mo3313() || this.f2658.mo3308(viewM2550) < this.f2658.mo3317())) {
            c0772.f2666 = c0772.f2667 ? this.f2658.mo3313() : this.f2658.mo3317();
        }
        return true;
    }

    /* JADX INFO: renamed from: ˆᵔ, reason: contains not printable characters */
    private boolean m2563(RecyclerView.C0803 c0803, C0772 c0772) {
        int i;
        if (!c0803.m2990() && (i = this.f2654) != -1) {
            if (i >= 0 && i < c0803.m2987()) {
                c0772.f2665 = this.f2654;
                C0775 c0775 = this.f2650;
                if (c0775 != null && c0775.m2618()) {
                    boolean z = this.f2650.f2688;
                    c0772.f2667 = z;
                    if (z) {
                        c0772.f2666 = this.f2658.mo3313() - this.f2650.f2687;
                    } else {
                        c0772.f2666 = this.f2658.mo3317() + this.f2650.f2687;
                    }
                    return true;
                }
                if (this.f2655 != Integer.MIN_VALUE) {
                    boolean z2 = this.f2661;
                    c0772.f2667 = z2;
                    if (z2) {
                        c0772.f2666 = this.f2658.mo3313() - this.f2655;
                    } else {
                        c0772.f2666 = this.f2658.mo3317() + this.f2655;
                    }
                    return true;
                }
                View viewMo2571 = mo2571(this.f2654);
                if (viewMo2571 == null) {
                    if (m2954() > 0) {
                        c0772.f2667 = (this.f2654 < m2890(m2952(0))) == this.f2661;
                    }
                    c0772.m2606();
                } else {
                    if (this.f2658.mo3309(viewMo2571) > this.f2658.mo3318()) {
                        c0772.m2606();
                        return true;
                    }
                    if (this.f2658.mo3311(viewMo2571) - this.f2658.mo3317() < 0) {
                        c0772.f2666 = this.f2658.mo3317();
                        c0772.f2667 = false;
                        return true;
                    }
                    if (this.f2658.mo3313() - this.f2658.mo3308(viewMo2571) < 0) {
                        c0772.f2666 = this.f2658.mo3313();
                        c0772.f2667 = true;
                        return true;
                    }
                    c0772.f2666 = c0772.f2667 ? this.f2658.mo3308(viewMo2571) + this.f2658.m3319() : this.f2658.mo3311(viewMo2571);
                }
                return true;
            }
            this.f2654 = -1;
            this.f2655 = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: ˆᵢ, reason: contains not printable characters */
    private void m2564(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, C0772 c0772) {
        if (m2563(c0803, c0772) || m2562(c0810, c0803, c0772)) {
            return;
        }
        c0772.m2606();
        c0772.f2665 = this.f2662 ? c0803.m2987() - 1 : 0;
    }

    /* JADX INFO: renamed from: ˆⁱ, reason: contains not printable characters */
    private void m2565(int i, int i2, boolean z, RecyclerView.C0803 c0803) {
        int iMo3317;
        this.f2657.f2685 = m2595();
        this.f2657.f2678 = i;
        int[] iArr = this.f2653;
        iArr[0] = 0;
        iArr[1] = 0;
        mo2580(c0803, iArr);
        int iMax = Math.max(0, this.f2653[0]);
        int iMax2 = Math.max(0, this.f2653[1]);
        boolean z2 = i == 1;
        C0774 c0774 = this.f2657;
        int i3 = z2 ? iMax2 : iMax;
        c0774.f2680 = i3;
        if (!z2) {
            iMax = iMax2;
        }
        c0774.f2681 = iMax;
        if (z2) {
            c0774.f2680 = i3 + this.f2658.mo3314();
            View viewM2554 = m2554();
            C0774 c07742 = this.f2657;
            c07742.f2677 = this.f2661 ? -1 : 1;
            int iM2890 = m2890(viewM2554);
            C0774 c07743 = this.f2657;
            c07742.f2676 = iM2890 + c07743.f2677;
            c07743.f2674 = this.f2658.mo3308(viewM2554);
            iMo3317 = this.f2658.mo3308(viewM2554) - this.f2658.mo3313();
        } else {
            View viewM2555 = m2555();
            this.f2657.f2680 += this.f2658.mo3317();
            C0774 c07744 = this.f2657;
            c07744.f2677 = this.f2661 ? 1 : -1;
            int iM28902 = m2890(viewM2555);
            C0774 c07745 = this.f2657;
            c07744.f2676 = iM28902 + c07745.f2677;
            c07745.f2674 = this.f2658.mo3311(viewM2555);
            iMo3317 = (-this.f2658.mo3311(viewM2555)) + this.f2658.mo3317();
        }
        C0774 c07746 = this.f2657;
        c07746.f2675 = i2;
        if (z) {
            c07746.f2675 = i2 - iMo3317;
        }
        c07746.f2679 = iMo3317;
    }

    /* JADX INFO: renamed from: ˆﹳ, reason: contains not printable characters */
    private void m2566(int i, int i2) {
        this.f2657.f2675 = this.f2658.mo3313() - i2;
        C0774 c0774 = this.f2657;
        c0774.f2677 = this.f2661 ? -1 : 1;
        c0774.f2676 = i;
        c0774.f2678 = 1;
        c0774.f2674 = i2;
        c0774.f2679 = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: ˆﹶ, reason: contains not printable characters */
    private void m2567(C0772 c0772) {
        m2566(c0772.f2665, c0772.f2666);
    }

    /* JADX INFO: renamed from: ˆﾞ, reason: contains not printable characters */
    private void m2568(int i, int i2) {
        this.f2657.f2675 = i2 - this.f2658.mo3317();
        C0774 c0774 = this.f2657;
        c0774.f2676 = i;
        c0774.f2677 = this.f2661 ? 1 : -1;
        c0774.f2678 = -1;
        c0774.f2674 = i2;
        c0774.f2679 = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: ˈʻ, reason: contains not printable characters */
    private void m2569(C0772 c0772) {
        m2568(c0772.f2665, c0772.f2666);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0815.InterfaceC0817
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public PointF mo2570(int i) {
        if (m2954() == 0) {
            return null;
        }
        int i2 = (i < m2890(m2952(0))) != this.f2661 ? -1 : 1;
        return this.f2656 == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public View mo2571(int i) {
        int iM2954 = m2954();
        if (iM2954 == 0) {
            return null;
        }
        int iM2890 = i - m2890(m2952(0));
        if (iM2890 >= 0 && iM2890 < iM2954) {
            View viewM2952 = m2952(iM2890);
            if (m2890(viewM2952) == i) {
                return viewM2952;
            }
        }
        return super.mo2571(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public boolean mo2572() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public void mo2573(RecyclerView recyclerView, RecyclerView.C0810 c0810) {
        super.mo2573(recyclerView, c0810);
        if (this.f2648) {
            m2929(c0810);
            c0810.m3018();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼـ */
    public View mo2502(View view, int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        int iM2581;
        m2561();
        if (m2954() == 0 || (iM2581 = m2581(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m2583();
        m2565(iM2581, (int) (this.f2658.mo3318() * 0.33333334f), false, c0803);
        C0774 c0774 = this.f2657;
        c0774.f2679 = Integer.MIN_VALUE;
        c0774.f2673 = false;
        m2584(c0810, c0774, c0803, true);
        View viewM2549 = iM2581 == -1 ? m2549() : m2548();
        View viewM2555 = iM2581 == -1 ? m2555() : m2554();
        if (!viewM2555.hasFocusable()) {
            return viewM2549;
        }
        if (viewM2549 == null) {
            return null;
        }
        return viewM2555;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public void mo2574(AccessibilityEvent accessibilityEvent) {
        super.mo2574(accessibilityEvent);
        if (m2954() > 0) {
            accessibilityEvent.setFromIndex(m2587());
            accessibilityEvent.setToIndex(m2588());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʽ */
    public RecyclerView.C0801 mo2508() {
        return new RecyclerView.C0801(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʿ */
    public void mo2510(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        int i;
        int i2;
        int i3;
        int i4;
        int iM2552;
        int i5;
        View viewMo2571;
        int iMo3311;
        int iMo3313;
        int i6 = -1;
        if (!(this.f2650 == null && this.f2654 == -1) && c0803.m2987() == 0) {
            m2929(c0810);
            return;
        }
        C0775 c0775 = this.f2650;
        if (c0775 != null && c0775.m2618()) {
            this.f2654 = this.f2650.f2686;
        }
        m2583();
        this.f2657.f2673 = false;
        m2561();
        View viewM2970 = m2970();
        C0772 c0772 = this.f2649;
        if (!c0772.f2668 || this.f2654 != -1 || this.f2650 != null) {
            c0772.m2610();
            C0772 c07722 = this.f2649;
            c07722.f2667 = this.f2661 ^ this.f2662;
            m2564(c0810, c0803, c07722);
            this.f2649.f2668 = true;
        } else if (viewM2970 != null && (this.f2658.mo3311(viewM2970) >= this.f2658.mo3313() || this.f2658.mo3308(viewM2970) <= this.f2658.mo3317())) {
            this.f2649.m2608(viewM2970, m2890(viewM2970));
        }
        C0774 c0774 = this.f2657;
        c0774.f2678 = c0774.f2683 >= 0 ? 1 : -1;
        int[] iArr = this.f2653;
        iArr[0] = 0;
        iArr[1] = 0;
        mo2580(c0803, iArr);
        int iMax = Math.max(0, this.f2653[0]) + this.f2658.mo3317();
        int iMax2 = Math.max(0, this.f2653[1]) + this.f2658.mo3314();
        if (c0803.m2990() && (i5 = this.f2654) != -1 && this.f2655 != Integer.MIN_VALUE && (viewMo2571 = mo2571(i5)) != null) {
            if (this.f2661) {
                iMo3313 = this.f2658.mo3313() - this.f2658.mo3308(viewMo2571);
                iMo3311 = this.f2655;
            } else {
                iMo3311 = this.f2658.mo3311(viewMo2571) - this.f2658.mo3317();
                iMo3313 = this.f2655;
            }
            int i7 = iMo3313 - iMo3311;
            if (i7 > 0) {
                iMax += i7;
            } else {
                iMax2 -= i7;
            }
        }
        C0772 c07723 = this.f2649;
        if (!c07723.f2667 ? !this.f2661 : this.f2661) {
            i6 = 1;
        }
        mo2520(c0810, c0803, c07723, i6);
        m2969(c0810);
        this.f2657.f2685 = m2595();
        this.f2657.f2682 = c0803.m2990();
        this.f2657.f2681 = 0;
        C0772 c07724 = this.f2649;
        if (c07724.f2667) {
            m2569(c07724);
            C0774 c07742 = this.f2657;
            c07742.f2680 = iMax;
            m2584(c0810, c07742, c0803, false);
            C0774 c07743 = this.f2657;
            i2 = c07743.f2674;
            int i8 = c07743.f2676;
            int i9 = c07743.f2675;
            if (i9 > 0) {
                iMax2 += i9;
            }
            m2567(this.f2649);
            C0774 c07744 = this.f2657;
            c07744.f2680 = iMax2;
            c07744.f2676 += c07744.f2677;
            m2584(c0810, c07744, c0803, false);
            C0774 c07745 = this.f2657;
            i = c07745.f2674;
            int i10 = c07745.f2675;
            if (i10 > 0) {
                m2568(i8, i2);
                C0774 c07746 = this.f2657;
                c07746.f2680 = i10;
                m2584(c0810, c07746, c0803, false);
                i2 = this.f2657.f2674;
            }
        } else {
            m2567(c07724);
            C0774 c07747 = this.f2657;
            c07747.f2680 = iMax2;
            m2584(c0810, c07747, c0803, false);
            C0774 c07748 = this.f2657;
            i = c07748.f2674;
            int i11 = c07748.f2676;
            int i12 = c07748.f2675;
            if (i12 > 0) {
                iMax += i12;
            }
            m2569(this.f2649);
            C0774 c07749 = this.f2657;
            c07749.f2680 = iMax;
            c07749.f2676 += c07749.f2677;
            m2584(c0810, c07749, c0803, false);
            C0774 c077410 = this.f2657;
            i2 = c077410.f2674;
            int i13 = c077410.f2675;
            if (i13 > 0) {
                m2566(i11, i);
                C0774 c077411 = this.f2657;
                c077411.f2680 = i13;
                m2584(c0810, c077411, c0803, false);
                i = this.f2657.f2674;
            }
        }
        if (m2954() > 0) {
            if (this.f2661 ^ this.f2662) {
                int iM25522 = m2552(i, c0810, c0803, true);
                i3 = i2 + iM25522;
                i4 = i + iM25522;
                iM2552 = m2553(i3, c0810, c0803, false);
            } else {
                int iM2553 = m2553(i2, c0810, c0803, true);
                i3 = i2 + iM2553;
                i4 = i + iM2553;
                iM2552 = m2552(i4, c0810, c0803, false);
            }
            i2 = i3 + iM2552;
            i = i4 + iM2552;
        }
        m2556(c0810, c0803, i2, i);
        if (c0803.m2990()) {
            this.f2649.m2610();
        } else {
            this.f2658.m3323();
        }
        this.f2659 = this.f2662;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˆ */
    public void mo2511(RecyclerView.C0803 c0803) {
        super.mo2511(c0803);
        this.f2650 = null;
        this.f2654 = -1;
        this.f2655 = Integer.MIN_VALUE;
        this.f2649.m2610();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    public void mo2575(Parcelable parcelable) {
        if (parcelable instanceof C0775) {
            this.f2650 = (C0775) parcelable;
            m2939();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    public Parcelable mo2576() {
        if (this.f2650 != null) {
            return new C0775(this.f2650);
        }
        C0775 c0775 = new C0775();
        if (m2954() > 0) {
            m2583();
            boolean z = this.f2659 ^ this.f2661;
            c0775.f2688 = z;
            if (z) {
                View viewM2554 = m2554();
                c0775.f2687 = this.f2658.mo3313() - this.f2658.mo3308(viewM2554);
                c0775.f2686 = m2890(viewM2554);
            } else {
                View viewM2555 = m2555();
                c0775.f2686 = m2890(viewM2555);
                c0775.f2687 = this.f2658.mo3311(viewM2555) - this.f2658.mo3317();
            }
        } else {
            c0775.m2619();
        }
        return c0775;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˆ */
    public int mo2512(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        if (this.f2656 == 1) {
            return 0;
        }
        return m2596(i, c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˈ, reason: contains not printable characters */
    public void mo2577(int i) {
        this.f2654 = i;
        this.f2655 = Integer.MIN_VALUE;
        C0775 c0775 = this.f2650;
        if (c0775 != null) {
            c0775.m2619();
        }
        m2939();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˉ */
    public int mo2513(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        if (this.f2656 == 0) {
            return 0;
        }
        return m2596(i, c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾٴ, reason: contains not printable characters */
    boolean mo2578() {
        return (m2972() == 1073741824 || m2896() == 1073741824 || !m2897()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾᴵ, reason: contains not printable characters */
    public void mo2579(RecyclerView recyclerView, RecyclerView.C0803 c0803, int i) {
        C0854 c0854 = new C0854(recyclerView.getContext());
        c0854.m3069(i);
        m2949(c0854);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾᵢ */
    public boolean mo2515() {
        return this.f2650 == null && this.f2659 == this.f2662;
    }

    /* JADX INFO: renamed from: ʾⁱ, reason: contains not printable characters */
    protected void mo2580(RecyclerView.C0803 c0803, int[] iArr) {
        int i;
        int iM2591 = m2591(c0803);
        if (this.f2657.f2678 == -1) {
            i = 0;
        } else {
            i = iM2591;
            iM2591 = 0;
        }
        iArr[0] = iM2591;
        iArr[1] = i;
    }

    /* JADX INFO: renamed from: ʾﹳ */
    void mo2516(RecyclerView.C0803 c0803, C0774 c0774, RecyclerView.AbstractC0796.InterfaceC0799 interfaceC0799) {
        int i = c0774.f2676;
        if (i < 0 || i >= c0803.m2987()) {
            return;
        }
        interfaceC0799.mo2979(i, Math.max(0, c0774.f2679));
    }

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    int m2581(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f2656 == 1) ? 1 : Integer.MIN_VALUE : this.f2656 == 0 ? 1 : Integer.MIN_VALUE : this.f2656 == 1 ? -1 : Integer.MIN_VALUE : this.f2656 == 0 ? -1 : Integer.MIN_VALUE : (this.f2656 != 1 && m2593()) ? -1 : 1 : (this.f2656 != 1 && m2593()) ? 1 : -1;
    }

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    C0774 m2582() {
        return new C0774();
    }

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    void m2583() {
        if (this.f2657 == null) {
            this.f2657 = m2582();
        }
    }

    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    int m2584(RecyclerView.C0810 c0810, C0774 c0774, RecyclerView.C0803 c0803, boolean z) {
        int i = c0774.f2675;
        int i2 = c0774.f2679;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                c0774.f2679 = i2 + i;
            }
            m2557(c0810, c0774);
        }
        int i3 = c0774.f2675 + c0774.f2680;
        C0773 c0773 = this.f2652;
        while (true) {
            if ((!c0774.f2685 && i3 <= 0) || !c0774.m2615(c0803)) {
                break;
            }
            c0773.m2611();
            mo2519(c0810, c0803, c0774, c0773);
            if (!c0773.f2670) {
                c0774.f2674 += c0773.f2669 * c0774.f2678;
                if (!c0773.f2671 || c0774.f2684 != null || !c0803.m2990()) {
                    int i4 = c0774.f2675;
                    int i5 = c0773.f2669;
                    c0774.f2675 = i4 - i5;
                    i3 -= i5;
                }
                int i6 = c0774.f2679;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + c0773.f2669;
                    c0774.f2679 = i7;
                    int i8 = c0774.f2675;
                    if (i8 < 0) {
                        c0774.f2679 = i7 + i8;
                    }
                    m2557(c0810, c0774);
                }
                if (z && c0773.f2672) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - c0774.f2675;
    }

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    View m2585(boolean z, boolean z2) {
        return this.f2661 ? m2590(0, m2954(), z, z2) : m2590(m2954() - 1, -1, z, z2);
    }

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    View m2586(boolean z, boolean z2) {
        return this.f2661 ? m2590(m2954() - 1, -1, z, z2) : m2590(0, m2954(), z, z2);
    }

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    public int m2587() {
        View viewM2590 = m2590(0, m2954(), false, true);
        if (viewM2590 == null) {
            return -1;
        }
        return m2890(viewM2590);
    }

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    public int m2588() {
        View viewM2590 = m2590(m2954() - 1, -1, false, true);
        if (viewM2590 == null) {
            return -1;
        }
        return m2890(viewM2590);
    }

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    View m2589(int i, int i2) {
        int i3;
        int i4;
        m2583();
        if (i2 <= i && i2 >= i) {
            return m2952(i);
        }
        if (this.f2658.mo3311(m2952(i)) < this.f2658.mo3317()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = ItemType.TYPE_LIST;
        }
        return this.f2656 == 0 ? this.f2817.m3369(i, i2, i3, i4) : this.f2818.m3369(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    View m2590(int i, int i2, boolean z, boolean z2) {
        m2583();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.f2656 == 0 ? this.f2817.m3369(i, i2, i3, i4) : this.f2818.m3369(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ʿᵎ */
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
            if (iM2890 >= 0 && iM2890 < i3) {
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

    @Deprecated
    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    protected int m2591(RecyclerView.C0803 c0803) {
        if (c0803.m2989()) {
            return this.f2658.mo3318();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˆʼ, reason: contains not printable characters */
    public int m2592() {
        return this.f2656;
    }

    /* JADX INFO: renamed from: ˆʽ, reason: contains not printable characters */
    protected boolean m2593() {
        return m2882() == 1;
    }

    /* JADX INFO: renamed from: ˆʾ, reason: contains not printable characters */
    public boolean m2594() {
        return this.f2663;
    }

    /* JADX INFO: renamed from: ˆʿ */
    void mo2519(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, C0774 c0774, C0773 c0773) {
        int i;
        int i2;
        int i3;
        int iM2887;
        int iMo3310;
        View viewM2616 = c0774.m2616(c0810);
        if (viewM2616 == null) {
            c0773.f2670 = true;
            return;
        }
        RecyclerView.C0801 c0801 = (RecyclerView.C0801) viewM2616.getLayoutParams();
        if (c0774.f2684 == null) {
            if (this.f2661 == (c0774.f2678 == -1)) {
                m2937(viewM2616);
            } else {
                m2951(viewM2616, 0);
            }
        } else {
            if (this.f2661 == (c0774.f2678 == -1)) {
                m2901(viewM2616);
            } else {
                m2918(viewM2616, 0);
            }
        }
        m2905(viewM2616, 0, 0);
        c0773.f2669 = this.f2658.mo3309(viewM2616);
        if (this.f2656 == 1) {
            if (m2593()) {
                iMo3310 = m2895() - m2888();
                iM2887 = iMo3310 - this.f2658.mo3310(viewM2616);
            } else {
                iM2887 = m2887();
                iMo3310 = this.f2658.mo3310(viewM2616) + iM2887;
            }
            if (c0774.f2678 == -1) {
                int i4 = c0774.f2674;
                i3 = i4;
                i2 = iMo3310;
                i = i4 - c0773.f2669;
            } else {
                int i5 = c0774.f2674;
                i = i5;
                i2 = iMo3310;
                i3 = c0773.f2669 + i5;
            }
        } else {
            int iM2889 = m2889();
            int iMo33102 = this.f2658.mo3310(viewM2616) + iM2889;
            if (c0774.f2678 == -1) {
                int i6 = c0774.f2674;
                i2 = i6;
                i = iM2889;
                i3 = iMo33102;
                iM2887 = i6 - c0773.f2669;
            } else {
                int i7 = c0774.f2674;
                i = iM2889;
                i2 = c0773.f2669 + i7;
                i3 = iMo33102;
                iM2887 = i7;
            }
        }
        m2904(viewM2616, iM2887, i, i2, i3);
        if (c0801.m2982() || c0801.m2981()) {
            c0773.f2671 = true;
        }
        c0773.f2672 = viewM2616.hasFocusable();
    }

    /* JADX INFO: renamed from: ˆˉ */
    void mo2520(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, C0772 c0772, int i) {
    }

    /* JADX INFO: renamed from: ˆˑ, reason: contains not printable characters */
    boolean m2595() {
        return this.f2658.mo3315() == 0 && this.f2658.mo3312() == 0;
    }

    /* JADX INFO: renamed from: ˆـ, reason: contains not printable characters */
    int m2596(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        if (m2954() == 0 || i == 0) {
            return 0;
        }
        m2583();
        this.f2657.f2673 = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        m2565(i2, iAbs, true, c0803);
        C0774 c0774 = this.f2657;
        int iM2584 = c0774.f2679 + m2584(c0810, c0774, c0803, false);
        if (iM2584 < 0) {
            return 0;
        }
        if (iAbs > iM2584) {
            i = i2 * iM2584;
        }
        this.f2658.mo3322(-i);
        this.f2657.f2683 = i;
        return i;
    }

    /* JADX INFO: renamed from: ˆٴ, reason: contains not printable characters */
    public void m2597(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        mo2599(null);
        if (i != this.f2656 || this.f2658 == null) {
            AbstractC0857 abstractC0857M3306 = AbstractC0857.m3306(this, i);
            this.f2658 = abstractC0857M3306;
            this.f2649.f2664 = abstractC0857M3306;
            this.f2656 = i;
            m2939();
        }
    }

    /* JADX INFO: renamed from: ˆᐧ, reason: contains not printable characters */
    public void m2598(boolean z) {
        mo2599(null);
        if (z == this.f2660) {
            return;
        }
        this.f2660 = z;
        m2939();
    }

    /* JADX INFO: renamed from: ˆᴵ */
    public void mo2521(boolean z) {
        mo2599(null);
        if (this.f2662 == z) {
            return;
        }
        this.f2662 = z;
        m2939();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void mo2599(String str) {
        if (this.f2650 == null) {
            super.mo2599(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean mo2600() {
        return this.f2656 == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean mo2601() {
        return this.f2656 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void mo2602(int i, int i2, RecyclerView.C0803 c0803, RecyclerView.AbstractC0796.InterfaceC0799 interfaceC0799) {
        if (this.f2656 != 0) {
            i = i2;
        }
        if (m2954() == 0 || i == 0) {
            return;
        }
        m2583();
        m2565(i > 0 ? 1 : -1, Math.abs(i), true, c0803);
        mo2516(c0803, this.f2657, interfaceC0799);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void mo2603(int i, RecyclerView.AbstractC0796.InterfaceC0799 interfaceC0799) {
        boolean z;
        int i2;
        C0775 c0775 = this.f2650;
        if (c0775 == null || !c0775.m2618()) {
            m2561();
            z = this.f2661;
            i2 = this.f2654;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            C0775 c07752 = this.f2650;
            z = c07752.f2688;
            i2 = c07752.f2686;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.f2651 && i2 >= 0 && i2 < i; i4++) {
            interfaceC0799.mo2979(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public int mo2604(RecyclerView.C0803 c0803) {
        return m2541(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᴵ */
    public int mo2527(RecyclerView.C0803 c0803) {
        return m2542(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵎ */
    public int mo2528(RecyclerView.C0803 c0803) {
        return m2543(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public int mo2605(RecyclerView.C0803 c0803) {
        return m2541(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵢ */
    public int mo2529(RecyclerView.C0803 c0803) {
        return m2542(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ⁱ */
    public int mo2530(RecyclerView.C0803 c0803) {
        return m2543(c0803);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f2656 = 1;
        this.f2660 = false;
        this.f2661 = false;
        this.f2662 = false;
        this.f2663 = true;
        this.f2654 = -1;
        this.f2655 = Integer.MIN_VALUE;
        this.f2650 = null;
        this.f2649 = new C0772();
        this.f2652 = new C0773();
        this.f2651 = 2;
        this.f2653 = new int[2];
        RecyclerView.AbstractC0796.C0800 c0800M2872 = RecyclerView.AbstractC0796.m2872(context, attributeSet, i, i2);
        m2597(c0800M2872.f2833);
        m2598(c0800M2872.f2835);
        mo2521(c0800M2872.f2836);
    }
}
