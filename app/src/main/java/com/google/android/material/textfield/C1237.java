package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.C1169;
import com.google.android.material.textfield.TextInputLayout;
import p053.C2799;
import p053.C2803;
import p078.C2966;

/* JADX INFO: renamed from: com.google.android.material.textfield.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1237 extends AbstractC1229 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final TextWatcher f4298;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final TextInputLayout.InterfaceC1197 f4299;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final TextInputLayout.InterfaceC1198 f4300;

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˑ$ʻ, reason: contains not printable characters */
    class C1238 extends C1169 {
        C1238() {
        }

        @Override // com.google.android.material.internal.C1169, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C1237.this.f4267.setChecked(!r1.m4790());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˑ$ʼ, reason: contains not printable characters */
    class C1239 implements TextInputLayout.InterfaceC1197 {
        C1239() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC1197
        /* JADX INFO: renamed from: ʻ */
        public void mo4681(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            C1237.this.f4267.setChecked(!r4.m4790());
            editText.removeTextChangedListener(C1237.this.f4298);
            editText.addTextChangedListener(C1237.this.f4298);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˑ$ʽ, reason: contains not printable characters */
    class C1240 implements TextInputLayout.InterfaceC1198 {

        /* JADX INFO: renamed from: com.google.android.material.textfield.ˑ$ʽ$ʻ, reason: contains not printable characters */
        class RunnableC1241 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ EditText f4304;

            RunnableC1241(EditText editText) {
                this.f4304 = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f4304.removeTextChangedListener(C1237.this.f4298);
            }
        }

        C1240() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC1198
        /* JADX INFO: renamed from: ʻ */
        public void mo4682(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new RunnableC1241(editText));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˑ$ʾ, reason: contains not printable characters */
    class ViewOnClickListenerC1242 implements View.OnClickListener {
        ViewOnClickListenerC1242() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = C1237.this.f4265.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            if (C1237.this.m4790()) {
                editText.setTransformationMethod(null);
            } else {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            C1237.this.f4265.m4680();
        }
    }

    C1237(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f4298 = new C1238();
        this.f4299 = new C1239();
        this.f4300 = new C1240();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m4790() {
        EditText editText = this.f4265.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static boolean m4791(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    @Override // com.google.android.material.textfield.AbstractC1229
    /* JADX INFO: renamed from: ʻ */
    void mo4695() {
        this.f4265.setEndIconDrawable(C2966.m7943(this.f4266, C2799.f8230));
        TextInputLayout textInputLayout = this.f4265;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2803.f8316));
        this.f4265.setEndIconOnClickListener(new ViewOnClickListenerC1242());
        this.f4265.m4671(this.f4299);
        this.f4265.m4672(this.f4300);
        EditText editText = this.f4265.getEditText();
        if (m4791(editText)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
