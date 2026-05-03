package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2163;
import p083.C3000;
import p083.C3001;

/* JADX INFO: renamed from: ʻʼ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1875 implements InterfaceC2163 {
    public boolean equals(Object obj) {
        return (obj instanceof InterfaceC2163) && getValue() == ((InterfaceC2163) obj).getValue();
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 6;
    }

    public int hashCode() {
        long value = getValue();
        return (((int) value) * 31) + ((int) (value >>> 32));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : C3001.m8003(getValue(), ((InterfaceC2163) interfaceC2158).getValue());
    }
}
