package p077;

import java.util.Arrays;

/* JADX INFO: renamed from: ʽﾞ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2928 {

    /* JADX INFO: renamed from: ʽﾞ.ˋ$ʼ, reason: contains not printable characters */
    public static final class C2930 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final String f8985;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final C2931 f8986;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private C2931 f8987;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean f8988;

        /* JADX INFO: renamed from: ʽﾞ.ˋ$ʼ$ʻ, reason: contains not printable characters */
        private static final class C2931 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            String f8989;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            Object f8990;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            C2931 f8991;

            private C2931() {
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private C2931 m7870() {
            C2931 c2931 = new C2931();
            this.f8987.f8991 = c2931;
            this.f8987 = c2931;
            return c2931;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private C2930 m7871(Object obj) {
            m7870().f8990 = obj;
            return this;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private C2930 m7872(String str, Object obj) {
            C2931 c2931M7870 = m7870();
            c2931M7870.f8990 = obj;
            c2931M7870.f8989 = (String) C2938.m7895(str);
            return this;
        }

        public String toString() {
            boolean z = this.f8988;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f8985);
            sb.append('{');
            String str = "";
            for (C2931 c2931 = this.f8986.f8991; c2931 != null; c2931 = c2931.f8991) {
                Object obj = c2931.f8990;
                if (!z || obj != null) {
                    sb.append(str);
                    String str2 = c2931.f8989;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2930 m7873(String str, int i) {
            return m7872(str, String.valueOf(i));
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C2930 m7874(String str, long j) {
            return m7872(str, String.valueOf(j));
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C2930 m7875(String str, Object obj) {
            return m7872(str, obj);
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public C2930 m7876(Object obj) {
            return m7871(obj);
        }

        private C2930(String str) {
            C2931 c2931 = new C2931();
            this.f8986 = c2931;
            this.f8987 = c2931;
            this.f8988 = false;
            this.f8985 = (String) C2938.m7895(str);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> T m7868(T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2930 m7869(Object obj) {
        return new C2930(obj.getClass().getSimpleName());
    }
}
