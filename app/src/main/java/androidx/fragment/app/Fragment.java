package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.AbstractC0454;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.C0736;
import androidx.lifecycle.C0741;
import androidx.lifecycle.C0748;
import androidx.lifecycle.C0755;
import androidx.lifecycle.C0761;
import androidx.lifecycle.C0763;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;
import androidx.lifecycle.InterfaceC0762;
import androidx.lifecycle.LiveData;
import androidx.loader.app.AbstractC0764;
import androidx.savedstate.C0879;
import androidx.savedstate.C0881;
import androidx.savedstate.InterfaceC0880;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.jf.dexlib2.Opcode;
import p028.C2485;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0735, InterfaceC0762, InterfaceC0880 {

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    static final Object f2100 = new Object();

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    boolean f2101;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private int f2102;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    boolean f2106;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Bundle f2107;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    boolean f2108;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    SparseArray<Parcelable> f2109;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private boolean f2110;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Bundle f2111;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    Boolean f2113;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    View f2114;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    Bundle f2117;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    boolean f2118;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    Fragment f2119;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    C0586 f2122;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int f2123;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    boolean f2124;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    boolean f2126;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    boolean f2127;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    float f2128;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    boolean f2129;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    boolean f2130;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean f2131;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    ViewGroup f2132;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean f2133;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    C0755.InterfaceC0757 f2134;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    boolean f2135;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean f2136;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    boolean f2137;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    boolean f2138;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    int f2139;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    AbstractC0649 f2141;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    LayoutInflater f2142;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    AbstractC0641<?> f2143;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    C0736 f2144;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    C0692 f2146;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    Fragment f2147;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    int f2149;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    C0879 f2150;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    int f2151;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    String f2152;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f2105 = -1;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    String f2115 = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    String f2121 = null;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Boolean f2125 = null;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    AbstractC0649 f2145 = new C0668();

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    boolean f2112 = true;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    boolean f2116 = true;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    Runnable f2120 = new RunnableC0582();

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    AbstractC0729.EnumC0732 f2140 = AbstractC0729.EnumC0732.RESUMED;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    C0741<InterfaceC0735> f2148 = new C0741<>();

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private final AtomicInteger f2103 = new AtomicInteger();

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private final ArrayList<AbstractC0588> f2104 = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ʻ, reason: contains not printable characters */
    class RunnableC0582 implements Runnable {
        RunnableC0582() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m1892();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ʼ, reason: contains not printable characters */
    class RunnableC0583 implements Runnable {
        RunnableC0583() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m1800(false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ʽ, reason: contains not printable characters */
    class RunnableC0584 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0697 f2156;

        RunnableC0584(AbstractC0697 abstractC0697) {
            this.f2156 = abstractC0697;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2156.m2328();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ʾ, reason: contains not printable characters */
    class C0585 extends AbstractC0631 {
        C0585() {
        }

        @Override // androidx.fragment.app.AbstractC0631
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public View mo1932(int i) {
            View view = Fragment.this.f2114;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC0631
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public boolean mo1933() {
            return Fragment.this.f2114 != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ʿ, reason: contains not printable characters */
    static class C0586 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        View f2159;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        Animator f2160;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f2161;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2162;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f2163;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f2164;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        int f2165;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        int f2166;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        ArrayList<String> f2167;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        ArrayList<String> f2168;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        Object f2169 = null;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        Object f2170;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        Object f2171;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        Object f2172;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        Object f2173;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        Object f2174;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        Boolean f2175;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        Boolean f2176;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        float f2177;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        View f2178;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        boolean f2179;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        InterfaceC0589 f2180;

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        boolean f2181;

        C0586() {
            Object obj = Fragment.f2100;
            this.f2170 = obj;
            this.f2171 = null;
            this.f2172 = obj;
            this.f2173 = null;
            this.f2174 = obj;
            this.f2177 = 1.0f;
            this.f2178 = null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ˆ, reason: contains not printable characters */
    public static class C0587 extends RuntimeException {
        public C0587(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ˈ, reason: contains not printable characters */
    private static abstract class AbstractC0588 {
        private AbstractC0588() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        abstract void m1934();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$ˉ, reason: contains not printable characters */
    interface InterfaceC0589 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo1935();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void mo1936();
    }

    public Fragment() {
        m1797();
    }

    /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
    private void m1795() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f2114 != null) {
            m1872(this.f2107);
        }
        this.f2107 = null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C0586 m1796() {
        if (this.f2122 == null) {
            this.f2122 = new C0586();
        }
        return this.f2122;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private void m1797() {
        this.f2144 = new C0736(this);
        this.f2150 = C0879.m3403(this);
        this.f2134 = null;
    }

    @Deprecated
    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public static Fragment m1798(Context context, String str, Bundle bundle) {
        try {
            Fragment fragmentNewInstance = C0639.m2045(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle != null) {
                bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
                fragmentNewInstance.m1876(bundle);
            }
            return fragmentNewInstance;
        } catch (IllegalAccessException e) {
            throw new C0587("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw new C0587("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new C0587("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new C0587("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int m1799() {
        AbstractC0729.EnumC0732 enumC0732 = this.f2140;
        return (enumC0732 == AbstractC0729.EnumC0732.INITIALIZED || this.f2147 == null) ? enumC0732.ordinal() : Math.min(enumC0732.ordinal(), this.f2147.m1799());
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.lifecycle.InterfaceC0735
    public AbstractC0729 getLifecycle() {
        return this.f2144;
    }

    @Override // androidx.savedstate.InterfaceC0880
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.f2150.m3404();
    }

    @Override // androidx.lifecycle.InterfaceC0762
    public C0761 getViewModelStore() {
        if (this.f2141 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m1799() != AbstractC0729.EnumC0732.INITIALIZED.ordinal()) {
            return this.f2141.m2127(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f2110 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m1868().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f2110 = true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(Opcode.VOLATILE_FIELD_ACCESSOR);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f2115);
        if (this.f2149 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f2149));
        }
        if (this.f2152 != null) {
            sb.append(" tag=");
            sb.append(this.f2152);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m1800(boolean z) {
        ViewGroup viewGroup;
        AbstractC0649 abstractC0649;
        C0586 c0586 = this.f2122;
        InterfaceC0589 interfaceC0589 = null;
        if (c0586 != null) {
            c0586.f2179 = false;
            InterfaceC0589 interfaceC05892 = c0586.f2180;
            c0586.f2180 = null;
            interfaceC0589 = interfaceC05892;
        }
        if (interfaceC0589 != null) {
            interfaceC0589.mo1935();
            return;
        }
        if (!AbstractC0649.f2305 || this.f2114 == null || (viewGroup = this.f2132) == null || (abstractC0649 = this.f2141) == null) {
            return;
        }
        AbstractC0697 abstractC0697M2321 = AbstractC0697.m2321(viewGroup, abstractC0649);
        abstractC0697M2321.m2333();
        if (z) {
            this.f2143.m2050().post(new RunnableC0584(abstractC0697M2321));
        } else {
            abstractC0697M2321.m2328();
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    int m1801() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return 0;
        }
        return c0586.f2165;
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public final boolean m1802() {
        return this.f2129;
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    final boolean m1803() {
        Fragment fragmentM1930 = m1930();
        return fragmentM1930 != null && (fragmentM1930.m1802() || fragmentM1930.m1803());
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public final boolean m1804() {
        AbstractC0649 abstractC0649 = this.f2141;
        if (abstractC0649 == null) {
            return false;
        }
        return abstractC0649.m2135();
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    void m1805() {
        this.f2145.m2143();
    }

    @Deprecated
    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public void mo1806(Bundle bundle) {
        this.f2110 = true;
    }

    @Deprecated
    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public void mo1807(int i, int i2, Intent intent) {
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public void m1808(Activity activity) {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public void mo1809(Context context) {
        this.f2110 = true;
        AbstractC0641<?> abstractC0641 = this.f2143;
        Activity activityM2048 = abstractC0641 == null ? null : abstractC0641.m2048();
        if (activityM2048 != null) {
            this.f2110 = false;
            m1808(activityM2048);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public void m1810(Fragment fragment) {
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public boolean m1811(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public void mo1812(Bundle bundle) {
        this.f2110 = true;
        m1871(bundle);
        if (this.f2145.m2134(1)) {
            return;
        }
        this.f2145.m2106();
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public Animation m1813(int i, boolean z, int i2) {
        return null;
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public Animator m1814(int i, boolean z, int i2) {
        return null;
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public void mo1815(Menu menu, MenuInflater menuInflater) {
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public View mo1816(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.f2102;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public void mo1817() {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    public void m1818() {
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public void mo1819() {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public void mo1820() {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public LayoutInflater mo1821(Bundle bundle) {
        return m1925(bundle);
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public void m1822(boolean z) {
    }

    @Deprecated
    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public void m1823(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public void m1824(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f2110 = true;
        AbstractC0641<?> abstractC0641 = this.f2143;
        Activity activityM2048 = abstractC0641 == null ? null : abstractC0641.m2048();
        if (activityM2048 != null) {
            this.f2110 = false;
            m1823(activityM2048, attributeSet, bundle);
        }
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    public void m1825(boolean z) {
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    AbstractC0631 mo1826() {
        return new C0585();
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public boolean mo1827(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public Object m1828() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        Object obj = c0586.f2172;
        return obj == f2100 ? m1917() : obj;
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public void m1829(Menu menu) {
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public void mo1830() {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public void m1831(boolean z) {
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public void mo1832(Menu menu) {
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    public void m1833(boolean z) {
    }

    @Deprecated
    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    public void mo1834(int i, String[] strArr, int[] iArr) {
    }

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    public void mo1835() {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    public void mo1836(Bundle bundle) {
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    public void mo1837() {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    public void mo1838() {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    public void m1839(View view, Bundle bundle) {
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public void mo1840(Bundle bundle) {
        this.f2110 = true;
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    void m1841(Bundle bundle) {
        this.f2145.m2143();
        this.f2105 = 3;
        this.f2110 = false;
        mo1806(bundle);
        if (this.f2110) {
            m1795();
            this.f2145.m2190();
        } else {
            throw new C0715("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    void m1842() {
        Iterator<AbstractC0588> it = this.f2104.iterator();
        while (it.hasNext()) {
            it.next().m1934();
        }
        this.f2104.clear();
        this.f2145.m2172(this.f2143, mo1826(), this);
        this.f2105 = 0;
        this.f2110 = false;
        mo1809(this.f2143.m2049());
        if (this.f2110) {
            this.f2141.m2164(this);
            this.f2145.m2191();
        } else {
            throw new C0715("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    void m1843(Configuration configuration) {
        onConfigurationChanged(configuration);
        this.f2145.m2182(configuration);
    }

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    boolean m1844(MenuItem menuItem) {
        if (this.f2136) {
            return false;
        }
        if (m1811(menuItem)) {
            return true;
        }
        return this.f2145.m2183(menuItem);
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    void m1845(Bundle bundle) {
        this.f2145.m2143();
        this.f2105 = 1;
        this.f2110 = false;
        if (Build.VERSION.SDK_INT >= 19) {
            this.f2144.mo2414(new InterfaceC0733() { // from class: androidx.fragment.app.Fragment.5
                @Override // androidx.lifecycle.InterfaceC0733
                /* JADX INFO: renamed from: ʾ */
                public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
                    View view;
                    if (enumC0731 != AbstractC0729.EnumC0731.ON_STOP || (view = Fragment.this.f2114) == null) {
                        return;
                    }
                    view.cancelPendingInputEvents();
                }
            });
        }
        this.f2150.m3405(bundle);
        mo1812(bundle);
        this.f2130 = true;
        if (this.f2110) {
            this.f2144.m2431(AbstractC0729.EnumC0731.ON_CREATE);
            return;
        }
        throw new C0715("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    boolean m1846(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.f2136) {
            return false;
        }
        if (this.f2106 && this.f2112) {
            mo1815(menu, menuInflater);
            z = true;
        }
        return z | this.f2145.m2146(menu, menuInflater);
    }

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    void mo1847(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f2145.m2143();
        this.f2137 = true;
        this.f2146 = new C0692(this, getViewModelStore());
        View viewMo1816 = mo1816(layoutInflater, viewGroup, bundle);
        this.f2114 = viewMo1816;
        if (viewMo1816 == null) {
            if (this.f2146.m2281()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f2146 = null;
        } else {
            this.f2146.m2280();
            C0763.m2474(this.f2114, this.f2146);
            C0748.m2452(this.f2114, this.f2146);
            C0881.m3407(this.f2114, this.f2146);
            this.f2148.mo2388(this.f2146);
        }
    }

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    void m1848() {
        this.f2145.m2124();
        this.f2144.m2431(AbstractC0729.EnumC0731.ON_DESTROY);
        this.f2105 = 0;
        this.f2110 = false;
        this.f2130 = false;
        mo1817();
        if (this.f2110) {
            return;
        }
        throw new C0715("Fragment " + this + " did not call through to super.onDestroy()");
    }

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    void m1849() {
        this.f2145.m2162();
        if (this.f2114 != null && this.f2146.getLifecycle().mo2415().m2420(AbstractC0729.EnumC0732.CREATED)) {
            this.f2146.m2279(AbstractC0729.EnumC0731.ON_DESTROY);
        }
        this.f2105 = 1;
        this.f2110 = false;
        mo1819();
        if (this.f2110) {
            AbstractC0764.m2475(this).mo2477();
            this.f2137 = false;
        } else {
            throw new C0715("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    void m1850() {
        this.f2105 = -1;
        this.f2110 = false;
        mo1820();
        this.f2142 = null;
        if (this.f2110) {
            if (this.f2145.m2131()) {
                return;
            }
            this.f2145.m2124();
            this.f2145 = new C0668();
            return;
        }
        throw new C0715("Fragment " + this + " did not call through to super.onDetach()");
    }

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    LayoutInflater m1851(Bundle bundle) {
        LayoutInflater layoutInflaterMo1821 = mo1821(bundle);
        this.f2142 = layoutInflaterMo1821;
        return layoutInflaterMo1821;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m1852(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f2149));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f2151));
        printWriter.print(" mTag=");
        printWriter.println(this.f2152);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f2105);
        printWriter.print(" mWho=");
        printWriter.print(this.f2115);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f2139);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f2127);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f2129);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f2131);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f2133);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f2136);
        printWriter.print(" mDetached=");
        printWriter.print(this.f2138);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f2112);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f2106);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f2101);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f2116);
        if (this.f2141 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f2141);
        }
        if (this.f2143 != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f2143);
        }
        if (this.f2147 != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f2147);
        }
        if (this.f2117 != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f2117);
        }
        if (this.f2107 != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f2107);
        }
        if (this.f2109 != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f2109);
        }
        if (this.f2111 != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f2111);
        }
        Fragment fragmentM1902 = m1902();
        if (fragmentM1902 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentM1902);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f2123);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m1916());
        if (m1910() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m1910());
        }
        if (m1915() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m1915());
        }
        if (m1918() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m1918());
        }
        if (m1801() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m1801());
        }
        if (this.f2132 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f2132);
        }
        if (this.f2114 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f2114);
        }
        if (m1901() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m1901());
        }
        if (mo1909() != null) {
            AbstractC0764.m2475(this).mo2476(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f2145 + ":");
        this.f2145.m2181(str + "  ", fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    void m1853() {
        onLowMemory();
        this.f2145.m2160();
    }

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    void m1854(boolean z) {
        m1825(z);
        this.f2145.m2180(z);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    float m1855() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return 1.0f;
        }
        return c0586.f2177;
    }

    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    boolean m1856(MenuItem menuItem) {
        if (this.f2136) {
            return false;
        }
        if (this.f2106 && this.f2112 && mo1827(menuItem)) {
            return true;
        }
        return this.f2145.m2168(menuItem);
    }

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    void m1857(Menu menu) {
        if (this.f2136) {
            return;
        }
        if (this.f2106 && this.f2112) {
            m1829(menu);
        }
        this.f2145.m2166(menu);
    }

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    void m1858() {
        this.f2145.m2170();
        if (this.f2114 != null) {
            this.f2146.m2279(AbstractC0729.EnumC0731.ON_PAUSE);
        }
        this.f2144.m2431(AbstractC0729.EnumC0731.ON_PAUSE);
        this.f2105 = 6;
        this.f2110 = false;
        mo1830();
        if (this.f2110) {
            return;
        }
        throw new C0715("Fragment " + this + " did not call through to super.onPause()");
    }

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    void m1859(boolean z) {
        m1831(z);
        this.f2145.m2175(z);
    }

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    boolean m1860(Menu menu) {
        boolean z = false;
        if (this.f2136) {
            return false;
        }
        if (this.f2106 && this.f2112) {
            mo1832(menu);
            z = true;
        }
        return z | this.f2145.m2173(menu);
    }

    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    void m1861() {
        boolean zM2133 = this.f2141.m2133(this);
        Boolean bool = this.f2125;
        if (bool == null || bool.booleanValue() != zM2133) {
            this.f2125 = Boolean.valueOf(zM2133);
            m1833(zM2133);
            this.f2145.m2177();
        }
    }

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    void m1862() {
        this.f2145.m2143();
        this.f2145.m2108(true);
        this.f2105 = 7;
        this.f2110 = false;
        mo1835();
        if (!this.f2110) {
            throw new C0715("Fragment " + this + " did not call through to super.onResume()");
        }
        C0736 c0736 = this.f2144;
        AbstractC0729.EnumC0731 enumC0731 = AbstractC0729.EnumC0731.ON_RESUME;
        c0736.m2431(enumC0731);
        if (this.f2114 != null) {
            this.f2146.m2279(enumC0731);
        }
        this.f2145.m2185();
    }

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    void m1863(Bundle bundle) {
        mo1836(bundle);
        this.f2150.m3406(bundle);
        Parcelable parcelableM2154 = this.f2145.m2154();
        if (parcelableM2154 != null) {
            bundle.putParcelable("android:support:fragments", parcelableM2154);
        }
    }

    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    void m1864() {
        this.f2145.m2143();
        this.f2145.m2108(true);
        this.f2105 = 5;
        this.f2110 = false;
        mo1837();
        if (!this.f2110) {
            throw new C0715("Fragment " + this + " did not call through to super.onStart()");
        }
        C0736 c0736 = this.f2144;
        AbstractC0729.EnumC0731 enumC0731 = AbstractC0729.EnumC0731.ON_START;
        c0736.m2431(enumC0731);
        if (this.f2114 != null) {
            this.f2146.m2279(enumC0731);
        }
        this.f2145.m2178();
    }

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    void m1865() {
        this.f2145.m2186();
        if (this.f2114 != null) {
            this.f2146.m2279(AbstractC0729.EnumC0731.ON_STOP);
        }
        this.f2144.m2431(AbstractC0729.EnumC0731.ON_STOP);
        this.f2105 = 4;
        this.f2110 = false;
        mo1838();
        if (this.f2110) {
            return;
        }
        throw new C0715("Fragment " + this + " did not call through to super.onStop()");
    }

    /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
    void m1866() {
        m1839(this.f2114, this.f2107);
        this.f2145.m2188();
    }

    @Deprecated
    /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
    public final void m1867(String[] strArr, int i) {
        if (this.f2143 != null) {
            m1931().m2136(this, strArr, i);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
    public final ActivityC0618 m1868() {
        ActivityC0618 activityC0618M1895 = m1895();
        if (activityC0618M1895 != null) {
            return activityC0618M1895;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
    public final Context m1869() {
        Context contextMo1909 = mo1909();
        if (contextMo1909 != null) {
            return contextMo1909;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
    public final View m1870() {
        View viewM1908 = m1908();
        if (viewM1908 != null) {
            return viewM1908;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
    void m1871(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.f2145.m2153(parcelable);
        this.f2145.m2106();
    }

    /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
    final void m1872(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f2109;
        if (sparseArray != null) {
            this.f2114.restoreHierarchyState(sparseArray);
            this.f2109 = null;
        }
        if (this.f2114 != null) {
            this.f2146.m2282(this.f2111);
            this.f2111 = null;
        }
        this.f2110 = false;
        mo1840(bundle);
        if (this.f2110) {
            if (this.f2114 != null) {
                this.f2146.m2279(AbstractC0729.EnumC0731.ON_CREATE);
            }
        } else {
            throw new C0715("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
    void m1873(View view) {
        m1796().f2159 = view;
    }

    /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
    void m1874(int i, int i2, int i3, int i4) {
        if (this.f2122 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        m1796().f2162 = i;
        m1796().f2163 = i2;
        m1796().f2164 = i3;
        m1796().f2165 = i4;
    }

    /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
    void m1875(Animator animator) {
        m1796().f2160 = animator;
    }

    /* JADX INFO: renamed from: ʽﾞ, reason: contains not printable characters */
    public void m1876(Bundle bundle) {
        if (this.f2141 != null && m1804()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f2117 = bundle;
    }

    /* JADX INFO: renamed from: ʾʻ, reason: contains not printable characters */
    void m1877(View view) {
        m1796().f2178 = view;
    }

    /* JADX INFO: renamed from: ʾʼ, reason: contains not printable characters */
    public void m1878(boolean z) {
        if (this.f2106 != z) {
            this.f2106 = z;
            if (!m1920() || m1924()) {
                return;
            }
            this.f2143.mo2004();
        }
    }

    /* JADX INFO: renamed from: ʾʽ, reason: contains not printable characters */
    void m1879(boolean z) {
        m1796().f2181 = z;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public Object m1880() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        Object obj = c0586.f2170;
        return obj == f2100 ? m1911() : obj;
    }

    /* JADX INFO: renamed from: ʾʿ, reason: contains not printable characters */
    void m1881(int i) {
        if (this.f2122 == null && i == 0) {
            return;
        }
        m1796();
        this.f2122.f2166 = i;
    }

    /* JADX INFO: renamed from: ʾˆ, reason: contains not printable characters */
    void m1882(InterfaceC0589 interfaceC0589) {
        m1796();
        C0586 c0586 = this.f2122;
        InterfaceC0589 interfaceC05892 = c0586.f2180;
        if (interfaceC0589 == interfaceC05892) {
            return;
        }
        if (interfaceC0589 != null && interfaceC05892 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (c0586.f2179) {
            c0586.f2180 = interfaceC0589;
        }
        if (interfaceC0589 != null) {
            interfaceC0589.mo1936();
        }
    }

    /* JADX INFO: renamed from: ʾˈ, reason: contains not printable characters */
    void m1883(boolean z) {
        if (this.f2122 == null) {
            return;
        }
        m1796().f2161 = z;
    }

    /* JADX INFO: renamed from: ʾˉ, reason: contains not printable characters */
    void m1884(float f) {
        m1796().f2177 = f;
    }

    @Deprecated
    /* JADX INFO: renamed from: ʾˊ, reason: contains not printable characters */
    public void m1885(boolean z) {
        this.f2101 = z;
        AbstractC0649 abstractC0649 = this.f2141;
        if (abstractC0649 == null) {
            this.f2108 = true;
        } else if (z) {
            abstractC0649.m2169(this);
        } else {
            abstractC0649.m2152(this);
        }
    }

    /* JADX INFO: renamed from: ʾˋ, reason: contains not printable characters */
    void m1886(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        m1796();
        C0586 c0586 = this.f2122;
        c0586.f2167 = arrayList;
        c0586.f2168 = arrayList2;
    }

    /* JADX INFO: renamed from: ʾˎ, reason: contains not printable characters */
    public void m1887(@SuppressLint({"UnknownNullness"}) Intent intent) {
        m1888(intent, null);
    }

    /* JADX INFO: renamed from: ʾˏ, reason: contains not printable characters */
    public void m1888(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        AbstractC0641<?> abstractC0641 = this.f2143;
        if (abstractC0641 != null) {
            abstractC0641.m2052(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    /* JADX INFO: renamed from: ʾˑ, reason: contains not printable characters */
    public void m1889(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        m1890(intent, i, null);
    }

    @Deprecated
    /* JADX INFO: renamed from: ʾי, reason: contains not printable characters */
    public void m1890(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (this.f2143 != null) {
            m1931().m2137(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    /* JADX INFO: renamed from: ʾـ, reason: contains not printable characters */
    public void m1891(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.f2143 == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        m1931().m2138(this, intentSender, i, intent, i2, i3, i4, bundle);
    }

    /* JADX INFO: renamed from: ʾٴ, reason: contains not printable characters */
    public void m1892() {
        if (this.f2122 == null || !m1796().f2179) {
            return;
        }
        if (this.f2143 == null) {
            m1796().f2179 = false;
        } else if (Looper.myLooper() != this.f2143.m2050().getLooper()) {
            this.f2143.m2050().postAtFrontOfQueue(new RunnableC0583());
        } else {
            m1800(true);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Fragment m1893(String str) {
        return str.equals(this.f2115) ? this : this.f2145.m2114(str);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public final Resources m1894() {
        return m1869().getResources();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final ActivityC0618 m1895() {
        AbstractC0641<?> abstractC0641 = this.f2143;
        if (abstractC0641 == null) {
            return null;
        }
        return (ActivityC0618) abstractC0641.m2048();
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public Object m1896() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        Object obj = c0586.f2174;
        return obj == f2100 ? m1912() : obj;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m1897() {
        Boolean bool;
        C0586 c0586 = this.f2122;
        if (c0586 == null || (bool = c0586.f2176) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    ArrayList<String> m1898() {
        ArrayList<String> arrayList;
        C0586 c0586 = this.f2122;
        return (c0586 == null || (arrayList = c0586.f2168) == null) ? new ArrayList<>() : arrayList;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean m1899() {
        Boolean bool;
        C0586 c0586 = this.f2122;
        if (c0586 == null || (bool = c0586.f2175) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    ArrayList<String> m1900() {
        ArrayList<String> arrayList;
        C0586 c0586 = this.f2122;
        return (c0586 == null || (arrayList = c0586.f2167) == null) ? new ArrayList<>() : arrayList;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    View m1901() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        return c0586.f2159;
    }

    @Deprecated
    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public final Fragment m1902() {
        String str;
        Fragment fragment = this.f2119;
        if (fragment != null) {
            return fragment;
        }
        AbstractC0649 abstractC0649 = this.f2141;
        if (abstractC0649 == null || (str = this.f2121) == null) {
            return null;
        }
        return abstractC0649.m2111(str);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    Animator m1903() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        return c0586.f2160;
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public final String m1904(int i) {
        return m1894().getString(i);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final Bundle m1905() {
        return this.f2117;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public LiveData<InterfaceC0735> m1906() {
        return this.f2148;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final AbstractC0649 m1907() {
        if (this.f2143 != null) {
            return this.f2145;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public View m1908() {
        return this.f2114;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public Context mo1909() {
        AbstractC0641<?> abstractC0641 = this.f2143;
        if (abstractC0641 == null) {
            return null;
        }
        return abstractC0641.m2049();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int m1910() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return 0;
        }
        return c0586.f2162;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public Object m1911() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        return c0586.f2169;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public Object m1912() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        return c0586.f2173;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    AbstractC0454 m1913() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        c0586.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public final boolean m1914() {
        AbstractC0649 abstractC0649;
        return this.f2112 && ((abstractC0649 = this.f2141) == null || abstractC0649.m2132(this.f2147));
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    int m1915() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return 0;
        }
        return c0586.f2163;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean m1916() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return false;
        }
        return c0586.f2161;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public Object m1917() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        return c0586.f2171;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    int m1918() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return 0;
        }
        return c0586.f2164;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    AbstractC0454 m1919() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        c0586.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public final boolean m1920() {
        return this.f2143 != null && this.f2127;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    View m1921() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return null;
        }
        return c0586.f2178;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    void m1922() {
        m1797();
        this.f2115 = UUID.randomUUID().toString();
        this.f2127 = false;
        this.f2129 = false;
        this.f2131 = false;
        this.f2133 = false;
        this.f2135 = false;
        this.f2139 = 0;
        this.f2141 = null;
        this.f2145 = new C0668();
        this.f2143 = null;
        this.f2149 = 0;
        this.f2151 = 0;
        this.f2152 = null;
        this.f2136 = false;
        this.f2138 = false;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public final Object m1923() {
        AbstractC0641<?> abstractC0641 = this.f2143;
        if (abstractC0641 == null) {
            return null;
        }
        return abstractC0641.mo2001();
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public final boolean m1924() {
        return this.f2136;
    }

    @Deprecated
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public LayoutInflater m1925(Bundle bundle) {
        AbstractC0641<?> abstractC0641 = this.f2143;
        if (abstractC0641 == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterMo2002 = abstractC0641.mo2002();
        C2485.m6587(layoutInflaterMo2002, this.f2145.m2121());
        return layoutInflaterMo2002;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    boolean m1926() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return false;
        }
        return c0586.f2181;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    final boolean m1927() {
        return this.f2139 > 0;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    int m1928() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return 0;
        }
        return c0586.f2166;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    boolean m1929() {
        C0586 c0586 = this.f2122;
        if (c0586 == null) {
            return false;
        }
        return c0586.f2179;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public final Fragment m1930() {
        return this.f2147;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public final AbstractC0649 m1931() {
        AbstractC0649 abstractC0649 = this.f2141;
        if (abstractC0649 != null) {
            return abstractC0649;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }
}
