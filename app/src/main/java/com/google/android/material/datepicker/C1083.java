package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1083 extends BaseAdapter {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static final int f3788 = C1095.m4261().getMaximum(4);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C1081 f3789;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final InterfaceC1053<?> f3790;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Collection<Long> f3791;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C1052 f3792;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final C1047 f3793;

    C1083(C1081 c1081, InterfaceC1053<?> interfaceC1053, C1047 c1047) {
        this.f3789 = c1081;
        this.f3790 = interfaceC1053;
        this.f3793 = c1047;
        this.f3791 = interfaceC1053.m4152();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m4224(Context context) {
        if (this.f3792 == null) {
            this.f3792 = new C1052(context);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean m4225(long j) {
        Iterator<Long> it = this.f3790.m4152().iterator();
        while (it.hasNext()) {
            if (C1095.m4251(j) == C1095.m4251(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m4226(TextView textView, long j) {
        C1051 c1051;
        if (textView == null) {
            return;
        }
        if (this.f3793.m4131().isValid(j)) {
            textView.setEnabled(true);
            c1051 = m4225(j) ? this.f3792.f3706 : C1095.m4259().getTimeInMillis() == j ? this.f3792.f3707 : this.f3792.f3705;
        } else {
            textView.setEnabled(false);
            c1051 = this.f3792.f3711;
        }
        c1051.m4144(textView);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m4227(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (C1081.m4212(j).equals(this.f3789)) {
            m4226((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m4228(this.f3789.m4217(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f3789.f3785 + m4229();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f3789.f3784;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int m4228(int i) {
        return m4229() + (i - 1);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int m4229() {
        return this.f3789.m4215();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < this.f3789.m4215() || i > m4234()) {
            return null;
        }
        return Long.valueOf(this.f3789.m4216(m4235(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            r0 = 1
            android.content.Context r1 = r8.getContext()
            r5.m4224(r1)
            r1 = r7
            android.widget.TextView r1 = (android.widget.TextView) r1
            r2 = 0
            if (r7 != 0) goto L1f
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r1 = p053.C2802.f8293
            android.view.View r7 = r7.inflate(r1, r8, r2)
            r1 = r7
            android.widget.TextView r1 = (android.widget.TextView) r1
        L1f:
            int r7 = r5.m4229()
            int r7 = r6 - r7
            if (r7 < 0) goto L75
            com.google.android.material.datepicker.י r8 = r5.f3789
            int r3 = r8.f3785
            if (r7 < r3) goto L2e
            goto L75
        L2e:
            int r7 = r7 + r0
            r1.setTag(r8)
            android.content.res.Resources r8 = r1.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r2] = r3
            java.lang.String r3 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r3, r4)
            r1.setText(r8)
            com.google.android.material.datepicker.י r8 = r5.f3789
            long r7 = r8.m4216(r7)
            com.google.android.material.datepicker.י r3 = r5.f3789
            int r3 = r3.f3783
            com.google.android.material.datepicker.י r4 = com.google.android.material.datepicker.C1081.m4213()
            int r4 = r4.f3783
            if (r3 != r4) goto L67
            java.lang.String r7 = com.google.android.material.datepicker.C1055.m4154(r7)
            r1.setContentDescription(r7)
            goto L6e
        L67:
            java.lang.String r7 = com.google.android.material.datepicker.C1055.m4157(r7)
            r1.setContentDescription(r7)
        L6e:
            r1.setVisibility(r2)
            r1.setEnabled(r0)
            goto L7d
        L75:
            r7 = 8
            r1.setVisibility(r7)
            r1.setEnabled(r2)
        L7d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L84
            return r1
        L84:
            long r6 = r6.longValue()
            r5.m4226(r1, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C1083.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean m4232(int i) {
        return i % this.f3789.f3784 == 0;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    boolean m4233(int i) {
        return (i + 1) % this.f3789.f3784 == 0;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    int m4234() {
        return (this.f3789.m4215() + this.f3789.f3785) - 1;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int m4235(int i) {
        return (i - this.f3789.m4215()) + 1;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m4236(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f3791.iterator();
        while (it.hasNext()) {
            m4227(materialCalendarGridView, it.next().longValue());
        }
        InterfaceC1053<?> interfaceC1053 = this.f3790;
        if (interfaceC1053 != null) {
            Iterator<Long> it2 = interfaceC1053.m4152().iterator();
            while (it2.hasNext()) {
                m4227(materialCalendarGridView, it2.next().longValue());
            }
            this.f3791 = this.f3790.m4152();
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    boolean m4237(int i) {
        return i >= m4229() && i <= m4234();
    }
}
