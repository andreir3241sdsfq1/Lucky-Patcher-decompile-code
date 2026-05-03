package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2162;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1874 implements InterfaceC2162 {
    public boolean equals(Object obj) {
        return (obj instanceof InterfaceC2162) && getValue() == ((InterfaceC2162) obj).getValue();
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 4;
    }

    public int hashCode() {
        return getValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : C3000.m8001(getValue(), ((InterfaceC2162) interfaceC2158).getValue());
    }
}
