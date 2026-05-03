package p002;

import p016.InterfaceC2153;
import p016.InterfaceC2158;
import p027.C2331;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1866 implements InterfaceC2153 {
    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC2153) {
            return getValue().equals(((InterfaceC2153) obj).getValue());
        }
        return false;
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 28;
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : C2331.m6243(getValue(), ((InterfaceC2153) interfaceC2158).getValue());
    }
}
