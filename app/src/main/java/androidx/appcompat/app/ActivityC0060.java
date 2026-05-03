package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.C0043;
import androidx.appcompat.widget.C0308;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.C0455;
import androidx.core.app.C0471;
import androidx.core.app.C0506;
import androidx.fragment.app.ActivityC0618;
import androidx.lifecycle.C0748;
import androidx.lifecycle.C0763;
import androidx.savedstate.C0881;
import androidx.savedstate.SavedStateRegistry;
import p000.InterfaceC1824;
import p105.AbstractC4047;

/* JADX INFO: renamed from: androidx.appcompat.app.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC0060 extends ActivityC0618 implements InterfaceC0063, C0455.InterfaceC0456, C0043.InterfaceC0046 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AbstractC0064 mDelegate;
    private Resources mResources;

    /* JADX INFO: renamed from: androidx.appcompat.app.ˈ$ʻ, reason: contains not printable characters */
    class C0061 implements SavedStateRegistry.InterfaceC0877 {
        C0061() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.InterfaceC0877
        /* JADX INFO: renamed from: ʻ */
        public Bundle mo2() {
            Bundle bundle = new Bundle();
            ActivityC0060.this.getDelegate().mo208(bundle);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˈ$ʼ, reason: contains not printable characters */
    class C0062 implements InterfaceC1824 {
        C0062() {
        }

        @Override // p000.InterfaceC1824
        /* JADX INFO: renamed from: ʻ */
        public void mo3(Context context) {
            AbstractC0064 delegate = ActivityC0060.this.getDelegate();
            delegate.mo198();
            delegate.mo203(ActivityC0060.this.getSavedStateRegistry().m3398(ActivityC0060.DELEGATE_TAG));
        }
    }

    public ActivityC0060() {
        initDelegate();
    }

    private void initDelegate() {
        getSavedStateRegistry().m3401(DELEGATE_TAG, new C0061());
        addOnContextAvailableListener(new C0062());
    }

    private void initViewTreeOwners() {
        C0763.m2474(getWindow().getDecorView(), this);
        C0748.m2452(getWindow().getDecorView(), this);
        C0881.m3407(getWindow().getDecorView(), this);
    }

    private boolean performMenuItemShortcut(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().mo188(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(getDelegate().mo192(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC0037 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo77()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ActivityC0495, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0037 supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.mo86(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) getDelegate().mo193(i);
    }

    public AbstractC0064 getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = AbstractC0064.m180(this, this);
        }
        return this.mDelegate;
    }

    @Override // androidx.appcompat.app.C0043.InterfaceC0046
    public C0043.InterfaceC0045 getDrawerToggleDelegate() {
        return getDelegate().mo194();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return getDelegate().mo196();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mResources == null && C0308.m1064()) {
            this.mResources = new C0308(this, super.getResources());
        }
        Resources resources = this.mResources;
        return resources == null ? super.getResources() : resources;
    }

    public AbstractC0037 getSupportActionBar() {
        return getDelegate().mo197();
    }

    @Override // androidx.core.app.C0455.InterfaceC0456
    public Intent getSupportParentActivityIntent() {
        return C0506.m1510(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().mo200();
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
        getDelegate().mo201(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(C0455 c0455) {
        c0455.m1450(this);
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        getDelegate().mo205();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (performMenuItemShortcut(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        AbstractC0037 supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.mo80() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    protected void onNightModeChanged(int i) {
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        getDelegate().mo206(bundle);
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        getDelegate().mo207();
    }

    public void onPrepareSupportNavigateUpTaskStack(C0455 c0455) {
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity
    protected void onStart() {
        super.onStart();
        getDelegate().mo209();
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity
    protected void onStop() {
        super.onStop();
        getDelegate().mo210();
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        C0455 c0455M1448 = C0455.m1448(this);
        onCreateSupportNavigateUpTaskStack(c0455M1448);
        onPrepareSupportNavigateUpTaskStack(c0455M1448);
        c0455M1448.m1452();
        try {
            C0471.m1468(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        getDelegate().mo189(charSequence);
    }

    @Override // androidx.appcompat.app.InterfaceC0063
    public AbstractC4047 onWindowStartingSupportActionMode(AbstractC4047.InterfaceC4048 interfaceC4048) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC0037 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo87()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        initViewTreeOwners();
        getDelegate().mo204(i);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().mo186(toolbar);
    }

    @Deprecated
    public void setSupportProgress(int i) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        getDelegate().mo191(i);
    }

    public AbstractC4047 startSupportActionMode(AbstractC4047.InterfaceC4048 interfaceC4048) {
        return getDelegate().mo199(interfaceC4048);
    }

    @Override // androidx.fragment.app.ActivityC0618
    public void supportInvalidateOptionsMenu() {
        getDelegate().mo200();
    }

    public void supportNavigateUpTo(Intent intent) {
        C0506.m1514(this, intent);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().mo202(i);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return C0506.m1515(this, intent);
    }

    public ActivityC0060(int i) {
        super(i);
        initDelegate();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        initViewTreeOwners();
        getDelegate().mo185(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().mo187(view, layoutParams);
    }

    @Override // androidx.appcompat.app.InterfaceC0063
    public void onSupportActionModeFinished(AbstractC4047 abstractC4047) {
    }

    @Override // androidx.appcompat.app.InterfaceC0063
    public void onSupportActionModeStarted(AbstractC4047 abstractC4047) {
    }
}
