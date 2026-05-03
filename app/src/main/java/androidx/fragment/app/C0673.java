package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC0754;
import androidx.lifecycle.C0755;
import androidx.lifecycle.C0761;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.fragment.app.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0673 extends AbstractC0754 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final C0755.InterfaceC0757 f2377 = new C0674();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final boolean f2381;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final HashMap<String, Fragment> f2378 = new HashMap<>();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final HashMap<String, C0673> f2379 = new HashMap<>();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final HashMap<String, C0761> f2380 = new HashMap<>();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f2382 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f2383 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f2384 = false;

    /* JADX INFO: renamed from: androidx.fragment.app.ᴵ$ʻ, reason: contains not printable characters */
    class C0674 implements C0755.InterfaceC0757 {
        C0674() {
        }

        @Override // androidx.lifecycle.C0755.InterfaceC0757
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public <T extends AbstractC0754> T mo2224(Class<T> cls) {
            return new C0673(true);
        }
    }

    C0673(boolean z) {
        this.f2381 = z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static C0673 m2212(C0761 c0761) {
        return (C0673) new C0755(c0761, f2377).m2466(C0673.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0673.class != obj.getClass()) {
            return false;
        }
        C0673 c0673 = (C0673) obj;
        return this.f2378.equals(c0673.f2378) && this.f2379.equals(c0673.f2379) && this.f2380.equals(c0673.f2380);
    }

    public int hashCode() {
        return (((this.f2378.hashCode() * 31) + this.f2379.hashCode()) * 31) + this.f2380.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f2378.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f2379.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f2380.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.lifecycle.AbstractC0754
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected void mo2213() {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f2382 = true;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m2214(Fragment fragment) {
        if (this.f2384) {
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f2378.containsKey(fragment.f2115)) {
                return;
            }
            this.f2378.put(fragment.f2115, fragment);
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m2215(Fragment fragment) {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        C0673 c0673 = this.f2379.get(fragment.f2115);
        if (c0673 != null) {
            c0673.mo2213();
            this.f2379.remove(fragment.f2115);
        }
        C0761 c0761 = this.f2380.get(fragment.f2115);
        if (c0761 != null) {
            c0761.m2470();
            this.f2380.remove(fragment.f2115);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    Fragment m2216(String str) {
        return this.f2378.get(str);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    C0673 m2217(Fragment fragment) {
        C0673 c0673 = this.f2379.get(fragment.f2115);
        if (c0673 != null) {
            return c0673;
        }
        C0673 c06732 = new C0673(this.f2381);
        this.f2379.put(fragment.f2115, c06732);
        return c06732;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    Collection<Fragment> m2218() {
        return new ArrayList(this.f2378.values());
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    C0761 m2219(Fragment fragment) {
        C0761 c0761 = this.f2380.get(fragment.f2115);
        if (c0761 != null) {
            return c0761;
        }
        C0761 c07612 = new C0761();
        this.f2380.put(fragment.f2115, c07612);
        return c07612;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    boolean m2220() {
        return this.f2382;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    void m2221(Fragment fragment) {
        if (this.f2384) {
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f2378.remove(fragment.f2115) == null || !AbstractC0649.m2082(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m2222(boolean z) {
        this.f2384 = z;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean m2223(Fragment fragment) {
        if (this.f2378.containsKey(fragment.f2115)) {
            return this.f2381 ? this.f2382 : !this.f2383;
        }
        return true;
    }
}
