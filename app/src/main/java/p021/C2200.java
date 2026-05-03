package p021;

import p011.InterfaceC2076;
import p077.InterfaceC2939;
import p138.EnumC4440;

/* JADX INFO: renamed from: ʻᵢ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2200 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC2939<InterfaceC2076> f6396 = new C2201();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static InterfaceC2939<InterfaceC2076> f6397 = new C2202();

    /* JADX INFO: renamed from: ʻᵢ.ʽ$ʻ, reason: contains not printable characters */
    class C2201 implements InterfaceC2939<InterfaceC2076> {
        C2201() {
        }

        @Override // p077.InterfaceC2939
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean apply(InterfaceC2076 interfaceC2076) {
            return interfaceC2076 != null && C2200.m5850(interfaceC2076);
        }
    }

    /* JADX INFO: renamed from: ʻᵢ.ʽ$ʼ, reason: contains not printable characters */
    class C2202 implements InterfaceC2939<InterfaceC2076> {
        C2202() {
        }

        @Override // p077.InterfaceC2939
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean apply(InterfaceC2076 interfaceC2076) {
            return (interfaceC2076 == null || C2200.m5850(interfaceC2076)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m5850(InterfaceC2076 interfaceC2076) {
        return EnumC4440.STATIC.m9967(interfaceC2076.getAccessFlags());
    }
}
