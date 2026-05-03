package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0860 extends AbstractC0867 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private AbstractC0857 f3085;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private AbstractC0857 f3086;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ˋ$ʻ, reason: contains not printable characters */
    class C0861 extends C0854 {
        C0861(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0854, androidx.recyclerview.widget.RecyclerView.AbstractC0815
        /* JADX INFO: renamed from: ـ */
        protected void mo3068(View view, RecyclerView.C0803 c0803, RecyclerView.AbstractC0815.C0816 c0816) {
            C0860 c0860 = C0860.this;
            int[] iArrMo3331 = c0860.mo3331(c0860.f3093.getLayoutManager(), view);
            int i = iArrMo3331[0];
            int i2 = iArrMo3331[1];
            int iM3296 = m3296(Math.max(Math.abs(i), Math.abs(i2)));
            if (iM3296 > 0) {
                c0816.m3076(i, i2, iM3296, this.f3074);
            }
        }

        @Override // androidx.recyclerview.widget.C0854
        /* JADX INFO: renamed from: ⁱ */
        protected float mo3295(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C0854
        /* JADX INFO: renamed from: ﹶ */
        protected int mo3297(int i) {
            return Math.min(100, super.mo3297(i));
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int m3324(RecyclerView.AbstractC0796 abstractC0796, View view, AbstractC0857 abstractC0857) {
        return (abstractC0857.mo3311(view) + (abstractC0857.mo3309(view) / 2)) - (abstractC0857.mo3317() + (abstractC0857.mo3318() / 2));
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private View m3325(RecyclerView.AbstractC0796 abstractC0796, AbstractC0857 abstractC0857) {
        int iM2954 = abstractC0796.m2954();
        View view = null;
        if (iM2954 == 0) {
            return null;
        }
        int iMo3317 = abstractC0857.mo3317() + (abstractC0857.mo3318() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iM2954; i2++) {
            View viewM2952 = abstractC0796.m2952(i2);
            int iAbs = Math.abs((abstractC0857.mo3311(viewM2952) + (abstractC0857.mo3309(viewM2952) / 2)) - iMo3317);
            if (iAbs < i) {
                view = viewM2952;
                i = iAbs;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private AbstractC0857 m3326(RecyclerView.AbstractC0796 abstractC0796) {
        AbstractC0857 abstractC0857 = this.f3086;
        if (abstractC0857 == null || abstractC0857.f3082 != abstractC0796) {
            this.f3086 = AbstractC0857.m3305(abstractC0796);
        }
        return this.f3086;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private AbstractC0857 m3327(RecyclerView.AbstractC0796 abstractC0796) {
        if (abstractC0796.mo2601()) {
            return m3328(abstractC0796);
        }
        if (abstractC0796.mo2600()) {
            return m3326(abstractC0796);
        }
        return null;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private AbstractC0857 m3328(RecyclerView.AbstractC0796 abstractC0796) {
        AbstractC0857 abstractC0857 = this.f3085;
        if (abstractC0857 == null || abstractC0857.f3082 != abstractC0796) {
            this.f3085 = AbstractC0857.m3307(abstractC0796);
        }
        return this.f3085;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean m3329(RecyclerView.AbstractC0796 abstractC0796, int i, int i2) {
        return abstractC0796.mo2600() ? i > 0 : i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean m3330(RecyclerView.AbstractC0796 abstractC0796) {
        PointF pointFMo2570;
        int iM2881 = abstractC0796.m2881();
        if (!(abstractC0796 instanceof RecyclerView.AbstractC0815.InterfaceC0817) || (pointFMo2570 = ((RecyclerView.AbstractC0815.InterfaceC0817) abstractC0796).mo2570(iM2881 - 1)) == null) {
            return false;
        }
        return pointFMo2570.x < 0.0f || pointFMo2570.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0867
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int[] mo3331(RecyclerView.AbstractC0796 abstractC0796, View view) {
        int[] iArr = new int[2];
        if (abstractC0796.mo2600()) {
            iArr[0] = m3324(abstractC0796, view, m3326(abstractC0796));
        } else {
            iArr[0] = 0;
        }
        if (abstractC0796.mo2601()) {
            iArr[1] = m3324(abstractC0796, view, m3328(abstractC0796));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0867
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected C0854 mo3332(RecyclerView.AbstractC0796 abstractC0796) {
        if (abstractC0796 instanceof RecyclerView.AbstractC0815.InterfaceC0817) {
            return new C0861(this.f3093.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0867
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public View mo3333(RecyclerView.AbstractC0796 abstractC0796) {
        if (abstractC0796.mo2601()) {
            return m3325(abstractC0796, m3328(abstractC0796));
        }
        if (abstractC0796.mo2600()) {
            return m3325(abstractC0796, m3326(abstractC0796));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0867
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int mo3334(RecyclerView.AbstractC0796 abstractC0796, int i, int i2) {
        AbstractC0857 abstractC0857M3327;
        int iM2881 = abstractC0796.m2881();
        if (iM2881 == 0 || (abstractC0857M3327 = m3327(abstractC0796)) == null) {
            return -1;
        }
        int iM2954 = abstractC0796.m2954();
        View view = null;
        View view2 = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < iM2954; i5++) {
            View viewM2952 = abstractC0796.m2952(i5);
            if (viewM2952 != null) {
                int iM3324 = m3324(abstractC0796, viewM2952, abstractC0857M3327);
                if (iM3324 <= 0 && iM3324 > i3) {
                    view2 = viewM2952;
                    i3 = iM3324;
                }
                if (iM3324 >= 0 && iM3324 < i4) {
                    view = viewM2952;
                    i4 = iM3324;
                }
            }
        }
        boolean zM3329 = m3329(abstractC0796, i, i2);
        if (zM3329 && view != null) {
            return abstractC0796.m2890(view);
        }
        if (!zM3329 && view2 != null) {
            return abstractC0796.m2890(view2);
        }
        if (zM3329) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iM2890 = abstractC0796.m2890(view) + (m3330(abstractC0796) == zM3329 ? -1 : 1);
        if (iM2890 < 0 || iM2890 >= iM2881) {
            return -1;
        }
        return iM2890;
    }
}
