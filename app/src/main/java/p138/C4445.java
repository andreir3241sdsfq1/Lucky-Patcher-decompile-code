package p138;

import p015.InterfaceC2146;
import p015.InterfaceC2147;
import p015.InterfaceC2148;
import p015.InterfaceC2149;
import p015.InterfaceC2150;
import p015.InterfaceC2151;
import p027.C2332;

/* JADX INFO: renamed from: ﹳﹳ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4445 {

    /* JADX INFO: renamed from: ﹳﹳ.ʿ$ʻ, reason: contains not printable characters */
    public static class C4446 extends C2332 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f12335;

        public C4446(int i) {
            super("Invalid reference type: %d", Integer.valueOf(i));
            this.f12335 = i;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m9983(InterfaceC2149 interfaceC2149) {
        if (interfaceC2149 instanceof InterfaceC2150) {
            return 0;
        }
        if (interfaceC2149 instanceof InterfaceC2151) {
            return 1;
        }
        if (interfaceC2149 instanceof InterfaceC2146) {
            return 2;
        }
        if (interfaceC2149 instanceof InterfaceC2148) {
            return 3;
        }
        if (interfaceC2149 instanceof InterfaceC2147) {
            return 4;
        }
        throw new IllegalStateException("Invalid reference");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m9984(int i) {
        if (i < 0 || i > 4) {
            throw new C4446(i);
        }
    }
}
