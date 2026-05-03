package p002;

import p016.InterfaceC2156;
import p016.InterfaceC2158;
import p083.C2999;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1869 implements InterfaceC2156 {
    public boolean equals(Object obj) {
        return (obj instanceof InterfaceC2156) && getValue() == ((InterfaceC2156) obj).getValue();
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 3;
    }

    public int hashCode() {
        return getValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : C2999.m8000(getValue(), ((InterfaceC2156) interfaceC2158).getValue());
    }
}
