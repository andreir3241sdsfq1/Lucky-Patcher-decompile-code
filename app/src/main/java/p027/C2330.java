package p027;

import com.google.common.collect.C1465;
import java.util.List;
import p077.C2925;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: ʼʻ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2330 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final InterfaceC2924<Object, String> f6616 = C2925.m7857();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m6241(List<? extends CharSequence> list, List<? extends CharSequence> list2) {
        InterfaceC2924<Object, String> interfaceC2924 = f6616;
        return C1465.m5263(list, interfaceC2924).equals(C1465.m5263(list2, interfaceC2924));
    }
}
