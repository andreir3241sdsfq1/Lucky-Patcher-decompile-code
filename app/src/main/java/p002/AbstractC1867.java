package p002;

import p016.InterfaceC2154;
import p016.InterfaceC2158;
import p083.C2998;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1867 implements InterfaceC2154 {
    public boolean equals(Object obj) {
        return (obj instanceof InterfaceC2154) && getValue() == ((InterfaceC2154) obj).getValue();
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 31;
    }

    public int hashCode() {
        return getValue() ? 1 : 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : C2998.m7999(getValue(), ((InterfaceC2154) interfaceC2158).getValue());
    }
}
