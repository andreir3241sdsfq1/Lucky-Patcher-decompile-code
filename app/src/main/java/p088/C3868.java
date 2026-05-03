package p088;

import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: ʾˋ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3868 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static InterfaceC3866 f10583 = new C3869();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static Map<String, InterfaceC3867> f10584 = new TreeMap();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC3867 m8416(String str) {
        InterfaceC3867 interfaceC3867 = f10584.get(str);
        if (interfaceC3867 != null) {
            return interfaceC3867;
        }
        InterfaceC3867 interfaceC3867Mo8411 = f10583.mo8411(str);
        f10584.put(str, interfaceC3867Mo8411);
        return interfaceC3867Mo8411;
    }
}
