package com.google.android.material.internal;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: renamed from: com.google.android.material.internal.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1135 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Activity m4471(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }
}
