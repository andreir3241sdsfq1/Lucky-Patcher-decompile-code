package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import p053.C2802;
import p053.C2803;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1058 extends BaseAdapter {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final int f3714;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Calendar f3715;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f3716;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f3717;

    static {
        f3714 = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C1058() {
        Calendar calendarM4261 = C1095.m4261();
        this.f3715 = calendarM4261;
        this.f3716 = calendarM4261.getMaximum(7);
        this.f3717 = calendarM4261.getFirstDayOfWeek();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int m4162(int i) {
        int i2 = i + this.f3717;
        int i3 = this.f3716;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f3716;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2802.f8294, viewGroup, false);
        }
        this.f3715.set(7, m4162(i));
        textView.setText(this.f3715.getDisplayName(7, f3714, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C2803.f8310), this.f3715.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer getItem(int i) {
        if (i >= this.f3716) {
            return null;
        }
        return Integer.valueOf(m4162(i));
    }
}
