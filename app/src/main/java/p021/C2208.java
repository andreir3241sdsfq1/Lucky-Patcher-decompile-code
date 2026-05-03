package p021;

import java.util.Iterator;
import p015.InterfaceC2146;
import p015.InterfaceC2147;
import p015.InterfaceC2148;

/* JADX INFO: renamed from: ʻᵢ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2208 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String m5875(InterfaceC2146 interfaceC2146) {
        return m5876(interfaceC2146, false);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String m5876(InterfaceC2146 interfaceC2146, boolean z) {
        StringBuilder sb = new StringBuilder();
        if (!z) {
            sb.append(interfaceC2146.getDefiningClass());
            sb.append("->");
        }
        sb.append(interfaceC2146.getName());
        sb.append(':');
        sb.append(interfaceC2146.getType());
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String m5877(InterfaceC2148 interfaceC2148) {
        return m5878(interfaceC2148, false);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String m5878(InterfaceC2148 interfaceC2148, boolean z) {
        StringBuilder sb = new StringBuilder();
        if (!z) {
            sb.append(interfaceC2148.getDefiningClass());
            sb.append("->");
        }
        sb.append(interfaceC2148.getName());
        sb.append('(');
        Iterator<? extends CharSequence> it = interfaceC2148.getParameterTypes().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        sb.append(')');
        sb.append(interfaceC2148.getReturnType());
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static String m5879(InterfaceC2147 interfaceC2147) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        Iterator<? extends CharSequence> it = interfaceC2147.getParameterTypes().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        sb.append(')');
        sb.append(interfaceC2147.getReturnType());
        return sb.toString();
    }
}
