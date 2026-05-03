package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1079<S> extends AbstractC1088<S> {

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private int f3777;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private InterfaceC1053<S> f3778;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private C1047 f3779;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˑ$ʻ, reason: contains not printable characters */
    class C1080 extends AbstractC1087<S> {
        C1080() {
        }

        @Override // com.google.android.material.datepicker.AbstractC1087
        /* JADX INFO: renamed from: ʻ */
        public void mo4208(S s) {
            Iterator<AbstractC1087<S>> it = C1079.this.f3803.iterator();
            while (it.hasNext()) {
                it.next().mo4208(s);
            }
        }
    }

    /* JADX INFO: renamed from: ʾᵎ, reason: contains not printable characters */
    static <T> C1079<T> m4210(InterfaceC1053<T> interfaceC1053, int i, C1047 c1047) {
        C1079<T> c1079 = new C1079<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("DATE_SELECTOR_KEY", interfaceC1053);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1047);
        c1079.m1876(bundle);
        return c1079;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˏ */
    public void mo1812(Bundle bundle) {
        super.mo1812(bundle);
        if (bundle == null) {
            bundle = m1905();
        }
        this.f3777 = bundle.getInt("THEME_RES_ID_KEY");
        this.f3778 = (InterfaceC1053) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f3779 = (C1047) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻٴ */
    public View mo1816(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f3778.m4151(layoutInflater.cloneInContext(new ContextThemeWrapper(mo1909(), this.f3777)), viewGroup, bundle, this.f3779, new C1080());
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˋ */
    public void mo1836(Bundle bundle) {
        super.mo1836(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f3777);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f3778);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f3779);
    }
}
