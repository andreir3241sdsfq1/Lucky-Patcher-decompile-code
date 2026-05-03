package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p028.C2377;
import p028.C2406;
import p028.ViewTreeObserverOnPreDrawListenerC2494;
import p126.C4222;

/* JADX INFO: renamed from: androidx.fragment.app.ᵎᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public abstract class AbstractC0677 {

    /* JADX INFO: renamed from: androidx.fragment.app.ᵎᵎ$ʻ, reason: contains not printable characters */
    class RunnableC0678 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f2385;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2386;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2387;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2388;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2389;

        RunnableC0678(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f2385 = i;
            this.f2386 = arrayList;
            this.f2387 = arrayList2;
            this.f2388 = arrayList3;
            this.f2389 = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f2385; i++) {
                C2377.m6331((View) this.f2386.get(i), (String) this.f2387.get(i));
                C2377.m6331((View) this.f2388.get(i), (String) this.f2389.get(i));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ᵎᵎ$ʼ, reason: contains not printable characters */
    class RunnableC0679 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2391;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Map f2392;

        RunnableC0679(ArrayList arrayList, Map map) {
            this.f2391 = arrayList;
            this.f2392 = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2391.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f2391.get(i);
                String strM6349 = C2377.m6349(view);
                if (strM6349 != null) {
                    C2377.m6331(view, AbstractC0677.m2228(this.f2392, strM6349));
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ᵎᵎ$ʽ, reason: contains not printable characters */
    class RunnableC0680 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2394;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Map f2395;

        RunnableC0680(ArrayList arrayList, Map map) {
            this.f2394 = arrayList;
            this.f2395 = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2394.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f2394.get(i);
                C2377.m6331(view, (String) this.f2395.get(C2377.m6349(view)));
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected static void m2226(List<View> list, View view) {
        int size = list.size();
        if (m2227(list, view, size)) {
            return;
        }
        if (C2377.m6349(view) != null) {
            list.add(view);
        }
        for (int i = size; i < list.size(); i++) {
            View view2 = list.get(i);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (!m2227(list, childAt, size) && C2377.m6349(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static boolean m2227(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static String m2228(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected static boolean m2229(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public abstract void mo2230(Object obj, View view);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract void mo2231(Object obj, ArrayList<View> arrayList);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public abstract void mo2232(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public abstract boolean mo2233(Object obj);

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m2234(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            if (!(view instanceof ViewGroup)) {
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (C2406.m6437(viewGroup)) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m2234(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public abstract Object mo2235(Object obj);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m2236(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String strM6349 = C2377.m6349(view);
            if (strM6349 != null) {
                map.put(strM6349, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m2236(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected void m2237(View view, Rect rect) {
        if (C2377.m6373(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public abstract Object mo2238(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public abstract Object mo2239(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    ArrayList<String> m2240(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(C2377.m6349(view));
            C2377.m6331(view, null);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public abstract void mo2241(Object obj, View view);

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public abstract void mo2242(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public abstract void mo2243(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public abstract void mo2244(Object obj, View view, ArrayList<View> arrayList);

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public abstract Object mo2245(Object obj);

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m2246(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserverOnPreDrawListenerC2494.m6596(viewGroup, new RunnableC0680(arrayList, map));
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public abstract void mo2247(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public abstract void mo2248(Object obj, Rect rect);

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public abstract void mo2249(Object obj, View view);

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void mo2250(Fragment fragment, Object obj, C4222 c4222, Runnable runnable) {
        runnable.run();
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    void m2251(View view, ArrayList<View> arrayList, Map<String, String> map) {
        ViewTreeObserverOnPreDrawListenerC2494.m6596(view, new RunnableC0679(arrayList, map));
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m2252(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String strM6349 = C2377.m6349(view2);
            arrayList4.add(strM6349);
            if (strM6349 != null) {
                C2377.m6331(view2, null);
                String str = map.get(strM6349);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i2))) {
                        C2377.m6331(arrayList2.get(i2), strM6349);
                        break;
                    }
                    i2++;
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC2494.m6596(view, new RunnableC0678(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public abstract void mo2253(Object obj, View view, ArrayList<View> arrayList);
}
