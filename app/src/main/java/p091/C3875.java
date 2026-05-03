package p091;

import com.android.apksig.internal.zip.ZipUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import net.lingala.zip4j.util.InternalZipConstants;
import p088.C3868;
import p088.InterfaceC3867;

/* JADX INFO: renamed from: ʾˑ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3875 implements Cloneable {

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private static byte[] f10606 = new byte[4];

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private static InterfaceC3867 f10607;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C3877 f10608;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private short f10609;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private short f10610;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private short f10611;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private short f10612;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private short f10613;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private short f10614;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f10615;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f10616;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f10617;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f10618;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private byte[] f10619;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private String f10621;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private short f10622;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private short f10623;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f10624;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f10625;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private short f10620 = 0;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private long f10626 = -1;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private byte[] f10627 = null;

    public C3875(C3877 c3877) {
        this.f10608 = c3877;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m8425(C3877 c3877) throws IOException {
        boolean zMo8412 = m8426().mo8412();
        short sM8452 = c3877.m8452();
        this.f10609 = sM8452;
        if (zMo8412) {
            f10607.mo8413(String.format("Version made by: 0x%04x", Short.valueOf(sM8452)));
        }
        short sM84522 = c3877.m8452();
        this.f10610 = sM84522;
        if (zMo8412) {
            f10607.mo8413(String.format("Version required: 0x%04x", Short.valueOf(sM84522)));
        }
        short sM84523 = c3877.m8452();
        this.f10611 = sM84523;
        if (zMo8412) {
            f10607.mo8413(String.format("General purpose bits: 0x%04x", Short.valueOf(sM84523)));
        }
        if ((this.f10611 & 63473) != 0) {
            throw new IllegalStateException("Can't handle general purpose bits == " + String.format("0x%04x", Short.valueOf(this.f10611)));
        }
        short sM84524 = c3877.m8452();
        this.f10612 = sM84524;
        if (zMo8412) {
            f10607.mo8413(String.format("Compression: 0x%04x", Short.valueOf(sM84524)));
        }
        short sM84525 = c3877.m8452();
        this.f10613 = sM84525;
        if (zMo8412) {
            f10607.mo8413(String.format("Modification time: 0x%04x", Short.valueOf(sM84525)));
        }
        short sM84526 = c3877.m8452();
        this.f10614 = sM84526;
        if (zMo8412) {
            f10607.mo8413(String.format("Modification date: 0x%04x", Short.valueOf(sM84526)));
        }
        int iM8451 = c3877.m8451();
        this.f10615 = iM8451;
        if (zMo8412) {
            f10607.mo8413(String.format("CRC-32: 0x%04x", Integer.valueOf(iM8451)));
        }
        int iM84512 = c3877.m8451();
        this.f10616 = iM84512;
        if (zMo8412) {
            f10607.mo8413(String.format("Compressed size: 0x%04x", Integer.valueOf(iM84512)));
        }
        int iM84513 = c3877.m8451();
        this.f10617 = iM84513;
        if (zMo8412) {
            f10607.mo8413(String.format("Size: 0x%04x", Integer.valueOf(iM84513)));
        }
        short sM84527 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("File name length: 0x%04x", Short.valueOf(sM84527)));
        }
        short sM84528 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("Extra length: 0x%04x", Short.valueOf(sM84528)));
        }
        short sM84529 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("File comment length: 0x%04x", Short.valueOf(sM84529)));
        }
        short sM845210 = c3877.m8452();
        this.f10622 = sM845210;
        if (zMo8412) {
            f10607.mo8413(String.format("Disk number start: 0x%04x", Short.valueOf(sM845210)));
        }
        short sM845211 = c3877.m8452();
        this.f10623 = sM845211;
        if (zMo8412) {
            f10607.mo8413(String.format("Internal attributes: 0x%04x", Short.valueOf(sM845211)));
        }
        int iM84514 = c3877.m8451();
        this.f10624 = iM84514;
        if (zMo8412) {
            f10607.mo8413(String.format("External attributes: 0x%08x", Integer.valueOf(iM84514)));
        }
        int iM84515 = c3877.m8451();
        this.f10625 = iM84515;
        if (zMo8412) {
            f10607.mo8413(String.format("Local header offset: 0x%08x", Integer.valueOf(iM84515)));
        }
        this.f10618 = c3877.m8453(sM84527);
        if (zMo8412) {
            f10607.mo8413("Filename: " + this.f10618);
        }
        this.f10619 = c3877.m8450(sM84528);
        this.f10621 = c3877.m8453(sM84529);
        if (zMo8412) {
            f10607.mo8413("File comment: " + this.f10621);
        }
        this.f10611 = (short) (this.f10611 & ZipUtils.GP_FLAG_EFS);
        if (this.f10617 == 0) {
            this.f10616 = 0;
            this.f10612 = (short) 0;
            this.f10615 = 0;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static InterfaceC3867 m8426() {
        if (f10607 == null) {
            f10607 = C3868.m8416(C3875.class.getName());
        }
        return f10607;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static C3875 m8427(C3877 c3877) throws IOException {
        if (c3877.m8451() != 33639248) {
            c3877.m8455(c3877.m8449() - 4);
            return null;
        }
        C3875 c3875 = new C3875(c3877);
        c3875.m8425(c3877);
        return c3875;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m8428() {
        return this.f10616;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public short m8429() {
        return this.f10612;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m8430() {
        return this.f10615;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public byte[] m8431() throws IOException {
        byte[] bArr = this.f10627;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[this.f10617];
        InputStream inputStreamM8433 = m8433();
        int i = 0;
        while (true) {
            int i2 = this.f10617;
            if (i == i2) {
                return bArr2;
            }
            int i3 = inputStreamM8433.read(bArr2, i, i2 - i);
            if (i3 < 0) {
                throw new IllegalStateException(String.format("Read failed, expecting %d bytes, got %d instead", Integer.valueOf(this.f10617), Integer.valueOf(i)));
            }
            i += i3;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public long m8432() {
        return this.f10626;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public InputStream m8433() throws IOException {
        return m8434(null);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public InputStream m8434(OutputStream outputStream) throws IOException {
        C3876 c3876 = new C3876(this);
        if (outputStream != null) {
            c3876.m8442(outputStream);
        }
        if (this.f10612 == 0) {
            return c3876;
        }
        c3876.m8443(true);
        return new InflaterInputStream(c3876, new Inflater(true));
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public String m8435() {
        return this.f10618;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public int m8436() {
        return this.f10617;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public long m8437() {
        short s = this.f10614;
        int i = ((s >> 9) & 127) + 80;
        int i2 = ((s >> 5) & 15) - 1;
        int i3 = s & 31;
        short s2 = this.f10613;
        return new Date(i, i2, i3, (s2 >> 11) & 31, (s2 >> 5) & 63, (s2 << 1) & 62).getTime();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public C3877 m8438() {
        return this.f10608;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean m8439() {
        return this.f10618.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void m8440() throws IOException {
        C3877 c3877 = this.f10608;
        boolean zMo8412 = m8426().mo8412();
        c3877.m8455(this.f10625);
        if (zMo8412) {
            m8426().mo8413(String.format("FILE POSITION: 0x%08x", Long.valueOf(c3877.m8449())));
        }
        if (c3877.m8451() != 67324752) {
            throw new IllegalStateException(String.format("Local header not found at pos=0x%08x, file=%s", Long.valueOf(c3877.m8449()), this.f10618));
        }
        short sM8452 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("Version required: 0x%04x", Short.valueOf(sM8452)));
        }
        short sM84522 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("General purpose bits: 0x%04x", Short.valueOf(sM84522)));
        }
        short sM84523 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("Compression: 0x%04x", Short.valueOf(sM84523)));
        }
        short sM84524 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("Modification time: 0x%04x", Short.valueOf(sM84524)));
        }
        short sM84525 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("Modification date: 0x%04x", Short.valueOf(sM84525)));
        }
        int iM8451 = c3877.m8451();
        if (zMo8412) {
            f10607.mo8413(String.format("CRC-32: 0x%04x", Integer.valueOf(iM8451)));
        }
        int iM84512 = c3877.m8451();
        if (zMo8412) {
            f10607.mo8413(String.format("Compressed size: 0x%04x", Integer.valueOf(iM84512)));
        }
        int iM84513 = c3877.m8451();
        if (zMo8412) {
            f10607.mo8413(String.format("Size: 0x%04x", Integer.valueOf(iM84513)));
        }
        short sM84526 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("File name length: 0x%04x", Short.valueOf(sM84526)));
        }
        short sM84527 = c3877.m8452();
        if (zMo8412) {
            f10607.mo8413(String.format("Extra length: 0x%04x", Short.valueOf(sM84527)));
        }
        String strM8453 = c3877.m8453(sM84526);
        if (zMo8412) {
            f10607.mo8413("Filename: " + strM8453);
        }
        c3877.m8450(sM84527);
        long jM8449 = c3877.m8449();
        this.f10626 = jM8449;
        if (zMo8412) {
            f10607.mo8413(String.format("Data position: 0x%08x", Long.valueOf(jM8449)));
        }
    }
}
