package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.C0132;

/* JADX INFO: renamed from: com.google.android.material.internal.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1140 extends C0128 {
    public C1140(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0128, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0132 c0132 = (C0132) m430(i, i2, i3, charSequence);
        C1154 c1154 = new C1154(m474(), this, c0132);
        c0132.m507(c1154);
        return c1154;
    }
}
