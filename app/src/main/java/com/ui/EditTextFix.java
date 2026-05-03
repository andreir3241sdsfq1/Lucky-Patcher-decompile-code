package com.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.C0339;

/* JADX INFO: loaded from: classes.dex */
public class EditTextFix extends C0339 {
    public EditTextFix(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (NullPointerException unused) {
            return true;
        }
    }

    @Override // android.view.View
    public boolean performLongClick(float f, float f2) {
        try {
            return super.performLongClick(f, f2);
        } catch (NullPointerException unused) {
            return true;
        }
    }
}
