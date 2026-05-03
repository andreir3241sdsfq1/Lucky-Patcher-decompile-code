package p077;

import java.io.Serializable;

/* JADX INFO: renamed from: ʽﾞ.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2958 {

    /* JADX INFO: renamed from: ʽﾞ.ﹳ$ʻ, reason: contains not printable characters */
    static class C2959<T> implements InterfaceC2957<T>, Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InterfaceC2957<T> f9018;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        volatile transient boolean f9019;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        transient T f9020;

        C2959(InterfaceC2957<T> interfaceC2957) {
            this.f9018 = (InterfaceC2957) C2938.m7895(interfaceC2957);
        }

        @Override // p077.InterfaceC2957
        public T get() {
            if (!this.f9019) {
                synchronized (this) {
                    try {
                        if (!this.f9019) {
                            T t = this.f9018.get();
                            this.f9020 = t;
                            this.f9019 = true;
                            return t;
                        }
                    } finally {
                    }
                }
            }
            return this.f9020;
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.f9019) {
                obj = "<supplier that returned " + this.f9020 + ">";
            } else {
                obj = this.f9018;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ﹳ$ʼ, reason: contains not printable characters */
    static class C2960<T> implements InterfaceC2957<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        volatile InterfaceC2957<T> f9021;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        volatile boolean f9022;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        T f9023;

        C2960(InterfaceC2957<T> interfaceC2957) {
            this.f9021 = (InterfaceC2957) C2938.m7895(interfaceC2957);
        }

        @Override // p077.InterfaceC2957
        public T get() {
            if (!this.f9022) {
                synchronized (this) {
                    try {
                        if (!this.f9022) {
                            T t = this.f9021.get();
                            this.f9023 = t;
                            this.f9022 = true;
                            this.f9021 = null;
                            return t;
                        }
                    } finally {
                    }
                }
            }
            return this.f9023;
        }

        public String toString() {
            Object obj = this.f9021;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == null) {
                obj = "<supplier that returned " + this.f9023 + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ﹳ$ʽ, reason: contains not printable characters */
    private static class C2961<T> implements InterfaceC2957<T>, Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final T f9024;

        C2961(T t) {
            this.f9024 = t;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2961) {
                return C2932.m7877(this.f9024, ((C2961) obj).f9024);
            }
            return false;
        }

        @Override // p077.InterfaceC2957
        public T get() {
            return this.f9024;
        }

        public int hashCode() {
            return C2932.m7878(this.f9024);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f9024 + ")";
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> InterfaceC2957<T> m7927(InterfaceC2957<T> interfaceC2957) {
        return ((interfaceC2957 instanceof C2960) || (interfaceC2957 instanceof C2959)) ? interfaceC2957 : interfaceC2957 instanceof Serializable ? new C2959(interfaceC2957) : new C2960(interfaceC2957);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T> InterfaceC2957<T> m7928(T t) {
        return new C2961(t);
    }
}
