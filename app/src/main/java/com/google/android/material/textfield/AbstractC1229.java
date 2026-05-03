package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: renamed from: com.google.android.material.textfield.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1229 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    TextInputLayout f4265;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Context f4266;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    CheckableImageButton f4267;

    AbstractC1229(TextInputLayout textInputLayout) {
        this.f4265 = textInputLayout;
        this.f4266 = textInputLayout.getContext();
        this.f4267 = textInputLayout.getEndIconView();
    }

    /* JADX INFO: renamed from: ʻ */
    abstract void mo4695();

    /* JADX INFO: renamed from: ʼ */
    boolean mo4738(int i) {
        return true;
    }

    /* JADX INFO: renamed from: ʽ */
    void mo4696(boolean z) {
    }

    /* JADX INFO: renamed from: ʾ */
    boolean mo4739() {
        return false;
    }
}
