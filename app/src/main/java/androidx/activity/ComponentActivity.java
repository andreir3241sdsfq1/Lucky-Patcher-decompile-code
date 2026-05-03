package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.result.AbstractC0015;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.C0017;
import androidx.activity.result.InterfaceC0014;
import androidx.activity.result.InterfaceC0016;
import androidx.core.app.ActivityC0495;
import androidx.core.app.C0471;
import androidx.core.app.C0477;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.C0736;
import androidx.lifecycle.C0748;
import androidx.lifecycle.C0753;
import androidx.lifecycle.C0755;
import androidx.lifecycle.C0761;
import androidx.lifecycle.C0763;
import androidx.lifecycle.FragmentC0744;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;
import androidx.lifecycle.InterfaceC0762;
import androidx.savedstate.C0879;
import androidx.savedstate.C0881;
import androidx.savedstate.InterfaceC0880;
import androidx.savedstate.SavedStateRegistry;
import java.util.concurrent.atomic.AtomicInteger;
import p000.C1823;
import p000.InterfaceC1824;
import p026.AbstractC2322;
import p120.C4149;
import p131.C4362;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends ActivityC0495 implements InterfaceC0735, InterfaceC0762, InterfaceC0880, InterfaceC0024, InterfaceC0016 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final ActivityResultRegistry mActivityResultRegistry;
    private int mContentLayoutId;
    final C1823 mContextAwareHelper;
    private C0755.InterfaceC0757 mDefaultFactory;
    private final C0736 mLifecycleRegistry;
    private final AtomicInteger mNextLocalRequestCode;
    private final OnBackPressedDispatcher mOnBackPressedDispatcher;
    final C0879 mSavedStateRegistryController;
    private C0761 mViewModelStore;

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$ʻ, reason: contains not printable characters */
    class RunnableC0000 implements Runnable {
        RunnableC0000() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$ʼ, reason: contains not printable characters */
    class C0001 extends ActivityResultRegistry {

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC0002 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f5;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ AbstractC2322.C2323 f6;

            RunnableC0002(int i, AbstractC2322.C2323 c2323) {
                this.f5 = i;
                this.f6 = c2323;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0001.this.m13(this.f5, this.f6.m6230());
            }
        }

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$ʼ$ʼ, reason: contains not printable characters */
        class RunnableC0003 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f8;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ IntentSender.SendIntentException f9;

            RunnableC0003(int i, IntentSender.SendIntentException sendIntentException) {
                this.f8 = i;
                this.f9 = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0001.this.m12(this.f8, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f9));
            }
        }

        C0001() {
        }

        @Override // androidx.activity.result.ActivityResultRegistry
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public <I, O> void mo1(int i, AbstractC2322<I, O> abstractC2322, I i2, C0477 c0477) {
            Bundle bundle;
            ComponentActivity componentActivity = ComponentActivity.this;
            AbstractC2322.C2323<O> c2323Mo6229 = abstractC2322.mo6229(componentActivity, i2);
            if (c2323Mo6229 != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0002(i, c2323Mo6229));
                return;
            }
            Intent intentMo2198 = abstractC2322.mo2198(componentActivity, i2);
            if (intentMo2198.getExtras() != null && intentMo2198.getExtras().getClassLoader() == null) {
                intentMo2198.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentMo2198.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                Bundle bundleExtra = intentMo2198.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentMo2198.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                bundle = bundleExtra;
            } else {
                bundle = null;
            }
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo2198.getAction())) {
                String[] stringArrayExtra = intentMo2198.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                C0471.m1472(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo2198.getAction())) {
                C0471.m1475(componentActivity, intentMo2198, i, bundle);
                return;
            }
            C0017 c0017 = (C0017) intentMo2198.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                C0471.m1476(componentActivity, c0017.m33(), i, c0017.m30(), c0017.m31(), c0017.m32(), 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0003(i, e));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$ʽ, reason: contains not printable characters */
    class C0004 implements SavedStateRegistry.InterfaceC0877 {
        C0004() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.InterfaceC0877
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public Bundle mo2() {
            Bundle bundle = new Bundle();
            ComponentActivity.this.mActivityResultRegistry.m15(bundle);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$ʾ, reason: contains not printable characters */
    class C0005 implements InterfaceC1824 {
        C0005() {
        }

        @Override // p000.InterfaceC1824
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo3(Context context) {
            Bundle bundleM3398 = ComponentActivity.this.getSavedStateRegistry().m3398(ComponentActivity.ACTIVITY_RESULT_TAG);
            if (bundleM3398 != null) {
                ComponentActivity.this.mActivityResultRegistry.m14(bundleM3398);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$ʿ, reason: contains not printable characters */
    static final class C0006 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        Object f13;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C0761 f14;

        C0006() {
        }
    }

    public ComponentActivity() {
        this.mContextAwareHelper = new C1823();
        this.mLifecycleRegistry = new C0736(this);
        this.mSavedStateRegistryController = C0879.m3403(this);
        this.mOnBackPressedDispatcher = new OnBackPressedDispatcher(new RunnableC0000());
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new C0001();
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            getLifecycle().mo2414(new InterfaceC0733() { // from class: androidx.activity.ComponentActivity.3
                @Override // androidx.lifecycle.InterfaceC0733
                /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
                public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
                    if (enumC0731 == AbstractC0729.EnumC0731.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                        if (viewPeekDecorView != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                        }
                    }
                }
            });
        }
        getLifecycle().mo2414(new InterfaceC0733() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.InterfaceC0733
            /* JADX INFO: renamed from: ʾ */
            public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
                if (enumC0731 == AbstractC0729.EnumC0731.ON_DESTROY) {
                    ComponentActivity.this.mContextAwareHelper.m5512();
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.getViewModelStore().m2470();
                }
            }
        });
        getLifecycle().mo2414(new InterfaceC0733() { // from class: androidx.activity.ComponentActivity.5
            @Override // androidx.lifecycle.InterfaceC0733
            /* JADX INFO: renamed from: ʾ */
            public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
                ComponentActivity.this.ensureViewModelStore();
                ComponentActivity.this.getLifecycle().mo2416(this);
            }
        });
        if (19 <= i && i <= 23) {
            getLifecycle().mo2414(new ImmLeaksCleaner(this));
        }
        getSavedStateRegistry().m3401(ACTIVITY_RESULT_TAG, new C0004());
        addOnContextAvailableListener(new C0005());
    }

    private void initViewTreeOwners() {
        C0763.m2474(getWindow().getDecorView(), this);
        C0748.m2452(getWindow().getDecorView(), this);
        C0881.m3407(getWindow().getDecorView(), this);
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    public final void addOnContextAvailableListener(InterfaceC1824 interfaceC1824) {
        this.mContextAwareHelper.m5511(interfaceC1824);
    }

    void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            C0006 c0006 = (C0006) getLastNonConfigurationInstance();
            if (c0006 != null) {
                this.mViewModelStore = c0006.f14;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new C0761();
            }
        }
    }

    @Override // androidx.activity.result.InterfaceC0016
    public final ActivityResultRegistry getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    public C0755.InterfaceC0757 getDefaultViewModelProviderFactory() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new C0753(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        C0006 c0006 = (C0006) getLastNonConfigurationInstance();
        if (c0006 != null) {
            return c0006.f13;
        }
        return null;
    }

    @Override // androidx.core.app.ActivityC0495, androidx.lifecycle.InterfaceC0735
    public AbstractC0729 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // androidx.activity.InterfaceC0024
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    @Override // androidx.savedstate.InterfaceC0880
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.m3404();
    }

    @Override // androidx.lifecycle.InterfaceC0762
    public C0761 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    @Override // android.app.Activity
    @Deprecated
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (this.mActivityResultRegistry.m12(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.m7();
    }

    @Override // androidx.core.app.ActivityC0495, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.m3405(bundle);
        this.mContextAwareHelper.m5513(this);
        super.onCreate(bundle);
        FragmentC0744.m2447(this);
        int i = this.mContentLayoutId;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.m12(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0006 c0006;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        C0761 c0761 = this.mViewModelStore;
        if (c0761 == null && (c0006 = (C0006) getLastNonConfigurationInstance()) != null) {
            c0761 = c0006.f14;
        }
        if (c0761 == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        C0006 c00062 = new C0006();
        c00062.f13 = objOnRetainCustomNonConfigurationInstance;
        c00062.f14 = c0761;
        return c00062;
    }

    @Override // androidx.core.app.ActivityC0495, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        AbstractC0729 lifecycle = getLifecycle();
        if (lifecycle instanceof C0736) {
            ((C0736) lifecycle).m2433(AbstractC0729.EnumC0732.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.m3406(bundle);
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.m5514();
    }

    public final <I, O> AbstractC0015<I> registerForActivityResult(AbstractC2322<I, O> abstractC2322, ActivityResultRegistry activityResultRegistry, InterfaceC0014<O> interfaceC0014) {
        return activityResultRegistry.m16("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, abstractC2322, interfaceC0014);
    }

    public final void removeOnContextAvailableListener(InterfaceC1824 interfaceC1824) {
        this.mContextAwareHelper.m5515(interfaceC1824);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C4149.m9186()) {
                C4149.m9183("reportFullyDrawn() for " + getComponentName());
            }
            int i = Build.VERSION.SDK_INT;
            if (i > 19) {
                super.reportFullyDrawn();
            } else if (i == 19 && C4362.m9746(this, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                super.reportFullyDrawn();
            }
            C4149.m9184();
        } catch (Throwable th) {
            C4149.m9184();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        initViewTreeOwners();
        super.setContentView(i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        initViewTreeOwners();
        super.setContentView(view);
    }

    public final <I, O> AbstractC0015<I> registerForActivityResult(AbstractC2322<I, O> abstractC2322, InterfaceC0014<O> interfaceC0014) {
        return registerForActivityResult(abstractC2322, this.mActivityResultRegistry, interfaceC0014);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        super.setContentView(view, layoutParams);
    }

    public ComponentActivity(int i) {
        this();
        this.mContentLayoutId = i;
    }
}
