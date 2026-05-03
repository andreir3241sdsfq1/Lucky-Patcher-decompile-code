package p124;

import java.util.Comparator;
import p011.InterfaceC2072;
import p027.C2331;
import p083.C3000;

/* JADX INFO: renamed from: ٴٴ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4190 implements InterfaceC2072 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final Comparator<? super InterfaceC2072> f11464 = new C4191();

    /* JADX INFO: renamed from: ٴٴ.ʻ$ʻ, reason: contains not printable characters */
    class C4191 implements Comparator<InterfaceC2072> {
        C4191() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(InterfaceC2072 interfaceC2072, InterfaceC2072 interfaceC20722) {
            return interfaceC2072.getType().compareTo(interfaceC20722.getType());
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2072)) {
            return false;
        }
        InterfaceC2072 interfaceC2072 = (InterfaceC2072) obj;
        return getVisibility() == interfaceC2072.getVisibility() && getType().equals(interfaceC2072.getType()) && getElements().equals(interfaceC2072.getElements());
    }

    public int hashCode() {
        return (((getVisibility() * 31) + getType().hashCode()) * 31) + getElements().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2072 interfaceC2072) {
        int iM8001 = C3000.m8001(getVisibility(), interfaceC2072.getVisibility());
        if (iM8001 != 0) {
            return iM8001;
        }
        int iCompareTo = getType().compareTo(interfaceC2072.getType());
        return iCompareTo != 0 ? iCompareTo : C2331.m6244(getElements(), interfaceC2072.getElements());
    }
}
