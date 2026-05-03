package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import p102.C3968;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC0796 implements RecyclerView.AbstractC0815.InterfaceC0817 {

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private boolean f2892;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private C0824 f2894;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private int f2896;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private int[] f2899;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private boolean f2902;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private BitSet f2904;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    C0826[] f2906;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    AbstractC0857 f2907;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    AbstractC0857 f2908;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int f2909;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private int f2910;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final C0853 f2911;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f2905 = -1;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    boolean f2912 = false;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean f2903 = false;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    int f2889 = -1;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    int f2891 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    C0821 f2890 = new C0821();

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private int f2893 = 2;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private final Rect f2895 = new Rect();

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private final C0819 f2898 = new C0819();

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private boolean f2897 = false;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private boolean f2900 = true;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private final Runnable f2901 = new RunnableC0818();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʻ, reason: contains not printable characters */
    class RunnableC0818 implements Runnable {
        RunnableC0818() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m3118();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʼ, reason: contains not printable characters */
    class C0819 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f2914;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2915;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f2916;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f2917;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        boolean f2918;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int[] f2919;

        C0819() {
            m3137();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3135() {
            this.f2915 = this.f2916 ? StaggeredGridLayoutManager.this.f2907.mo3313() : StaggeredGridLayoutManager.this.f2907.mo3317();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m3136(int i) {
            if (this.f2916) {
                this.f2915 = StaggeredGridLayoutManager.this.f2907.mo3313() - i;
            } else {
                this.f2915 = StaggeredGridLayoutManager.this.f2907.mo3317() + i;
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m3137() {
            this.f2914 = -1;
            this.f2915 = Integer.MIN_VALUE;
            this.f2916 = false;
            this.f2917 = false;
            this.f2918 = false;
            int[] iArr = this.f2919;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m3138(C0826[] c0826Arr) {
            int length = c0826Arr.length;
            int[] iArr = this.f2919;
            if (iArr == null || iArr.length < length) {
                this.f2919 = new int[StaggeredGridLayoutManager.this.f2906.length];
            }
            for (int i = 0; i < length; i++) {
                this.f2919[i] = c0826Arr[i].m3178(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʽ, reason: contains not printable characters */
    public static class C0820 extends RecyclerView.C0801 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        C0826 f2921;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean f2922;

        public C0820(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public final int m3139() {
            C0826 c0826 = this.f2921;
            if (c0826 == null) {
                return -1;
            }
            return c0826.f2943;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public boolean m3140() {
            return this.f2922;
        }

        public C0820(int i, int i2) {
            super(i, i2);
        }

        public C0820(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0820(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʿ, reason: contains not printable characters */
    @SuppressLint({"BanParcelableUsage"})
    public static class C0824 implements Parcelable {
        public static final Parcelable.Creator<C0824> CREATOR = new C0825();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f2929;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2930;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2931;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int[] f2932;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f2933;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int[] f2934;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        List<C0821.C0822> f2935;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        boolean f2936;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean f2937;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean f2938;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʿ$ʻ, reason: contains not printable characters */
        static class C0825 implements Parcelable.Creator<C0824> {
            C0825() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0824 createFromParcel(Parcel parcel) {
                return new C0824(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0824[] newArray(int i) {
                return new C0824[i];
            }
        }

        public C0824() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f2929);
            parcel.writeInt(this.f2930);
            parcel.writeInt(this.f2931);
            if (this.f2931 > 0) {
                parcel.writeIntArray(this.f2932);
            }
            parcel.writeInt(this.f2933);
            if (this.f2933 > 0) {
                parcel.writeIntArray(this.f2934);
            }
            parcel.writeInt(this.f2936 ? 1 : 0);
            parcel.writeInt(this.f2937 ? 1 : 0);
            parcel.writeInt(this.f2938 ? 1 : 0);
            parcel.writeList(this.f2935);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m3159() {
            this.f2932 = null;
            this.f2931 = 0;
            this.f2929 = -1;
            this.f2930 = -1;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m3160() {
            this.f2932 = null;
            this.f2931 = 0;
            this.f2933 = 0;
            this.f2934 = null;
            this.f2935 = null;
        }

        C0824(Parcel parcel) {
            this.f2929 = parcel.readInt();
            this.f2930 = parcel.readInt();
            int i = parcel.readInt();
            this.f2931 = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.f2932 = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.f2933 = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f2934 = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f2936 = parcel.readInt() == 1;
            this.f2937 = parcel.readInt() == 1;
            this.f2938 = parcel.readInt() == 1;
            this.f2935 = parcel.readArrayList(C0821.C0822.class.getClassLoader());
        }

        public C0824(C0824 c0824) {
            this.f2931 = c0824.f2931;
            this.f2929 = c0824.f2929;
            this.f2930 = c0824.f2930;
            this.f2932 = c0824.f2932;
            this.f2933 = c0824.f2933;
            this.f2934 = c0824.f2934;
            this.f2936 = c0824.f2936;
            this.f2937 = c0824.f2937;
            this.f2938 = c0824.f2938;
            this.f2935 = c0824.f2935;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ˆ, reason: contains not printable characters */
    class C0826 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        ArrayList<View> f2939 = new ArrayList<>();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2940 = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2941 = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2942 = 0;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final int f2943;

        C0826(int i) {
            this.f2943 = i;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3163(View view) {
            C0820 c0820M3176 = m3176(view);
            c0820M3176.f2921 = this;
            this.f2939.add(view);
            this.f2941 = Integer.MIN_VALUE;
            if (this.f2939.size() == 1) {
                this.f2940 = Integer.MIN_VALUE;
            }
            if (c0820M3176.m2982() || c0820M3176.m2981()) {
                this.f2942 += StaggeredGridLayoutManager.this.f2907.mo3309(view);
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m3164(boolean z, int i) {
            int iM3174 = z ? m3174(Integer.MIN_VALUE) : m3178(Integer.MIN_VALUE);
            m3167();
            if (iM3174 == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iM3174 >= StaggeredGridLayoutManager.this.f2907.mo3313()) {
                if (z || iM3174 <= StaggeredGridLayoutManager.this.f2907.mo3317()) {
                    if (i != Integer.MIN_VALUE) {
                        iM3174 += i;
                    }
                    this.f2941 = iM3174;
                    this.f2940 = iM3174;
                }
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m3165() {
            C0821.C0822 c0822M3149;
            ArrayList<View> arrayList = this.f2939;
            View view = arrayList.get(arrayList.size() - 1);
            C0820 c0820M3176 = m3176(view);
            this.f2941 = StaggeredGridLayoutManager.this.f2907.mo3308(view);
            if (c0820M3176.f2922 && (c0822M3149 = StaggeredGridLayoutManager.this.f2890.m3149(c0820M3176.m2980())) != null && c0822M3149.f2926 == 1) {
                this.f2941 += c0822M3149.m3156(this.f2943);
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m3166() {
            C0821.C0822 c0822M3149;
            View view = this.f2939.get(0);
            C0820 c0820M3176 = m3176(view);
            this.f2940 = StaggeredGridLayoutManager.this.f2907.mo3311(view);
            if (c0820M3176.f2922 && (c0822M3149 = StaggeredGridLayoutManager.this.f2890.m3149(c0820M3176.m2980())) != null && c0822M3149.f2926 == -1) {
                this.f2940 -= c0822M3149.m3156(this.f2943);
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m3167() {
            this.f2939.clear();
            m3179();
            this.f2942 = 0;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int m3168() {
            return StaggeredGridLayoutManager.this.f2912 ? m3171(this.f2939.size() - 1, -1, true) : m3171(0, this.f2939.size(), true);
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public int m3169() {
            return StaggeredGridLayoutManager.this.f2912 ? m3171(0, this.f2939.size(), true) : m3171(this.f2939.size() - 1, -1, true);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        int m3170(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iMo3317 = StaggeredGridLayoutManager.this.f2907.mo3317();
            int iMo3313 = StaggeredGridLayoutManager.this.f2907.mo3313();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f2939.get(i);
                int iMo3311 = StaggeredGridLayoutManager.this.f2907.mo3311(view);
                int iMo3308 = StaggeredGridLayoutManager.this.f2907.mo3308(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iMo3311 >= iMo3313 : iMo3311 > iMo3313;
                if (!z3 ? iMo3308 > iMo3317 : iMo3308 >= iMo3317) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iMo3311 >= iMo3317 && iMo3308 <= iMo3313) {
                            return StaggeredGridLayoutManager.this.m2890(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.m2890(view);
                        }
                        if (iMo3311 < iMo3317 || iMo3308 > iMo3313) {
                            return StaggeredGridLayoutManager.this.m2890(view);
                        }
                    }
                }
                i += i3;
            }
            return -1;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        int m3171(int i, int i2, boolean z) {
            return m3170(i, i2, false, false, z);
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public int m3172() {
            return this.f2942;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        int m3173() {
            int i = this.f2941;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m3165();
            return this.f2941;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        int m3174(int i) {
            int i2 = this.f2941;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f2939.size() == 0) {
                return i;
            }
            m3165();
            return this.f2941;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public View m3175(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f2939.size() - 1;
                while (size >= 0) {
                    View view2 = this.f2939.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f2912 && staggeredGridLayoutManager.m2890(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f2912 && staggeredGridLayoutManager2.m2890(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f2939.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f2939.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f2912 && staggeredGridLayoutManager3.m2890(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f2912 && staggeredGridLayoutManager4.m2890(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        C0820 m3176(View view) {
            return (C0820) view.getLayoutParams();
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        int m3177() {
            int i = this.f2940;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m3166();
            return this.f2940;
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        int m3178(int i) {
            int i2 = this.f2940;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f2939.size() == 0) {
                return i;
            }
            m3166();
            return this.f2940;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        void m3179() {
            this.f2940 = Integer.MIN_VALUE;
            this.f2941 = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        void m3180(int i) {
            int i2 = this.f2940;
            if (i2 != Integer.MIN_VALUE) {
                this.f2940 = i2 + i;
            }
            int i3 = this.f2941;
            if (i3 != Integer.MIN_VALUE) {
                this.f2941 = i3 + i;
            }
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        void m3181() {
            int size = this.f2939.size();
            View viewRemove = this.f2939.remove(size - 1);
            C0820 c0820M3176 = m3176(viewRemove);
            c0820M3176.f2921 = null;
            if (c0820M3176.m2982() || c0820M3176.m2981()) {
                this.f2942 -= StaggeredGridLayoutManager.this.f2907.mo3309(viewRemove);
            }
            if (size == 1) {
                this.f2940 = Integer.MIN_VALUE;
            }
            this.f2941 = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        void m3182() {
            View viewRemove = this.f2939.remove(0);
            C0820 c0820M3176 = m3176(viewRemove);
            c0820M3176.f2921 = null;
            if (this.f2939.size() == 0) {
                this.f2941 = Integer.MIN_VALUE;
            }
            if (c0820M3176.m2982() || c0820M3176.m2981()) {
                this.f2942 -= StaggeredGridLayoutManager.this.f2907.mo3309(viewRemove);
            }
            this.f2940 = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        void m3183(View view) {
            C0820 c0820M3176 = m3176(view);
            c0820M3176.f2921 = this;
            this.f2939.add(0, view);
            this.f2940 = Integer.MIN_VALUE;
            if (this.f2939.size() == 1) {
                this.f2941 = Integer.MIN_VALUE;
            }
            if (c0820M3176.m2982() || c0820M3176.m2981()) {
                this.f2942 += StaggeredGridLayoutManager.this.f2907.mo3309(view);
            }
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        void m3184(int i) {
            this.f2940 = i;
            this.f2941 = i;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.AbstractC0796.C0800 c0800M2872 = RecyclerView.AbstractC0796.m2872(context, attributeSet, i, i2);
        m3129(c0800M2872.f2833);
        m3131(c0800M2872.f2834);
        m3130(c0800M2872.f2835);
        this.f2911 = new C0853();
        m3088();
    }

    /* JADX INFO: renamed from: ʾⁱ, reason: contains not printable characters */
    private void m3077(View view) {
        for (int i = this.f2905 - 1; i >= 0; i--) {
            this.f2906[i].m3163(view);
        }
    }

    /* JADX INFO: renamed from: ʾﹳ, reason: contains not printable characters */
    private void m3078(C0819 c0819) {
        C0824 c0824 = this.f2894;
        int i = c0824.f2931;
        if (i > 0) {
            if (i == this.f2905) {
                for (int i2 = 0; i2 < this.f2905; i2++) {
                    this.f2906[i2].m3167();
                    C0824 c08242 = this.f2894;
                    int iMo3313 = c08242.f2932[i2];
                    if (iMo3313 != Integer.MIN_VALUE) {
                        iMo3313 += c08242.f2937 ? this.f2907.mo3313() : this.f2907.mo3317();
                    }
                    this.f2906[i2].m3184(iMo3313);
                }
            } else {
                c0824.m3160();
                C0824 c08243 = this.f2894;
                c08243.f2929 = c08243.f2930;
            }
        }
        C0824 c08244 = this.f2894;
        this.f2902 = c08244.f2938;
        m3130(c08244.f2936);
        m3109();
        C0824 c08245 = this.f2894;
        int i3 = c08245.f2929;
        if (i3 != -1) {
            this.f2889 = i3;
            c0819.f2916 = c08245.f2937;
        } else {
            c0819.f2916 = this.f2903;
        }
        if (c08245.f2933 > 1) {
            C0821 c0821 = this.f2890;
            c0821.f2923 = c08245.f2934;
            c0821.f2924 = c08245.f2935;
        }
    }

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    private void m3079(View view, C0820 c0820, C0853 c0853) {
        if (c0853.f3068 == 1) {
            if (c0820.f2922) {
                m3077(view);
                return;
            } else {
                c0820.f2921.m3163(view);
                return;
            }
        }
        if (c0820.f2922) {
            m3104(view);
        } else {
            c0820.f2921.m3183(view);
        }
    }

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    private int m3080(int i) {
        if (m2954() == 0) {
            return this.f2903 ? 1 : -1;
        }
        return (i < m3122()) != this.f2903 ? -1 : 1;
    }

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    private boolean m3081(C0826 c0826) {
        if (this.f2903) {
            if (c0826.m3173() < this.f2907.mo3313()) {
                ArrayList<View> arrayList = c0826.f2939;
                return !c0826.m3176(arrayList.get(arrayList.size() - 1)).f2922;
            }
        } else if (c0826.m3177() > this.f2907.mo3317()) {
            return !c0826.m3176(c0826.f2939.get(0)).f2922;
        }
        return false;
    }

    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    private int m3082(RecyclerView.C0803 c0803) {
        if (m2954() == 0) {
            return 0;
        }
        return C0865.m3344(c0803, this.f2907, m3120(!this.f2900), m3119(!this.f2900), this, this.f2900);
    }

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    private int m3083(RecyclerView.C0803 c0803) {
        if (m2954() == 0) {
            return 0;
        }
        return C0865.m3345(c0803, this.f2907, m3120(!this.f2900), m3119(!this.f2900), this, this.f2900, this.f2903);
    }

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    private int m3084(RecyclerView.C0803 c0803) {
        if (m2954() == 0) {
            return 0;
        }
        return C0865.m3346(c0803, this.f2907, m3120(!this.f2900), m3119(!this.f2900), this, this.f2900);
    }

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    private int m3085(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f2909 == 1) ? 1 : Integer.MIN_VALUE : this.f2909 == 0 ? 1 : Integer.MIN_VALUE : this.f2909 == 1 ? -1 : Integer.MIN_VALUE : this.f2909 == 0 ? -1 : Integer.MIN_VALUE : (this.f2909 != 1 && m3126()) ? -1 : 1 : (this.f2909 != 1 && m3126()) ? 1 : -1;
    }

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    private C0821.C0822 m3086(int i) {
        C0821.C0822 c0822 = new C0821.C0822();
        c0822.f2927 = new int[this.f2905];
        for (int i2 = 0; i2 < this.f2905; i2++) {
            c0822.f2927[i2] = i - this.f2906[i2].m3174(i);
        }
        return c0822;
    }

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    private C0821.C0822 m3087(int i) {
        C0821.C0822 c0822 = new C0821.C0822();
        c0822.f2927 = new int[this.f2905];
        for (int i2 = 0; i2 < this.f2905; i2++) {
            c0822.f2927[i2] = this.f2906[i2].m3178(i) - i;
        }
        return c0822;
    }

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    private void m3088() {
        this.f2907 = AbstractC0857.m3306(this, this.f2909);
        this.f2908 = AbstractC0857.m3306(this, 1 - this.f2909);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    private int m3089(RecyclerView.C0810 c0810, C0853 c0853, RecyclerView.C0803 c0803) {
        int i;
        C0826 c0826M3098;
        int iMo3309;
        int i2;
        int iMo33092;
        int iMo33093;
        ?? r9 = 0;
        this.f2904.set(0, this.f2905, true);
        if (this.f2911.f3072) {
            i = c0853.f3068 == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = c0853.f3068 == 1 ? c0853.f3070 + c0853.f3065 : c0853.f3069 - c0853.f3065;
        }
        m3111(c0853.f3068, i);
        int iMo3313 = this.f2903 ? this.f2907.mo3313() : this.f2907.mo3317();
        boolean z = false;
        while (c0853.m3286(c0803) && (this.f2911.f3072 || !this.f2904.isEmpty())) {
            View viewM3287 = c0853.m3287(c0810);
            C0820 c0820 = (C0820) viewM3287.getLayoutParams();
            int iM2980 = c0820.m2980();
            int iM3150 = this.f2890.m3150(iM2980);
            boolean z2 = iM3150 == -1;
            if (z2) {
                c0826M3098 = c0820.f2922 ? this.f2906[r9] : m3098(c0853);
                this.f2890.m3154(iM2980, c0826M3098);
            } else {
                c0826M3098 = this.f2906[iM3150];
            }
            C0826 c0826 = c0826M3098;
            c0820.f2921 = c0826;
            if (c0853.f3068 == 1) {
                m2937(viewM3287);
            } else {
                m2951(viewM3287, r9);
            }
            m3101(viewM3287, c0820, r9);
            if (c0853.f3068 == 1) {
                int iM3094 = c0820.f2922 ? m3094(iMo3313) : c0826.m3174(iMo3313);
                int iMo33094 = this.f2907.mo3309(viewM3287) + iM3094;
                if (z2 && c0820.f2922) {
                    C0821.C0822 c0822M3086 = m3086(iM3094);
                    c0822M3086.f2926 = -1;
                    c0822M3086.f2925 = iM2980;
                    this.f2890.m3144(c0822M3086);
                }
                i2 = iMo33094;
                iMo3309 = iM3094;
            } else {
                int iM3097 = c0820.f2922 ? m3097(iMo3313) : c0826.m3178(iMo3313);
                iMo3309 = iM3097 - this.f2907.mo3309(viewM3287);
                if (z2 && c0820.f2922) {
                    C0821.C0822 c0822M3087 = m3087(iM3097);
                    c0822M3087.f2926 = 1;
                    c0822M3087.f2925 = iM2980;
                    this.f2890.m3144(c0822M3087);
                }
                i2 = iM3097;
            }
            if (c0820.f2922 && c0853.f3067 == -1) {
                if (z2) {
                    this.f2897 = true;
                } else {
                    if (!(c0853.f3068 == 1 ? m3116() : m3117())) {
                        C0821.C0822 c0822M3149 = this.f2890.m3149(iM2980);
                        if (c0822M3149 != null) {
                            c0822M3149.f2928 = true;
                        }
                        this.f2897 = true;
                    }
                }
            }
            m3079(viewM3287, c0820, c0853);
            if (m3126() && this.f2909 == 1) {
                int iMo33132 = c0820.f2922 ? this.f2908.mo3313() : this.f2908.mo3313() - (((this.f2905 - 1) - c0826.f2943) * this.f2910);
                iMo33093 = iMo33132;
                iMo33092 = iMo33132 - this.f2908.mo3309(viewM3287);
            } else {
                int iMo3317 = c0820.f2922 ? this.f2908.mo3317() : (c0826.f2943 * this.f2910) + this.f2908.mo3317();
                iMo33092 = iMo3317;
                iMo33093 = this.f2908.mo3309(viewM3287) + iMo3317;
            }
            if (this.f2909 == 1) {
                m2904(viewM3287, iMo33092, iMo3309, iMo33093, i2);
            } else {
                m2904(viewM3287, iMo3309, iMo33092, i2, iMo33093);
            }
            if (c0820.f2922) {
                m3111(this.f2911.f3068, i);
            } else {
                m3114(c0826, this.f2911.f3068, i);
            }
            m3105(c0810, this.f2911);
            if (this.f2911.f3071 && viewM3287.hasFocusable()) {
                if (c0820.f2922) {
                    this.f2904.clear();
                } else {
                    this.f2904.set(c0826.f2943, false);
                }
            }
            z = true;
            r9 = 0;
        }
        if (!z) {
            m3105(c0810, this.f2911);
        }
        int iMo33172 = this.f2911.f3068 == -1 ? this.f2907.mo3317() - m3097(this.f2907.mo3317()) : m3094(this.f2907.mo3313()) - this.f2907.mo3313();
        if (iMo33172 > 0) {
            return Math.min(c0853.f3065, iMo33172);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    private int m3090(int i) {
        int iM2954 = m2954();
        for (int i2 = 0; i2 < iM2954; i2++) {
            int iM2890 = m2890(m2952(i2));
            if (iM2890 >= 0 && iM2890 < i) {
                return iM2890;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    private int m3091(int i) {
        for (int iM2954 = m2954() - 1; iM2954 >= 0; iM2954--) {
            int iM2890 = m2890(m2952(iM2954));
            if (iM2890 >= 0 && iM2890 < i) {
                return iM2890;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    private void m3092(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, boolean z) {
        int iMo3313;
        int iM3094 = m3094(Integer.MIN_VALUE);
        if (iM3094 != Integer.MIN_VALUE && (iMo3313 = this.f2907.mo3313() - iM3094) > 0) {
            int i = iMo3313 - (-m3128(-iMo3313, c0810, c0803));
            if (!z || i <= 0) {
                return;
            }
            this.f2907.mo3322(i);
        }
    }

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    private void m3093(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, boolean z) {
        int iMo3317;
        int iM3097 = m3097(Integer.MAX_VALUE);
        if (iM3097 != Integer.MAX_VALUE && (iMo3317 = iM3097 - this.f2907.mo3317()) > 0) {
            int iM3128 = iMo3317 - m3128(iMo3317, c0810, c0803);
            if (!z || iM3128 <= 0) {
                return;
            }
            this.f2907.mo3322(-iM3128);
        }
    }

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    private int m3094(int i) {
        int iM3174 = this.f2906[0].m3174(i);
        for (int i2 = 1; i2 < this.f2905; i2++) {
            int iM31742 = this.f2906[i2].m3174(i);
            if (iM31742 > iM3174) {
                iM3174 = iM31742;
            }
        }
        return iM3174;
    }

    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    private int m3095(int i) {
        int iM3178 = this.f2906[0].m3178(i);
        for (int i2 = 1; i2 < this.f2905; i2++) {
            int iM31782 = this.f2906[i2].m3178(i);
            if (iM31782 > iM3178) {
                iM3178 = iM31782;
            }
        }
        return iM3178;
    }

    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    private int m3096(int i) {
        int iM3174 = this.f2906[0].m3174(i);
        for (int i2 = 1; i2 < this.f2905; i2++) {
            int iM31742 = this.f2906[i2].m3174(i);
            if (iM31742 < iM3174) {
                iM3174 = iM31742;
            }
        }
        return iM3174;
    }

    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    private int m3097(int i) {
        int iM3178 = this.f2906[0].m3178(i);
        for (int i2 = 1; i2 < this.f2905; i2++) {
            int iM31782 = this.f2906[i2].m3178(i);
            if (iM31782 < iM3178) {
                iM3178 = iM31782;
            }
        }
        return iM3178;
    }

    /* JADX INFO: renamed from: ˆʼ, reason: contains not printable characters */
    private C0826 m3098(C0853 c0853) {
        int i;
        int i2;
        int i3;
        if (m3103(c0853.f3068)) {
            i2 = this.f2905 - 1;
            i = -1;
            i3 = -1;
        } else {
            i = this.f2905;
            i2 = 0;
            i3 = 1;
        }
        C0826 c0826 = null;
        if (c0853.f3068 == 1) {
            int iMo3317 = this.f2907.mo3317();
            int i4 = Integer.MAX_VALUE;
            while (i2 != i) {
                C0826 c08262 = this.f2906[i2];
                int iM3174 = c08262.m3174(iMo3317);
                if (iM3174 < i4) {
                    c0826 = c08262;
                    i4 = iM3174;
                }
                i2 += i3;
            }
            return c0826;
        }
        int iMo3313 = this.f2907.mo3313();
        int i5 = Integer.MIN_VALUE;
        while (i2 != i) {
            C0826 c08263 = this.f2906[i2];
            int iM3178 = c08263.m3178(iMo3313);
            if (iM3178 > i5) {
                c0826 = c08263;
                i5 = iM3178;
            }
            i2 += i3;
        }
        return c0826;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX INFO: renamed from: ˆʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m3099(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f2903
            if (r0 == 0) goto L9
            int r0 = r6.m3123()
            goto Ld
        L9:
            int r0 = r6.m3122()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L17
            int r2 = r8 + 1
        L15:
            r3 = r7
            goto L1e
        L17:
            int r2 = r7 + 1
            r3 = r8
            goto L1e
        L1b:
            int r2 = r7 + r8
            goto L15
        L1e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ r4 = r6.f2890
            r4.m3151(r3)
            r4 = 1
            if (r9 == r4) goto L3d
            r5 = 2
            if (r9 == r5) goto L37
            if (r9 == r1) goto L2c
            goto L42
        L2c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ r9 = r6.f2890
            r9.m3153(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ r7 = r6.f2890
            r7.m3152(r8, r4)
            goto L42
        L37:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ r9 = r6.f2890
            r9.m3153(r7, r8)
            goto L42
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ r9 = r6.f2890
            r9.m3152(r7, r8)
        L42:
            if (r2 > r0) goto L45
            return
        L45:
            boolean r7 = r6.f2903
            if (r7 == 0) goto L4e
            int r7 = r6.m3122()
            goto L52
        L4e:
            int r7 = r6.m3123()
        L52:
            if (r3 > r7) goto L57
            r6.m2939()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m3099(int, int, int):void");
    }

    /* JADX INFO: renamed from: ˆˉ, reason: contains not printable characters */
    private void m3100(View view, int i, int i2, boolean z) {
        m2957(view, this.f2895);
        C0820 c0820 = (C0820) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0820).leftMargin;
        Rect rect = this.f2895;
        int iM3115 = m3115(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) c0820).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) c0820).topMargin;
        Rect rect2 = this.f2895;
        int iM31152 = m3115(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) c0820).bottomMargin + rect2.bottom);
        if (z ? m2948(view, iM3115, iM31152, c0820) : m2947(view, iM3115, iM31152, c0820)) {
            view.measure(iM3115, iM31152);
        }
    }

    /* JADX INFO: renamed from: ˆˊ, reason: contains not printable characters */
    private void m3101(View view, C0820 c0820, boolean z) {
        if (c0820.f2922) {
            if (this.f2909 == 1) {
                m3100(view, this.f2896, RecyclerView.AbstractC0796.m2877(m2962(), m2972(), m2889() + m2886(), ((ViewGroup.MarginLayoutParams) c0820).height, true), z);
                return;
            } else {
                m3100(view, RecyclerView.AbstractC0796.m2877(m2895(), m2896(), m2887() + m2888(), ((ViewGroup.MarginLayoutParams) c0820).width, true), this.f2896, z);
                return;
            }
        }
        if (this.f2909 == 1) {
            m3100(view, RecyclerView.AbstractC0796.m2877(this.f2910, m2896(), 0, ((ViewGroup.MarginLayoutParams) c0820).width, false), RecyclerView.AbstractC0796.m2877(m2962(), m2972(), m2889() + m2886(), ((ViewGroup.MarginLayoutParams) c0820).height, true), z);
        } else {
            m3100(view, RecyclerView.AbstractC0796.m2877(m2895(), m2896(), m2887() + m2888(), ((ViewGroup.MarginLayoutParams) c0820).width, true), RecyclerView.AbstractC0796.m2877(this.f2910, m2972(), 0, ((ViewGroup.MarginLayoutParams) c0820).height, false), z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /* JADX INFO: renamed from: ˆˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m3102(androidx.recyclerview.widget.RecyclerView.C0810 r9, androidx.recyclerview.widget.RecyclerView.C0803 r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m3102(androidx.recyclerview.widget.RecyclerView$ⁱ, androidx.recyclerview.widget.RecyclerView$ᐧᐧ, boolean):void");
    }

    /* JADX INFO: renamed from: ˆˎ, reason: contains not printable characters */
    private boolean m3103(int i) {
        if (this.f2909 == 0) {
            return (i == -1) != this.f2903;
        }
        return ((i == -1) == this.f2903) == m3126();
    }

    /* JADX INFO: renamed from: ˆˑ, reason: contains not printable characters */
    private void m3104(View view) {
        for (int i = this.f2905 - 1; i >= 0; i--) {
            this.f2906[i].m3183(view);
        }
    }

    /* JADX INFO: renamed from: ˆי, reason: contains not printable characters */
    private void m3105(RecyclerView.C0810 c0810, C0853 c0853) {
        if (!c0853.f3064 || c0853.f3072) {
            return;
        }
        if (c0853.f3065 == 0) {
            if (c0853.f3068 == -1) {
                m3106(c0810, c0853.f3070);
                return;
            } else {
                m3107(c0810, c0853.f3069);
                return;
            }
        }
        if (c0853.f3068 != -1) {
            int iM3096 = m3096(c0853.f3070) - c0853.f3070;
            m3107(c0810, iM3096 < 0 ? c0853.f3069 : Math.min(iM3096, c0853.f3065) + c0853.f3069);
        } else {
            int i = c0853.f3069;
            int iM3095 = i - m3095(i);
            m3106(c0810, iM3095 < 0 ? c0853.f3070 : c0853.f3070 - Math.min(iM3095, c0853.f3065));
        }
    }

    /* JADX INFO: renamed from: ˆـ, reason: contains not printable characters */
    private void m3106(RecyclerView.C0810 c0810, int i) {
        for (int iM2954 = m2954() - 1; iM2954 >= 0; iM2954--) {
            View viewM2952 = m2952(iM2954);
            if (this.f2907.mo3311(viewM2952) < i || this.f2907.mo3321(viewM2952) < i) {
                return;
            }
            C0820 c0820 = (C0820) viewM2952.getLayoutParams();
            if (c0820.f2922) {
                for (int i2 = 0; i2 < this.f2905; i2++) {
                    if (this.f2906[i2].f2939.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f2905; i3++) {
                    this.f2906[i3].m3181();
                }
            } else if (c0820.f2921.f2939.size() == 1) {
                return;
            } else {
                c0820.f2921.m3181();
            }
            m2931(viewM2952, c0810);
        }
    }

    /* JADX INFO: renamed from: ˆٴ, reason: contains not printable characters */
    private void m3107(RecyclerView.C0810 c0810, int i) {
        while (m2954() > 0) {
            View viewM2952 = m2952(0);
            if (this.f2907.mo3308(viewM2952) > i || this.f2907.mo3320(viewM2952) > i) {
                return;
            }
            C0820 c0820 = (C0820) viewM2952.getLayoutParams();
            if (c0820.f2922) {
                for (int i2 = 0; i2 < this.f2905; i2++) {
                    if (this.f2906[i2].f2939.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f2905; i3++) {
                    this.f2906[i3].m3182();
                }
            } else if (c0820.f2921.f2939.size() == 1) {
                return;
            } else {
                c0820.f2921.m3182();
            }
            m2931(viewM2952, c0810);
        }
    }

    /* JADX INFO: renamed from: ˆᐧ, reason: contains not printable characters */
    private void m3108() {
        if (this.f2908.mo3315() == 1073741824) {
            return;
        }
        int iM2954 = m2954();
        float fMax = 0.0f;
        for (int i = 0; i < iM2954; i++) {
            View viewM2952 = m2952(i);
            float fMo3309 = this.f2908.mo3309(viewM2952);
            if (fMo3309 >= fMax) {
                if (((C0820) viewM2952.getLayoutParams()).m3140()) {
                    fMo3309 = (fMo3309 * 1.0f) / this.f2905;
                }
                fMax = Math.max(fMax, fMo3309);
            }
        }
        int i2 = this.f2910;
        int iRound = Math.round(fMax * this.f2905);
        if (this.f2908.mo3315() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f2908.mo3318());
        }
        m3134(iRound);
        if (this.f2910 == i2) {
            return;
        }
        for (int i3 = 0; i3 < iM2954; i3++) {
            View viewM29522 = m2952(i3);
            C0820 c0820 = (C0820) viewM29522.getLayoutParams();
            if (!c0820.f2922) {
                if (m3126() && this.f2909 == 1) {
                    int i4 = this.f2905;
                    int i5 = c0820.f2921.f2943;
                    viewM29522.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.f2910) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = c0820.f2921.f2943;
                    int i7 = this.f2910 * i6;
                    int i8 = i6 * i2;
                    if (this.f2909 == 1) {
                        viewM29522.offsetLeftAndRight(i7 - i8);
                    } else {
                        viewM29522.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˆᴵ, reason: contains not printable characters */
    private void m3109() {
        if (this.f2909 == 1 || !m3126()) {
            this.f2903 = this.f2912;
        } else {
            this.f2903 = !this.f2912;
        }
    }

    /* JADX INFO: renamed from: ˆᵔ, reason: contains not printable characters */
    private void m3110(int i) {
        C0853 c0853 = this.f2911;
        c0853.f3068 = i;
        c0853.f3067 = this.f2903 != (i == -1) ? -1 : 1;
    }

    /* JADX INFO: renamed from: ˆﹶ, reason: contains not printable characters */
    private void m3111(int i, int i2) {
        for (int i3 = 0; i3 < this.f2905; i3++) {
            if (!this.f2906[i3].f2939.isEmpty()) {
                m3114(this.f2906[i3], i, i2);
            }
        }
    }

    /* JADX INFO: renamed from: ˆﾞ, reason: contains not printable characters */
    private boolean m3112(RecyclerView.C0803 c0803, C0819 c0819) {
        c0819.f2914 = this.f2892 ? m3091(c0803.m2987()) : m3090(c0803.m2987());
        c0819.f2915 = Integer.MIN_VALUE;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX INFO: renamed from: ˈʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m3113(int r5, androidx.recyclerview.widget.RecyclerView.C0803 r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.ˆ r0 = r4.f2911
            r1 = 0
            r0.f3065 = r1
            r0.f3066 = r5
            boolean r0 = r4.m2902()
            r2 = 1
            if (r0 == 0) goto L2f
            int r6 = r6.m2988()
            r0 = -1
            if (r6 == r0) goto L2f
            boolean r0 = r4.f2903
            if (r6 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r0 != r5) goto L26
            androidx.recyclerview.widget.ˊ r5 = r4.f2907
            int r5 = r5.mo3318()
        L24:
            r6 = 0
            goto L31
        L26:
            androidx.recyclerview.widget.ˊ r5 = r4.f2907
            int r5 = r5.mo3318()
            r6 = r5
            r5 = 0
            goto L31
        L2f:
            r5 = 0
            goto L24
        L31:
            boolean r0 = r4.m2956()
            if (r0 == 0) goto L4e
            androidx.recyclerview.widget.ˆ r0 = r4.f2911
            androidx.recyclerview.widget.ˊ r3 = r4.f2907
            int r3 = r3.mo3317()
            int r3 = r3 - r6
            r0.f3069 = r3
            androidx.recyclerview.widget.ˆ r6 = r4.f2911
            androidx.recyclerview.widget.ˊ r0 = r4.f2907
            int r0 = r0.mo3313()
            int r0 = r0 + r5
            r6.f3070 = r0
            goto L5e
        L4e:
            androidx.recyclerview.widget.ˆ r0 = r4.f2911
            androidx.recyclerview.widget.ˊ r3 = r4.f2907
            int r3 = r3.mo3312()
            int r3 = r3 + r5
            r0.f3070 = r3
            androidx.recyclerview.widget.ˆ r5 = r4.f2911
            int r6 = -r6
            r5.f3069 = r6
        L5e:
            androidx.recyclerview.widget.ˆ r5 = r4.f2911
            r5.f3071 = r1
            r5.f3064 = r2
            androidx.recyclerview.widget.ˊ r6 = r4.f2907
            int r6 = r6.mo3315()
            if (r6 != 0) goto L75
            androidx.recyclerview.widget.ˊ r6 = r4.f2907
            int r6 = r6.mo3312()
            if (r6 != 0) goto L75
            r1 = 1
        L75:
            r5.f3072 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m3113(int, androidx.recyclerview.widget.RecyclerView$ᐧᐧ):void");
    }

    /* JADX INFO: renamed from: ˈʿ, reason: contains not printable characters */
    private void m3114(C0826 c0826, int i, int i2) {
        int iM3172 = c0826.m3172();
        if (i == -1) {
            if (c0826.m3177() + iM3172 <= i2) {
                this.f2904.set(c0826.f2943, false);
            }
        } else if (c0826.m3173() - iM3172 >= i2) {
            this.f2904.set(c0826.f2943, false);
        }
    }

    /* JADX INFO: renamed from: ˈˆ, reason: contains not printable characters */
    private int m3115(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0815.InterfaceC0817
    /* JADX INFO: renamed from: ʻ */
    public PointF mo2570(int i) {
        int iM3080 = m3080(i);
        PointF pointF = new PointF();
        if (iM3080 == 0) {
            return null;
        }
        if (this.f2909 == 0) {
            pointF.x = iM3080;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iM3080;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʻי */
    public int mo2500(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return this.f2909 == 0 ? this.f2905 : super.mo2500(c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʻⁱ */
    public boolean mo2572() {
        return this.f2893 != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼʼ */
    public RecyclerView.C0801 mo2501(Context context, AttributeSet attributeSet) {
        return new C0820(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼˉ */
    public void mo2907(int i) {
        super.mo2907(i);
        for (int i2 = 0; i2 < this.f2905; i2++) {
            this.f2906[i2].m3180(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼˊ */
    public void mo2908(int i) {
        super.mo2908(i);
        for (int i2 = 0; i2 < this.f2905; i2++) {
            this.f2906[i2].m3180(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼי */
    public void mo2573(RecyclerView recyclerView, RecyclerView.C0810 c0810) {
        super.mo2573(recyclerView, c0810);
        m2933(this.f2901);
        for (int i = 0; i < this.f2905; i++) {
            this.f2906[i].m3167();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼـ */
    public View mo2502(View view, int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        View viewM2964;
        View viewM3175;
        if (m2954() == 0 || (viewM2964 = m2964(view)) == null) {
            return null;
        }
        m3109();
        int iM3085 = m3085(i);
        if (iM3085 == Integer.MIN_VALUE) {
            return null;
        }
        C0820 c0820 = (C0820) viewM2964.getLayoutParams();
        boolean z = c0820.f2922;
        C0826 c0826 = c0820.f2921;
        int iM3123 = iM3085 == 1 ? m3123() : m3122();
        m3113(iM3123, c0803);
        m3110(iM3085);
        C0853 c0853 = this.f2911;
        c0853.f3066 = c0853.f3067 + iM3123;
        c0853.f3065 = (int) (this.f2907.mo3318() * 0.33333334f);
        C0853 c08532 = this.f2911;
        c08532.f3071 = true;
        c08532.f3064 = false;
        m3089(c0810, c08532, c0803);
        this.f2892 = this.f2903;
        if (!z && (viewM3175 = c0826.m3175(iM3123, iM3085)) != null && viewM3175 != viewM2964) {
            return viewM3175;
        }
        if (m3103(iM3085)) {
            for (int i2 = this.f2905 - 1; i2 >= 0; i2--) {
                View viewM31752 = this.f2906[i2].m3175(iM3123, iM3085);
                if (viewM31752 != null && viewM31752 != viewM2964) {
                    return viewM31752;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.f2905; i3++) {
                View viewM31753 = this.f2906[i3].m3175(iM3123, iM3085);
                if (viewM31753 != null && viewM31753 != viewM2964) {
                    return viewM31753;
                }
            }
        }
        boolean z2 = (this.f2912 ^ true) == (iM3085 == -1);
        if (!z) {
            View viewMo2571 = mo2571(z2 ? c0826.m3168() : c0826.m3169());
            if (viewMo2571 != null && viewMo2571 != viewM2964) {
                return viewMo2571;
            }
        }
        if (m3103(iM3085)) {
            for (int i4 = this.f2905 - 1; i4 >= 0; i4--) {
                if (i4 != c0826.f2943) {
                    View viewMo25712 = mo2571(z2 ? this.f2906[i4].m3168() : this.f2906[i4].m3169());
                    if (viewMo25712 != null && viewMo25712 != viewM2964) {
                        return viewMo25712;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f2905; i5++) {
                View viewMo25713 = mo2571(z2 ? this.f2906[i5].m3168() : this.f2906[i5].m3169());
                if (viewMo25713 != null && viewMo25713 != viewM2964) {
                    return viewMo25713;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼٴ */
    public void mo2574(AccessibilityEvent accessibilityEvent) {
        super.mo2574(accessibilityEvent);
        if (m2954() > 0) {
            View viewM3120 = m3120(false);
            View viewM3119 = m3119(false);
            if (viewM3120 == null || viewM3119 == null) {
                return;
            }
            int iM2890 = m2890(viewM3120);
            int iM28902 = m2890(viewM3119);
            if (iM2890 < iM28902) {
                accessibilityEvent.setFromIndex(iM2890);
                accessibilityEvent.setToIndex(iM28902);
            } else {
                accessibilityEvent.setFromIndex(iM28902);
                accessibilityEvent.setToIndex(iM2890);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼᵢ */
    public void mo2503(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803, View view, C3968 c3968) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0820)) {
            super.m2916(view, c3968);
            return;
        }
        C0820 c0820 = (C0820) layoutParams;
        if (this.f2909 == 0) {
            c3968.m8737(C3968.C3971.m8801(c0820.m3139(), c0820.f2922 ? this.f2905 : 1, -1, -1, false, false));
        } else {
            c3968.m8737(C3968.C3971.m8801(-1, -1, c0820.m3139(), c0820.f2922 ? this.f2905 : 1, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼﹳ */
    public void mo2504(RecyclerView recyclerView, int i, int i2) {
        m3099(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼﹶ */
    public void mo2505(RecyclerView recyclerView) {
        this.f2890.m3145();
        m2939();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʼﾞ */
    public void mo2506(RecyclerView recyclerView, int i, int i2, int i3) {
        m3099(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʻ */
    public void mo2507(RecyclerView recyclerView, int i, int i2) {
        m3099(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʽ */
    public RecyclerView.C0801 mo2508() {
        return this.f2909 == 0 ? new C0820(-2, -1) : new C0820(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʾ */
    public void mo2509(RecyclerView recyclerView, int i, int i2, Object obj) {
        m3099(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽʿ */
    public void mo2510(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        m3102(c0810, c0803, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˆ */
    public void mo2511(RecyclerView.C0803 c0803) {
        super.mo2511(c0803);
        this.f2889 = -1;
        this.f2891 = Integer.MIN_VALUE;
        this.f2894 = null;
        this.f2898.m3137();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˋ */
    public void mo2575(Parcelable parcelable) {
        if (parcelable instanceof C0824) {
            this.f2894 = (C0824) parcelable;
            m2939();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˎ */
    public Parcelable mo2576() {
        int iM3178;
        int iMo3317;
        int[] iArr;
        if (this.f2894 != null) {
            return new C0824(this.f2894);
        }
        C0824 c0824 = new C0824();
        c0824.f2936 = this.f2912;
        c0824.f2937 = this.f2892;
        c0824.f2938 = this.f2902;
        C0821 c0821 = this.f2890;
        if (c0821 == null || (iArr = c0821.f2923) == null) {
            c0824.f2933 = 0;
        } else {
            c0824.f2934 = iArr;
            c0824.f2933 = iArr.length;
            c0824.f2935 = c0821.f2924;
        }
        if (m2954() > 0) {
            c0824.f2929 = this.f2892 ? m3123() : m3122();
            c0824.f2930 = m3121();
            int i = this.f2905;
            c0824.f2931 = i;
            c0824.f2932 = new int[i];
            for (int i2 = 0; i2 < this.f2905; i2++) {
                if (this.f2892) {
                    iM3178 = this.f2906[i2].m3174(Integer.MIN_VALUE);
                    if (iM3178 != Integer.MIN_VALUE) {
                        iMo3317 = this.f2907.mo3313();
                        iM3178 -= iMo3317;
                    }
                } else {
                    iM3178 = this.f2906[i2].m3178(Integer.MIN_VALUE);
                    if (iM3178 != Integer.MIN_VALUE) {
                        iMo3317 = this.f2907.mo3317();
                        iM3178 -= iMo3317;
                    }
                }
                c0824.f2932[i2] = iM3178;
            }
        } else {
            c0824.f2929 = -1;
            c0824.f2930 = -1;
            c0824.f2931 = 0;
        }
        return c0824;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʽˏ */
    public void mo2923(int i) {
        if (i == 0) {
            m3118();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˆ */
    public int mo2512(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return m3128(i, c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˈ */
    public void mo2577(int i) {
        C0824 c0824 = this.f2894;
        if (c0824 != null && c0824.f2929 != i) {
            c0824.m3159();
        }
        this.f2889 = i;
        this.f2891 = Integer.MIN_VALUE;
        m2939();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˉ */
    public int mo2513(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return m3128(i, c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾˏ */
    public void mo2514(Rect rect, int i, int i2) {
        int iM2879;
        int iM28792;
        int iM2887 = m2887() + m2888();
        int iM2889 = m2889() + m2886();
        if (this.f2909 == 1) {
            iM28792 = RecyclerView.AbstractC0796.m2879(i2, rect.height() + iM2889, m2884());
            iM2879 = RecyclerView.AbstractC0796.m2879(i, (this.f2910 * this.f2905) + iM2887, m2885());
        } else {
            iM2879 = RecyclerView.AbstractC0796.m2879(i, rect.width() + iM2887, m2885());
            iM28792 = RecyclerView.AbstractC0796.m2879(i2, (this.f2910 * this.f2905) + iM2889, m2884());
        }
        m2944(iM2879, iM28792);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾᴵ */
    public void mo2579(RecyclerView recyclerView, RecyclerView.C0803 c0803, int i) {
        C0854 c0854 = new C0854(recyclerView.getContext());
        c0854.m3069(i);
        m2949(c0854);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾᵢ */
    public boolean mo2515() {
        return this.f2894 == null;
    }

    /* JADX INFO: renamed from: ʾﹶ, reason: contains not printable characters */
    boolean m3116() {
        int iM3174 = this.f2906[0].m3174(Integer.MIN_VALUE);
        for (int i = 1; i < this.f2905; i++) {
            if (this.f2906[i].m3174(Integer.MIN_VALUE) != iM3174) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ʾﾞ, reason: contains not printable characters */
    boolean m3117() {
        int iM3178 = this.f2906[0].m3178(Integer.MIN_VALUE);
        for (int i = 1; i < this.f2905; i++) {
            if (this.f2906[i].m3178(Integer.MIN_VALUE) != iM3178) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    boolean m3118() {
        int iM3122;
        int iM3123;
        if (m2954() == 0 || this.f2893 == 0 || !m2898()) {
            return false;
        }
        if (this.f2903) {
            iM3122 = m3123();
            iM3123 = m3122();
        } else {
            iM3122 = m3122();
            iM3123 = m3123();
        }
        if (iM3122 == 0 && m3124() != null) {
            this.f2890.m3145();
            m2940();
            m2939();
            return true;
        }
        if (!this.f2897) {
            return false;
        }
        int i = this.f2903 ? -1 : 1;
        int i2 = iM3123 + 1;
        C0821.C0822 c0822M3148 = this.f2890.m3148(iM3122, i2, i, true);
        if (c0822M3148 == null) {
            this.f2897 = false;
            this.f2890.m3147(i2);
            return false;
        }
        C0821.C0822 c0822M31482 = this.f2890.m3148(iM3122, c0822M3148.f2925, i * (-1), true);
        if (c0822M31482 == null) {
            this.f2890.m3147(c0822M3148.f2925);
        } else {
            this.f2890.m3147(c0822M31482.f2925 + 1);
        }
        m2940();
        m2939();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʿʿ */
    public RecyclerView.C0801 mo2517(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0820((ViewGroup.MarginLayoutParams) layoutParams) : new C0820(layoutParams);
    }

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    View m3119(boolean z) {
        int iMo3317 = this.f2907.mo3317();
        int iMo3313 = this.f2907.mo3313();
        View view = null;
        for (int iM2954 = m2954() - 1; iM2954 >= 0; iM2954--) {
            View viewM2952 = m2952(iM2954);
            int iMo3311 = this.f2907.mo3311(viewM2952);
            int iMo3308 = this.f2907.mo3308(viewM2952);
            if (iMo3308 > iMo3317 && iMo3311 < iMo3313) {
                if (iMo3308 <= iMo3313 || !z) {
                    return viewM2952;
                }
                if (view == null) {
                    view = viewM2952;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    View m3120(boolean z) {
        int iMo3317 = this.f2907.mo3317();
        int iMo3313 = this.f2907.mo3313();
        int iM2954 = m2954();
        View view = null;
        for (int i = 0; i < iM2954; i++) {
            View viewM2952 = m2952(i);
            int iMo3311 = this.f2907.mo3311(viewM2952);
            if (this.f2907.mo3308(viewM2952) > iMo3317 && iMo3311 < iMo3313) {
                if (iMo3311 >= iMo3317 || !z) {
                    return viewM2952;
                }
                if (view == null) {
                    view = viewM2952;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    int m3121() {
        View viewM3119 = this.f2903 ? m3119(true) : m3120(true);
        if (viewM3119 == null) {
            return -1;
        }
        return m2890(viewM3119);
    }

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    int m3122() {
        if (m2954() == 0) {
            return 0;
        }
        return m2890(m2952(0));
    }

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    int m3123() {
        int iM2954 = m2954();
        if (iM2954 == 0) {
            return 0;
        }
        return m2890(m2952(iM2954 - 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX INFO: renamed from: ˆʾ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.view.View m3124() {
        /*
            r12 = this;
            int r0 = r12.m2954()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f2905
            r2.<init>(r3)
            int r3 = r12.f2905
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.f2909
            r6 = -1
            if (r3 != r5) goto L21
            boolean r3 = r12.m3126()
            if (r3 == 0) goto L21
            r3 = 1
            goto L22
        L21:
            r3 = -1
        L22:
            boolean r7 = r12.f2903
            if (r7 == 0) goto L28
            r0 = -1
            goto L29
        L28:
            r1 = 0
        L29:
            if (r1 >= r0) goto L2c
            r6 = 1
        L2c:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.m2952(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ʽ r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C0820) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ˆ r9 = r8.f2921
            int r9 = r9.f2943
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ˆ r9 = r8.f2921
            boolean r9 = r12.m3081(r9)
            if (r9 == 0) goto L4b
            return r7
        L4b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ˆ r9 = r8.f2921
            int r9 = r9.f2943
            r2.clear(r9)
        L52:
            boolean r9 = r8.f2922
            if (r9 == 0) goto L57
            goto La2
        L57:
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.m2952(r9)
            boolean r10 = r12.f2903
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.ˊ r10 = r12.f2907
            int r10 = r10.mo3308(r7)
            androidx.recyclerview.widget.ˊ r11 = r12.f2907
            int r11 = r11.mo3308(r9)
            if (r10 >= r11) goto L72
            return r7
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.ˊ r10 = r12.f2907
            int r10 = r10.mo3311(r7)
            androidx.recyclerview.widget.ˊ r11 = r12.f2907
            int r11 = r11.mo3311(r9)
            if (r10 <= r11) goto L84
            return r7
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ʽ r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C0820) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ˆ r8 = r8.f2921
            int r8 = r8.f2943
            androidx.recyclerview.widget.StaggeredGridLayoutManager$ˆ r9 = r9.f2921
            int r9 = r9.f2943
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = 1
            goto L9a
        L99:
            r8 = 0
        L9a:
            if (r3 >= 0) goto L9e
            r9 = 1
            goto L9f
        L9e:
            r9 = 0
        L9f:
            if (r8 == r9) goto La2
            return r7
        La2:
            int r1 = r1 + r6
            goto L2c
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m3124():android.view.View");
    }

    /* JADX INFO: renamed from: ˆʿ, reason: contains not printable characters */
    public void m3125() {
        this.f2890.m3145();
        m2939();
    }

    /* JADX INFO: renamed from: ˆˈ, reason: contains not printable characters */
    boolean m3126() {
        return m2882() == 1;
    }

    /* JADX INFO: renamed from: ˆˏ, reason: contains not printable characters */
    void m3127(int i, RecyclerView.C0803 c0803) {
        int iM3122;
        int i2;
        if (i > 0) {
            iM3122 = m3123();
            i2 = 1;
        } else {
            iM3122 = m3122();
            i2 = -1;
        }
        this.f2911.f3064 = true;
        m3113(iM3122, c0803);
        m3110(i2);
        C0853 c0853 = this.f2911;
        c0853.f3066 = iM3122 + c0853.f3067;
        c0853.f3065 = Math.abs(i);
    }

    /* JADX INFO: renamed from: ˆᵎ, reason: contains not printable characters */
    int m3128(int i, RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        if (m2954() == 0 || i == 0) {
            return 0;
        }
        m3127(i, c0803);
        int iM3089 = m3089(c0810, this.f2911, c0803);
        if (this.f2911.f3065 >= iM3089) {
            i = i < 0 ? -iM3089 : iM3089;
        }
        this.f2907.mo3322(-i);
        this.f2892 = this.f2903;
        C0853 c0853 = this.f2911;
        c0853.f3065 = 0;
        m3105(c0810, c0853);
        return i;
    }

    /* JADX INFO: renamed from: ˆᵢ, reason: contains not printable characters */
    public void m3129(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo2599(null);
        if (i == this.f2909) {
            return;
        }
        this.f2909 = i;
        AbstractC0857 abstractC0857 = this.f2907;
        this.f2907 = this.f2908;
        this.f2908 = abstractC0857;
        m2939();
    }

    /* JADX INFO: renamed from: ˆⁱ, reason: contains not printable characters */
    public void m3130(boolean z) {
        mo2599(null);
        C0824 c0824 = this.f2894;
        if (c0824 != null && c0824.f2936 != z) {
            c0824.f2936 = z;
        }
        this.f2912 = z;
        m2939();
    }

    /* JADX INFO: renamed from: ˆﹳ, reason: contains not printable characters */
    public void m3131(int i) {
        mo2599(null);
        if (i != this.f2905) {
            m3125();
            this.f2905 = i;
            this.f2904 = new BitSet(this.f2905);
            this.f2906 = new C0826[this.f2905];
            for (int i2 = 0; i2 < this.f2905; i2++) {
                this.f2906[i2] = new C0826(i2);
            }
            m2939();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˈ */
    public void mo2599(String str) {
        if (this.f2894 == null) {
            super.mo2599(str);
        }
    }

    /* JADX INFO: renamed from: ˈʻ, reason: contains not printable characters */
    boolean m3132(RecyclerView.C0803 c0803, C0819 c0819) {
        int i;
        if (!c0803.m2990() && (i = this.f2889) != -1) {
            if (i >= 0 && i < c0803.m2987()) {
                C0824 c0824 = this.f2894;
                if (c0824 == null || c0824.f2929 == -1 || c0824.f2931 < 1) {
                    View viewMo2571 = mo2571(this.f2889);
                    if (viewMo2571 != null) {
                        c0819.f2914 = this.f2903 ? m3123() : m3122();
                        if (this.f2891 != Integer.MIN_VALUE) {
                            if (c0819.f2916) {
                                c0819.f2915 = (this.f2907.mo3313() - this.f2891) - this.f2907.mo3308(viewMo2571);
                            } else {
                                c0819.f2915 = (this.f2907.mo3317() + this.f2891) - this.f2907.mo3311(viewMo2571);
                            }
                            return true;
                        }
                        if (this.f2907.mo3309(viewMo2571) > this.f2907.mo3318()) {
                            c0819.f2915 = c0819.f2916 ? this.f2907.mo3313() : this.f2907.mo3317();
                            return true;
                        }
                        int iMo3311 = this.f2907.mo3311(viewMo2571) - this.f2907.mo3317();
                        if (iMo3311 < 0) {
                            c0819.f2915 = -iMo3311;
                            return true;
                        }
                        int iMo3313 = this.f2907.mo3313() - this.f2907.mo3308(viewMo2571);
                        if (iMo3313 < 0) {
                            c0819.f2915 = iMo3313;
                            return true;
                        }
                        c0819.f2915 = Integer.MIN_VALUE;
                    } else {
                        int i2 = this.f2889;
                        c0819.f2914 = i2;
                        int i3 = this.f2891;
                        if (i3 == Integer.MIN_VALUE) {
                            c0819.f2916 = m3080(i2) == 1;
                            c0819.m3135();
                        } else {
                            c0819.m3136(i3);
                        }
                        c0819.f2917 = true;
                    }
                } else {
                    c0819.f2915 = Integer.MIN_VALUE;
                    c0819.f2914 = this.f2889;
                }
                return true;
            }
            this.f2889 = -1;
            this.f2891 = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: ˈʼ, reason: contains not printable characters */
    void m3133(RecyclerView.C0803 c0803, C0819 c0819) {
        if (m3132(c0803, c0819) || m3112(c0803, c0819)) {
            return;
        }
        c0819.m3135();
        c0819.f2914 = 0;
    }

    /* JADX INFO: renamed from: ˈʾ, reason: contains not printable characters */
    void m3134(int i) {
        this.f2910 = i / this.f2905;
        this.f2896 = View.MeasureSpec.makeMeasureSpec(i, this.f2908.mo3315());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˎ */
    public boolean mo2600() {
        return this.f2909 == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˏ */
    public boolean mo2601() {
        return this.f2909 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˏˏ */
    public int mo2525(RecyclerView.C0810 c0810, RecyclerView.C0803 c0803) {
        return this.f2909 == 1 ? this.f2905 : super.mo2525(c0810, c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ˑ */
    public boolean mo2526(RecyclerView.C0801 c0801) {
        return c0801 instanceof C0820;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ـ */
    public void mo2602(int i, int i2, RecyclerView.C0803 c0803, RecyclerView.AbstractC0796.InterfaceC0799 interfaceC0799) {
        int iM3174;
        int iM3178;
        if (this.f2909 != 0) {
            i = i2;
        }
        if (m2954() == 0 || i == 0) {
            return;
        }
        m3127(i, c0803);
        int[] iArr = this.f2899;
        if (iArr == null || iArr.length < this.f2905) {
            this.f2899 = new int[this.f2905];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f2905; i4++) {
            C0853 c0853 = this.f2911;
            if (c0853.f3067 == -1) {
                iM3174 = c0853.f3069;
                iM3178 = this.f2906[i4].m3178(iM3174);
            } else {
                iM3174 = this.f2906[i4].m3174(c0853.f3070);
                iM3178 = this.f2911.f3070;
            }
            int i5 = iM3174 - iM3178;
            if (i5 >= 0) {
                this.f2899[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.f2899, 0, i3);
        for (int i6 = 0; i6 < i3 && this.f2911.m3286(c0803); i6++) {
            interfaceC0799.mo2979(this.f2911.f3066, this.f2899[i6]);
            C0853 c08532 = this.f2911;
            c08532.f3066 += c08532.f3067;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᐧ */
    public int mo2604(RecyclerView.C0803 c0803) {
        return m3082(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᴵ */
    public int mo2527(RecyclerView.C0803 c0803) {
        return m3083(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵎ */
    public int mo2528(RecyclerView.C0803 c0803) {
        return m3084(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵔ */
    public int mo2605(RecyclerView.C0803 c0803) {
        return m3082(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ᵢ */
    public int mo2529(RecyclerView.C0803 c0803) {
        return m3083(c0803);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ⁱ */
    public int mo2530(RecyclerView.C0803 c0803) {
        return m3084(c0803);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ, reason: contains not printable characters */
    static class C0821 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int[] f2923;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        List<C0822> f2924;

        C0821() {
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private int m3141(int i) {
            if (this.f2924 == null) {
                return -1;
            }
            C0822 c0822M3149 = m3149(i);
            if (c0822M3149 != null) {
                this.f2924.remove(c0822M3149);
            }
            int size = this.f2924.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.f2924.get(i2).f2925 >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            C0822 c0822 = this.f2924.get(i2);
            this.f2924.remove(i2);
            return c0822.f2925;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private void m3142(int i, int i2) {
            List<C0822> list = this.f2924;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0822 c0822 = this.f2924.get(size);
                int i3 = c0822.f2925;
                if (i3 >= i) {
                    c0822.f2925 = i3 + i2;
                }
            }
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private void m3143(int i, int i2) {
            List<C0822> list = this.f2924;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                C0822 c0822 = this.f2924.get(size);
                int i4 = c0822.f2925;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f2924.remove(size);
                    } else {
                        c0822.f2925 = i4 - i2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m3144(C0822 c0822) {
            if (this.f2924 == null) {
                this.f2924 = new ArrayList();
            }
            int size = this.f2924.size();
            for (int i = 0; i < size; i++) {
                C0822 c08222 = this.f2924.get(i);
                if (c08222.f2925 == c0822.f2925) {
                    this.f2924.remove(i);
                }
                if (c08222.f2925 >= c0822.f2925) {
                    this.f2924.add(i, c0822);
                    return;
                }
            }
            this.f2924.add(c0822);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m3145() {
            int[] iArr = this.f2923;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f2924 = null;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m3146(int i) {
            int[] iArr = this.f2923;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f2923 = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[m3155(i)];
                this.f2923 = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f2923;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int m3147(int i) {
            List<C0822> list = this.f2924;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f2924.get(size).f2925 >= i) {
                        this.f2924.remove(size);
                    }
                }
            }
            return m3151(i);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public C0822 m3148(int i, int i2, int i3, boolean z) {
            List<C0822> list = this.f2924;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0822 c0822 = this.f2924.get(i4);
                int i5 = c0822.f2925;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || c0822.f2926 == i3 || (z && c0822.f2928))) {
                    return c0822;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public C0822 m3149(int i) {
            List<C0822> list = this.f2924;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                C0822 c0822 = this.f2924.get(size);
                if (c0822.f2925 == i) {
                    return c0822;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        int m3150(int i) {
            int[] iArr = this.f2923;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        int m3151(int i) {
            int[] iArr = this.f2923;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iM3141 = m3141(i);
            if (iM3141 == -1) {
                int[] iArr2 = this.f2923;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f2923.length;
            }
            int i2 = iM3141 + 1;
            Arrays.fill(this.f2923, i, i2, -1);
            return i2;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        void m3152(int i, int i2) {
            int[] iArr = this.f2923;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m3146(i3);
            int[] iArr2 = this.f2923;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f2923, i, i3, -1);
            m3142(i, i2);
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        void m3153(int i, int i2) {
            int[] iArr = this.f2923;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            m3146(i3);
            int[] iArr2 = this.f2923;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f2923;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m3143(i, i2);
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        void m3154(int i, C0826 c0826) {
            m3146(i);
            this.f2923[i] = c0826.f2943;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        int m3155(int i) {
            int length = this.f2923.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ$ʻ, reason: contains not printable characters */
        @SuppressLint({"BanParcelableUsage"})
        static class C0822 implements Parcelable {
            public static final Parcelable.Creator<C0822> CREATOR = new C0823();

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            int f2925;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            int f2926;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            int[] f2927;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            boolean f2928;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$ʾ$ʻ$ʻ, reason: contains not printable characters */
            static class C0823 implements Parcelable.Creator<C0822> {
                C0823() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public C0822 createFromParcel(Parcel parcel) {
                    return new C0822(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public C0822[] newArray(int i) {
                    return new C0822[i];
                }
            }

            C0822(Parcel parcel) {
                this.f2925 = parcel.readInt();
                this.f2926 = parcel.readInt();
                this.f2928 = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.f2927 = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f2925 + ", mGapDir=" + this.f2926 + ", mHasUnwantedGapAfter=" + this.f2928 + ", mGapPerSpan=" + Arrays.toString(this.f2927) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f2925);
                parcel.writeInt(this.f2926);
                parcel.writeInt(this.f2928 ? 1 : 0);
                int[] iArr = this.f2927;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f2927);
                }
            }

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            int m3156(int i) {
                int[] iArr = this.f2927;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            C0822() {
            }
        }
    }
}
