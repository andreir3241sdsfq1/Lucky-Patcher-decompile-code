package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.InterfaceC0024;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.InterfaceC0016;
import androidx.core.app.AbstractC0454;
import androidx.core.app.C0471;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.C0736;
import androidx.lifecycle.C0761;
import androidx.lifecycle.InterfaceC0762;
import androidx.loader.app.AbstractC0764;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p000.InterfaceC1824;

/* JADX INFO: renamed from: androidx.fragment.app.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC0618 extends ComponentActivity implements C0471.InterfaceC0474, C0471.InterfaceC0475 {
    static final String FRAGMENTS_TAG = "android:support:fragments";
    boolean mCreated;
    final C0736 mFragmentLifecycleRegistry;
    final C0637 mFragments;
    boolean mResumed;
    boolean mStopped;

    /* JADX INFO: renamed from: androidx.fragment.app.ʿ$ʻ, reason: contains not printable characters */
    class C0619 implements SavedStateRegistry.InterfaceC0877 {
        C0619() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.InterfaceC0877
        /* JADX INFO: renamed from: ʻ */
        public Bundle mo2() {
            Bundle bundle = new Bundle();
            ActivityC0618.this.markFragmentsCreated();
            ActivityC0618.this.mFragmentLifecycleRegistry.m2431(AbstractC0729.EnumC0731.ON_STOP);
            Parcelable parcelableM2041 = ActivityC0618.this.mFragments.m2041();
            if (parcelableM2041 != null) {
                bundle.putParcelable(ActivityC0618.FRAGMENTS_TAG, parcelableM2041);
            }
            return bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʿ$ʼ, reason: contains not printable characters */
    class C0620 implements InterfaceC1824 {
        C0620() {
        }

        @Override // p000.InterfaceC1824
        /* JADX INFO: renamed from: ʻ */
        public void mo3(Context context) {
            ActivityC0618.this.mFragments.m2019(null);
            Bundle bundleM3398 = ActivityC0618.this.getSavedStateRegistry().m3398(ActivityC0618.FRAGMENTS_TAG);
            if (bundleM3398 != null) {
                ActivityC0618.this.mFragments.m2040(bundleM3398.getParcelable(ActivityC0618.FRAGMENTS_TAG));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʿ$ʽ, reason: contains not printable characters */
    class C0621 extends AbstractC0641<ActivityC0618> implements InterfaceC0762, InterfaceC0024, InterfaceC0016, InterfaceC0676 {
        public C0621() {
            super(ActivityC0618.this);
        }

        @Override // androidx.activity.result.InterfaceC0016
        public ActivityResultRegistry getActivityResultRegistry() {
            return ActivityC0618.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.InterfaceC0735
        public AbstractC0729 getLifecycle() {
            return ActivityC0618.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.InterfaceC0024
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return ActivityC0618.this.getOnBackPressedDispatcher();
        }

        @Override // androidx.lifecycle.InterfaceC0762
        public C0761 getViewModelStore() {
            return ActivityC0618.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.InterfaceC0676
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo2000(AbstractC0649 abstractC0649, Fragment fragment) {
            ActivityC0618.this.onAttachFragment(fragment);
        }

        @Override // androidx.fragment.app.AbstractC0641, androidx.fragment.app.AbstractC0631
        /* JADX INFO: renamed from: ʽ */
        public View mo1932(int i) {
            return ActivityC0618.this.findViewById(i);
        }

        @Override // androidx.fragment.app.AbstractC0641, androidx.fragment.app.AbstractC0631
        /* JADX INFO: renamed from: ʾ */
        public boolean mo1933() {
            Window window = ActivityC0618.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.AbstractC0641
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public LayoutInflater mo2002() {
            return ActivityC0618.this.getLayoutInflater().cloneInContext(ActivityC0618.this);
        }

        @Override // androidx.fragment.app.AbstractC0641
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public boolean mo2003(Fragment fragment) {
            return !ActivityC0618.this.isFinishing();
        }

        @Override // androidx.fragment.app.AbstractC0641
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public void mo2004() {
            ActivityC0618.this.supportInvalidateOptionsMenu();
        }

        @Override // androidx.fragment.app.AbstractC0641
        /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ActivityC0618 mo2001() {
            return ActivityC0618.this;
        }
    }

    public ActivityC0618() {
        this.mFragments = C0637.m2018(new C0621());
        this.mFragmentLifecycleRegistry = new C0736(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().m3401(FRAGMENTS_TAG, new C0619());
        addOnContextAvailableListener(new C0620());
    }

    private static boolean markState(AbstractC0649 abstractC0649, AbstractC0729.EnumC0732 enumC0732) {
        boolean zMarkState = false;
        for (Fragment fragment : abstractC0649.m2119()) {
            if (fragment != null) {
                if (fragment.m1923() != null) {
                    zMarkState |= markState(fragment.m1907(), enumC0732);
                }
                C0692 c0692 = fragment.f2146;
                if (c0692 != null && c0692.getLifecycle().mo2415().m2420(AbstractC0729.EnumC0732.STARTED)) {
                    fragment.f2146.m2284(enumC0732);
                    zMarkState = true;
                }
                if (fragment.f2144.mo2415().m2420(AbstractC0729.EnumC0732.STARTED)) {
                    fragment.f2144.m2433(enumC0732);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.m2039(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            AbstractC0764.m2475(this).mo2476(str2, fileDescriptor, printWriter, strArr);
        }
        this.mFragments.m2037().m2181(str, fileDescriptor, printWriter, strArr);
    }

    public AbstractC0649 getSupportFragmentManager() {
        return this.mFragments.m2037();
    }

    @Deprecated
    public AbstractC0764 getSupportLoaderManager() {
        return AbstractC0764.m2475(this);
    }

    void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), AbstractC0729.EnumC0732.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.m2038();
        super.onActivityResult(i, i2, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mFragments.m2038();
        super.onConfigurationChanged(configuration);
        this.mFragments.m2021(configuration);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ActivityC0495, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m2431(AbstractC0729.EnumC0731.ON_CREATE);
        this.mFragments.m2023();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return i == 0 ? super.onCreatePanelMenu(i, menu) | this.mFragments.m2024(menu, getMenuInflater()) : super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mFragments.m2025();
        this.mFragmentLifecycleRegistry.m2431(AbstractC0729.EnumC0731.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mFragments.m2026();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.mFragments.m2028(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.mFragments.m2022(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.mFragments.m2027(z);
    }

    @Override // android.app.Activity
    protected void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.mFragments.m2038();
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.mFragments.m2029(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.m2030();
        this.mFragmentLifecycleRegistry.m2431(AbstractC0729.EnumC0731.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.mFragments.m2031(z);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Deprecated
    protected boolean onPrepareOptionsPanel(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? onPrepareOptionsPanel(view, menu) | this.mFragments.m2032(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.m2038();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.m2038();
        super.onResume();
        this.mResumed = true;
        this.mFragments.m2036();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m2431(AbstractC0729.EnumC0731.ON_RESUME);
        this.mFragments.m2033();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.mFragments.m2038();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.m2020();
        }
        this.mFragments.m2036();
        this.mFragmentLifecycleRegistry.m2431(AbstractC0729.EnumC0731.ON_START);
        this.mFragments.m2034();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m2038();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.m2035();
        this.mFragmentLifecycleRegistry.m2431(AbstractC0729.EnumC0731.ON_STOP);
    }

    public void setEnterSharedElementCallback(AbstractC0454 abstractC0454) {
        C0471.m1473(this, abstractC0454);
    }

    public void setExitSharedElementCallback(AbstractC0454 abstractC0454) {
        C0471.m1474(this, abstractC0454);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityFromFragment(fragment, intent, i, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            C0471.m1476(this, intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            fragment.m1891(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        C0471.m1469(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        C0471.m1470(this);
    }

    public void supportStartPostponedEnterTransition() {
        C0471.m1477(this);
    }

    @Override // androidx.core.app.C0471.InterfaceC0475
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            C0471.m1475(this, intent, -1, bundle);
        } else {
            fragment.m1890(intent, i, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public ActivityC0618(int i) {
        super(i);
        this.mFragments = C0637.m2018(new C0621());
        this.mFragmentLifecycleRegistry = new C0736(this);
        this.mStopped = true;
        init();
    }
}
