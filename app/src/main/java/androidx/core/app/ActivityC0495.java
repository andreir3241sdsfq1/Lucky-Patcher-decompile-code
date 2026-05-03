package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.C0736;
import androidx.lifecycle.FragmentC0744;
import androidx.lifecycle.InterfaceC0735;
import p028.C2482;
import p115.C4142;

/* JADX INFO: renamed from: androidx.core.app.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC0495 extends Activity implements InterfaceC0735, C2482.InterfaceC2483 {
    private C4142<Class<? extends C0496>, C0496> mExtraDataMap = new C4142<>();
    private C0736 mLifecycleRegistry = new C0736(this);

    /* JADX INFO: renamed from: androidx.core.app.ᴵ$ʻ, reason: contains not printable characters */
    @Deprecated
    public static class C0496 {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C2482.m6582(decorView, keyEvent)) {
            return C2482.m6583(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C2482.m6582(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    @Deprecated
    public <T extends C0496> T getExtraData(Class<T> cls) {
        return (T) this.mExtraDataMap.get(cls);
    }

    public AbstractC0729 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentC0744.m2447(this);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        this.mLifecycleRegistry.m2432(AbstractC0729.EnumC0732.CREATED);
        super.onSaveInstanceState(bundle);
    }

    @Deprecated
    public void putExtraData(C0496 c0496) {
        this.mExtraDataMap.put((Class<? extends C0496>) c0496.getClass(), c0496);
    }

    @Override // p028.C2482.InterfaceC2483
    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }
}
