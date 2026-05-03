package com.google.android.material.internal;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: com.google.android.material.internal.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1171 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static TextView m4561(Toolbar toolbar) {
        return m4562(toolbar, toolbar.getSubtitle());
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static TextView m4562(Toolbar toolbar, CharSequence charSequence) {
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    return textView;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static TextView m4563(Toolbar toolbar) {
        return m4562(toolbar, toolbar.getTitle());
    }
}
