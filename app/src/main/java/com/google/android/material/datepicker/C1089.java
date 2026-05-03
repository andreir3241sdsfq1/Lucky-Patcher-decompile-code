package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C0854;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1089 extends LinearLayoutManager {

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ᵎ$ʻ, reason: contains not printable characters */
    class C1090 extends C0854 {
        C1090(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0854
        /* JADX INFO: renamed from: ⁱ */
        protected float mo3295(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    C1089(Context context, int i, boolean z) {
        super(context, i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0796
    /* JADX INFO: renamed from: ʾᴵ */
    public void mo2579(RecyclerView recyclerView, RecyclerView.C0803 c0803, int i) {
        C1090 c1090 = new C1090(recyclerView.getContext());
        c1090.m3069(i);
        m2949(c1090);
    }
}
