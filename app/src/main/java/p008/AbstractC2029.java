package p008;

import p005.C1956;
import p015.InterfaceC2149;
import p027.C2332;

/* JADX INFO: renamed from: ʻˉ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2029 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC2149 m5789(C1956 c1956, int i, int i2) {
        if (i == 0) {
            return new C2030(c1956, i2);
        }
        if (i == 1) {
            return new C2031(c1956, i2);
        }
        if (i == 2) {
            return new C2024(c1956, i2);
        }
        if (i == 3) {
            return new C2027(c1956, i2);
        }
        if (i == 4) {
            return new C2025(c1956, i2);
        }
        throw new C2332("Invalid reference type: %d", Integer.valueOf(i));
    }
}
