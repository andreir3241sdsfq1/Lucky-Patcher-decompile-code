package p077;

/* JADX INFO: renamed from: ʽﾞ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2925 {

    /* JADX INFO: renamed from: ʽﾞ.ˉ$ʻ, reason: contains not printable characters */
    private enum EnumC2926 implements InterfaceC2924<Object, String> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String apply(Object obj) {
            C2938.m7895(obj);
            return obj.toString();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC2924<Object, String> m7857() {
        return EnumC2926.INSTANCE;
    }
}
