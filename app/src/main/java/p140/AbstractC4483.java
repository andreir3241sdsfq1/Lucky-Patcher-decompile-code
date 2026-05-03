package p140;

import p015.InterfaceC2146;
import p021.C2208;

/* JADX INFO: renamed from: ﹶﹶ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4483 implements InterfaceC2146 {
    @Override // p015.InterfaceC2146
    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2146)) {
            return false;
        }
        InterfaceC2146 interfaceC2146 = (InterfaceC2146) obj;
        return getDefiningClass().equals(interfaceC2146.getDefiningClass()) && getName().equals(interfaceC2146.getName()) && getType().equals(interfaceC2146.getType());
    }

    @Override // p015.InterfaceC2146
    public int hashCode() {
        return (((getDefiningClass().hashCode() * 31) + getName().hashCode()) * 31) + getType().hashCode();
    }

    public String toString() {
        return C2208.m5875(this);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ˉ, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2146 interfaceC2146) {
        int iCompareTo = getDefiningClass().compareTo(interfaceC2146.getDefiningClass());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = getName().compareTo(interfaceC2146.getName());
        return iCompareTo2 != 0 ? iCompareTo2 : getType().compareTo(interfaceC2146.getType());
    }
}
