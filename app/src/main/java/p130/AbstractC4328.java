package p130;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.tukaani.xz.common.Util;
import p028.C2377;
import p115.C4129;
import p115.C4134;

/* JADX INFO: renamed from: ᵎᵎ.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4328 implements Cloneable {

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private C4129<String, String> f11827;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private AbstractC4333 f11829;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private ArrayList<C4258> f11849;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private ArrayList<C4258> f11850;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private static final int[] f11821 = {2, 1, 3, 4};

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private static final AbstractC4314 f11823 = new C4329();

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private static ThreadLocal<C4129<Animator, C4332>> f11822 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f11824 = getClass().getName();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long f11826 = -1;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    long f11828 = -1;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private TimeInterpolator f11830 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    ArrayList<Integer> f11831 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    ArrayList<View> f11833 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private ArrayList<String> f11834 = null;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private ArrayList<Class<?>> f11835 = null;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ArrayList<Integer> f11836 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ArrayList<View> f11837 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private ArrayList<Class<?>> f11838 = null;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ArrayList<String> f11839 = null;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private ArrayList<Integer> f11840 = null;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private ArrayList<View> f11841 = null;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private ArrayList<Class<?>> f11842 = null;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C4279 f11843 = new C4279();

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private C4279 f11844 = new C4279();

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    C4346 f11846 = null;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int[] f11848 = f11821;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private ViewGroup f11851 = null;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    boolean f11852 = false;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    ArrayList<Animator> f11853 = new ArrayList<>();

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private int f11854 = 0;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean f11855 = false;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private boolean f11845 = false;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private ArrayList<InterfaceC4334> f11847 = null;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private ArrayList<Animator> f11825 = new ArrayList<>();

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private AbstractC4314 f11832 = f11823;

    /* JADX INFO: renamed from: ᵎᵎ.ᴵ$ʻ, reason: contains not printable characters */
    static class C4329 extends AbstractC4314 {
        C4329() {
        }

        @Override // p130.AbstractC4314
        /* JADX INFO: renamed from: ʻ */
        public Path mo9635(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ᴵ$ʼ, reason: contains not printable characters */
    class C4330 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C4129 f11856;

        C4330(C4129 c4129) {
            this.f11856 = c4129;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f11856.remove(animator);
            AbstractC4328.this.f11853.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC4328.this.f11853.add(animator);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ᴵ$ʽ, reason: contains not printable characters */
    class C4331 extends AnimatorListenerAdapter {
        C4331() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC4328.this.m9680();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ᴵ$ʾ, reason: contains not printable characters */
    private static class C4332 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        View f11859;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        String f11860;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C4258 f11861;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        InterfaceC4275 f11862;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        AbstractC4328 f11863;

        C4332(View view, String str, AbstractC4328 abstractC4328, InterfaceC4275 interfaceC4275, C4258 c4258) {
            this.f11859 = view;
            this.f11860 = str;
            this.f11861 = c4258;
            this.f11862 = interfaceC4275;
            this.f11863 = abstractC4328;
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ᴵ$ʿ, reason: contains not printable characters */
    public static abstract class AbstractC4333 {
    }

    /* JADX INFO: renamed from: ᵎᵎ.ᴵ$ˆ, reason: contains not printable characters */
    public interface InterfaceC4334 {
        /* JADX INFO: renamed from: ʻ */
        void mo9580(AbstractC4328 abstractC4328);

        /* JADX INFO: renamed from: ʼ */
        void mo9581(AbstractC4328 abstractC4328);

        /* JADX INFO: renamed from: ʽ */
        void mo9575(AbstractC4328 abstractC4328);

        /* JADX INFO: renamed from: ʾ */
        void mo9576(AbstractC4328 abstractC4328);

        /* JADX INFO: renamed from: ʿ */
        void mo9577(AbstractC4328 abstractC4328);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m9649(C4129<View, C4258> c4129, C4129<View, C4258> c41292) {
        for (int i = 0; i < c4129.size(); i++) {
            C4258 c4258M9169 = c4129.m9169(i);
            if (m9668(c4258M9169.f11705)) {
                this.f11849.add(c4258M9169);
                this.f11850.add(null);
            }
        }
        for (int i2 = 0; i2 < c41292.size(); i2++) {
            C4258 c4258M91692 = c41292.m9169(i2);
            if (m9668(c4258M91692.f11705)) {
                this.f11850.add(c4258M91692);
                this.f11849.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m9650(C4279 c4279, View view, C4258 c4258) {
        c4279.f11735.put(view, c4258);
        int id = view.getId();
        if (id >= 0) {
            if (c4279.f11736.indexOfKey(id) >= 0) {
                c4279.f11736.put(id, null);
            } else {
                c4279.f11736.put(id, view);
            }
        }
        String strM6349 = C2377.m6349(view);
        if (strM6349 != null) {
            if (c4279.f11738.containsKey(strM6349)) {
                c4279.f11738.put(strM6349, null);
            } else {
                c4279.f11738.put(strM6349, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c4279.f11737.m9132(itemIdAtPosition) < 0) {
                    C2377.m6325(view, true);
                    c4279.f11737.m9134(itemIdAtPosition, view);
                    return;
                }
                View viewM9130 = c4279.f11737.m9130(itemIdAtPosition);
                if (viewM9130 != null) {
                    C2377.m6325(viewM9130, false);
                    c4279.f11737.m9134(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m9651(C4129<View, C4258> c4129, C4129<View, C4258> c41292, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && m9668(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m9668(view)) {
                C4258 c4258 = c4129.get(viewValueAt);
                C4258 c42582 = c41292.get(view);
                if (c4258 != null && c42582 != null) {
                    this.f11849.add(c4258);
                    this.f11850.add(c42582);
                    c4129.remove(viewValueAt);
                    c41292.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private void m9652(C4129<View, C4258> c4129, C4129<View, C4258> c41292, C4134<View> c4134, C4134<View> c41342) {
        View viewM9130;
        int iM9137 = c4134.m9137();
        for (int i = 0; i < iM9137; i++) {
            View viewM9138 = c4134.m9138(i);
            if (viewM9138 != null && m9668(viewM9138) && (viewM9130 = c41342.m9130(c4134.m9133(i))) != null && m9668(viewM9130)) {
                C4258 c4258 = c4129.get(viewM9138);
                C4258 c42582 = c41292.get(viewM9130);
                if (c4258 != null && c42582 != null) {
                    this.f11849.add(c4258);
                    this.f11850.add(c42582);
                    c4129.remove(viewM9138);
                    c41292.remove(viewM9130);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m9653(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f11836;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.f11837;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f11838;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f11838.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C4258 c4258 = new C4258(view);
                    if (z) {
                        mo9573(c4258);
                    } else {
                        mo9572(c4258);
                    }
                    c4258.f11706.add(this);
                    mo9671(c4258);
                    if (z) {
                        m9650(this.f11843, view, c4258);
                    } else {
                        m9650(this.f11844, view, c4258);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f11840;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.f11841;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f11842;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.f11842.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                m9653(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private void m9654(C4129<View, C4258> c4129, C4129<View, C4258> c41292) {
        C4258 c4258Remove;
        for (int size = c4129.size() - 1; size >= 0; size--) {
            View viewM9165 = c4129.m9165(size);
            if (viewM9165 != null && m9668(viewM9165) && (c4258Remove = c41292.remove(viewM9165)) != null && m9668(c4258Remove.f11705)) {
                this.f11849.add(c4129.m9167(size));
                this.f11850.add(c4258Remove);
            }
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private void m9655(C4279 c4279, C4279 c42792) {
        C4129<View, C4258> c4129 = new C4129<>(c4279.f11735);
        C4129<View, C4258> c41292 = new C4129<>(c42792.f11735);
        int i = 0;
        while (true) {
            int[] iArr = this.f11848;
            if (i >= iArr.length) {
                m9649(c4129, c41292);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                m9654(c4129, c41292);
            } else if (i2 == 2) {
                m9656(c4129, c41292, c4279.f11738, c42792.f11738);
            } else if (i2 == 3) {
                m9651(c4129, c41292, c4279.f11736, c42792.f11736);
            } else if (i2 == 4) {
                m9652(c4129, c41292, c4279.f11737, c42792.f11737);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private void m9656(C4129<View, C4258> c4129, C4129<View, C4258> c41292, C4129<String, View> c41293, C4129<String, View> c41294) {
        View view;
        int size = c41293.size();
        for (int i = 0; i < size; i++) {
            View viewM9169 = c41293.m9169(i);
            if (viewM9169 != null && m9668(viewM9169) && (view = c41294.get(c41293.m9165(i))) != null && m9668(view)) {
                C4258 c4258 = c4129.get(viewM9169);
                C4258 c42582 = c41292.get(view);
                if (c4258 != null && c42582 != null) {
                    this.f11849.add(c4258);
                    this.f11850.add(c42582);
                    c4129.remove(viewM9169);
                    c41292.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private static boolean m9657(C4258 c4258, C4258 c42582, String str) {
        Object obj = c4258.f11704.get(str);
        Object obj2 = c42582.f11704.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private void m9658(Animator animator, C4129<Animator, C4332> c4129) {
        if (animator != null) {
            animator.addListener(new C4330(c4129));
            m9669(animator);
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private static C4129<Animator, C4332> m9659() {
        C4129<Animator, C4332> c4129 = f11822.get();
        if (c4129 != null) {
            return c4129;
        }
        C4129<Animator, C4332> c41292 = new C4129<>();
        f11822.set(c41292);
        return c41292;
    }

    public String toString() {
        return mo9665("");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public AbstractC4328 mo9660(InterfaceC4334 interfaceC4334) {
        if (this.f11847 == null) {
            this.f11847 = new ArrayList<>();
        }
        this.f11847.add(interfaceC4334);
        return this;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public List<View> m9661() {
        return this.f11833;
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public AbstractC4328 mo9663(long j) {
        this.f11826 = j;
        return this;
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    protected void m9664() {
        if (this.f11854 == 0) {
            ArrayList<InterfaceC4334> arrayList = this.f11847;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f11847.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC4334) arrayList2.get(i)).mo9580(this);
                }
            }
            this.f11845 = false;
        }
        this.f11854++;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    String mo9665(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f11828 != -1) {
            str2 = str2 + "dur(" + this.f11828 + ") ";
        }
        if (this.f11826 != -1) {
            str2 = str2 + "dly(" + this.f11826 + ") ";
        }
        if (this.f11830 != null) {
            str2 = str2 + "interp(" + this.f11830 + ") ";
        }
        if (this.f11831.size() <= 0 && this.f11833.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f11831.size() > 0) {
            for (int i = 0; i < this.f11831.size(); i++) {
                if (i > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f11831.get(i);
            }
        }
        if (this.f11833.size() > 0) {
            for (int i2 = 0; i2 < this.f11833.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f11833.get(i2);
            }
        }
        return str3 + ")";
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public AbstractC4328 mo9666(View view) {
        this.f11833.add(view);
        return this;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public C4258 m9667(View view, boolean z) {
        C4346 c4346 = this.f11846;
        if (c4346 != null) {
            return c4346.m9667(view, z);
        }
        return (z ? this.f11843 : this.f11844).f11735.get(view);
    }

    /* JADX INFO: renamed from: ʽʽ */
    public String[] mo9570() {
        return null;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    boolean m9668(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f11836;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f11837;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f11838;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f11838.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f11839 != null && C2377.m6349(view) != null && this.f11839.contains(C2377.m6349(view))) {
            return false;
        }
        if ((this.f11831.size() == 0 && this.f11833.size() == 0 && (((arrayList = this.f11835) == null || arrayList.isEmpty()) && ((arrayList2 = this.f11834) == null || arrayList2.isEmpty()))) || this.f11831.contains(Integer.valueOf(id)) || this.f11833.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f11834;
        if (arrayList6 != null && arrayList6.contains(C2377.m6349(view))) {
            return true;
        }
        if (this.f11835 != null) {
            for (int i2 = 0; i2 < this.f11835.size(); i2++) {
                if (this.f11835.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected void m9669(Animator animator) {
        if (animator == null) {
            m9680();
            return;
        }
        if (m9682() >= 0) {
            animator.setDuration(m9682());
        }
        if (m9696() >= 0) {
            animator.setStartDelay(m9696() + animator.getStartDelay());
        }
        if (m9686() != null) {
            animator.setInterpolator(m9686());
        }
        animator.addListener(new C4331());
        animator.start();
    }

    /* JADX INFO: renamed from: ʿʿ */
    public boolean mo9571(C4258 c4258, C4258 c42582) {
        if (c4258 == null || c42582 == null) {
            return false;
        }
        String[] strArrMo9570 = mo9570();
        if (strArrMo9570 == null) {
            Iterator<String> it = c4258.f11704.keySet().iterator();
            while (it.hasNext()) {
                if (m9657(c4258, c42582, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrMo9570) {
            if (!m9657(c4258, c42582, str)) {
            }
        }
        return false;
        return true;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected void m9670() {
        for (int size = this.f11853.size() - 1; size >= 0; size--) {
            this.f11853.get(size).cancel();
        }
        ArrayList<InterfaceC4334> arrayList = this.f11847;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f11847.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((InterfaceC4334) arrayList2.get(i)).mo9581(this);
        }
    }

    /* JADX INFO: renamed from: ˈ */
    public abstract void mo9572(C4258 c4258);

    /* JADX INFO: renamed from: ˋ */
    public abstract void mo9573(C4258 c4258);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m9672(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C4129<String, String> c4129;
        m9674(z);
        if ((this.f11831.size() > 0 || this.f11833.size() > 0) && (((arrayList = this.f11834) == null || arrayList.isEmpty()) && ((arrayList2 = this.f11835) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f11831.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.f11831.get(i).intValue());
                if (viewFindViewById != null) {
                    C4258 c4258 = new C4258(viewFindViewById);
                    if (z) {
                        mo9573(c4258);
                    } else {
                        mo9572(c4258);
                    }
                    c4258.f11706.add(this);
                    mo9671(c4258);
                    if (z) {
                        m9650(this.f11843, viewFindViewById, c4258);
                    } else {
                        m9650(this.f11844, viewFindViewById, c4258);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f11833.size(); i2++) {
                View view = this.f11833.get(i2);
                C4258 c42582 = new C4258(view);
                if (z) {
                    mo9573(c42582);
                } else {
                    mo9572(c42582);
                }
                c42582.f11706.add(this);
                mo9671(c42582);
                if (z) {
                    m9650(this.f11843, view, c42582);
                } else {
                    m9650(this.f11844, view, c42582);
                }
            }
        } else {
            m9653(viewGroup, z);
        }
        if (z || (c4129 = this.f11827) == null) {
            return;
        }
        int size = c4129.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.f11843.f11738.remove(this.f11827.m9165(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.f11843.f11738.put(this.f11827.m9169(i4), view2);
            }
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    void m9673(ViewGroup viewGroup) {
        C4332 c4332;
        this.f11849 = new ArrayList<>();
        this.f11850 = new ArrayList<>();
        m9655(this.f11843, this.f11844);
        C4129<Animator, C4332> c4129M9659 = m9659();
        int size = c4129M9659.size();
        InterfaceC4275 interfaceC4275M9704 = C4337.m9704(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorM9165 = c4129M9659.m9165(i);
            if (animatorM9165 != null && (c4332 = c4129M9659.get(animatorM9165)) != null && c4332.f11859 != null && interfaceC4275M9704.equals(c4332.f11862)) {
                C4258 c4258 = c4332.f11861;
                View view = c4332.f11859;
                C4258 c4258M9667 = m9667(view, true);
                C4258 c4258M9687 = m9687(view, true);
                if (c4258M9667 == null && c4258M9687 == null) {
                    c4258M9687 = this.f11844.f11735.get(view);
                }
                if ((c4258M9667 != null || c4258M9687 != null) && c4332.f11863.mo9571(c4258, c4258M9687)) {
                    if (animatorM9165.isRunning() || animatorM9165.isStarted()) {
                        animatorM9165.cancel();
                    } else {
                        c4129M9659.remove(animatorM9165);
                    }
                }
            }
        }
        mo9679(viewGroup, this.f11843, this.f11844, this.f11849, this.f11850);
        mo9690();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    void m9674(boolean z) {
        if (z) {
            this.f11843.f11735.clear();
            this.f11843.f11736.clear();
            this.f11843.f11737.m9128();
        } else {
            this.f11844.f11735.clear();
            this.f11844.f11736.clear();
            this.f11844.f11737.m9128();
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public void mo9675(View view) {
        if (this.f11845) {
            return;
        }
        C4129<Animator, C4332> c4129M9659 = m9659();
        int size = c4129M9659.size();
        InterfaceC4275 interfaceC4275M9704 = C4337.m9704(view);
        for (int i = size - 1; i >= 0; i--) {
            C4332 c4332M9169 = c4129M9659.m9169(i);
            if (c4332M9169.f11859 != null && interfaceC4275M9704.equals(c4332M9169.f11862)) {
                C4280.m9591(c4129M9659.m9165(i));
            }
        }
        ArrayList<InterfaceC4334> arrayList = this.f11847;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f11847.clone();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((InterfaceC4334) arrayList2.get(i2)).mo9575(this);
            }
        }
        this.f11855 = true;
    }

    @Override // 
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC4328 clone() {
        try {
            AbstractC4328 abstractC4328 = (AbstractC4328) super.clone();
            abstractC4328.f11825 = new ArrayList<>();
            abstractC4328.f11843 = new C4279();
            abstractC4328.f11844 = new C4279();
            abstractC4328.f11849 = null;
            abstractC4328.f11850 = null;
            return abstractC4328;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public AbstractC4328 mo9677(InterfaceC4334 interfaceC4334) {
        ArrayList<InterfaceC4334> arrayList = this.f11847;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(interfaceC4334);
        if (this.f11847.size() == 0) {
            this.f11847 = null;
        }
        return this;
    }

    /* JADX INFO: renamed from: י */
    public Animator mo9574(ViewGroup viewGroup, C4258 c4258, C4258 c42582) {
        return null;
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public void mo9678(View view) {
        if (this.f11855) {
            if (!this.f11845) {
                C4129<Animator, C4332> c4129M9659 = m9659();
                int size = c4129M9659.size();
                InterfaceC4275 interfaceC4275M9704 = C4337.m9704(view);
                for (int i = size - 1; i >= 0; i--) {
                    C4332 c4332M9169 = c4129M9659.m9169(i);
                    if (c4332M9169.f11859 != null && interfaceC4275M9704.equals(c4332M9169.f11862)) {
                        C4280.m9592(c4129M9659.m9165(i));
                    }
                }
                ArrayList<InterfaceC4334> arrayList = this.f11847;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f11847.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((InterfaceC4334) arrayList2.get(i2)).mo9577(this);
                    }
                }
            }
            this.f11855 = false;
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected void mo9679(ViewGroup viewGroup, C4279 c4279, C4279 c42792, ArrayList<C4258> arrayList, ArrayList<C4258> arrayList2) {
        View view;
        Animator animator;
        C4258 c4258;
        int i;
        Animator animator2;
        C4258 c42582;
        C4129<Animator, C4332> c4129M9659 = m9659();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            C4258 c42583 = arrayList.get(i2);
            C4258 c42584 = arrayList2.get(i2);
            if (c42583 != null && !c42583.f11706.contains(this)) {
                c42583 = null;
            }
            if (c42584 != null && !c42584.f11706.contains(this)) {
                c42584 = null;
            }
            if ((c42583 != null || c42584 != null) && (c42583 == null || c42584 == null || mo9571(c42583, c42584))) {
                Animator animatorMo9574 = mo9574(viewGroup, c42583, c42584);
                if (animatorMo9574 != null) {
                    if (c42584 != null) {
                        View view2 = c42584.f11705;
                        String[] strArrMo9570 = mo9570();
                        if (strArrMo9570 != null && strArrMo9570.length > 0) {
                            c42582 = new C4258(view2);
                            C4258 c42585 = c42792.f11735.get(view2);
                            if (c42585 != null) {
                                int i3 = 0;
                                while (i3 < strArrMo9570.length) {
                                    Map<String, Object> map = c42582.f11704;
                                    Animator animator3 = animatorMo9574;
                                    String str = strArrMo9570[i3];
                                    map.put(str, c42585.f11704.get(str));
                                    i3++;
                                    animatorMo9574 = animator3;
                                    strArrMo9570 = strArrMo9570;
                                }
                            }
                            Animator animator4 = animatorMo9574;
                            int size2 = c4129M9659.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    animator2 = animator4;
                                    break;
                                }
                                C4332 c4332 = c4129M9659.get(c4129M9659.m9165(i4));
                                if (c4332.f11861 != null && c4332.f11859 == view2 && c4332.f11860.equals(m9689()) && c4332.f11861.equals(c42582)) {
                                    animator2 = null;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            animator2 = animatorMo9574;
                            c42582 = null;
                        }
                        view = view2;
                        animator = animator2;
                        c4258 = c42582;
                    } else {
                        view = c42583.f11705;
                        animator = animatorMo9574;
                        c4258 = null;
                    }
                    if (animator != null) {
                        i = size;
                        c4129M9659.put(animator, new C4332(view, m9689(), this, C4337.m9704(viewGroup), c4258));
                        this.f11825.add(animator);
                    }
                    i2++;
                    size = i;
                }
                i = size;
                i2++;
                size = i;
            }
            i = size;
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator5 = this.f11825.get(sparseIntArray.keyAt(i5));
                animator5.setStartDelay((((long) sparseIntArray.valueAt(i5)) - Util.VLI_MAX) + animator5.getStartDelay());
            }
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected void m9680() {
        int i = this.f11854 - 1;
        this.f11854 = i;
        if (i == 0) {
            ArrayList<InterfaceC4334> arrayList = this.f11847;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f11847.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((InterfaceC4334) arrayList2.get(i2)).mo9576(this);
                }
            }
            for (int i3 = 0; i3 < this.f11843.f11737.m9137(); i3++) {
                View viewM9138 = this.f11843.f11737.m9138(i3);
                if (viewM9138 != null) {
                    C2377.m6325(viewM9138, false);
                }
            }
            for (int i4 = 0; i4 < this.f11844.f11737.m9137(); i4++) {
                View viewM91382 = this.f11844.f11737.m9138(i4);
                if (viewM91382 != null) {
                    C2377.m6325(viewM91382, false);
                }
            }
            this.f11845 = true;
        }
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public AbstractC4328 mo9681(TimeInterpolator timeInterpolator) {
        this.f11830 = timeInterpolator;
        return this;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public long m9682() {
        return this.f11828;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public List<String> m9683() {
        return this.f11834;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public AbstractC4333 m9684() {
        return this.f11829;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public List<Class<?>> m9685() {
        return this.f11835;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public TimeInterpolator m9686() {
        return this.f11830;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.f11850;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.f11849;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        return r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    p130.C4258 m9687(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            ᵎᵎ.ⁱ r0 = r5.f11846
            if (r0 == 0) goto L9
            ᵎᵎ.ʻʻ r6 = r0.m9687(r6, r7)
            return r6
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList<ᵎᵎ.ʻʻ> r0 = r5.f11849
            goto L10
        Le:
            java.util.ArrayList<ᵎᵎ.ʻʻ> r0 = r5.f11850
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            ᵎᵎ.ʻʻ r4 = (p130.C4258) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.f11705
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList<ᵎᵎ.ʻʻ> r6 = r5.f11850
            goto L36
        L34:
            java.util.ArrayList<ᵎᵎ.ʻʻ> r6 = r5.f11849
        L36:
            java.lang.Object r6 = r6.get(r3)
            r1 = r6
            ᵎᵎ.ʻʻ r1 = (p130.C4258) r1
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p130.AbstractC4328.m9687(android.view.View, boolean):ᵎᵎ.ʻʻ");
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public AbstractC4328 mo9688(View view) {
        this.f11833.remove(view);
        return this;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public String m9689() {
        return this.f11824;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    protected void mo9690() {
        m9664();
        C4129<Animator, C4332> c4129M9659 = m9659();
        for (Animator animator : this.f11825) {
            if (c4129M9659.containsKey(animator)) {
                m9664();
                m9658(animator, c4129M9659);
            }
        }
        this.f11825.clear();
        m9680();
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public AbstractC4314 m9691() {
        return this.f11832;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public AbstractC4328 mo9692(long j) {
        this.f11828 = j;
        return this;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public AbstractC4344 m9693() {
        return null;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public void mo9694(AbstractC4333 abstractC4333) {
        this.f11829 = abstractC4333;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public void mo9695(AbstractC4314 abstractC4314) {
        if (abstractC4314 == null) {
            this.f11832 = f11823;
        } else {
            this.f11832 = abstractC4314;
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public long m9696() {
        return this.f11826;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public List<Integer> m9697() {
        return this.f11831;
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public void mo9662(AbstractC4344 abstractC4344) {
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void mo9671(C4258 c4258) {
    }
}
