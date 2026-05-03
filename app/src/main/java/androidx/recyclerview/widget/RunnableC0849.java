package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import org.tukaani.xz.common.Util;
import p126.C4227;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0849 implements Runnable {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static final ThreadLocal<RunnableC0849> f3049 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static Comparator<C0852> f3050 = new C0850();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    long f3052;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    long f3053;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    ArrayList<RecyclerView> f3051 = new ArrayList<>();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private ArrayList<C0852> f3054 = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʿ$ʻ, reason: contains not printable characters */
    static class C0850 implements Comparator<C0852> {
        C0850() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C0852 c0852, C0852 c08522) {
            RecyclerView recyclerView = c0852.f3062;
            if ((recyclerView == null) != (c08522.f3062 == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = c0852.f3059;
            if (z != c08522.f3059) {
                return z ? -1 : 1;
            }
            int i = c08522.f3060 - c0852.f3060;
            if (i != 0) {
                return i;
            }
            int i2 = c0852.f3061 - c08522.f3061;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʿ$ʼ, reason: contains not printable characters */
    @SuppressLint({"VisibleForTests"})
    static class C0851 implements RecyclerView.AbstractC0796.InterfaceC0799 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f3055;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f3056;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int[] f3057;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f3058;

        C0851() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0796.InterfaceC0799
        /* JADX INFO: renamed from: ʻ */
        public void mo2979(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f3058;
            int i4 = i3 * 2;
            int[] iArr = this.f3057;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f3057 = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.f3057 = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f3057;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.f3058++;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m3281() {
            int[] iArr = this.f3057;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3058 = 0;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m3282(RecyclerView recyclerView, boolean z) {
            this.f3058 = 0;
            int[] iArr = this.f3057;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC0796 abstractC0796 = recyclerView.f2745;
            if (recyclerView.f2743 == null || abstractC0796 == null || !abstractC0796.m2899()) {
                return;
            }
            if (z) {
                if (!recyclerView.f2727.m3202()) {
                    abstractC0796.mo2603(recyclerView.f2743.mo2818(), this);
                }
            } else if (!recyclerView.m2671()) {
                abstractC0796.mo2602(this.f3055, this.f3056, recyclerView.f2705, this);
            }
            int i = this.f3058;
            if (i > abstractC0796.f2825) {
                abstractC0796.f2825 = i;
                abstractC0796.f2826 = z;
                recyclerView.f2723.m3027();
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean m3283(int i) {
            if (this.f3057 != null) {
                int i2 = this.f3058 * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f3057[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m3284(int i, int i2) {
            this.f3055 = i;
            this.f3056 = i2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʿ$ʽ, reason: contains not printable characters */
    static class C0852 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean f3059;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f3060;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f3061;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public RecyclerView f3062;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f3063;

        C0852() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m3285() {
            this.f3059 = false;
            this.f3060 = 0;
            this.f3061 = 0;
            this.f3062 = null;
            this.f3063 = 0;
        }
    }

    RunnableC0849() {
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m3270() {
        C0852 c0852;
        int size = this.f3051.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f3051.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f2704.m3282(recyclerView, false);
                i += recyclerView.f2704.f3058;
            }
        }
        this.f3054.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f3051.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0851 c0851 = recyclerView2.f2704;
                int iAbs = Math.abs(c0851.f3055) + Math.abs(c0851.f3056);
                for (int i5 = 0; i5 < c0851.f3058 * 2; i5 += 2) {
                    if (i3 >= this.f3054.size()) {
                        c0852 = new C0852();
                        this.f3054.add(c0852);
                    } else {
                        c0852 = this.f3054.get(i3);
                    }
                    int[] iArr = c0851.f3057;
                    int i6 = iArr[i5 + 1];
                    c0852.f3059 = i6 <= iAbs;
                    c0852.f3060 = iAbs;
                    c0852.f3061 = i6;
                    c0852.f3062 = recyclerView2;
                    c0852.f3063 = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f3054, f3050);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m3271(C0852 c0852, long j) {
        RecyclerView.AbstractC0781 abstractC0781M3275 = m3275(c0852.f3062, c0852.f3063, c0852.f3059 ? Util.VLI_MAX : j);
        if (abstractC0781M3275 == null || abstractC0781M3275.f2780 == null || !abstractC0781M3275.m2784() || abstractC0781M3275.m2785()) {
            return;
        }
        m3274(abstractC0781M3275.f2780.get(), j);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m3272(long j) {
        for (int i = 0; i < this.f3054.size(); i++) {
            C0852 c0852 = this.f3054.get(i);
            if (c0852.f3062 == null) {
                return;
            }
            m3271(c0852, j);
            c0852.m3285();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static boolean m3273(RecyclerView recyclerView, int i) {
        int iM3219 = recyclerView.f2729.m3219();
        for (int i2 = 0; i2 < iM3219; i2++) {
            RecyclerView.AbstractC0781 abstractC0781M2623 = RecyclerView.m2623(recyclerView.f2729.m3218(i2));
            if (abstractC0781M2623.f2781 == i && !abstractC0781M2623.m2785()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m3274(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f2724 && recyclerView.f2729.m3219() != 0) {
            recyclerView.m2695();
        }
        C0851 c0851 = recyclerView.f2704;
        c0851.m3282(recyclerView, true);
        if (c0851.f3058 != 0) {
            try {
                C4227.m9505("RV Nested Prefetch");
                recyclerView.f2705.m2991(recyclerView.f2743);
                for (int i = 0; i < c0851.f3058 * 2; i += 2) {
                    m3275(recyclerView, c0851.f3057[i], j);
                }
            } finally {
                C4227.m9506();
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private RecyclerView.AbstractC0781 m3275(RecyclerView recyclerView, int i, long j) {
        if (m3273(recyclerView, i)) {
            return null;
        }
        RecyclerView.C0810 c0810 = recyclerView.f2723;
        try {
            recyclerView.m2687();
            RecyclerView.AbstractC0781 abstractC0781M3025 = c0810.m3025(i, false, j);
            if (abstractC0781M3025 != null) {
                if (!abstractC0781M3025.m2784() || abstractC0781M3025.m2785()) {
                    c0810.m3015(abstractC0781M3025, false);
                } else {
                    c0810.m3041(abstractC0781M3025.f2779);
                }
            }
            recyclerView.m2689(false);
            return abstractC0781M3025;
        } catch (Throwable th) {
            recyclerView.m2689(false);
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C4227.m9505("RV Prefetch");
            if (!this.f3051.isEmpty()) {
                int size = this.f3051.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f3051.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m3278(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f3053);
                    this.f3052 = 0L;
                    C4227.m9506();
                }
            }
        } finally {
            this.f3052 = 0L;
            C4227.m9506();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m3276(RecyclerView recyclerView) {
        this.f3051.add(recyclerView);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m3277(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f3052 == 0) {
            this.f3052 = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f2704.m3284(i, i2);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m3278(long j) {
        m3270();
        m3272(j);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m3279(RecyclerView recyclerView) {
        this.f3051.remove(recyclerView);
    }
}
