package p002;

import p016.InterfaceC2152;
import p016.InterfaceC2158;
import p027.C2331;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1865 implements InterfaceC2152 {
    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2152)) {
            return false;
        }
        InterfaceC2152 interfaceC2152 = (InterfaceC2152) obj;
        return getType().equals(interfaceC2152.getType()) && getElements().equals(interfaceC2152.getElements());
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 29;
    }

    public int hashCode() {
        return (getType().hashCode() * 31) + getElements().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        int iM8001 = C3000.m8001(getValueType(), interfaceC2158.getValueType());
        if (iM8001 != 0) {
            return iM8001;
        }
        InterfaceC2152 interfaceC2152 = (InterfaceC2152) interfaceC2158;
        int iCompareTo = getType().compareTo(interfaceC2152.getType());
        return iCompareTo != 0 ? iCompareTo : C2331.m6244(getElements(), interfaceC2152.getElements());
    }
}
