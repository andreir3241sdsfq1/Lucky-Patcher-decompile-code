package p002;

import p016.InterfaceC2157;
import p016.InterfaceC2158;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1870 implements InterfaceC2157 {
    public boolean equals(Object obj) {
        return (obj instanceof InterfaceC2157) && Double.doubleToRawLongBits(getValue()) == Double.doubleToRawLongBits(((InterfaceC2157) obj).getValue());
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 17;
    }

    public int hashCode() {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(getValue());
        return (int) (jDoubleToRawLongBits ^ (jDoubleToRawLongBits >>> 32));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : Double.compare(getValue(), ((InterfaceC2157) interfaceC2158).getValue());
    }
}
