package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1088<S> extends Fragment {

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    protected final LinkedHashSet<AbstractC1087<S>> f3803 = new LinkedHashSet<>();

    AbstractC1088() {
    }

    /* JADX INFO: renamed from: ʾᐧ */
    boolean mo4176(AbstractC1087<S> abstractC1087) {
        return this.f3803.add(abstractC1087);
    }

    /* JADX INFO: renamed from: ʾᴵ, reason: contains not printable characters */
    void m4244() {
        this.f3803.clear();
    }
}
