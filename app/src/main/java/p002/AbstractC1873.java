package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2161;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1873 implements InterfaceC2161 {
    public boolean equals(Object obj) {
        return obj != null && (obj instanceof InterfaceC2161) && Float.floatToRawIntBits(getValue()) == Float.floatToRawIntBits(((InterfaceC2161) obj).getValue());
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 16;
    }

    public int hashCode() {
        return Float.floatToRawIntBits(getValue());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        return iM8001 != 0 ? iM8001 : Float.compare(getValue(), ((InterfaceC2161) interfaceC2158).getValue());
    }
}
