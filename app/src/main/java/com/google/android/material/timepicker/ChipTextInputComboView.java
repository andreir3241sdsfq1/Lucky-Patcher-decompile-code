package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.C1169;
import com.google.android.material.textfield.TextInputLayout;
import p053.C2800;
import p053.C2802;

/* JADX INFO: loaded from: classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Chip f4307;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final TextInputLayout f4308;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final EditText f4309;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private TextWatcher f4310;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private TextView f4311;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ChipTextInputComboView$ʼ, reason: contains not printable characters */
    private class C1255 extends C1169 {
        private C1255() {
        }

        @Override // com.google.android.material.internal.C1169, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f4307.setText(ChipTextInputComboView.this.m4810("00"));
            } else {
                ChipTextInputComboView.this.f4307.setText(ChipTextInputComboView.this.m4810(editable));
            }
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String m4810(CharSequence charSequence) {
        return C1272.m4847(getResources(), charSequence);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m4811() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4309.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f4307.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m4811();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f4307.setChecked(z);
        this.f4309.setVisibility(z ? 0 : 4);
        this.f4307.setVisibility(z ? 8 : 0);
        if (isChecked()) {
            this.f4309.requestFocus();
            if (TextUtils.isEmpty(this.f4309.getText())) {
                return;
            }
            EditText editText = this.f4309;
            editText.setSelection(editText.getText().length());
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f4307.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.f4307.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f4307.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(C2802.f8290, (ViewGroup) this, false);
        this.f4307 = chip;
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(C2802.f8291, (ViewGroup) this, false);
        this.f4308 = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f4309 = editText;
        editText.setVisibility(4);
        C1255 c1255 = new C1255();
        this.f4310 = c1255;
        editText.addTextChangedListener(c1255);
        m4811();
        addView(chip);
        addView(textInputLayout);
        this.f4311 = (TextView) findViewById(C2800.f8257);
        editText.setSaveEnabled(false);
    }
}
