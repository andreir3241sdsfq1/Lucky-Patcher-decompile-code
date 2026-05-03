package p021;

import java.util.Collection;
import java.util.Iterator;
import p011.InterfaceC2077;
import p015.InterfaceC2148;
import p077.InterfaceC2939;
import p138.EnumC4440;

/* JADX INFO: renamed from: ʻᵢ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2204 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f6398 = (EnumC4440.STATIC.getValue() | EnumC4440.PRIVATE.getValue()) | EnumC4440.CONSTRUCTOR.getValue();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static InterfaceC2939<InterfaceC2077> f6399 = new C2205();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static InterfaceC2939<InterfaceC2077> f6400 = new C2206();

    /* JADX INFO: renamed from: ʻᵢ.ʿ$ʻ, reason: contains not printable characters */
    class C2205 implements InterfaceC2939<InterfaceC2077> {
        C2205() {
        }

        @Override // p077.InterfaceC2939
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean apply(InterfaceC2077 interfaceC2077) {
            return interfaceC2077 != null && C2204.m5859(interfaceC2077);
        }
    }

    /* JADX INFO: renamed from: ʻᵢ.ʿ$ʼ, reason: contains not printable characters */
    class C2206 implements InterfaceC2939<InterfaceC2077> {
        C2206() {
        }

        @Override // p077.InterfaceC2939
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean apply(InterfaceC2077 interfaceC2077) {
            return (interfaceC2077 == null || C2204.m5859(interfaceC2077)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m5855(Collection<? extends CharSequence> collection, boolean z) {
        Iterator<? extends CharSequence> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            char cCharAt = it.next().charAt(0);
            i = (cCharAt == 'J' || cCharAt == 'D') ? i + 2 : i + 1;
        }
        return !z ? i + 1 : i;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m5856(InterfaceC2148 interfaceC2148, boolean z) {
        return m5855(interfaceC2148.getParameterTypes(), z);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String m5857(Collection<? extends CharSequence> collection, String str) {
        StringBuilder sb = new StringBuilder(collection.size() + 1);
        sb.append(m5858(str));
        Iterator<? extends CharSequence> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(m5858(it.next()));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static char m5858(CharSequence charSequence) {
        if (charSequence.length() > 1) {
            return 'L';
        }
        return charSequence.charAt(0);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static boolean m5859(InterfaceC2077 interfaceC2077) {
        return (interfaceC2077.getAccessFlags() & f6398) != 0;
    }
}
