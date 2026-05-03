package p123;

import p121.C4155;
import p123.C4179;

/* JADX INFO: renamed from: ٴ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4187 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static boolean[] f11449 = new boolean[3];

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m9432(C4182 c4182, C4155 c4155, C4179 c4179) {
        c4179.f11378 = -1;
        c4179.f11380 = -1;
        C4179.EnumC4181 enumC4181 = c4182.f11377[0];
        C4179.EnumC4181 enumC41812 = C4179.EnumC4181.WRAP_CONTENT;
        if (enumC4181 != enumC41812 && c4179.f11377[0] == C4179.EnumC4181.MATCH_PARENT) {
            int i = c4179.f11395.f11322;
            int iM9372 = c4182.m9372() - c4179.f11365.f11322;
            C4176 c4176 = c4179.f11395;
            c4176.f11324 = c4155.m9254(c4176);
            C4176 c41762 = c4179.f11365;
            c41762.f11324 = c4155.m9254(c41762);
            c4155.m9245(c4179.f11395.f11324, i);
            c4155.m9245(c4179.f11365.f11324, iM9372);
            c4179.f11378 = 2;
            c4179.m9331(i, iM9372);
        }
        if (c4182.f11377[1] == enumC41812 || c4179.f11377[1] != C4179.EnumC4181.MATCH_PARENT) {
            return;
        }
        int i2 = c4179.f11338.f11322;
        int iM9386 = c4182.m9386() - c4179.f11363.f11322;
        C4176 c41763 = c4179.f11338;
        c41763.f11324 = c4155.m9254(c41763);
        C4176 c41764 = c4179.f11363;
        c41764.f11324 = c4155.m9254(c41764);
        c4155.m9245(c4179.f11338.f11324, i2);
        c4155.m9245(c4179.f11363.f11324, iM9386);
        if (c4179.f11339 > 0 || c4179.m9366() == 8) {
            C4176 c41765 = c4179.f11369;
            c41765.f11324 = c4155.m9254(c41765);
            c4155.m9245(c4179.f11369.f11324, c4179.f11339 + i2);
        }
        c4179.f11380 = 2;
        c4179.m9346(i2, iM9386);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final boolean m9433(int i, int i2) {
        return (i & i2) == i2;
    }
}
