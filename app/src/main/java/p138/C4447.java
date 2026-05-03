package p138;

import com.google.common.collect.C1398;
import java.util.HashMap;

/* JADX INFO: renamed from: ﹳﹳ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4447 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final HashMap<String, Integer> f12336;

    static {
        HashMap<String, Integer> mapM5084 = C1398.m5084();
        f12336 = mapM5084;
        mapM5084.put("generic-error", 1);
        mapM5084.put("no-such-class", 2);
        mapM5084.put("no-such-field", 3);
        mapM5084.put("no-such-method", 4);
        mapM5084.put("illegal-class-access", 5);
        mapM5084.put("illegal-field-access", 6);
        mapM5084.put("illegal-method-access", 7);
        mapM5084.put("class-change-error", 8);
        mapM5084.put("instantiation-error", 9);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m9985(int i) {
        return i > 0 && i < 10;
    }
}
