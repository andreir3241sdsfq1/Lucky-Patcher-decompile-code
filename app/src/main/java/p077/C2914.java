package p077;

/* JADX INFO: renamed from: ʽﾞ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2914 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m7842(char c) {
        return c >= 'A' && c <= 'Z';
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String m7843(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (m7842(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (m7842(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }
}
