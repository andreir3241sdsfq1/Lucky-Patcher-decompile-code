package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.AbstractC0697;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0762;
import p028.C2377;
import p112.C4114;

/* JADX INFO: renamed from: androidx.fragment.app.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0689 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C0646 f2426;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0693 f2427;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Fragment f2428;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f2429 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f2430 = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.ᵢ$ʻ, reason: contains not printable characters */
    class ViewOnAttachStateChangeListenerC0690 implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f2431;

        ViewOnAttachStateChangeListenerC0690(View view) {
            this.f2431 = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f2431.removeOnAttachStateChangeListener(this);
            C2377.m6312(this.f2431);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ᵢ$ʼ, reason: contains not printable characters */
    static /* synthetic */ class C0691 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f2433;

        static {
            int[] iArr = new int[AbstractC0729.EnumC0732.values().length];
            f2433 = iArr;
            try {
                iArr[AbstractC0729.EnumC0732.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2433[AbstractC0729.EnumC0732.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2433[AbstractC0729.EnumC0732.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2433[AbstractC0729.EnumC0732.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    C0689(C0646 c0646, C0693 c0693, Fragment fragment) {
        this.f2426 = c0646;
        this.f2427 = c0693;
        this.f2428 = fragment;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean m2257(View view) {
        if (view == this.f2428.f2114) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f2428.f2114) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private Bundle m2258() {
        Bundle bundle = new Bundle();
        this.f2428.m1863(bundle);
        this.f2426.m2065(this.f2428, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f2428.f2114 != null) {
            m2275();
        }
        if (this.f2428.f2109 != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f2428.f2109);
        }
        if (this.f2428.f2111 != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f2428.f2111);
        }
        if (!this.f2428.f2116) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f2428.f2116);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m2259() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f2428);
        }
        Fragment fragment = this.f2428;
        fragment.m1841(fragment.f2107);
        C0646 c0646 = this.f2426;
        Fragment fragment2 = this.f2428;
        c0646.m2056(fragment2, fragment2.f2107, false);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m2260() {
        int iM2294 = this.f2427.m2294(this.f2428);
        Fragment fragment = this.f2428;
        fragment.f2132.addView(fragment.f2114, iM2294);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m2261() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f2428);
        }
        Fragment fragment = this.f2428;
        Fragment fragment2 = fragment.f2119;
        C0689 c0689M2297 = null;
        if (fragment2 != null) {
            C0689 c0689M22972 = this.f2427.m2297(fragment2.f2115);
            if (c0689M22972 == null) {
                throw new IllegalStateException("Fragment " + this.f2428 + " declared target fragment " + this.f2428.f2119 + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f2428;
            fragment3.f2121 = fragment3.f2119.f2115;
            fragment3.f2119 = null;
            c0689M2297 = c0689M22972;
        } else {
            String str = fragment.f2121;
            if (str != null && (c0689M2297 = this.f2427.m2297(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f2428 + " declared target fragment " + this.f2428.f2121 + " that does not belong to this FragmentManager!");
            }
        }
        if (c0689M2297 != null && (AbstractC0649.f2305 || c0689M2297.m2269().f2105 < 1)) {
            c0689M2297.m2270();
        }
        Fragment fragment4 = this.f2428;
        fragment4.f2143 = fragment4.f2141.m2120();
        Fragment fragment5 = this.f2428;
        fragment5.f2147 = fragment5.f2141.m2123();
        this.f2426.m2062(this.f2428, false);
        this.f2428.m1842();
        this.f2426.m2057(this.f2428, false);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int m2262() {
        Fragment fragment;
        ViewGroup viewGroup;
        Fragment fragment2 = this.f2428;
        if (fragment2.f2141 == null) {
            return fragment2.f2105;
        }
        int iMin = this.f2430;
        int i = C0691.f2433[fragment2.f2140.ordinal()];
        if (i != 1) {
            iMin = i != 2 ? i != 3 ? i != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment3 = this.f2428;
        if (fragment3.f2131) {
            if (fragment3.f2133) {
                iMin = Math.max(this.f2430, 2);
                View view = this.f2428.f2114;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f2430 < 4 ? Math.min(iMin, fragment3.f2105) : Math.min(iMin, 1);
            }
        }
        if (!this.f2428.f2127) {
            iMin = Math.min(iMin, 1);
        }
        AbstractC0697.C0702.EnumC0704 enumC0704M2331 = (!AbstractC0649.f2305 || (viewGroup = (fragment = this.f2428).f2132) == null) ? null : AbstractC0697.m2321(viewGroup, fragment.m1931()).m2331(this);
        if (enumC0704M2331 == AbstractC0697.C0702.EnumC0704.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (enumC0704M2331 == AbstractC0697.C0702.EnumC0704.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f2428;
            if (fragment4.f2129) {
                iMin = fragment4.m1927() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f2428;
        if (fragment5.f2118 && fragment5.f2105 < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f2428);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m2263() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f2428);
        }
        Fragment fragment = this.f2428;
        if (fragment.f2130) {
            fragment.m1871(fragment.f2107);
            this.f2428.f2105 = 1;
            return;
        }
        this.f2426.m2063(fragment, fragment.f2107, false);
        Fragment fragment2 = this.f2428;
        fragment2.m1845(fragment2.f2107);
        C0646 c0646 = this.f2426;
        Fragment fragment3 = this.f2428;
        c0646.m2058(fragment3, fragment3.f2107, false);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m2264() {
        String resourceName;
        if (this.f2428.f2131) {
            return;
        }
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2428);
        }
        Fragment fragment = this.f2428;
        LayoutInflater layoutInflaterM1851 = fragment.m1851(fragment.f2107);
        Fragment fragment2 = this.f2428;
        ViewGroup viewGroup = fragment2.f2132;
        if (viewGroup == null) {
            int i = fragment2.f2151;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f2428 + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.f2141.m2116().mo1932(this.f2428.f2151);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f2428;
                    if (!fragment3.f2135) {
                        try {
                            resourceName = fragment3.m1894().getResourceName(this.f2428.f2151);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f2428.f2151) + " (" + resourceName + ") for fragment " + this.f2428);
                    }
                }
            }
        }
        Fragment fragment4 = this.f2428;
        fragment4.f2132 = viewGroup;
        fragment4.mo1847(layoutInflaterM1851, viewGroup, fragment4.f2107);
        View view = this.f2428.f2114;
        if (view != null) {
            boolean z = false;
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f2428;
            fragment5.f2114.setTag(C4114.f11072, fragment5);
            if (viewGroup != null) {
                m2260();
            }
            Fragment fragment6 = this.f2428;
            if (fragment6.f2136) {
                fragment6.f2114.setVisibility(8);
            }
            if (C2377.m6373(this.f2428.f2114)) {
                C2377.m6312(this.f2428.f2114);
            } else {
                View view2 = this.f2428.f2114;
                view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0690(view2));
            }
            this.f2428.m1866();
            C0646 c0646 = this.f2426;
            Fragment fragment7 = this.f2428;
            c0646.m2068(fragment7, fragment7.f2114, fragment7.f2107, false);
            int visibility = this.f2428.f2114.getVisibility();
            float alpha = this.f2428.f2114.getAlpha();
            if (AbstractC0649.f2305) {
                this.f2428.m1884(alpha);
                Fragment fragment8 = this.f2428;
                if (fragment8.f2132 != null && visibility == 0) {
                    View viewFindFocus = fragment8.f2114.findFocus();
                    if (viewFindFocus != null) {
                        this.f2428.m1877(viewFindFocus);
                        if (AbstractC0649.m2082(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f2428);
                        }
                    }
                    this.f2428.f2114.setAlpha(0.0f);
                }
            } else {
                Fragment fragment9 = this.f2428;
                if (visibility == 0 && fragment9.f2132 != null) {
                    z = true;
                }
                fragment9.f2126 = z;
            }
        }
        this.f2428.f2105 = 2;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m2265() {
        Fragment fragmentM2290;
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f2428);
        }
        Fragment fragment = this.f2428;
        boolean zIsChangingConfigurations = true;
        boolean z = fragment.f2129 && !fragment.m1927();
        if (!z && !this.f2427.m2299().m2223(this.f2428)) {
            String str = this.f2428.f2121;
            if (str != null && (fragmentM2290 = this.f2427.m2290(str)) != null && fragmentM2290.f2101) {
                this.f2428.f2119 = fragmentM2290;
            }
            this.f2428.f2105 = 0;
            return;
        }
        AbstractC0641<?> abstractC0641 = this.f2428.f2143;
        if (abstractC0641 instanceof InterfaceC0762) {
            zIsChangingConfigurations = this.f2427.m2299().m2220();
        } else if (abstractC0641.m2049() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC0641.m2049()).isChangingConfigurations();
        }
        if (z || zIsChangingConfigurations) {
            this.f2427.m2299().m2215(this.f2428);
        }
        this.f2428.m1848();
        this.f2426.m2059(this.f2428, false);
        for (C0689 c0689 : this.f2427.m2295()) {
            if (c0689 != null) {
                Fragment fragmentM2269 = c0689.m2269();
                if (this.f2428.f2115.equals(fragmentM2269.f2121)) {
                    fragmentM2269.f2119 = this.f2428;
                    fragmentM2269.f2121 = null;
                }
            }
        }
        Fragment fragment2 = this.f2428;
        String str2 = fragment2.f2121;
        if (str2 != null) {
            fragment2.f2119 = this.f2427.m2290(str2);
        }
        this.f2427.m2301(this);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m2266() {
        View view;
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f2428);
        }
        Fragment fragment = this.f2428;
        ViewGroup viewGroup = fragment.f2132;
        if (viewGroup != null && (view = fragment.f2114) != null) {
            viewGroup.removeView(view);
        }
        this.f2428.m1849();
        this.f2426.m2069(this.f2428, false);
        Fragment fragment2 = this.f2428;
        fragment2.f2132 = null;
        fragment2.f2114 = null;
        fragment2.f2146 = null;
        fragment2.f2148.mo2388(null);
        this.f2428.f2133 = false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m2267() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f2428);
        }
        this.f2428.m1850();
        this.f2426.m2060(this.f2428, false);
        Fragment fragment = this.f2428;
        fragment.f2105 = -1;
        fragment.f2143 = null;
        fragment.f2147 = null;
        fragment.f2141 = null;
        if ((!fragment.f2129 || fragment.m1927()) && !this.f2427.m2299().m2223(this.f2428)) {
            return;
        }
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f2428);
        }
        this.f2428.m1922();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m2268() {
        Fragment fragment = this.f2428;
        if (fragment.f2131 && fragment.f2133 && !fragment.f2137) {
            if (AbstractC0649.m2082(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2428);
            }
            Fragment fragment2 = this.f2428;
            fragment2.mo1847(fragment2.m1851(fragment2.f2107), null, this.f2428.f2107);
            View view = this.f2428.f2114;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f2428;
                fragment3.f2114.setTag(C4114.f11072, fragment3);
                Fragment fragment4 = this.f2428;
                if (fragment4.f2136) {
                    fragment4.f2114.setVisibility(8);
                }
                this.f2428.m1866();
                C0646 c0646 = this.f2426;
                Fragment fragment5 = this.f2428;
                c0646.m2068(fragment5, fragment5.f2114, fragment5.f2107, false);
                this.f2428.f2105 = 2;
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    Fragment m2269() {
        return this.f2428;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    void m2270() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f2429) {
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m2269());
                return;
            }
            return;
        }
        try {
            this.f2429 = true;
            while (true) {
                int iM2262 = m2262();
                Fragment fragment = this.f2428;
                int i = fragment.f2105;
                if (iM2262 == i) {
                    if (AbstractC0649.f2305 && fragment.f2124) {
                        if (fragment.f2114 != null && (viewGroup = fragment.f2132) != null) {
                            AbstractC0697 abstractC0697M2321 = AbstractC0697.m2321(viewGroup, fragment.m1931());
                            if (this.f2428.f2136) {
                                abstractC0697M2321.m2325(this);
                            } else {
                                abstractC0697M2321.m2327(this);
                            }
                        }
                        Fragment fragment2 = this.f2428;
                        AbstractC0649 abstractC0649 = fragment2.f2141;
                        if (abstractC0649 != null) {
                            abstractC0649.m2130(fragment2);
                        }
                        Fragment fragment3 = this.f2428;
                        fragment3.f2124 = false;
                        fragment3.m1822(fragment3.f2136);
                    }
                    this.f2429 = false;
                    return;
                }
                if (iM2262 <= i) {
                    switch (i - 1) {
                        case -1:
                            m2267();
                            break;
                        case 0:
                            m2265();
                            break;
                        case 1:
                            m2266();
                            this.f2428.f2105 = 1;
                            break;
                        case 2:
                            fragment.f2133 = false;
                            fragment.f2105 = 2;
                            break;
                        case 3:
                            if (AbstractC0649.m2082(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f2428);
                            }
                            Fragment fragment4 = this.f2428;
                            if (fragment4.f2114 != null && fragment4.f2109 == null) {
                                m2275();
                            }
                            Fragment fragment5 = this.f2428;
                            if (fragment5.f2114 != null && (viewGroup3 = fragment5.f2132) != null) {
                                AbstractC0697.m2321(viewGroup3, fragment5.m1931()).m2326(this);
                            }
                            this.f2428.f2105 = 3;
                            break;
                        case 4:
                            m2278();
                            break;
                        case 5:
                            fragment.f2105 = 5;
                            break;
                        case 6:
                            m2271();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            m2261();
                            break;
                        case 1:
                            m2263();
                            break;
                        case 2:
                            m2268();
                            m2264();
                            break;
                        case 3:
                            m2259();
                            break;
                        case 4:
                            if (fragment.f2114 != null && (viewGroup2 = fragment.f2132) != null) {
                                AbstractC0697.m2321(viewGroup2, fragment.m1931()).m2324(AbstractC0697.C0702.EnumC0705.m2347(this.f2428.f2114.getVisibility()), this);
                            }
                            this.f2428.f2105 = 4;
                            break;
                        case 5:
                            m2277();
                            break;
                        case 6:
                            fragment.f2105 = 6;
                            break;
                        case 7:
                            m2273();
                            break;
                    }
                }
            }
        } catch (Throwable th) {
            this.f2429 = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    void m2271() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f2428);
        }
        this.f2428.m1858();
        this.f2426.m2061(this.f2428, false);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m2272(ClassLoader classLoader) {
        Bundle bundle = this.f2428.f2107;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f2428;
        fragment.f2109 = fragment.f2107.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f2428;
        fragment2.f2111 = fragment2.f2107.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f2428;
        fragment3.f2121 = fragment3.f2107.getString("android:target_state");
        Fragment fragment4 = this.f2428;
        if (fragment4.f2121 != null) {
            fragment4.f2123 = fragment4.f2107.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f2428;
        Boolean bool = fragment5.f2113;
        if (bool != null) {
            fragment5.f2116 = bool.booleanValue();
            this.f2428.f2113 = null;
        } else {
            fragment5.f2116 = fragment5.f2107.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f2428;
        if (fragment6.f2116) {
            return;
        }
        fragment6.f2118 = true;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m2273() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f2428);
        }
        View viewM1921 = this.f2428.m1921();
        if (viewM1921 != null && m2257(viewM1921)) {
            boolean zRequestFocus = viewM1921.requestFocus();
            if (AbstractC0649.m2082(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(viewM1921);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f2428);
                sb.append(" resulting in focused view ");
                sb.append(this.f2428.f2114.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f2428.m1877(null);
        this.f2428.m1862();
        this.f2426.m2064(this.f2428, false);
        Fragment fragment = this.f2428;
        fragment.f2107 = null;
        fragment.f2109 = null;
        fragment.f2111 = null;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    C0681 m2274() {
        C0681 c0681 = new C0681(this.f2428);
        Fragment fragment = this.f2428;
        if (fragment.f2105 <= -1 || c0681.f2409 != null) {
            c0681.f2409 = fragment.f2107;
        } else {
            Bundle bundleM2258 = m2258();
            c0681.f2409 = bundleM2258;
            if (this.f2428.f2121 != null) {
                if (bundleM2258 == null) {
                    c0681.f2409 = new Bundle();
                }
                c0681.f2409.putString("android:target_state", this.f2428.f2121);
                int i = this.f2428.f2123;
                if (i != 0) {
                    c0681.f2409.putInt("android:target_req_state", i);
                }
            }
        }
        return c0681;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m2275() {
        if (this.f2428.f2114 == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f2428.f2114.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f2428.f2109 = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f2428.f2146.m2283(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f2428.f2111 = bundle;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m2276(int i) {
        this.f2430 = i;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m2277() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f2428);
        }
        this.f2428.m1864();
        this.f2426.m2066(this.f2428, false);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m2278() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f2428);
        }
        this.f2428.m1865();
        this.f2426.m2067(this.f2428, false);
    }

    C0689(C0646 c0646, C0693 c0693, ClassLoader classLoader, C0639 c0639, C0681 c0681) {
        this.f2426 = c0646;
        this.f2427 = c0693;
        Fragment fragmentMo2046 = c0639.mo2046(classLoader, c0681.f2397);
        this.f2428 = fragmentMo2046;
        Bundle bundle = c0681.f2406;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentMo2046.m1876(c0681.f2406);
        fragmentMo2046.f2115 = c0681.f2398;
        fragmentMo2046.f2131 = c0681.f2399;
        fragmentMo2046.f2135 = true;
        fragmentMo2046.f2149 = c0681.f2400;
        fragmentMo2046.f2151 = c0681.f2401;
        fragmentMo2046.f2152 = c0681.f2402;
        fragmentMo2046.f2101 = c0681.f2403;
        fragmentMo2046.f2129 = c0681.f2404;
        fragmentMo2046.f2138 = c0681.f2405;
        fragmentMo2046.f2136 = c0681.f2407;
        fragmentMo2046.f2140 = AbstractC0729.EnumC0732.values()[c0681.f2408];
        Bundle bundle2 = c0681.f2409;
        if (bundle2 != null) {
            fragmentMo2046.f2107 = bundle2;
        } else {
            fragmentMo2046.f2107 = new Bundle();
        }
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentMo2046);
        }
    }

    C0689(C0646 c0646, C0693 c0693, Fragment fragment, C0681 c0681) {
        this.f2426 = c0646;
        this.f2427 = c0693;
        this.f2428 = fragment;
        fragment.f2109 = null;
        fragment.f2111 = null;
        fragment.f2139 = 0;
        fragment.f2133 = false;
        fragment.f2127 = false;
        Fragment fragment2 = fragment.f2119;
        fragment.f2121 = fragment2 != null ? fragment2.f2115 : null;
        fragment.f2119 = null;
        Bundle bundle = c0681.f2409;
        if (bundle != null) {
            fragment.f2107 = bundle;
        } else {
            fragment.f2107 = new Bundle();
        }
    }
}
