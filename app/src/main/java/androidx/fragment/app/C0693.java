package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0693 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ArrayList<Fragment> f2438 = new ArrayList<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final HashMap<String, C0689> f2439 = new HashMap<>();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C0673 f2440;

    C0693() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m2285(Fragment fragment) {
        if (this.f2438.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f2438) {
            this.f2438.add(fragment);
        }
        fragment.f2127 = true;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m2286() {
        this.f2439.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean m2287(String str) {
        return this.f2439.get(str) != null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m2288(int i) {
        for (C0689 c0689 : this.f2439.values()) {
            if (c0689 != null) {
                c0689.m2276(i);
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m2289(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f2439.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0689 c0689 : this.f2439.values()) {
                printWriter.print(str);
                if (c0689 != null) {
                    Fragment fragmentM2269 = c0689.m2269();
                    printWriter.println(fragmentM2269);
                    fragmentM2269.m1852(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f2438.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = this.f2438.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    Fragment m2290(String str) {
        C0689 c0689 = this.f2439.get(str);
        if (c0689 != null) {
            return c0689.m2269();
        }
        return null;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    Fragment m2291(int i) {
        for (int size = this.f2438.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f2438.get(size);
            if (fragment != null && fragment.f2149 == i) {
                return fragment;
            }
        }
        for (C0689 c0689 : this.f2439.values()) {
            if (c0689 != null) {
                Fragment fragmentM2269 = c0689.m2269();
                if (fragmentM2269.f2149 == i) {
                    return fragmentM2269;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    Fragment m2292(String str) {
        if (str != null) {
            for (int size = this.f2438.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f2438.get(size);
                if (fragment != null && str.equals(fragment.f2152)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C0689 c0689 : this.f2439.values()) {
            if (c0689 != null) {
                Fragment fragmentM2269 = c0689.m2269();
                if (str.equals(fragmentM2269.f2152)) {
                    return fragmentM2269;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    Fragment m2293(String str) {
        Fragment fragmentM1893;
        for (C0689 c0689 : this.f2439.values()) {
            if (c0689 != null && (fragmentM1893 = c0689.m2269().m1893(str)) != null) {
                return fragmentM1893;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int m2294(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.f2132;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f2438.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = this.f2438.get(i);
            if (fragment2.f2132 == viewGroup && (view2 = fragment2.f2114) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f2438.size()) {
                return -1;
            }
            Fragment fragment3 = this.f2438.get(iIndexOf);
            if (fragment3.f2132 == viewGroup && (view = fragment3.f2114) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    List<C0689> m2295() {
        ArrayList arrayList = new ArrayList();
        for (C0689 c0689 : this.f2439.values()) {
            if (c0689 != null) {
                arrayList.add(c0689);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    List<Fragment> m2296() {
        ArrayList arrayList = new ArrayList();
        for (C0689 c0689 : this.f2439.values()) {
            if (c0689 != null) {
                arrayList.add(c0689.m2269());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    C0689 m2297(String str) {
        return this.f2439.get(str);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    List<Fragment> m2298() {
        ArrayList arrayList;
        if (this.f2438.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f2438) {
            arrayList = new ArrayList(this.f2438);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    C0673 m2299() {
        return this.f2440;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m2300(C0689 c0689) {
        Fragment fragmentM2269 = c0689.m2269();
        if (m2287(fragmentM2269.f2115)) {
            return;
        }
        this.f2439.put(fragmentM2269.f2115, c0689);
        if (fragmentM2269.f2108) {
            if (fragmentM2269.f2101) {
                this.f2440.m2214(fragmentM2269);
            } else {
                this.f2440.m2221(fragmentM2269);
            }
            fragmentM2269.f2108 = false;
        }
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentM2269);
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m2301(C0689 c0689) {
        Fragment fragmentM2269 = c0689.m2269();
        if (fragmentM2269.f2101) {
            this.f2440.m2221(fragmentM2269);
        }
        if (this.f2439.put(fragmentM2269.f2115, null) != null && AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentM2269);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m2302() {
        Iterator<Fragment> it = this.f2438.iterator();
        while (it.hasNext()) {
            C0689 c0689 = this.f2439.get(it.next().f2115);
            if (c0689 != null) {
                c0689.m2270();
            }
        }
        for (C0689 c06892 : this.f2439.values()) {
            if (c06892 != null) {
                c06892.m2270();
                Fragment fragmentM2269 = c06892.m2269();
                if (fragmentM2269.f2129 && !fragmentM2269.m1927()) {
                    m2301(c06892);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m2303(Fragment fragment) {
        synchronized (this.f2438) {
            this.f2438.remove(fragment);
        }
        fragment.f2127 = false;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m2304() {
        this.f2439.clear();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m2305(List<String> list) {
        this.f2438.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentM2290 = m2290(str);
                if (fragmentM2290 == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (AbstractC0649.m2082(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentM2290);
                }
                m2285(fragmentM2290);
            }
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    ArrayList<C0681> m2306() {
        ArrayList<C0681> arrayList = new ArrayList<>(this.f2439.size());
        for (C0689 c0689 : this.f2439.values()) {
            if (c0689 != null) {
                Fragment fragmentM2269 = c0689.m2269();
                C0681 c0681M2274 = c0689.m2274();
                arrayList.add(c0681M2274);
                if (AbstractC0649.m2082(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentM2269 + ": " + c0681M2274.f2409);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    ArrayList<String> m2307() {
        synchronized (this.f2438) {
            try {
                if (this.f2438.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f2438.size());
                for (Fragment fragment : this.f2438) {
                    arrayList.add(fragment.f2115);
                    if (AbstractC0649.m2082(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.f2115 + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    void m2308(C0673 c0673) {
        this.f2440 = c0673;
    }
}
