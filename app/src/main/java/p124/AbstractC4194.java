package p124;

import java.util.Comparator;
import p011.InterfaceC2075;
import p015.InterfaceC2151;
import p077.C2932;
import p083.C3000;
import p140.AbstractC4487;

/* JADX INFO: renamed from: ٴٴ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4194 implements InterfaceC2075 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final Comparator<InterfaceC2075> f11466 = new C4196();

    /* JADX INFO: renamed from: ٴٴ.ʽ$ʻ, reason: contains not printable characters */
    class C4195 extends AbstractC4487 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f11467;

        C4195(String str) {
            this.f11467 = str;
        }

        @Override // p015.InterfaceC2151, p011.InterfaceC2074
        public String getType() {
            return this.f11467;
        }
    }

    /* JADX INFO: renamed from: ٴٴ.ʽ$ʼ, reason: contains not printable characters */
    class C4196 implements Comparator<InterfaceC2075> {
        C4196() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(InterfaceC2075 interfaceC2075, InterfaceC2075 interfaceC20752) {
            String exceptionType = interfaceC2075.getExceptionType();
            if (exceptionType == null) {
                return interfaceC20752.getExceptionType() != null ? 1 : 0;
            }
            if (interfaceC20752.getExceptionType() == null) {
                return -1;
            }
            return exceptionType.compareTo(interfaceC20752.getExceptionType());
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC2075)) {
            return false;
        }
        InterfaceC2075 interfaceC2075 = (InterfaceC2075) obj;
        return C2932.m7877(getExceptionType(), interfaceC2075.getExceptionType()) && getHandlerCodeAddress() == interfaceC2075.getHandlerCodeAddress();
    }

    @Override // p011.InterfaceC2075
    public InterfaceC2151 getExceptionTypeReference() {
        String exceptionType = getExceptionType();
        if (exceptionType == null) {
            return null;
        }
        return new C4195(exceptionType);
    }

    public int hashCode() {
        String exceptionType = getExceptionType();
        return ((exceptionType == null ? 0 : exceptionType.hashCode()) * 31) + getHandlerCodeAddress();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2075 interfaceC2075) {
        String exceptionType = getExceptionType();
        if (exceptionType == null) {
            if (interfaceC2075.getExceptionType() != null) {
                return 1;
            }
        } else {
            if (interfaceC2075.getExceptionType() == null) {
                return -1;
            }
            int iCompareTo = exceptionType.compareTo(interfaceC2075.getExceptionType());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return C3000.m8001(getHandlerCodeAddress(), interfaceC2075.getHandlerCodeAddress());
    }
}
