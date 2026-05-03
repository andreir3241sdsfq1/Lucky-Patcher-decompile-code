package p130;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: ᵎᵎ.ʻʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4258 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public View f11705;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final Map<String, Object> f11704 = new HashMap();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final ArrayList<AbstractC4328> f11706 = new ArrayList<>();

    @Deprecated
    public C4258() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4258)) {
            return false;
        }
        C4258 c4258 = (C4258) obj;
        return this.f11705 == c4258.f11705 && this.f11704.equals(c4258.f11704);
    }

    public int hashCode() {
        return (this.f11705.hashCode() * 31) + this.f11704.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f11705 + "\n") + "    values:";
        for (String str2 : this.f11704.keySet()) {
            str = str + "    " + str2 + ": " + this.f11704.get(str2) + "\n";
        }
        return str;
    }

    public C4258(View view) {
        this.f11705 = view;
    }
}
