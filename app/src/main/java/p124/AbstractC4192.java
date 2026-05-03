package p124;

import java.util.Comparator;
import p011.InterfaceC2073;

/* JADX INFO: renamed from: ٴٴ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4192 implements InterfaceC2073 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final Comparator<InterfaceC2073> f11465 = new C4193();

    /* JADX INFO: renamed from: ٴٴ.ʼ$ʻ, reason: contains not printable characters */
    class C4193 implements Comparator<InterfaceC2073> {
        C4193() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(InterfaceC2073 interfaceC2073, InterfaceC2073 interfaceC20732) {
            return interfaceC2073.getName().compareTo(interfaceC20732.getName());
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof InterfaceC2073)) {
            return false;
        }
        InterfaceC2073 interfaceC2073 = (InterfaceC2073) obj;
        return getName().equals(interfaceC2073.getName()) && getValue().equals(interfaceC2073.getValue());
    }

    public int hashCode() {
        return (getName().hashCode() * 31) + getValue().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2073 interfaceC2073) {
        int iCompareTo = getName().compareTo(interfaceC2073.getName());
        return iCompareTo != 0 ? iCompareTo : getValue().compareTo(interfaceC2073.getValue());
    }
}
