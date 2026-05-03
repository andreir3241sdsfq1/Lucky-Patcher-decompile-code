package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0729;

/* JADX INFO: renamed from: androidx.lifecycle.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC0744 extends Fragment {

    /* JADX INFO: renamed from: androidx.lifecycle.ٴ$ʻ, reason: contains not printable characters */
    interface InterfaceC0745 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2448();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m2449();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m2450();
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ٴ$ʼ, reason: contains not printable characters */
    static class C0746 implements Application.ActivityLifecycleCallbacks {
        C0746() {
        }

        static void registerIn(Activity activity) {
            activity.registerActivityLifecycleCallbacks(new C0746());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            FragmentC0744.m2442(activity, AbstractC0729.EnumC0731.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            FragmentC0744.m2442(activity, AbstractC0729.EnumC0731.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            FragmentC0744.m2442(activity, AbstractC0729.EnumC0731.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            FragmentC0744.m2442(activity, AbstractC0729.EnumC0731.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            FragmentC0744.m2442(activity, AbstractC0729.EnumC0731.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            FragmentC0744.m2442(activity, AbstractC0729.EnumC0731.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m2442(Activity activity, AbstractC0729.EnumC0731 enumC0731) {
        if (activity instanceof InterfaceC0738) {
            ((InterfaceC0738) activity).getLifecycle().m2431(enumC0731);
        } else if (activity instanceof InterfaceC0735) {
            AbstractC0729 lifecycle = ((InterfaceC0735) activity).getLifecycle();
            if (lifecycle instanceof C0736) {
                ((C0736) lifecycle).m2431(enumC0731);
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m2443(AbstractC0729.EnumC0731 enumC0731) {
        if (Build.VERSION.SDK_INT < 29) {
            m2442(getActivity(), enumC0731);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m2444(InterfaceC0745 interfaceC0745) {
        if (interfaceC0745 != null) {
            interfaceC0745.m2448();
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m2445(InterfaceC0745 interfaceC0745) {
        if (interfaceC0745 != null) {
            interfaceC0745.m2449();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m2446(InterfaceC0745 interfaceC0745) {
        if (interfaceC0745 != null) {
            interfaceC0745.m2450();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m2447(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0746.registerIn(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC0744(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m2444(null);
        m2443(AbstractC0729.EnumC0731.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m2443(AbstractC0729.EnumC0731.ON_DESTROY);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m2443(AbstractC0729.EnumC0731.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m2445(null);
        m2443(AbstractC0729.EnumC0731.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m2446(null);
        m2443(AbstractC0729.EnumC0731.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m2443(AbstractC0729.EnumC0731.ON_STOP);
    }
}
