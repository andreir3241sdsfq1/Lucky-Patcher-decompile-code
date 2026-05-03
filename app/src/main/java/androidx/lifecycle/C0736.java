package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.lifecycle.AbstractC0729;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p109.C4094;
import p111.C4105;
import p111.C4106;

/* JADX INFO: renamed from: androidx.lifecycle.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0736 extends AbstractC0729 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C4105<InterfaceC0734, C0737> f2590;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private AbstractC0729.EnumC0732 f2591;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final WeakReference<InterfaceC0735> f2592;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f2593;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f2594;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f2595;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private ArrayList<AbstractC0729.EnumC0732> f2596;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final boolean f2597;

    /* JADX INFO: renamed from: androidx.lifecycle.ˊ$ʻ, reason: contains not printable characters */
    static class C0737 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        AbstractC0729.EnumC0732 f2598;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        InterfaceC0733 f2599;

        C0737(InterfaceC0734 interfaceC0734, AbstractC0729.EnumC0732 enumC0732) {
            this.f2599 = C0739.m2440(interfaceC0734);
            this.f2598 = enumC0732;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2434(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
            AbstractC0729.EnumC0732 enumC0732M2419 = enumC0731.m2419();
            this.f2598 = C0736.m2426(this.f2598, enumC0732M2419);
            this.f2599.mo0(interfaceC0735, enumC0731);
            this.f2598 = enumC0732M2419;
        }
    }

    public C0736(InterfaceC0735 interfaceC0735) {
        this(interfaceC0735, true);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m2421(InterfaceC0735 interfaceC0735) {
        Iterator<Map.Entry<InterfaceC0734, C0737>> itDescendingIterator = this.f2590.descendingIterator();
        while (itDescendingIterator.hasNext() && !this.f2595) {
            Map.Entry<InterfaceC0734, C0737> next = itDescendingIterator.next();
            C0737 value = next.getValue();
            while (value.f2598.compareTo(this.f2591) > 0 && !this.f2595 && this.f2590.contains(next.getKey())) {
                AbstractC0729.EnumC0731 enumC0731M2417 = AbstractC0729.EnumC0731.m2417(value.f2598);
                if (enumC0731M2417 == null) {
                    throw new IllegalStateException("no event down from " + value.f2598);
                }
                m2429(enumC0731M2417.m2419());
                value.m2434(interfaceC0735, enumC0731M2417);
                m2428();
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private AbstractC0729.EnumC0732 m2422(InterfaceC0734 interfaceC0734) {
        Map.Entry<InterfaceC0734, C0737> entryM9036 = this.f2590.m9036(interfaceC0734);
        AbstractC0729.EnumC0732 enumC0732 = null;
        AbstractC0729.EnumC0732 enumC07322 = entryM9036 != null ? entryM9036.getValue().f2598 : null;
        if (!this.f2596.isEmpty()) {
            enumC0732 = this.f2596.get(r0.size() - 1);
        }
        return m2426(m2426(this.f2591, enumC07322), enumC0732);
    }

    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m2423(String str) {
        if (!this.f2597 || C4094.m9027().mo9029()) {
            return;
        }
        throw new IllegalStateException("Method " + str + " must be called on the main thread");
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m2424(InterfaceC0735 interfaceC0735) {
        C4106<InterfaceC0734, C0737>.C4110 c4110M9038 = this.f2590.m9038();
        while (c4110M9038.hasNext() && !this.f2595) {
            Map.Entry next = c4110M9038.next();
            C0737 c0737 = (C0737) next.getValue();
            while (c0737.f2598.compareTo(this.f2591) < 0 && !this.f2595 && this.f2590.contains((InterfaceC0734) next.getKey())) {
                m2429(c0737.f2598);
                AbstractC0729.EnumC0731 enumC0731M2418 = AbstractC0729.EnumC0731.m2418(c0737.f2598);
                if (enumC0731M2418 == null) {
                    throw new IllegalStateException("no event up from " + c0737.f2598);
                }
                c0737.m2434(interfaceC0735, enumC0731M2418);
                m2428();
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean m2425() {
        if (this.f2590.size() == 0) {
            return true;
        }
        AbstractC0729.EnumC0732 enumC0732 = this.f2590.m9037().getValue().f2598;
        AbstractC0729.EnumC0732 enumC07322 = this.f2590.m9039().getValue().f2598;
        return enumC0732 == enumC07322 && this.f2591 == enumC07322;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static AbstractC0729.EnumC0732 m2426(AbstractC0729.EnumC0732 enumC0732, AbstractC0729.EnumC0732 enumC07322) {
        return (enumC07322 == null || enumC07322.compareTo(enumC0732) >= 0) ? enumC0732 : enumC07322;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m2427(AbstractC0729.EnumC0732 enumC0732) {
        if (this.f2591 == enumC0732) {
            return;
        }
        this.f2591 = enumC0732;
        if (this.f2594 || this.f2593 != 0) {
            this.f2595 = true;
            return;
        }
        this.f2594 = true;
        m2430();
        this.f2594 = false;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m2428() {
        this.f2596.remove(r0.size() - 1);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m2429(AbstractC0729.EnumC0732 enumC0732) {
        this.f2596.add(enumC0732);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m2430() {
        InterfaceC0735 interfaceC0735 = this.f2592.get();
        if (interfaceC0735 == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (!m2425()) {
            this.f2595 = false;
            if (this.f2591.compareTo(this.f2590.m9037().getValue().f2598) < 0) {
                m2421(interfaceC0735);
            }
            Map.Entry<InterfaceC0734, C0737> entryM9039 = this.f2590.m9039();
            if (!this.f2595 && entryM9039 != null && this.f2591.compareTo(entryM9039.getValue().f2598) > 0) {
                m2424(interfaceC0735);
            }
        }
        this.f2595 = false;
    }

    @Override // androidx.lifecycle.AbstractC0729
    /* JADX INFO: renamed from: ʻ */
    public void mo2414(InterfaceC0734 interfaceC0734) {
        InterfaceC0735 interfaceC0735;
        m2423("addObserver");
        AbstractC0729.EnumC0732 enumC0732 = this.f2591;
        AbstractC0729.EnumC0732 enumC07322 = AbstractC0729.EnumC0732.DESTROYED;
        if (enumC0732 != enumC07322) {
            enumC07322 = AbstractC0729.EnumC0732.INITIALIZED;
        }
        C0737 c0737 = new C0737(interfaceC0734, enumC07322);
        if (this.f2590.mo9034(interfaceC0734, c0737) == null && (interfaceC0735 = this.f2592.get()) != null) {
            boolean z = this.f2593 != 0 || this.f2594;
            AbstractC0729.EnumC0732 enumC0732M2422 = m2422(interfaceC0734);
            this.f2593++;
            while (c0737.f2598.compareTo(enumC0732M2422) < 0 && this.f2590.contains(interfaceC0734)) {
                m2429(c0737.f2598);
                AbstractC0729.EnumC0731 enumC0731M2418 = AbstractC0729.EnumC0731.m2418(c0737.f2598);
                if (enumC0731M2418 == null) {
                    throw new IllegalStateException("no event up from " + c0737.f2598);
                }
                c0737.m2434(interfaceC0735, enumC0731M2418);
                m2428();
                enumC0732M2422 = m2422(interfaceC0734);
            }
            if (!z) {
                m2430();
            }
            this.f2593--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0729
    /* JADX INFO: renamed from: ʼ */
    public AbstractC0729.EnumC0732 mo2415() {
        return this.f2591;
    }

    @Override // androidx.lifecycle.AbstractC0729
    /* JADX INFO: renamed from: ʽ */
    public void mo2416(InterfaceC0734 interfaceC0734) {
        m2423("removeObserver");
        this.f2590.mo9035(interfaceC0734);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m2431(AbstractC0729.EnumC0731 enumC0731) {
        m2423("handleLifecycleEvent");
        m2427(enumC0731.m2419());
    }

    @Deprecated
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m2432(AbstractC0729.EnumC0732 enumC0732) {
        m2423("markState");
        m2433(enumC0732);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m2433(AbstractC0729.EnumC0732 enumC0732) {
        m2423("setCurrentState");
        m2427(enumC0732);
    }

    private C0736(InterfaceC0735 interfaceC0735, boolean z) {
        this.f2590 = new C4105<>();
        this.f2593 = 0;
        this.f2594 = false;
        this.f2595 = false;
        this.f2596 = new ArrayList<>();
        this.f2592 = new WeakReference<>(interfaceC0735);
        this.f2591 = AbstractC0729.EnumC0732.INITIALIZED;
        this.f2597 = z;
    }
}
