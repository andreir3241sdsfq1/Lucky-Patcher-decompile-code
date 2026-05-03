package p091;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import p088.InterfaceC3867;

/* JADX INFO: renamed from: ʾˑ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3878 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static DateFormat f10642 = new SimpleDateFormat("MM-dd-yy HH:mm");

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m8456(InterfaceC3867 interfaceC3867, C3875 c3875) {
        interfaceC3867.mo8413(String.format("%8d  %6s %8d %4d%% %s  %08x  %s", Integer.valueOf(c3875.m8436()), c3875.m8429() == 0 ? "Stored" : "Defl:N", Integer.valueOf(c3875.m8428()), Integer.valueOf(c3875.m8436() > 0 ? ((c3875.m8436() - c3875.m8428()) * 100) / c3875.m8436() : 0), f10642.format(new Date(c3875.m8437())), Integer.valueOf(c3875.m8430()), c3875.m8435()));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m8457(InterfaceC3867 interfaceC3867) {
        interfaceC3867.mo8413(" Length   Method    Size  Ratio   Date   Time   CRC-32    Name");
        interfaceC3867.mo8413("--------  ------  ------- -----   ----   ----   ------    ----");
    }
}
