package p077;

/* JADX INFO: renamed from: ʽﾞ.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2940 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> InterfaceC2939<T> m7903() {
        return EnumC2942.f8997.m7904();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ʽﾞ.ᐧ$ʼ, reason: contains not printable characters */
    static abstract class EnumC2942 implements InterfaceC2939<Object> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final EnumC2942 f8994;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final EnumC2942 f8995;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final EnumC2942 f8996;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static final EnumC2942 f8997;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC2942[] f8998;

        /* JADX INFO: renamed from: ʽﾞ.ᐧ$ʼ$ʻ, reason: contains not printable characters */
        enum C2943 extends EnumC2942 {
            C2943(String str, int i) {
                super(str, i);
            }

            @Override // p077.InterfaceC2939
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        /* JADX INFO: renamed from: ʽﾞ.ᐧ$ʼ$ʼ, reason: contains not printable characters */
        enum C2944 extends EnumC2942 {
            C2944(String str, int i) {
                super(str, i);
            }

            @Override // p077.InterfaceC2939
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        /* JADX INFO: renamed from: ʽﾞ.ᐧ$ʼ$ʽ, reason: contains not printable characters */
        enum C2945 extends EnumC2942 {
            C2945(String str, int i) {
                super(str, i);
            }

            @Override // p077.InterfaceC2939
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        /* JADX INFO: renamed from: ʽﾞ.ᐧ$ʼ$ʾ, reason: contains not printable characters */
        enum C2946 extends EnumC2942 {
            C2946(String str, int i) {
                super(str, i);
            }

            @Override // p077.InterfaceC2939
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        static {
            C2943 c2943 = new C2943("ALWAYS_TRUE", 0);
            f8994 = c2943;
            C2944 c2944 = new C2944("ALWAYS_FALSE", 1);
            f8995 = c2944;
            C2945 c2945 = new C2945("IS_NULL", 2);
            f8996 = c2945;
            C2946 c2946 = new C2946("NOT_NULL", 3);
            f8997 = c2946;
            f8998 = new EnumC2942[]{c2943, c2944, c2945, c2946};
        }

        private EnumC2942(String str, int i) {
        }

        public static EnumC2942 valueOf(String str) {
            return (EnumC2942) Enum.valueOf(EnumC2942.class, str);
        }

        public static EnumC2942[] values() {
            return (EnumC2942[]) f8998.clone();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        <T> InterfaceC2939<T> m7904() {
            return this;
        }
    }
}
