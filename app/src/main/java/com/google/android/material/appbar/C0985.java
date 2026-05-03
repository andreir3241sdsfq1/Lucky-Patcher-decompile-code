package com.google.android.material.appbar;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.view.View;
import p053.C2796;
import p053.C2801;

/* JADX INFO: renamed from: com.google.android.material.appbar.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0985 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final int[] f3380 = {R.attr.stateListAnimator};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m3692(View view, float f) {
        int integer = view.getResources().getInteger(C2801.f8277);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j = integer;
        stateListAnimator.addState(new int[]{R.attr.enabled, C2796.f8166, -C2796.f8168}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j));
        stateListAnimator.addState(new int[]{R.attr.enabled}, ObjectAnimator.ofFloat(view, "elevation", f).setDuration(j));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }
}
