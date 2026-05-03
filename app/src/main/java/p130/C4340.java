package p130;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p028.C2377;
import p115.C4129;

/* JADX INFO: renamed from: ᵎᵎ.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4340 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static AbstractC4328 f11870 = new C4283();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static ThreadLocal<WeakReference<C4129<ViewGroup, ArrayList<AbstractC4328>>>> f11871 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static ArrayList<ViewGroup> f11872 = new ArrayList<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m9715(ViewGroup viewGroup, AbstractC4328 abstractC4328) {
        if (f11872.contains(viewGroup) || !C2377.m6375(viewGroup)) {
            return;
        }
        f11872.add(viewGroup);
        if (abstractC4328 == null) {
            abstractC4328 = f11870;
        }
        AbstractC4328 abstractC4328Clone = abstractC4328.clone();
        m9718(viewGroup, abstractC4328Clone);
        C4326.m9646(viewGroup, null);
        m9717(viewGroup, abstractC4328Clone);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static C4129<ViewGroup, ArrayList<AbstractC4328>> m9716() {
        C4129<ViewGroup, ArrayList<AbstractC4328>> c4129;
        WeakReference<C4129<ViewGroup, ArrayList<AbstractC4328>>> weakReference = f11871.get();
        if (weakReference != null && (c4129 = weakReference.get()) != null) {
            return c4129;
        }
        C4129<ViewGroup, ArrayList<AbstractC4328>> c41292 = new C4129<>();
        f11871.set(new WeakReference<>(c41292));
        return c41292;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static void m9717(ViewGroup viewGroup, AbstractC4328 abstractC4328) {
        if (abstractC4328 == null || viewGroup == null) {
            return;
        }
        ViewTreeObserverOnPreDrawListenerC4341 viewTreeObserverOnPreDrawListenerC4341 = new ViewTreeObserverOnPreDrawListenerC4341(abstractC4328, viewGroup);
        viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC4341);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC4341);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m9718(ViewGroup viewGroup, AbstractC4328 abstractC4328) {
        ArrayList<AbstractC4328> arrayList = m9716().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<AbstractC4328> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo9675(viewGroup);
            }
        }
        if (abstractC4328 != null) {
            abstractC4328.m9672(viewGroup, true);
        }
        C4326 c4326M9645 = C4326.m9645(viewGroup);
        if (c4326M9645 != null) {
            c4326M9645.m9647();
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ᵔ$ʻ, reason: contains not printable characters */
    private static class ViewTreeObserverOnPreDrawListenerC4341 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        AbstractC4328 f11873;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        ViewGroup f11874;

        /* JADX INFO: renamed from: ᵎᵎ.ᵔ$ʻ$ʻ, reason: contains not printable characters */
        class C4342 extends C4336 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ C4129 f11875;

            C4342(C4129 c4129) {
                this.f11875 = c4129;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p130.AbstractC4328.InterfaceC4334
            /* JADX INFO: renamed from: ʾ */
            public void mo9576(AbstractC4328 abstractC4328) {
                ((ArrayList) this.f11875.get(ViewTreeObserverOnPreDrawListenerC4341.this.f11874)).remove(abstractC4328);
                abstractC4328.mo9677(this);
            }
        }

        ViewTreeObserverOnPreDrawListenerC4341(AbstractC4328 abstractC4328, ViewGroup viewGroup) {
            this.f11873 = abstractC4328;
            this.f11874 = viewGroup;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private void m9719() {
            this.f11874.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f11874.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m9719();
            if (!C4340.f11872.remove(this.f11874)) {
                return true;
            }
            C4129<ViewGroup, ArrayList<AbstractC4328>> c4129M9716 = C4340.m9716();
            ArrayList<AbstractC4328> arrayList = c4129M9716.get(this.f11874);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c4129M9716.put(this.f11874, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f11873);
            this.f11873.mo9660(new C4342(c4129M9716));
            this.f11873.m9672(this.f11874, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC4328) it.next()).mo9678(this.f11874);
                }
            }
            this.f11873.m9673(this.f11874);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m9719();
            C4340.f11872.remove(this.f11874);
            ArrayList<AbstractC4328> arrayList = C4340.m9716().get(this.f11874);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC4328> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo9678(this.f11874);
                }
            }
            this.f11873.m9674(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
