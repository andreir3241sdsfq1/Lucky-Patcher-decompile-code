package p058;

import android.os.Build;

/* JADX INFO: renamed from: ʽˆ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2833 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final int f8759;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f8759 = 2;
        } else if (i >= 18) {
            f8759 = 1;
        } else {
            f8759 = 0;
        }
    }
}
