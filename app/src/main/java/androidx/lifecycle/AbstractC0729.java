package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.lifecycle.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0729 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    AtomicReference<Object> f2581 = new AtomicReference<>();

    /* JADX INFO: renamed from: androidx.lifecycle.ʿ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C0730 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f2582;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final /* synthetic */ int[] f2583;

        static {
            int[] iArr = new int[EnumC0731.values().length];
            f2583 = iArr;
            try {
                iArr[EnumC0731.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2583[EnumC0731.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2583[EnumC0731.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2583[EnumC0731.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2583[EnumC0731.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2583[EnumC0731.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2583[EnumC0731.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[EnumC0732.values().length];
            f2582 = iArr2;
            try {
                iArr2[EnumC0732.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2582[EnumC0732.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2582[EnumC0732.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2582[EnumC0732.DESTROYED.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2582[EnumC0732.INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ʿ$ʼ, reason: contains not printable characters */
    public enum EnumC0731 {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static EnumC0731 m2417(EnumC0732 enumC0732) {
            int i = C0730.f2582[enumC0732.ordinal()];
            if (i == 1) {
                return ON_DESTROY;
            }
            if (i == 2) {
                return ON_STOP;
            }
            if (i != 3) {
                return null;
            }
            return ON_PAUSE;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static EnumC0731 m2418(EnumC0732 enumC0732) {
            int i = C0730.f2582[enumC0732.ordinal()];
            if (i == 1) {
                return ON_START;
            }
            if (i == 2) {
                return ON_RESUME;
            }
            if (i != 5) {
                return null;
            }
            return ON_CREATE;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public EnumC0732 m2419() {
            switch (C0730.f2583[ordinal()]) {
                case 1:
                case 2:
                    return EnumC0732.CREATED;
                case 3:
                case 4:
                    return EnumC0732.STARTED;
                case 5:
                    return EnumC0732.RESUMED;
                case 6:
                    return EnumC0732.DESTROYED;
                default:
                    throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ʿ$ʽ, reason: contains not printable characters */
    public enum EnumC0732 {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean m2420(EnumC0732 enumC0732) {
            return compareTo(enumC0732) >= 0;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public abstract void mo2414(InterfaceC0734 interfaceC0734);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract EnumC0732 mo2415();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public abstract void mo2416(InterfaceC0734 interfaceC0734);
}
