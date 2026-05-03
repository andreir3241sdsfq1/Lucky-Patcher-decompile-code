package p040;

import java.util.ArrayList;

/* JADX INFO: renamed from: ʼי.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2703 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int f7391;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean f7392;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean f7393;

    public C2703(int i, boolean z, boolean z2) {
        this.f7391 = i;
        this.f7392 = z;
        this.f7393 = z2;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m7416(ArrayList<C2703> arrayList, int i) {
        if (arrayList != null && arrayList.size() != 0 && arrayList.size() > 0) {
            for (C2703 c2703 : arrayList) {
                int i2 = c2703.f7391;
                if (i2 != 0 || c2703.f7392 || c2703.f7393) {
                    if (i < i2 || !c2703.f7392) {
                        if (i > i2 || !c2703.f7393) {
                            if (i != i2 || c2703.f7392 || c2703.f7393) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
