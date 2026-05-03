package androidx.coordinatorlayout.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p055.C2823;
import p055.InterfaceC2822;
import p115.C4142;

/* JADX INFO: renamed from: androidx.coordinatorlayout.widget.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0416<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC2822<ArrayList<T>> f1839 = new C2823(10);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C4142<T, ArrayList<T>> f1840 = new C4142<>();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final ArrayList<T> f1841 = new ArrayList<>();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final HashSet<T> f1842 = new HashSet<>();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m1378(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> arrayList2 = this.f1840.get(t);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                m1378(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private ArrayList<T> m1379() {
        ArrayList<T> arrayListMo7547 = this.f1839.mo7547();
        return arrayListMo7547 == null ? new ArrayList<>() : arrayListMo7547;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1380(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f1839.mo7546(arrayList);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m1381(T t, T t2) {
        if (!this.f1840.containsKey(t) || !this.f1840.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListM1379 = this.f1840.get(t);
        if (arrayListM1379 == null) {
            arrayListM1379 = m1379();
            this.f1840.put(t, arrayListM1379);
        }
        arrayListM1379.add(t2);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m1382(T t) {
        if (this.f1840.containsKey(t)) {
            return;
        }
        this.f1840.put(t, null);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m1383() {
        int size = this.f1840.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM9169 = this.f1840.m9169(i);
            if (arrayListM9169 != null) {
                m1380(arrayListM9169);
            }
        }
        this.f1840.clear();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m1384(T t) {
        return this.f1840.containsKey(t);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public List m1385(T t) {
        return this.f1840.get(t);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public List<T> m1386(T t) {
        int size = this.f1840.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM9169 = this.f1840.m9169(i);
            if (arrayListM9169 != null && arrayListM9169.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f1840.m9165(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public ArrayList<T> m1387() {
        this.f1841.clear();
        this.f1842.clear();
        int size = this.f1840.size();
        for (int i = 0; i < size; i++) {
            m1378(this.f1840.m9165(i), this.f1841, this.f1842);
        }
        return this.f1841;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m1388(T t) {
        int size = this.f1840.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM9169 = this.f1840.m9169(i);
            if (arrayListM9169 != null && arrayListM9169.contains(t)) {
                return true;
            }
        }
        return false;
    }
}
