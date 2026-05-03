package sun.security.x509;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Arrays;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import sun.misc.HexDumpEncoder;
import sun.security.util.BitArray;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
public class IPAddressName implements GeneralNameInterface {
    private static final int MASKSIZE = 16;
    private byte[] address;
    private boolean isIPv4;
    private String name;

    public IPAddressName(DerValue derValue) throws IOException {
        this(derValue.getOctetString());
    }

    private void parseIPv4(String str) throws IOException {
        int iIndexOf = str.indexOf(47);
        if (iIndexOf == -1) {
            this.address = InetAddress.getByName(str).getAddress();
            return;
        }
        this.address = new byte[8];
        byte[] address = InetAddress.getByName(str.substring(iIndexOf + 1)).getAddress();
        System.arraycopy(InetAddress.getByName(str.substring(0, iIndexOf)).getAddress(), 0, this.address, 0, 4);
        System.arraycopy(address, 0, this.address, 4, 4);
    }

    private void parseIPv6(String str) throws IOException {
        int iIndexOf = str.indexOf(47);
        if (iIndexOf == -1) {
            this.address = InetAddress.getByName(str).getAddress();
            return;
        }
        this.address = new byte[32];
        System.arraycopy(InetAddress.getByName(str.substring(0, iIndexOf)).getAddress(), 0, this.address, 0, 16);
        int i = Integer.parseInt(str.substring(iIndexOf + 1));
        if (i > 128) {
            throw new IOException("IPv6Address prefix is longer than 128");
        }
        BitArray bitArray = new BitArray(Opcode.VOLATILE_FIELD_ACCESSOR);
        for (int i2 = 0; i2 < i; i2++) {
            bitArray.set(i2, true);
        }
        byte[] byteArray = bitArray.toByteArray();
        for (int i3 = 0; i3 < 16; i3++) {
            this.address[i3 + 16] = byteArray[i3];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x008c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090 A[RETURN, SYNTHETIC] */
    @Override // sun.security.x509.GeneralNameInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int constrains(sun.security.x509.GeneralNameInterface r17) throws java.lang.UnsupportedOperationException {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.x509.IPAddressName.constrains(sun.security.x509.GeneralNameInterface):int");
    }

    @Override // sun.security.x509.GeneralNameInterface
    public void encode(DerOutputStream derOutputStream) throws IOException {
        derOutputStream.putOctetString(this.address);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPAddressName)) {
            return false;
        }
        byte[] bytes = ((IPAddressName) obj).getBytes();
        int length = bytes.length;
        byte[] bArr = this.address;
        if (length != bArr.length) {
            return false;
        }
        if (bArr.length != 8 && bArr.length != 32) {
            return Arrays.equals(bytes, bArr);
        }
        int length2 = bArr.length / 2;
        byte[] bArr2 = new byte[length2];
        byte[] bArr3 = new byte[length2];
        for (int i = 0; i < length2; i++) {
            byte[] bArr4 = this.address;
            int i2 = i + length2;
            bArr2[i] = (byte) (bArr4[i2] & bArr4[i]);
            byte b = (byte) (bytes[i] & bytes[i2]);
            bArr3[i] = b;
            if (bArr2[i] != b) {
                return false;
            }
        }
        while (true) {
            byte[] bArr5 = this.address;
            if (length2 >= bArr5.length) {
                return true;
            }
            if (bArr5[length2] != bytes[length2]) {
                return false;
            }
            length2++;
        }
    }

    public byte[] getBytes() {
        return (byte[]) this.address.clone();
    }

    public String getName() throws IOException {
        String str = this.name;
        if (str != null) {
            return str;
        }
        int i = 0;
        if (this.isIPv4) {
            byte[] bArr = new byte[4];
            System.arraycopy(this.address, 0, bArr, 0, 4);
            this.name = InetAddress.getByAddress(bArr).getHostAddress();
            byte[] bArr2 = this.address;
            if (bArr2.length == 8) {
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr2, 4, bArr3, 0, 4);
                this.name += InternalZipConstants.ZIP_FILE_SEPARATOR + InetAddress.getByAddress(bArr3).getHostAddress();
            }
        } else {
            byte[] bArr4 = new byte[16];
            System.arraycopy(this.address, 0, bArr4, 0, 16);
            this.name = InetAddress.getByAddress(bArr4).getHostAddress();
            if (this.address.length == 32) {
                byte[] bArr5 = new byte[16];
                for (int i2 = 16; i2 < 32; i2++) {
                    bArr5[i2 - 16] = this.address[i2];
                }
                BitArray bitArray = new BitArray(Opcode.VOLATILE_FIELD_ACCESSOR, bArr5);
                while (i < 128 && bitArray.get(i)) {
                    i++;
                }
                this.name += InternalZipConstants.ZIP_FILE_SEPARATOR + i;
                while (i < 128) {
                    if (bitArray.get(i)) {
                        throw new IOException("Invalid IPv6 subdomain - set bit " + i + " not contiguous");
                    }
                    i++;
                }
            }
        }
        return this.name;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 7;
    }

    public int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.address;
            if (i >= bArr.length) {
                return i2;
            }
            i2 += bArr[i] * i;
            i++;
        }
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("subtreeDepth() not defined for IPAddressName");
    }

    public String toString() {
        try {
            return "IPAddress: " + getName();
        } catch (IOException unused) {
            return "IPAddress: " + new HexDumpEncoder().encodeBuffer(this.address);
        }
    }

    public IPAddressName(byte[] bArr) throws IOException {
        if (bArr.length == 4 || bArr.length == 8) {
            this.isIPv4 = true;
        } else {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IOException("Invalid IPAddressName");
            }
            this.isIPv4 = false;
        }
        this.address = bArr;
    }

    public IPAddressName(String str) throws IOException {
        if (str != null && str.length() != 0) {
            if (str.charAt(str.length() - 1) != '/') {
                if (str.indexOf(58) >= 0) {
                    parseIPv6(str);
                    this.isIPv4 = false;
                    return;
                } else if (str.indexOf(46) >= 0) {
                    parseIPv4(str);
                    this.isIPv4 = true;
                    return;
                } else {
                    throw new IOException("Invalid IPAddress: " + str);
                }
            }
            throw new IOException("Invalid IPAddress: " + str);
        }
        throw new IOException("IPAddress cannot be null or empty");
    }
}
