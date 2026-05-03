package androidx.lifecycle;

import androidx.lifecycle.AbstractC0729;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC0727 f2543;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final InterfaceC0733 f2544;

    /* JADX INFO: renamed from: androidx.lifecycle.FullLifecycleObserverAdapter$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C0718 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f2545;

        static {
            int[] iArr = new int[AbstractC0729.EnumC0731.values().length];
            f2545 = iArr;
            try {
                iArr[AbstractC0729.EnumC0731.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2545[AbstractC0729.EnumC0731.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2545[AbstractC0729.EnumC0731.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2545[AbstractC0729.EnumC0731.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2545[AbstractC0729.EnumC0731.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2545[AbstractC0729.EnumC0731.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2545[AbstractC0729.EnumC0731.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    FullLifecycleObserverAdapter(InterfaceC0727 interfaceC0727, InterfaceC0733 interfaceC0733) {
        this.f2543 = interfaceC0727;
        this.f2544 = interfaceC0733;
    }

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        switch (C0718.f2545[enumC0731.ordinal()]) {
            case 1:
                this.f2543.m2409(interfaceC0735);
                break;
            case 2:
                this.f2543.m2412(interfaceC0735);
                break;
            case 3:
                this.f2543.m2407(interfaceC0735);
                break;
            case 4:
                this.f2543.m2410(interfaceC0735);
                break;
            case 5:
                this.f2543.m2411(interfaceC0735);
                break;
            case 6:
                this.f2543.m2408(interfaceC0735);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC0733 interfaceC0733 = this.f2544;
        if (interfaceC0733 != null) {
            interfaceC0733.mo0(interfaceC0735, enumC0731);
        }
    }
}
