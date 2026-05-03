package org.jf.util;

import com.google.common.collect.C1465;
import java.util.List;
import p077.C2925;
import p077.InterfaceC2924;

/* JADX INFO: loaded from: classes.dex */
public class CharSequenceUtils {
    private static final InterfaceC2924<Object, String> TO_STRING = C2925.m7857();

    public static boolean listEquals(List<? extends CharSequence> list, List<? extends CharSequence> list2) {
        InterfaceC2924<Object, String> interfaceC2924 = TO_STRING;
        return C1465.m5263(list, interfaceC2924).equals(C1465.m5263(list2, interfaceC2924));
    }

    public static int listHashCode(List<? extends CharSequence> list) {
        return C1465.m5263(list, TO_STRING).hashCode();
    }
}
