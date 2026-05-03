package p033;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipException;
import p031.C2520;
import p031.C2530;

/* JADX INFO: renamed from: ʼˈ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2539 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Map<C2530, Class> f6872 = new HashMap();

    /* JADX INFO: renamed from: ʼˈ.ʾ$ʻ, reason: contains not printable characters */
    public static final class C2540 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final C2540 f6873 = new C2540(0);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final C2540 f6874 = new C2540(1);

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static final C2540 f6875 = new C2540(2);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final int f6876;

        private C2540(int i) {
            this.f6876 = i;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int m6792() {
            return this.f6876;
        }
    }

    static {
        m6791(C2537.class);
        m6791(C2520.class);
        m6791(C2542.class);
        m6791(C2541.class);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC2545 m6787(C2530 c2530) throws IllegalAccessException, InstantiationException {
        Class cls = f6872.get(c2530);
        if (cls != null) {
            return (InterfaceC2545) cls.newInstance();
        }
        C2544 c2544 = new C2544();
        c2544.m6794(c2530);
        return c2544;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static byte[] m6788(InterfaceC2545[] interfaceC2545Arr) {
        boolean z = interfaceC2545Arr.length > 0 && (interfaceC2545Arr[interfaceC2545Arr.length - 1] instanceof C2543);
        int length = interfaceC2545Arr.length;
        if (z) {
            length--;
        }
        int iM6757 = length * 4;
        for (InterfaceC2545 interfaceC2545 : interfaceC2545Arr) {
            iM6757 += interfaceC2545.mo6688().m6757();
        }
        byte[] bArr = new byte[iM6757];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(interfaceC2545Arr[i].mo6683().m6756(), 0, bArr, length2, 2);
            System.arraycopy(interfaceC2545Arr[i].mo6688().m6756(), 0, bArr, length2 + 2, 2);
            byte[] bArrMo6685 = interfaceC2545Arr[i].mo6685();
            System.arraycopy(bArrMo6685, 0, bArr, length2 + 4, bArrMo6685.length);
            length2 += bArrMo6685.length + 4;
        }
        if (z) {
            byte[] bArrMo66852 = interfaceC2545Arr[interfaceC2545Arr.length - 1].mo6685();
            System.arraycopy(bArrMo66852, 0, bArr, length2, bArrMo66852.length);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static byte[] m6789(InterfaceC2545[] interfaceC2545Arr) {
        boolean z = interfaceC2545Arr.length > 0 && (interfaceC2545Arr[interfaceC2545Arr.length - 1] instanceof C2543);
        int length = interfaceC2545Arr.length;
        if (z) {
            length--;
        }
        int iM6757 = length * 4;
        for (InterfaceC2545 interfaceC2545 : interfaceC2545Arr) {
            iM6757 += interfaceC2545.mo6684().m6757();
        }
        byte[] bArr = new byte[iM6757];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(interfaceC2545Arr[i].mo6683().m6756(), 0, bArr, length2, 2);
            System.arraycopy(interfaceC2545Arr[i].mo6684().m6756(), 0, bArr, length2 + 2, 2);
            byte[] bArrMo6687 = interfaceC2545Arr[i].mo6687();
            System.arraycopy(bArrMo6687, 0, bArr, length2 + 4, bArrMo6687.length);
            length2 += bArrMo6687.length + 4;
        }
        if (z) {
            byte[] bArrMo66872 = interfaceC2545Arr[interfaceC2545Arr.length - 1].mo6687();
            System.arraycopy(bArrMo66872, 0, bArr, length2, bArrMo66872.length);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static InterfaceC2545[] m6790(byte[] bArr, boolean z, C2540 c2540) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (i > bArr.length - 4) {
                break;
            }
            C2530 c2530 = new C2530(bArr, i);
            int iM6757 = new C2530(bArr, i + 2).m6757();
            int i2 = i + 4;
            if (i2 + iM6757 > bArr.length) {
                int iM6792 = c2540.m6792();
                if (iM6792 == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("bad extra field starting at ");
                    sb.append(i);
                    sb.append(".  Block length of ");
                    sb.append(iM6757);
                    sb.append(" bytes exceeds remaining data of ");
                    sb.append((bArr.length - i) - 4);
                    sb.append(" bytes.");
                    throw new ZipException(sb.toString());
                }
                if (iM6792 != 1) {
                    if (iM6792 != 2) {
                        throw new ZipException("unknown UnparseableExtraField key: " + c2540.m6792());
                    }
                    C2543 c2543 = new C2543();
                    if (z) {
                        c2543.mo6686(bArr, i, bArr.length - i);
                    } else {
                        c2543.mo6786(bArr, i, bArr.length - i);
                    }
                    arrayList.add(c2543);
                }
            } else {
                try {
                    InterfaceC2545 interfaceC2545M6787 = m6787(c2530);
                    if (z || !(interfaceC2545M6787 instanceof InterfaceC2538)) {
                        interfaceC2545M6787.mo6686(bArr, i2, iM6757);
                    } else {
                        ((InterfaceC2538) interfaceC2545M6787).mo6786(bArr, i2, iM6757);
                    }
                    arrayList.add(interfaceC2545M6787);
                    i += iM6757 + 4;
                } catch (IllegalAccessException e) {
                    throw new ZipException(e.getMessage());
                } catch (InstantiationException e2) {
                    throw new ZipException(e2.getMessage());
                }
            }
        }
        return (InterfaceC2545[]) arrayList.toArray(new InterfaceC2545[arrayList.size()]);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m6791(Class cls) {
        try {
            f6872.put(((InterfaceC2545) cls.newInstance()).mo6683(), cls);
        } catch (ClassCastException unused) {
            throw new RuntimeException(cls + " doesn't implement ZipExtraField");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException(cls + "'s no-arg constructor is not public");
        } catch (InstantiationException unused3) {
            throw new RuntimeException(cls + " is not a concrete class");
        }
    }
}
