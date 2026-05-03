package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Runnable f20;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final ArrayDeque<AbstractC0023> f21 = new ArrayDeque<>();

    private class LifecycleOnBackPressedCancellable implements InterfaceC0733, InterfaceC0020 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final AbstractC0729 f22;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final AbstractC0023 f23;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private InterfaceC0020 f24;

        LifecycleOnBackPressedCancellable(AbstractC0729 abstractC0729, AbstractC0023 abstractC0023) {
            this.f22 = abstractC0729;
            this.f23 = abstractC0023;
            abstractC0729.mo2414(this);
        }

        @Override // androidx.activity.InterfaceC0020
        public void cancel() {
            this.f22.mo2416(this);
            this.f23.m45(this);
            InterfaceC0020 interfaceC0020 = this.f24;
            if (interfaceC0020 != null) {
                interfaceC0020.cancel();
                this.f24 = null;
            }
        }

        @Override // androidx.lifecycle.InterfaceC0733
        /* JADX INFO: renamed from: ʾ */
        public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
            if (enumC0731 == AbstractC0729.EnumC0731.ON_START) {
                this.f24 = OnBackPressedDispatcher.this.m6(this.f23);
                return;
            }
            if (enumC0731 != AbstractC0729.EnumC0731.ON_STOP) {
                if (enumC0731 == AbstractC0729.EnumC0731.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC0020 interfaceC0020 = this.f24;
                if (interfaceC0020 != null) {
                    interfaceC0020.cancel();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$ʻ, reason: contains not printable characters */
    private class C0007 implements InterfaceC0020 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final AbstractC0023 f26;

        C0007(AbstractC0023 abstractC0023) {
            this.f26 = abstractC0023;
        }

        @Override // androidx.activity.InterfaceC0020
        public void cancel() {
            OnBackPressedDispatcher.this.f21.remove(this.f26);
            this.f26.m45(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f20 = runnable;
    }

    @SuppressLint({"LambdaLast"})
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m5(InterfaceC0735 interfaceC0735, AbstractC0023 abstractC0023) {
        AbstractC0729 lifecycle = interfaceC0735.getLifecycle();
        if (lifecycle.mo2415() == AbstractC0729.EnumC0732.DESTROYED) {
            return;
        }
        abstractC0023.m41(new LifecycleOnBackPressedCancellable(lifecycle, abstractC0023));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    InterfaceC0020 m6(AbstractC0023 abstractC0023) {
        this.f21.add(abstractC0023);
        C0007 c0007 = new C0007(abstractC0023);
        abstractC0023.m41(c0007);
        return c0007;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m7() {
        Iterator<AbstractC0023> itDescendingIterator = this.f21.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            AbstractC0023 next = itDescendingIterator.next();
            if (next.m43()) {
                next.mo42();
                return;
            }
        }
        Runnable runnable = this.f20;
        if (runnable != null) {
            runnable.run();
        }
    }
}
