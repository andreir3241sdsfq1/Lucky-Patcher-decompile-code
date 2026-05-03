package p017;

import p012.InterfaceC2082;
import p012.InterfaceC2083;
import p012.InterfaceC2084;
import p012.InterfaceC2085;
import p012.InterfaceC2087;
import p012.InterfaceC2088;
import p012.InterfaceC2089;
import p012.InterfaceC2090;
import p027.AbstractC2334;
import p027.C2332;

/* JADX INFO: renamed from: ʻᐧ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2169 implements InterfaceC2082 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final AbstractC2334<AbstractC2169, InterfaceC2082> f6351 = new C2170();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final int f6352;

    /* JADX INFO: renamed from: ʻᐧ.ʻ$ʻ, reason: contains not printable characters */
    class C2170 extends AbstractC2334<AbstractC2169, InterfaceC2082> {
        C2170() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p027.AbstractC2334
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo5829(InterfaceC2082 interfaceC2082) {
            return interfaceC2082 instanceof AbstractC2169;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p027.AbstractC2334
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC2169 mo5830(InterfaceC2082 interfaceC2082) {
            return AbstractC2169.m5828(interfaceC2082);
        }
    }

    public AbstractC2169(int i) {
        this.f6352 = i;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static AbstractC2169 m5828(InterfaceC2082 interfaceC2082) {
        if (interfaceC2082 instanceof AbstractC2169) {
            return (AbstractC2169) interfaceC2082;
        }
        switch (interfaceC2082.getDebugItemType()) {
            case 3:
                return C2178.m5839((InterfaceC2090) interfaceC2082);
            case 4:
            default:
                throw new C2332("Invalid debug item type: %d", Integer.valueOf(interfaceC2082.getDebugItemType()));
            case 5:
                return C2171.m5833((InterfaceC2083) interfaceC2082);
            case 6:
                return C2175.m5837((InterfaceC2088) interfaceC2082);
            case 7:
                return C2174.m5836((InterfaceC2087) interfaceC2082);
            case 8:
                return C2172.m5834((InterfaceC2084) interfaceC2082);
            case 9:
                return C2176.m5838((InterfaceC2089) interfaceC2082);
            case 10:
                return C2173.m5835((InterfaceC2085) interfaceC2082);
        }
    }

    @Override // p012.InterfaceC2082
    public int getCodeAddress() {
        return this.f6352;
    }
}
