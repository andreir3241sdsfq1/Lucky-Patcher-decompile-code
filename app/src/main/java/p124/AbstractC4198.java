package p124;

import p011.InterfaceC2075;
import p011.InterfaceC2080;

/* JADX INFO: renamed from: ٴٴ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4198<EH extends InterfaceC2075> implements InterfaceC2080<EH> {
    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2080)) {
            return false;
        }
        InterfaceC2080 interfaceC2080 = (InterfaceC2080) obj;
        return getStartCodeAddress() == interfaceC2080.getStartCodeAddress() && getCodeUnitCount() == interfaceC2080.getCodeUnitCount() && getExceptionHandlers().equals(interfaceC2080.getExceptionHandlers());
    }
}
