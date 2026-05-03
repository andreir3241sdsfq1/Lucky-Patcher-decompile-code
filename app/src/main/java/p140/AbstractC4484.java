package p140;

import com.google.common.collect.AbstractC1444;
import p015.InterfaceC2147;
import p021.C2208;
import p027.C2330;
import p027.C2331;

/* JADX INFO: renamed from: ﹶﹶ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4484 implements InterfaceC2147 {
    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2147)) {
            return false;
        }
        InterfaceC2147 interfaceC2147 = (InterfaceC2147) obj;
        return getReturnType().equals(interfaceC2147.getReturnType()) && C2330.m6241(getParameterTypes(), interfaceC2147.getParameterTypes());
    }

    public int hashCode() {
        return (getReturnType().hashCode() * 31) + getParameterTypes().hashCode();
    }

    public String toString() {
        return C2208.m5879(this);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2147 interfaceC2147) {
        int iCompareTo = getReturnType().compareTo(interfaceC2147.getReturnType());
        return iCompareTo != 0 ? iCompareTo : C2331.m6242(AbstractC1444.m5198(), getParameterTypes(), interfaceC2147.getParameterTypes());
    }
}
