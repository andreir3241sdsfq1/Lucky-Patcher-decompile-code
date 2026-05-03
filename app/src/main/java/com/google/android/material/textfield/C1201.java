package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import p053.C2799;
import p053.C2803;
import p054.C2806;
import p078.C2966;

/* JADX INFO: renamed from: com.google.android.material.textfield.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1201 extends AbstractC1229 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final TextWatcher f4216;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final View.OnFocusChangeListener f4217;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final TextInputLayout.InterfaceC1197 f4218;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final TextInputLayout.InterfaceC1198 f4219;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private AnimatorSet f4220;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ValueAnimator f4221;

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ʻ, reason: contains not printable characters */
    class C1202 implements TextWatcher {
        C1202() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (C1201.this.f4265.getSuffixText() != null) {
                return;
            }
            C1201 c1201 = C1201.this;
            c1201.m4690(c1201.f4265.hasFocus() && C1201.m4693(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ʼ, reason: contains not printable characters */
    class ViewOnFocusChangeListenerC1203 implements View.OnFocusChangeListener {
        ViewOnFocusChangeListenerC1203() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            C1201.this.m4690((TextUtils.isEmpty(((EditText) view).getText()) ^ true) && z);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ʽ, reason: contains not printable characters */
    class C1204 implements TextInputLayout.InterfaceC1197 {
        C1204() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC1197
        /* JADX INFO: renamed from: ʻ */
        public void mo4681(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(editText.hasFocus() && C1201.m4693(editText.getText()));
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(C1201.this.f4217);
            editText.removeTextChangedListener(C1201.this.f4216);
            editText.addTextChangedListener(C1201.this.f4216);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ʾ, reason: contains not printable characters */
    class C1205 implements TextInputLayout.InterfaceC1198 {

        /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ʾ$ʻ, reason: contains not printable characters */
        class RunnableC1206 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ EditText f4226;

            RunnableC1206(EditText editText) {
                this.f4226 = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f4226.removeTextChangedListener(C1201.this.f4216);
            }
        }

        C1205() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC1198
        /* JADX INFO: renamed from: ʻ */
        public void mo4682(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 2) {
                return;
            }
            editText.post(new RunnableC1206(editText));
            if (editText.getOnFocusChangeListener() == C1201.this.f4217) {
                editText.setOnFocusChangeListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ʿ, reason: contains not printable characters */
    class ViewOnClickListenerC1207 implements View.OnClickListener {
        ViewOnClickListenerC1207() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = C1201.this.f4265.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            C1201.this.f4265.m4680();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ˆ, reason: contains not printable characters */
    class C1208 extends AnimatorListenerAdapter {
        C1208() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1201.this.f4265.setEndIconVisible(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ˈ, reason: contains not printable characters */
    class C1209 extends AnimatorListenerAdapter {
        C1209() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1201.this.f4265.setEndIconVisible(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ˉ, reason: contains not printable characters */
    class C1210 implements ValueAnimator.AnimatorUpdateListener {
        C1210() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C1201.this.f4267.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ʻ$ˊ, reason: contains not printable characters */
    class C1211 implements ValueAnimator.AnimatorUpdateListener {
        C1211() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C1201.this.f4267.setScaleX(fFloatValue);
            C1201.this.f4267.setScaleY(fFloatValue);
        }
    }

    C1201(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f4216 = new C1202();
        this.f4217 = new ViewOnFocusChangeListenerC1203();
        this.f4218 = new C1204();
        this.f4219 = new C1205();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m4690(boolean z) {
        boolean z2 = this.f4265.m4673() == z;
        if (z && !this.f4220.isRunning()) {
            this.f4221.cancel();
            this.f4220.start();
            if (z2) {
                this.f4220.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.f4220.cancel();
        this.f4221.start();
        if (z2) {
            this.f4221.end();
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ValueAnimator m4691(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(C2806.f8726);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new C1210());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private ValueAnimator m4692() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(C2806.f8729);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new C1211());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static boolean m4693(Editable editable) {
        return editable.length() > 0;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m4694() {
        ValueAnimator valueAnimatorM4692 = m4692();
        ValueAnimator valueAnimatorM4691 = m4691(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f4220 = animatorSet;
        animatorSet.playTogether(valueAnimatorM4692, valueAnimatorM4691);
        this.f4220.addListener(new C1208());
        ValueAnimator valueAnimatorM46912 = m4691(1.0f, 0.0f);
        this.f4221 = valueAnimatorM46912;
        valueAnimatorM46912.addListener(new C1209());
    }

    @Override // com.google.android.material.textfield.AbstractC1229
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void mo4695() {
        this.f4265.setEndIconDrawable(C2966.m7943(this.f4266, C2799.f8235));
        TextInputLayout textInputLayout = this.f4265;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2803.f8305));
        this.f4265.setEndIconOnClickListener(new ViewOnClickListenerC1207());
        this.f4265.m4671(this.f4218);
        this.f4265.m4672(this.f4219);
        m4694();
    }

    @Override // com.google.android.material.textfield.AbstractC1229
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void mo4696(boolean z) {
        if (this.f4265.getSuffixText() == null) {
            return;
        }
        m4690(z);
    }
}
