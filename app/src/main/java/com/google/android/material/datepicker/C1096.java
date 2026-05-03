package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.C1059;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import p053.C2802;
import p053.C2803;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1096 extends RecyclerView.AbstractC0785<C1098> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C1059<?> f3809;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ﾞ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC1097 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f3810;

        ViewOnClickListenerC1097(int i) {
            this.f3810 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1096.this.f3809.m4182(C1096.this.f3809.m4177().m4130(C1081.m4211(this.f3810, C1096.this.f3809.m4179().f3782)));
            C1096.this.f3809.m4183(C1059.EnumC1070.DAY);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ﾞ$ʼ, reason: contains not printable characters */
    public static class C1098 extends RecyclerView.AbstractC0781 {

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        final TextView f3812;

        C1098(TextView textView) {
            super(textView);
            this.f3812 = textView;
        }
    }

    C1096(C1059<?> c1059) {
        this.f3809 = c1059;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private View.OnClickListener m4265(int i) {
        return new ViewOnClickListenerC1097(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
    /* JADX INFO: renamed from: ʽ */
    public int mo2818() {
        return this.f3809.m4177().m4136();
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    int m4266(int i) {
        return i - this.f3809.m4177().m4135().f3783;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    int m4267(int i) {
        return this.f3809.m4177().m4135().f3783 + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo2825(C1098 c1098, int i) {
        int iM4267 = m4267(i);
        String string = c1098.f3812.getContext().getString(C2803.f8311);
        c1098.f3812.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM4267)));
        c1098.f3812.setContentDescription(String.format(string, Integer.valueOf(iM4267)));
        C1052 c1052M4178 = this.f3809.m4178();
        Calendar calendarM4259 = C1095.m4259();
        C1051 c1051 = calendarM4259.get(1) == iM4267 ? c1052M4178.f3710 : c1052M4178.f3708;
        Iterator<Long> it = this.f3809.m4180().m4152().iterator();
        while (it.hasNext()) {
            calendarM4259.setTimeInMillis(it.next().longValue());
            if (calendarM4259.get(1) == iM4267) {
                c1051 = c1052M4178.f3709;
            }
        }
        c1051.m4144(c1098.f3812);
        c1098.f3812.setOnClickListener(m4265(iM4267));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1098 mo2827(ViewGroup viewGroup, int i) {
        return new C1098((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2802.f8298, viewGroup, false));
    }
}
