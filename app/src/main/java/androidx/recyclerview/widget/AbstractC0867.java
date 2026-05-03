package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0867 extends RecyclerView.AbstractC0804 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    RecyclerView f3093;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Scroller f3094;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final RecyclerView.AbstractC0807 f3095 = new C0868();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ـ$ʻ, reason: contains not printable characters */
    class C0868 extends RecyclerView.AbstractC0807 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f3096 = false;

        C0868() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807
        /* JADX INFO: renamed from: ʻ */
        public void mo2997(RecyclerView recyclerView, int i) {
            super.mo2997(recyclerView, i);
            if (i == 0 && this.f3096) {
                this.f3096 = false;
                AbstractC0867.this.m3368();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807
        /* JADX INFO: renamed from: ʼ */
        public void mo2998(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f3096 = true;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m3363() {
        this.f3093.m2699(this.f3095);
        this.f3093.setOnFlingListener(null);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m3364() throws IllegalStateException {
        if (this.f3093.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f3093.m2727(this.f3095);
        this.f3093.setOnFlingListener(this);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean m3365(RecyclerView.AbstractC0796 abstractC0796, int i, int i2) {
        RecyclerView.AbstractC0815 abstractC0815M3367;
        int iMo3334;
        if (!(abstractC0796 instanceof RecyclerView.AbstractC0815.InterfaceC0817) || (abstractC0815M3367 = m3367(abstractC0796)) == null || (iMo3334 = mo3334(abstractC0796, i, i2)) == -1) {
            return false;
        }
        abstractC0815M3367.m3069(iMo3334);
        abstractC0796.m2949(abstractC0815M3367);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0804
    /* JADX INFO: renamed from: ʻ */
    public boolean mo2993(int i, int i2) {
        RecyclerView.AbstractC0796 layoutManager = this.f3093.getLayoutManager();
        if (layoutManager == null || this.f3093.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3093.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m3365(layoutManager, i, i2);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m3366(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f3093;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m3363();
        }
        this.f3093 = recyclerView;
        if (recyclerView != null) {
            m3364();
            this.f3094 = new Scroller(this.f3093.getContext(), new DecelerateInterpolator());
            m3368();
        }
    }

    /* JADX INFO: renamed from: ʽ */
    public abstract int[] mo3331(RecyclerView.AbstractC0796 abstractC0796, View view);

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected RecyclerView.AbstractC0815 m3367(RecyclerView.AbstractC0796 abstractC0796) {
        return mo3332(abstractC0796);
    }

    @Deprecated
    /* JADX INFO: renamed from: ʿ */
    protected abstract C0854 mo3332(RecyclerView.AbstractC0796 abstractC0796);

    /* JADX INFO: renamed from: ˈ */
    public abstract View mo3333(RecyclerView.AbstractC0796 abstractC0796);

    /* JADX INFO: renamed from: ˉ */
    public abstract int mo3334(RecyclerView.AbstractC0796 abstractC0796, int i, int i2);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m3368() {
        RecyclerView.AbstractC0796 layoutManager;
        View viewMo3333;
        RecyclerView recyclerView = this.f3093;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo3333 = mo3333(layoutManager)) == null) {
            return;
        }
        int[] iArrMo3331 = mo3331(layoutManager, viewMo3333);
        int i = iArrMo3331[0];
        if (i == 0 && iArrMo3331[1] == 0) {
            return;
        }
        this.f3093.m2707(i, iArrMo3331[1]);
    }
}
