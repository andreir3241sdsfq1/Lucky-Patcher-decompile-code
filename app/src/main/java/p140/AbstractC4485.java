package p140;

import com.google.common.collect.AbstractC1444;
import p015.InterfaceC2148;
import p021.C2208;
import p027.C2330;
import p027.C2331;

/* JADX INFO: renamed from: ﹶﹶ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4485 implements InterfaceC2148 {
    @Override // p015.InterfaceC2148
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof InterfaceC2148)) {
            return false;
        }
        InterfaceC2148 interfaceC2148 = (InterfaceC2148) obj;
        return getDefiningClass().equals(interfaceC2148.getDefiningClass()) && getName().equals(interfaceC2148.getName()) && getReturnType().equals(interfaceC2148.getReturnType()) && C2330.m6241(getParameterTypes(), interfaceC2148.getParameterTypes());
    }

    @Override // p015.InterfaceC2148
    public int hashCode() {
        return (((((getDefiningClass().hashCode() * 31) + getName().hashCode()) * 31) + getReturnType().hashCode()) * 31) + getParameterTypes().hashCode();
    }

    public String toString() {
        return C2208.m5877(this);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʽ, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2148 interfaceC2148) {
        int iCompareTo = getDefiningClass().compareTo(interfaceC2148.getDefiningClass());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = getName().compareTo(interfaceC2148.getName());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        int iCompareTo3 = getReturnType().compareTo(interfaceC2148.getReturnType());
        return iCompareTo3 != 0 ? iCompareTo3 : C2331.m6242(AbstractC1444.m5198(), getParameterTypes(), interfaceC2148.getParameterTypes());
    }
}
