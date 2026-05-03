package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0857 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final RecyclerView.AbstractC0796 f3082;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f3083;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final Rect f3084;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ˊ$ʻ, reason: contains not printable characters */
    static class C0858 extends AbstractC0857 {
        C0858(RecyclerView.AbstractC0796 abstractC0796) {
            super(abstractC0796, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ʾ */
        public int mo3308(View view) {
            return this.f3082.m2967(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0801) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ʿ */
        public int mo3309(View view) {
            RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
            return this.f3082.m2965(view) + ((ViewGroup.MarginLayoutParams) c0801).leftMargin + ((ViewGroup.MarginLayoutParams) c0801).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˆ */
        public int mo3310(View view) {
            RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
            return this.f3082.m2960(view) + ((ViewGroup.MarginLayoutParams) c0801).topMargin + ((ViewGroup.MarginLayoutParams) c0801).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˈ */
        public int mo3311(View view) {
            return this.f3082.m2966(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0801) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˉ */
        public int mo3312() {
            return this.f3082.m2895();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˊ */
        public int mo3313() {
            return this.f3082.m2895() - this.f3082.m2888();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˋ */
        public int mo3314() {
            return this.f3082.m2888();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˎ */
        public int mo3315() {
            return this.f3082.m2896();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˏ */
        public int mo3316() {
            return this.f3082.m2972();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˑ */
        public int mo3317() {
            return this.f3082.m2887();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: י */
        public int mo3318() {
            return (this.f3082.m2895() - this.f3082.m2887()) - this.f3082.m2888();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ٴ */
        public int mo3320(View view) {
            this.f3082.m2894(view, true, this.f3084);
            return this.f3084.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ᐧ */
        public int mo3321(View view) {
            this.f3082.m2894(view, true, this.f3084);
            return this.f3084.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ᴵ */
        public void mo3322(int i) {
            this.f3082.mo2907(i);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ˊ$ʼ, reason: contains not printable characters */
    static class C0859 extends AbstractC0857 {
        C0859(RecyclerView.AbstractC0796 abstractC0796) {
            super(abstractC0796, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ʾ */
        public int mo3308(View view) {
            return this.f3082.m2958(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0801) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ʿ */
        public int mo3309(View view) {
            RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
            return this.f3082.m2960(view) + ((ViewGroup.MarginLayoutParams) c0801).topMargin + ((ViewGroup.MarginLayoutParams) c0801).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˆ */
        public int mo3310(View view) {
            RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
            return this.f3082.m2965(view) + ((ViewGroup.MarginLayoutParams) c0801).leftMargin + ((ViewGroup.MarginLayoutParams) c0801).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˈ */
        public int mo3311(View view) {
            return this.f3082.m2968(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0801) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˉ */
        public int mo3312() {
            return this.f3082.m2962();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˊ */
        public int mo3313() {
            return this.f3082.m2962() - this.f3082.m2886();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˋ */
        public int mo3314() {
            return this.f3082.m2886();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˎ */
        public int mo3315() {
            return this.f3082.m2972();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˏ */
        public int mo3316() {
            return this.f3082.m2896();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ˑ */
        public int mo3317() {
            return this.f3082.m2889();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: י */
        public int mo3318() {
            return (this.f3082.m2962() - this.f3082.m2889()) - this.f3082.m2886();
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ٴ */
        public int mo3320(View view) {
            this.f3082.m2894(view, true, this.f3084);
            return this.f3084.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ᐧ */
        public int mo3321(View view) {
            this.f3082.m2894(view, true, this.f3084);
            return this.f3084.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC0857
        /* JADX INFO: renamed from: ᴵ */
        public void mo3322(int i) {
            this.f3082.mo2908(i);
        }
    }

    /* synthetic */ AbstractC0857(RecyclerView.AbstractC0796 abstractC0796, C0858 c0858) {
        this(abstractC0796);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static AbstractC0857 m3305(RecyclerView.AbstractC0796 abstractC0796) {
        return new C0858(abstractC0796);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static AbstractC0857 m3306(RecyclerView.AbstractC0796 abstractC0796, int i) {
        if (i == 0) {
            return m3305(abstractC0796);
        }
        if (i == 1) {
            return m3307(abstractC0796);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static AbstractC0857 m3307(RecyclerView.AbstractC0796 abstractC0796) {
        return new C0859(abstractC0796);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public abstract int mo3308(View view);

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public abstract int mo3309(View view);

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public abstract int mo3310(View view);

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public abstract int mo3311(View view);

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public abstract int mo3312();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public abstract int mo3313();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public abstract int mo3314();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public abstract int mo3315();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public abstract int mo3316();

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public abstract int mo3317();

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public abstract int mo3318();

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public int m3319() {
        if (Integer.MIN_VALUE == this.f3083) {
            return 0;
        }
        return mo3318() - this.f3083;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public abstract int mo3320(View view);

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public abstract int mo3321(View view);

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public abstract void mo3322(int i);

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m3323() {
        this.f3083 = mo3318();
    }

    private AbstractC0857(RecyclerView.AbstractC0796 abstractC0796) {
        this.f3083 = Integer.MIN_VALUE;
        this.f3084 = new Rect();
        this.f3082 = abstractC0796;
    }
}
