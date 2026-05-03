package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.C0345;
import com.google.android.material.button.C1022;
import java.util.ArrayList;
import p069.C2861;
import p070.InterfaceC2863;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1126 extends C1109 {
    C1126(FloatingActionButton floatingActionButton, InterfaceC2863 interfaceC2863) {
        super(floatingActionButton, interfaceC2863);
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private Animator m4394(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f3888, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f3888, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(C1109.f3854);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ʻʻ */
    void mo4342(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            if (!this.f3888.isEnabled()) {
                this.f3888.setElevation(0.0f);
                this.f3888.setTranslationZ(0.0f);
                return;
            }
            this.f3888.setElevation(this.f3869);
            if (this.f3888.isPressed()) {
                this.f3888.setTranslationZ(this.f3871);
            } else if (this.f3888.isFocused() || this.f3888.isHovered()) {
                this.f3888.setTranslationZ(this.f3870);
            } else {
                this.f3888.setTranslationZ(0.0f);
            }
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ʻʽ */
    void mo4344() {
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ʽʽ */
    void mo4349(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 21) {
            this.f3888.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(C1109.f3856, m4394(f, f3));
            stateListAnimator.addState(C1109.f3855, m4394(f, f2));
            stateListAnimator.addState(C1109.f3860, m4394(f, f2));
            stateListAnimator.addState(C1109.f3857, m4394(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f3888, "elevation", f).setDuration(0L));
            if (i >= 22 && i <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(this.f3888, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, this.f3888.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f3888, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(C1109.f3854);
            stateListAnimator.addState(C1109.f3859, animatorSet);
            stateListAnimator.addState(C1109.f3858, m4394(0.0f, 0.0f));
            this.f3888.setStateListAnimator(stateListAnimator);
        }
        if (mo4382()) {
            m4346();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ˆˆ */
    boolean mo4355() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ˑ */
    public float mo4363() {
        return this.f3888.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: יי */
    void mo4366(ColorStateList colorStateList) {
        if (C0345.m1143(this.f3864)) {
            C1022.m3879(this.f3864).setColor(C2861.m7616(colorStateList));
        } else {
            super.mo4366(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ᐧᐧ */
    void mo4370() {
        m4346();
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ᴵ */
    void mo4371(Rect rect) {
        if (this.f3889.mo4327()) {
            super.mo4371(rect);
        } else if (m4384()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f3872 - this.f3888.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ﹳﹳ */
    boolean mo4382() {
        return this.f3889.mo4327() || !m4384();
    }

    @Override // com.google.android.material.floatingactionbutton.C1109
    /* JADX INFO: renamed from: ﾞ */
    void mo4385() {
    }
}
