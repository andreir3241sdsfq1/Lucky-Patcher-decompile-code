package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2167;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1879 implements InterfaceC2167 {
    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC2167) {
            return getValue().equals(((InterfaceC2167) obj).getValue());
        }
        return false;
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 23;
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : getValue().compareTo(((InterfaceC2167) interfaceC2158).getValue());
    }
}
