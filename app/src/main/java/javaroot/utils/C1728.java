package javaroot.utils;

import java.util.ArrayList;
import p040.C2730;

/* JADX INFO: renamed from: javaroot.utils.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1728 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public ArrayList<C1691> f5845;

    public C1728(ArrayList<C1691> arrayList) {
        this.f5845 = arrayList;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C2730 m5498(boolean z) {
        C2730 c2730 = new C2730();
        for (C1691 c1691 : this.f5845) {
            c2730.f7612.add(c1691.f4979);
            c2730.f7613.add(c1691.f4979);
            ArrayList<Boolean> arrayList = c2730.f7614;
            Boolean bool = Boolean.TRUE;
            arrayList.add(bool);
            c2730.f7615.add(c1691.f4976 + " Fixed!\n");
            c2730.f7616.add("");
            c2730.f7618.add(bool);
            c2730.f7625.add("");
            ArrayList<Boolean> arrayList2 = c2730.f7632;
            Boolean bool2 = Boolean.FALSE;
            arrayList2.add(bool2);
            c2730.f7633.add(bool2);
            c2730.f7619.add("");
            c2730.f7620.add("");
            c2730.f7622.add("");
            c2730.f7623.add("");
            c2730.f7626.add(0);
            c2730.f7624.add("");
            c2730.f7621.add("");
            c2730.f7617.add("");
            c2730.f7627.add(c1691.f4975);
            c2730.f7628.add(c1691.f4976);
            c2730.f7630.add(c1691.f4977);
            c2730.f7629.add(c1691.f4978);
            c2730.f7631.add(bool);
        }
        if (z) {
            c2730.f7612.add("6E 30 P1 P2 ?? ?? 0A ??");
            c2730.f7613.add("?? ?? ?? ?? ?? ?? 12 S0");
            ArrayList<Boolean> arrayList3 = c2730.f7614;
            Boolean bool3 = Boolean.TRUE;
            arrayList3.add(bool3);
            c2730.f7615.add("Core3 patched! reconcilePackages dex\n");
            c2730.f7616.add("");
            c2730.f7618.add(bool3);
            c2730.f7620.add("");
            c2730.f7626.add(0);
            c2730.f7624.add("");
            c2730.f7621.add("");
            c2730.f7617.add("");
            c2730.f7625.add("");
            ArrayList<Boolean> arrayList4 = c2730.f7631;
            Boolean bool4 = Boolean.FALSE;
            arrayList4.add(bool4);
            c2730.f7619.add("");
            c2730.f7632.add(bool4);
            c2730.f7622.add("Landroid/content/pm/SigningDetails;");
            c2730.f7623.add("checkCapability");
            c2730.f7627.add("");
            c2730.f7628.add("reconcilePackages");
            c2730.f7630.add("");
            c2730.f7629.add("");
            c2730.f7633.add(bool3);
            c2730.m7428();
        }
        return c2730;
    }
}
