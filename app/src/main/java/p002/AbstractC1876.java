package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2164;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1876 implements InterfaceC2164 {
    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC2164) {
            return getValue().equals(((InterfaceC2164) obj).getValue());
        }
        return false;
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 26;
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : getValue().mo5827(((InterfaceC2164) interfaceC2158).getValue());
    }
}
