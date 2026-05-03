package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.widget.ImageButton;

/* JADX INFO: renamed from: com.google.android.material.internal.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class C1177 extends ImageButton {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f4082;

    public final int getUserSetVisibility() {
        return this.f4082;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        m4570(i, true);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final void m4570(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f4082 = i;
        }
    }
}
