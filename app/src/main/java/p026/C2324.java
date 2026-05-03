package p026;

import android.content.Context;
import android.content.Intent;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p026.AbstractC2322;
import p115.C4129;
import p131.C4362;

/* JADX INFO: renamed from: ʼ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2324 extends AbstractC2322<String[], Map<String, Boolean>> {
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static Intent m6231(String[] strArr) {
        return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
    }

    @Override // p026.AbstractC2322
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Intent mo2198(Context context, String[] strArr) {
        return m6231(strArr);
    }

    @Override // p026.AbstractC2322
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC2322.C2323<Map<String, Boolean>> mo6229(Context context, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return new AbstractC2322.C2323<>(Collections.emptyMap());
        }
        C4129 c4129 = new C4129();
        boolean z = true;
        for (String str : strArr) {
            boolean z2 = C4362.m9746(context, str) == 0;
            c4129.put(str, Boolean.valueOf(z2));
            if (!z2) {
                z = false;
            }
        }
        if (z) {
            return new AbstractC2322.C2323<>(c4129);
        }
        return null;
    }

    @Override // p026.AbstractC2322
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Map<String, Boolean> mo2199(int i, Intent intent) {
        if (i != -1) {
            return Collections.emptyMap();
        }
        if (intent == null) {
            return Collections.emptyMap();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        int length = stringArrayExtra.length;
        for (int i2 = 0; i2 < length; i2++) {
            map.put(stringArrayExtra[i2], Boolean.valueOf(intArrayExtra[i2] == 0));
        }
        return map;
    }
}
