package ru.aaaaabai.installer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;
import p037.C2604;

/* JADX INFO: loaded from: classes.dex */
public class InstallApp extends Activity {
    public Context context;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        Context contextM7257 = C2604.m7257(context);
        if (contextM7257 != null) {
            super.attachBaseContext(contextM7257);
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Toast.makeText(this, "" + getIntent().getDataString(), 0).show();
    }
}
