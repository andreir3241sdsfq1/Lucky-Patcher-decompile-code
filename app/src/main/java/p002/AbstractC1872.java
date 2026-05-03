package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2160;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1872 implements InterfaceC2160 {
    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC2160) {
            return getValue().equals(((InterfaceC2160) obj).getValue());
        }
        return false;
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 25;
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : getValue().compareTo(((InterfaceC2160) interfaceC2158).getValue());
    }
}
