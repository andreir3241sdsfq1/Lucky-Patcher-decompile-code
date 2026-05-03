package p011;

import java.util.List;
import p012.InterfaceC2082;
import p013.InterfaceC2096;

/* JADX INFO: renamed from: ʻˎ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2078 {
    Iterable<? extends InterfaceC2082> getDebugItems();

    Iterable<? extends InterfaceC2096> getInstructions();

    int getRegisterCount();

    List<? extends InterfaceC2080<? extends InterfaceC2075>> getTryBlocks();
}
