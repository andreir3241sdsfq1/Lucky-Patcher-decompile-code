package p138;

/* JADX INFO: renamed from: ﹳﹳ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4448 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m9986(int i) {
        switch (i) {
            case 19:
            case 20:
                return 7;
            case 21:
                return 39;
            case 22:
                return 45;
            case 23:
                return 64;
            case 24:
            case 25:
                return 79;
            default:
                return i > 25 ? 87 : -1;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m9987(int i) {
        if (i >= 87) {
            return 26;
        }
        if (i >= 79) {
            return 24;
        }
        if (i >= 64) {
            return 23;
        }
        if (i >= 45) {
            return 22;
        }
        return i >= 39 ? 21 : 19;
    }
}
