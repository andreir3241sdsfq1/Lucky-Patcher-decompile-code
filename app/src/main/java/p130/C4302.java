package p130;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0677;
import java.util.ArrayList;
import java.util.List;
import p130.AbstractC4328;

/* JADX INFO: renamed from: ᵎᵎ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class C4302 extends AbstractC0677 {

    /* JADX INFO: renamed from: ᵎᵎ.ˉ$ʻ, reason: contains not printable characters */
    class C4303 extends AbstractC4328.AbstractC4333 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Rect f11781;

        C4303(Rect rect) {
            this.f11781 = rect;
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˉ$ʽ, reason: contains not printable characters */
    class C4305 extends C4336 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Object f11786;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f11787;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Object f11788;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f11789;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ Object f11790;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f11791;

        C4305(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f11786 = obj;
            this.f11787 = arrayList;
            this.f11788 = obj2;
            this.f11789 = arrayList2;
            this.f11790 = obj3;
            this.f11791 = arrayList3;
        }

        @Override // p130.C4336, p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʻ */
        public void mo9580(AbstractC4328 abstractC4328) {
            Object obj = this.f11786;
            if (obj != null) {
                C4302.this.mo2242(obj, this.f11787, null);
            }
            Object obj2 = this.f11788;
            if (obj2 != null) {
                C4302.this.mo2242(obj2, this.f11789, null);
            }
            Object obj3 = this.f11790;
            if (obj3 != null) {
                C4302.this.mo2242(obj3, this.f11791, null);
            }
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ */
        public void mo9576(AbstractC4328 abstractC4328) {
            abstractC4328.mo9677(this);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˉ$ʾ, reason: contains not printable characters */
    class C4306 extends AbstractC4328.AbstractC4333 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Rect f11793;

        C4306(Rect rect) {
            this.f11793 = rect;
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private static boolean m9618(AbstractC4328 abstractC4328) {
        return (AbstractC0677.m2229(abstractC4328.m9697()) && AbstractC0677.m2229(abstractC4328.m9683()) && AbstractC0677.m2229(abstractC4328.m9685())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʻ */
    public void mo2230(Object obj, View view) {
        if (obj != null) {
            ((AbstractC4328) obj).mo9666(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʼ */
    public void mo2231(Object obj, ArrayList<View> arrayList) {
        AbstractC4328 abstractC4328 = (AbstractC4328) obj;
        if (abstractC4328 == null) {
            return;
        }
        int i = 0;
        if (abstractC4328 instanceof C4346) {
            C4346 c4346 = (C4346) abstractC4328;
            int iM9727 = c4346.m9727();
            while (i < iM9727) {
                mo2231(c4346.m9726(i), arrayList);
                i++;
            }
            return;
        }
        if (m9618(abstractC4328) || !AbstractC0677.m2229(abstractC4328.m9661())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            abstractC4328.mo9666(arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʽ */
    public void mo2232(ViewGroup viewGroup, Object obj) {
        C4340.m9715(viewGroup, (AbstractC4328) obj);
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʿ */
    public boolean mo2233(Object obj) {
        return obj instanceof AbstractC4328;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ˈ */
    public Object mo2235(Object obj) {
        if (obj != null) {
            return ((AbstractC4328) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ˑ */
    public Object mo2238(Object obj, Object obj2, Object obj3) {
        AbstractC4328 abstractC4328M9732 = (AbstractC4328) obj;
        AbstractC4328 abstractC4328 = (AbstractC4328) obj2;
        AbstractC4328 abstractC43282 = (AbstractC4328) obj3;
        if (abstractC4328M9732 != null && abstractC4328 != null) {
            abstractC4328M9732 = new C4346().m9725(abstractC4328M9732).m9725(abstractC4328).m9732(1);
        } else if (abstractC4328M9732 == null) {
            abstractC4328M9732 = abstractC4328 != null ? abstractC4328 : null;
        }
        if (abstractC43282 == null) {
            return abstractC4328M9732;
        }
        C4346 c4346 = new C4346();
        if (abstractC4328M9732 != null) {
            c4346.m9725(abstractC4328M9732);
        }
        c4346.m9725(abstractC43282);
        return c4346;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: י */
    public Object mo2239(Object obj, Object obj2, Object obj3) {
        C4346 c4346 = new C4346();
        if (obj != null) {
            c4346.m9725((AbstractC4328) obj);
        }
        if (obj2 != null) {
            c4346.m9725((AbstractC4328) obj2);
        }
        if (obj3 != null) {
            c4346.m9725((AbstractC4328) obj3);
        }
        return c4346;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ٴ */
    public void mo2241(Object obj, View view) {
        if (obj != null) {
            ((AbstractC4328) obj).mo9688(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᐧ */
    public void mo2242(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        AbstractC4328 abstractC4328 = (AbstractC4328) obj;
        int i = 0;
        if (abstractC4328 instanceof C4346) {
            C4346 c4346 = (C4346) abstractC4328;
            int iM9727 = c4346.m9727();
            while (i < iM9727) {
                mo2242(c4346.m9726(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (m9618(abstractC4328)) {
            return;
        }
        List<View> listM9661 = abstractC4328.m9661();
        if (listM9661.size() == arrayList.size() && listM9661.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                abstractC4328.mo9666(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC4328.mo9688(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᐧᐧ */
    public void mo2243(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C4346 c4346 = (C4346) obj;
        if (c4346 != null) {
            c4346.m9661().clear();
            c4346.m9661().addAll(arrayList2);
            mo2242(c4346, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᴵ */
    public void mo2244(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC4328) obj).mo9660(new C4304(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᴵᴵ */
    public Object mo2245(Object obj) {
        if (obj == null) {
            return null;
        }
        C4346 c4346 = new C4346();
        c4346.m9725((AbstractC4328) obj);
        return c4346;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᵔ */
    public void mo2247(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC4328) obj).mo9660(new C4305(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᵢ */
    public void mo2248(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC4328) obj).mo9694(new C4306(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ⁱ */
    public void mo2249(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m2237(view, rect);
            ((AbstractC4328) obj).mo9694(new C4303(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ﾞﾞ */
    public void mo2253(Object obj, View view, ArrayList<View> arrayList) {
        C4346 c4346 = (C4346) obj;
        List<View> listM9661 = c4346.m9661();
        listM9661.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0677.m2226(listM9661, arrayList.get(i));
        }
        listM9661.add(view);
        arrayList.add(view);
        mo2231(c4346, arrayList);
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˉ$ʼ, reason: contains not printable characters */
    class C4304 implements AbstractC4328.InterfaceC4334 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f11783;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f11784;

        C4304(View view, ArrayList arrayList) {
            this.f11783 = view;
            this.f11784 = arrayList;
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ */
        public void mo9576(AbstractC4328 abstractC4328) {
            abstractC4328.mo9677(this);
            this.f11783.setVisibility(8);
            int size = this.f11784.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f11784.get(i)).setVisibility(0);
            }
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʻ */
        public void mo9580(AbstractC4328 abstractC4328) {
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʼ */
        public void mo9581(AbstractC4328 abstractC4328) {
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʽ */
        public void mo9575(AbstractC4328 abstractC4328) {
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʿ */
        public void mo9577(AbstractC4328 abstractC4328) {
        }
    }
}
