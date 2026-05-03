package p119;

import android.view.View;

/* JADX INFO: renamed from: י.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4147 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String m9181(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }
}
