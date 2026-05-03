package p031;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import net.lingala.zip4j.util.InternalZipConstants;
import p033.C2539;
import p033.C2543;
import p033.InterfaceC2538;
import p033.InterfaceC2545;

/* JADX INFO: renamed from: ʼʿ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2521 extends ZipEntry implements Cloneable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6767;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f6768;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private long f6769;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private LinkedHashMap<C2530, InterfaceC2545> f6770;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C2543 f6771;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private String f6772;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private String f6773;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private String f6774;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f6775;

    public C2521(String str) {
        super(str);
        this.f6767 = 0;
        this.f6768 = 0;
        this.f6769 = 0L;
        this.f6770 = null;
        this.f6771 = null;
        this.f6772 = null;
        this.f6773 = null;
        this.f6774 = null;
        this.f6775 = 0;
        m6704(str);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m6689(InterfaceC2545[] interfaceC2545Arr, boolean z) throws ZipException {
        if (this.f6770 == null) {
            m6702(interfaceC2545Arr);
            return;
        }
        for (InterfaceC2545 interfaceC2545 : interfaceC2545Arr) {
            InterfaceC2545 interfaceC2545M6694 = interfaceC2545 instanceof C2543 ? this.f6771 : m6694(interfaceC2545.mo6683());
            if (interfaceC2545M6694 == null) {
                m6691(interfaceC2545);
            } else if (z || !(interfaceC2545M6694 instanceof InterfaceC2538)) {
                byte[] bArrMo6687 = interfaceC2545.mo6687();
                interfaceC2545M6694.mo6686(bArrMo6687, 0, bArrMo6687.length);
            } else {
                byte[] bArrMo6685 = interfaceC2545.mo6685();
                ((InterfaceC2538) interfaceC2545M6694).mo6786(bArrMo6685, 0, bArrMo6685.length);
            }
        }
        m6701();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m6690() {
        String str = this.f6772;
        if (str == null || str.length() == 0) {
            return;
        }
        if (this.f6772.charAt(r0.length() - 1) != '/') {
            int iLastIndexOf = this.f6772.lastIndexOf(47);
            if (iLastIndexOf == -1) {
                this.f6774 = this.f6772;
                this.f6773 = null;
                return;
            } else {
                int i = iLastIndexOf + 1;
                this.f6774 = this.f6772.substring(i);
                this.f6773 = this.f6772.substring(0, i);
                return;
            }
        }
        int iLastIndexOf2 = this.f6772.lastIndexOf(47, r0.length() - 2);
        if (iLastIndexOf2 == -1) {
            this.f6774 = this.f6772.substring(0, r0.length() - 1);
            this.f6773 = null;
        } else {
            int i2 = iLastIndexOf2 + 1;
            this.f6774 = this.f6772.substring(i2, r1.length() - 1);
            this.f6773 = this.f6772.substring(0, i2);
        }
    }

    @Override // java.util.zip.ZipEntry
    public Object clone() {
        C2521 c2521 = (C2521) super.clone();
        c2521.m6703(m6696());
        c2521.m6700(m6693());
        c2521.m6702(m6695(true));
        return c2521;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // java.util.zip.ZipEntry
    public String getName() {
        String str = this.f6772;
        return str == null ? super.getName() : str;
    }

    @Override // java.util.zip.ZipEntry
    public int hashCode() {
        int i = this.f6775;
        if (i != 0) {
            return i;
        }
        int iHashCode = getName().hashCode();
        this.f6775 = iHashCode;
        return iHashCode;
    }

    @Override // java.util.zip.ZipEntry
    public boolean isDirectory() {
        return getName().endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR);
    }

    @Override // java.util.zip.ZipEntry
    public void setExtra(byte[] bArr) throws RuntimeException {
        try {
            m6689(C2539.m6790(bArr, true, C2539.C2540.f6875), true);
        } catch (Exception e) {
            throw new RuntimeException("Error parsing extra fields for entry: " + getName() + " - " + e.getMessage(), e);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m6691(InterfaceC2545 interfaceC2545) {
        if (interfaceC2545 instanceof C2543) {
            this.f6771 = (C2543) interfaceC2545;
        } else {
            if (this.f6770 == null) {
                this.f6770 = new LinkedHashMap<>();
            }
            this.f6770.put(interfaceC2545.mo6683(), interfaceC2545);
        }
        m6701();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public byte[] m6692() {
        return C2539.m6788(m6695(true));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public long m6693() {
        return this.f6769;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public InterfaceC2545 m6694(C2530 c2530) {
        LinkedHashMap<C2530, InterfaceC2545> linkedHashMap = this.f6770;
        if (linkedHashMap != null) {
            return linkedHashMap.get(c2530);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public InterfaceC2545[] m6695(boolean z) {
        C2543 c2543;
        C2543 c25432;
        if (this.f6770 == null) {
            return (!z || (c25432 = this.f6771) == null) ? new InterfaceC2545[0] : new InterfaceC2545[]{c25432};
        }
        ArrayList arrayList = new ArrayList(this.f6770.values());
        if (z && (c2543 = this.f6771) != null) {
            arrayList.add(c2543);
        }
        return (InterfaceC2545[]) arrayList.toArray(new InterfaceC2545[0]);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m6696() {
        return this.f6767;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public byte[] m6697() {
        byte[] extra = getExtra();
        return extra != null ? extra : new byte[0];
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m6698() {
        return this.f6768;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m6699(byte[] bArr) {
        try {
            m6689(C2539.m6790(bArr, false, C2539.C2540.f6875), false);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m6700(long j) {
        this.f6769 = j;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected void m6701() {
        super.setExtra(C2539.m6789(m6695(true)));
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m6702(InterfaceC2545[] interfaceC2545Arr) {
        this.f6770 = new LinkedHashMap<>();
        for (InterfaceC2545 interfaceC2545 : interfaceC2545Arr) {
            if (interfaceC2545 instanceof C2543) {
                this.f6771 = (C2543) interfaceC2545;
            } else {
                this.f6770.put(interfaceC2545.mo6683(), interfaceC2545);
            }
        }
        m6701();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m6703(int i) {
        this.f6767 = i;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m6704(String str) {
        if (str != null && m6698() == 0 && !str.contains(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            str = str.replace('\\', '/');
        }
        this.f6772 = str;
        m6690();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    protected void m6705(int i) {
        this.f6768 = i;
    }

    protected C2521() {
        super("");
        this.f6767 = 0;
        this.f6768 = 0;
        this.f6769 = 0L;
        this.f6770 = null;
        this.f6771 = null;
        this.f6772 = null;
        this.f6773 = null;
        this.f6774 = null;
        this.f6775 = 0;
    }
}
