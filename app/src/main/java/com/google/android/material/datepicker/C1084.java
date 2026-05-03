package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.C1059;
import p028.C2377;
import p053.C2800;
import p053.C2802;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1084 extends RecyclerView.AbstractC0785<C1086> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Context f3794;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C1047 f3795;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final InterfaceC1053<?> f3796;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final C1059.InterfaceC1071 f3797;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f3798;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ٴ$ʻ, reason: contains not printable characters */
    class C1085 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ MaterialCalendarGridView f3799;

        C1085(MaterialCalendarGridView materialCalendarGridView) {
            this.f3799 = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.f3799.getAdapter().m4237(i)) {
                C1084.this.f3797.mo4185(this.f3799.getAdapter().getItem(i).longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ٴ$ʼ, reason: contains not printable characters */
    public static class C1086 extends RecyclerView.AbstractC0781 {

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        final TextView f3801;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        final MaterialCalendarGridView f3802;

        C1086(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C2800.f8267);
            this.f3801 = textView;
            C2377.m6316(textView, true);
            this.f3802 = (MaterialCalendarGridView) linearLayout.findViewById(C2800.f8261);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    C1084(Context context, InterfaceC1053<?> interfaceC1053, C1047 c1047, C1059.InterfaceC1071 interfaceC1071) {
        C1081 c1081M4135 = c1047.m4135();
        C1081 c1081M4132 = c1047.m4132();
        C1081 c1081M4134 = c1047.m4134();
        if (c1081M4135.compareTo(c1081M4134) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (c1081M4134.compareTo(c1081M4132) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int iM4173 = C1083.f3788 * C1059.m4173(context);
        int iM41732 = C1073.m4200(context) ? C1059.m4173(context) : 0;
        this.f3794 = context;
        this.f3798 = iM4173 + iM41732;
        this.f3795 = c1047;
        this.f3796 = interfaceC1053;
        this.f3797 = interfaceC1071;
        m2834(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
    /* JADX INFO: renamed from: ʽ */
    public int mo2818() {
        return this.f3795.m4133();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
    /* JADX INFO: renamed from: ʾ */
    public long mo2819(int i) {
        return this.f3795.m4135().m4220(i).m4219();
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    C1081 m4239(int i) {
        return this.f3795.m4135().m4220(i);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    CharSequence m4240(int i) {
        return m4239(i).m4218(this.f3794);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    int m4241(C1081 c1081) {
        return this.f3795.m4135().m4221(c1081);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo2825(C1086 c1086, int i) {
        C1081 c1081M4220 = this.f3795.m4135().m4220(i);
        c1086.f3801.setText(c1081M4220.m4218(c1086.f2779.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c1086.f3802.findViewById(C2800.f8261);
        if (materialCalendarGridView.getAdapter() == null || !c1081M4220.equals(materialCalendarGridView.getAdapter().f3789)) {
            C1083 c1083 = new C1083(c1081M4220, this.f3796, this.f3795);
            materialCalendarGridView.setNumColumns(c1081M4220.f3784);
            materialCalendarGridView.setAdapter((ListAdapter) c1083);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m4236(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new C1085(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1086 mo2827(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C2802.f8296, viewGroup, false);
        if (!C1073.m4200(viewGroup.getContext())) {
            return new C1086(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C0801(-1, this.f3798));
        return new C1086(linearLayout, true);
    }
}
