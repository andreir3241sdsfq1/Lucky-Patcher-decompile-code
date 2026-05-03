package androidx.lifecycle;

import androidx.lifecycle.AbstractC0729;
import p109.C4094;
import p111.C4106;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static final Object f2547 = new Object();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Object f2548 = new Object();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C4106<InterfaceC0742<? super T>, LiveData<T>.AbstractC0721> f2549 = new C4106<>();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f2550 = 0;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f2551;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private volatile Object f2552;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    volatile Object f2553;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f2554;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f2555;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f2556;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Runnable f2557;

    class LifecycleBoundObserver extends LiveData<T>.AbstractC0721 implements InterfaceC0733 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final InterfaceC0735 f2558;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ LiveData f2559;

        @Override // androidx.lifecycle.InterfaceC0733
        /* JADX INFO: renamed from: ʾ */
        public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
            AbstractC0729.EnumC0732 enumC0732Mo2415 = this.f2558.getLifecycle().mo2415();
            if (enumC0732Mo2415 == AbstractC0729.EnumC0732.DESTROYED) {
                this.f2559.mo2387(this.f2562);
                return;
            }
            AbstractC0729.EnumC0732 enumC0732 = null;
            while (enumC0732 != enumC0732Mo2415) {
                m2391(mo2390());
                enumC0732 = enumC0732Mo2415;
                enumC0732Mo2415 = this.f2558.getLifecycle().mo2415();
            }
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0721
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        void mo2389() {
            this.f2558.getLifecycle().mo2416(this);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0721
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean mo2390() {
            return this.f2558.getLifecycle().mo2415().m2420(AbstractC0729.EnumC0732.STARTED);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LiveData$ʻ, reason: contains not printable characters */
    class RunnableC0719 implements Runnable {
        RunnableC0719() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f2548) {
                obj = LiveData.this.f2553;
                LiveData.this.f2553 = LiveData.f2547;
            }
            LiveData.this.mo2388(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LiveData$ʼ, reason: contains not printable characters */
    private class C0720 extends LiveData<T>.AbstractC0721 {
        C0720(InterfaceC0742<? super T> interfaceC0742) {
            super(interfaceC0742);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0721
        /* JADX INFO: renamed from: ˋ */
        boolean mo2390() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LiveData$ʽ, reason: contains not printable characters */
    private abstract class AbstractC0721 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InterfaceC0742<? super T> f2562;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f2563;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f2564 = -1;

        AbstractC0721(InterfaceC0742<? super T> interfaceC0742) {
            this.f2562 = interfaceC0742;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m2391(boolean z) {
            if (z == this.f2563) {
                return;
            }
            this.f2563 = z;
            LiveData.this.m2382(z ? 1 : -1);
            if (this.f2563) {
                LiveData.this.m2383(this);
            }
        }

        /* JADX INFO: renamed from: ˊ */
        void mo2389() {
        }

        /* JADX INFO: renamed from: ˋ */
        abstract boolean mo2390();
    }

    public LiveData() {
        Object obj = f2547;
        this.f2553 = obj;
        this.f2557 = new RunnableC0719();
        this.f2552 = obj;
        this.f2554 = -1;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m2380(String str) {
        if (C4094.m9027().mo9029()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m2381(LiveData<T>.AbstractC0721 abstractC0721) {
        if (abstractC0721.f2563) {
            if (!abstractC0721.mo2390()) {
                abstractC0721.m2391(false);
                return;
            }
            int i = abstractC0721.f2564;
            int i2 = this.f2554;
            if (i >= i2) {
                return;
            }
            abstractC0721.f2564 = i2;
            abstractC0721.f2562.mo1997((Object) this.f2552);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m2382(int i) {
        int i2 = this.f2550;
        this.f2550 = i + i2;
        if (this.f2551) {
            return;
        }
        this.f2551 = true;
        while (true) {
            try {
                int i3 = this.f2550;
                if (i2 == i3) {
                    this.f2551 = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    mo2385();
                } else if (z2) {
                    mo2386();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.f2551 = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m2383(LiveData<T>.AbstractC0721 abstractC0721) {
        if (this.f2555) {
            this.f2556 = true;
            return;
        }
        this.f2555 = true;
        do {
            this.f2556 = false;
            if (abstractC0721 != null) {
                m2381(abstractC0721);
                abstractC0721 = null;
            } else {
                C4106<InterfaceC0742<? super T>, LiveData<T>.AbstractC0721>.C4110 c4110M9038 = this.f2549.m9038();
                while (c4110M9038.hasNext()) {
                    m2381((AbstractC0721) c4110M9038.next().getValue());
                    if (this.f2556) {
                        break;
                    }
                }
            }
        } while (this.f2556);
        this.f2555 = false;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m2384(InterfaceC0742<? super T> interfaceC0742) {
        m2380("observeForever");
        C0720 c0720 = new C0720(interfaceC0742);
        LiveData<T>.AbstractC0721 abstractC0721Mo9034 = this.f2549.mo9034(interfaceC0742, c0720);
        if (abstractC0721Mo9034 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC0721Mo9034 != null) {
            return;
        }
        c0720.m2391(true);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected void mo2385() {
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected void mo2386() {
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void mo2387(InterfaceC0742<? super T> interfaceC0742) {
        m2380("removeObserver");
        LiveData<T>.AbstractC0721 abstractC0721Mo9035 = this.f2549.mo9035(interfaceC0742);
        if (abstractC0721Mo9035 == null) {
            return;
        }
        abstractC0721Mo9035.mo2389();
        abstractC0721Mo9035.m2391(false);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected void mo2388(T t) {
        m2380("setValue");
        this.f2554++;
        this.f2552 = t;
        m2383(null);
    }
}
