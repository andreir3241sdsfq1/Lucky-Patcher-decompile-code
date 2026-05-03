package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2166;
import p083.C3000;
import p083.C3002;

/* JADX INFO: renamed from: ʻʼ.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1878 implements InterfaceC2166 {
    public boolean equals(Object obj) {
        return (obj instanceof InterfaceC2166) && getValue() == ((InterfaceC2166) obj).getValue();
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 2;
    }

    public int hashCode() {
        return getValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : C3002.m8004(getValue(), ((InterfaceC2166) interfaceC2158).getValue());
    }
}
