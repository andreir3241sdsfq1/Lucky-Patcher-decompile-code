package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.AbstractC0649;
import androidx.fragment.app.AbstractC0695;
import androidx.fragment.app.Fragment;
import java.io.PrintWriter;
import java.util.ArrayList;
import org.jf.dexlib2.Opcode;

/* JADX INFO: renamed from: androidx.fragment.app.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0590 extends AbstractC0695 implements AbstractC0649.InterfaceC0664 {

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    final AbstractC0649 f2185;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    boolean f2186;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    int f2187;

    C0590(AbstractC0649 abstractC0649) {
        super(abstractC0649.m2117(), abstractC0649.m2120() != null ? abstractC0649.m2120().m2049().getClassLoader() : null);
        this.f2187 = -1;
        this.f2185 = abstractC0649;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static boolean m1937(AbstractC0695.C0696 c0696) {
        Fragment fragment = c0696.f2463;
        return (fragment == null || !fragment.f2127 || fragment.f2114 == null || fragment.f2138 || fragment.f2136 || !fragment.m1929()) ? false : true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(Opcode.VOLATILE_FIELD_ACCESSOR);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f2187 >= 0) {
            sb.append(" #");
            sb.append(this.f2187);
        }
        if (this.f2453 != null) {
            sb.append(" ");
            sb.append(this.f2453);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.AbstractC0649.InterfaceC0664
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean mo1938(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2) {
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f2451) {
            return true;
        }
        this.f2185.m2161(this);
        return true;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    void m1939(Fragment.InterfaceC0589 interfaceC0589) {
        for (int i = 0; i < this.f2445.size(); i++) {
            AbstractC0695.C0696 c0696 = this.f2445.get(i);
            if (m1937(c0696)) {
                c0696.f2463.m1882(interfaceC0589);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.Fragment m1940(java.util.ArrayList<androidx.fragment.app.Fragment> r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r0 = r5.f2445
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r2 = r5.f2445
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.ﹳ$ʻ r2 = (androidx.fragment.app.AbstractC0695.C0696) r2
            int r3 = r2.f2462
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.ʿ$ʽ r3 = r2.f2468
            r2.f2469 = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f2463
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f2463
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f2463
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0590.m1940(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    @Override // androidx.fragment.app.AbstractC0695
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int mo1941() {
        return m1948(false);
    }

    @Override // androidx.fragment.app.AbstractC0695
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int mo1942() {
        return m1948(true);
    }

    @Override // androidx.fragment.app.AbstractC0695
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void mo1943() {
        m2314();
        this.f2185.m2109(this, false);
    }

    @Override // androidx.fragment.app.AbstractC0695
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void mo1944() {
        m2314();
        this.f2185.m2109(this, true);
    }

    @Override // androidx.fragment.app.AbstractC0695
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void mo1945(int i, Fragment fragment, String str, int i2) {
        super.mo1945(i, fragment, str, i2);
        fragment.f2141 = this.f2185;
    }

    @Override // androidx.fragment.app.AbstractC0695
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public AbstractC0695 mo1946(Fragment fragment) {
        AbstractC0649 abstractC0649 = fragment.f2141;
        if (abstractC0649 == null || abstractC0649 == this.f2185) {
            return super.mo1946(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m1947(int i) {
        if (this.f2451) {
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f2445.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0695.C0696 c0696 = this.f2445.get(i2);
                Fragment fragment = c0696.f2463;
                if (fragment != null) {
                    fragment.f2139 += i;
                    if (AbstractC0649.m2082(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c0696.f2463 + " to " + c0696.f2463.f2139);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    int m1948(boolean z) {
        if (this.f2186) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C0694("FragmentManager"));
            m1950("  ", printWriter);
            printWriter.close();
        }
        this.f2186 = true;
        if (this.f2451) {
            this.f2187 = this.f2185.m2171();
        } else {
            this.f2187 = -1;
        }
        this.f2185.m2107(this, z);
        return this.f2187;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean m1949() {
        for (int i = 0; i < this.f2445.size(); i++) {
            if (m1937(this.f2445.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m1950(String str, PrintWriter printWriter) {
        m1952(str, printWriter, true);
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m1951() {
        if (this.f2461 != null) {
            for (int i = 0; i < this.f2461.size(); i++) {
                this.f2461.get(i).run();
            }
            this.f2461 = null;
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m1952(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f2453);
            printWriter.print(" mIndex=");
            printWriter.print(this.f2187);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f2186);
            if (this.f2450 != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f2450));
            }
            if (this.f2446 != 0 || this.f2447 != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2446));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2447));
            }
            if (this.f2448 != 0 || this.f2449 != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2448));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2449));
            }
            if (this.f2454 != 0 || this.f2455 != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2454));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f2455);
            }
            if (this.f2456 != 0 || this.f2457 != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2456));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f2457);
            }
        }
        if (this.f2445.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f2445.size();
        for (int i = 0; i < size; i++) {
            AbstractC0695.C0696 c0696 = this.f2445.get(i);
            switch (c0696.f2462) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c0696.f2462;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(c0696.f2463);
            if (z) {
                if (c0696.f2464 != 0 || c0696.f2465 != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c0696.f2464));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c0696.f2465));
                }
                if (c0696.f2466 != 0 || c0696.f2467 != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c0696.f2466));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c0696.f2467));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m1953() {
        int size = this.f2445.size();
        for (int i = 0; i < size; i++) {
            AbstractC0695.C0696 c0696 = this.f2445.get(i);
            Fragment fragment = c0696.f2463;
            if (fragment != null) {
                fragment.m1883(false);
                fragment.m1881(this.f2450);
                fragment.m1886(this.f2458, this.f2459);
            }
            switch (c0696.f2462) {
                case 1:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2156(fragment, false);
                    this.f2185.m2165(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0696.f2462);
                case 3:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2151(fragment);
                    break;
                case 4:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2129(fragment);
                    break;
                case 5:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2156(fragment, false);
                    this.f2185.m2159(fragment);
                    break;
                case 6:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2189(fragment);
                    break;
                case 7:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2156(fragment, false);
                    this.f2185.m2174(fragment);
                    break;
                case 8:
                    this.f2185.m2158(fragment);
                    break;
                case 9:
                    this.f2185.m2158(null);
                    break;
                case 10:
                    this.f2185.m2157(fragment, c0696.f2469);
                    break;
            }
            if (!this.f2460 && c0696.f2462 != 1 && fragment != null && !AbstractC0649.f2305) {
                this.f2185.m2139(fragment);
            }
        }
        if (this.f2460 || AbstractC0649.f2305) {
            return;
        }
        AbstractC0649 abstractC0649 = this.f2185;
        abstractC0649.m2140(abstractC0649.f2334, true);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m1954(boolean z) {
        for (int size = this.f2445.size() - 1; size >= 0; size--) {
            AbstractC0695.C0696 c0696 = this.f2445.get(size);
            Fragment fragment = c0696.f2463;
            if (fragment != null) {
                fragment.m1883(true);
                fragment.m1881(AbstractC0649.m2090(this.f2450));
                fragment.m1886(this.f2459, this.f2458);
            }
            switch (c0696.f2462) {
                case 1:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2156(fragment, true);
                    this.f2185.m2151(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c0696.f2462);
                case 3:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2165(fragment);
                    break;
                case 4:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2159(fragment);
                    break;
                case 5:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2156(fragment, true);
                    this.f2185.m2129(fragment);
                    break;
                case 6:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2174(fragment);
                    break;
                case 7:
                    fragment.m1874(c0696.f2464, c0696.f2465, c0696.f2466, c0696.f2467);
                    this.f2185.m2156(fragment, true);
                    this.f2185.m2189(fragment);
                    break;
                case 8:
                    this.f2185.m2158(null);
                    break;
                case 9:
                    this.f2185.m2158(fragment);
                    break;
                case 10:
                    this.f2185.m2157(fragment, c0696.f2468);
                    break;
            }
            if (!this.f2460 && c0696.f2462 != 3 && fragment != null && !AbstractC0649.f2305) {
                this.f2185.m2139(fragment);
            }
        }
        if (this.f2460 || !z || AbstractC0649.f2305) {
            return;
        }
        AbstractC0649 abstractC0649 = this.f2185;
        abstractC0649.m2140(abstractC0649.f2334, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.Fragment m1955(java.util.ArrayList<androidx.fragment.app.Fragment> r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r5 = r0.f2445
            int r5 = r5.size()
            if (r4 >= r5) goto Lba
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r5 = r0.f2445
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.ﹳ$ʻ r5 = (androidx.fragment.app.AbstractC0695.C0696) r5
            int r6 = r5.f2462
            r7 = 1
            if (r6 == r7) goto Lb2
            r8 = 2
            r9 = 0
            r10 = 3
            r11 = 9
            if (r6 == r8) goto L58
            if (r6 == r10) goto L41
            r8 = 6
            if (r6 == r8) goto L41
            r8 = 7
            if (r6 == r8) goto Lb2
            r8 = 8
            if (r6 == r8) goto L31
            goto Lb7
        L31:
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r6 = r0.f2445
            androidx.fragment.app.ﹳ$ʻ r8 = new androidx.fragment.app.ﹳ$ʻ
            r8.<init>(r11, r3)
            r6.add(r4, r8)
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f2463
            goto Lb7
        L41:
            androidx.fragment.app.Fragment r6 = r5.f2463
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f2463
            if (r5 != r3) goto Lb7
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r3 = r0.f2445
            androidx.fragment.app.ﹳ$ʻ r6 = new androidx.fragment.app.ﹳ$ʻ
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r9
            goto Lb7
        L58:
            androidx.fragment.app.Fragment r6 = r5.f2463
            int r8 = r6.f2151
            int r12 = r17.size()
            int r12 = r12 - r7
            r13 = 0
        L62:
            if (r12 < 0) goto La2
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.f2151
            if (r15 != r8) goto L9f
            if (r14 != r6) goto L72
            r13 = 1
            goto L9f
        L72:
            if (r14 != r3) goto L81
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r3 = r0.f2445
            androidx.fragment.app.ﹳ$ʻ r15 = new androidx.fragment.app.ﹳ$ʻ
            r15.<init>(r11, r14)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r9
        L81:
            androidx.fragment.app.ﹳ$ʻ r15 = new androidx.fragment.app.ﹳ$ʻ
            r15.<init>(r10, r14)
            int r2 = r5.f2464
            r15.f2464 = r2
            int r2 = r5.f2466
            r15.f2466 = r2
            int r2 = r5.f2465
            r15.f2465 = r2
            int r2 = r5.f2467
            r15.f2467 = r2
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r2 = r0.f2445
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r7
        L9f:
            int r12 = r12 + (-1)
            goto L62
        La2:
            if (r13 == 0) goto Lac
            java.util.ArrayList<androidx.fragment.app.ﹳ$ʻ> r2 = r0.f2445
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lb7
        Lac:
            r5.f2462 = r7
            r1.add(r6)
            goto Lb7
        Lb2:
            androidx.fragment.app.Fragment r2 = r5.f2463
            r1.add(r2)
        Lb7:
            int r4 = r4 + r7
            goto L7
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0590.m1955(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public String m1956() {
        return this.f2453;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    boolean m1957(int i) {
        int size = this.f2445.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f2445.get(i2).f2463;
            int i3 = fragment != null ? fragment.f2151 : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    boolean m1958(ArrayList<C0590> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f2445.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f2445.get(i4).f2463;
            int i5 = fragment != null ? fragment.f2151 : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    C0590 c0590 = arrayList.get(i6);
                    int size2 = c0590.f2445.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = c0590.f2445.get(i7).f2463;
                        if ((fragment2 != null ? fragment2.f2151 : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }
}
