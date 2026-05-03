package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0865 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static int m3344(RecyclerView.C0803 c0803, AbstractC0857 abstractC0857, View view, View view2, RecyclerView.AbstractC0796 abstractC0796, boolean z) {
        if (abstractC0796.m2954() == 0 || c0803.m2987() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(abstractC0796.m2890(view) - abstractC0796.m2890(view2)) + 1;
        }
        return Math.min(abstractC0857.mo3318(), abstractC0857.mo3308(view2) - abstractC0857.mo3311(view));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static int m3345(RecyclerView.C0803 c0803, AbstractC0857 abstractC0857, View view, View view2, RecyclerView.AbstractC0796 abstractC0796, boolean z, boolean z2) {
        if (abstractC0796.m2954() == 0 || c0803.m2987() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (c0803.m2987() - Math.max(abstractC0796.m2890(view), abstractC0796.m2890(view2))) - 1) : Math.max(0, Math.min(abstractC0796.m2890(view), abstractC0796.m2890(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(abstractC0857.mo3308(view2) - abstractC0857.mo3311(view)) / (Math.abs(abstractC0796.m2890(view) - abstractC0796.m2890(view2)) + 1))) + (abstractC0857.mo3317() - abstractC0857.mo3311(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static int m3346(RecyclerView.C0803 c0803, AbstractC0857 abstractC0857, View view, View view2, RecyclerView.AbstractC0796 abstractC0796, boolean z) {
        if (abstractC0796.m2954() == 0 || c0803.m2987() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c0803.m2987();
        }
        return (int) (((abstractC0857.mo3308(view2) - abstractC0857.mo3311(view)) / (Math.abs(abstractC0796.m2890(view) - abstractC0796.m2890(view2)) + 1)) * c0803.m2987());
    }
}
