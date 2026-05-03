package sun.security.x509;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.util.Arrays;
import sun.misc.HexDumpEncoder;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
public class KeyIdentifier {
    private byte[] octetString;

    public KeyIdentifier(byte[] bArr) {
        this.octetString = (byte[]) bArr.clone();
    }

    void encode(DerOutputStream derOutputStream) throws IOException {
        derOutputStream.putOctetString(this.octetString);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeyIdentifier) {
            return Arrays.equals(this.octetString, ((KeyIdentifier) obj).getIdentifier());
        }
        return false;
    }

    public byte[] getIdentifier() {
        return (byte[]) this.octetString.clone();
    }

    public int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.octetString;
            if (i >= bArr.length) {
                return i2;
            }
            i2 += bArr[i] * i;
            i++;
        }
    }

    public String toString() {
        return ("KeyIdentifier [\n" + new HexDumpEncoder().encodeBuffer(this.octetString)) + "]\n";
    }

    public KeyIdentifier(DerValue derValue) throws IOException {
        this.octetString = derValue.getOctetString();
    }

    public KeyIdentifier(PublicKey publicKey) throws IOException {
        DerValue derValue = new DerValue(publicKey.getEncoded());
        if (derValue.tag == 48) {
            AlgorithmId.parse(derValue.data.getDerValue());
            byte[] byteArray = derValue.data.getUnalignedBitString().toByteArray();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                messageDigest.update(byteArray);
                this.octetString = messageDigest.digest();
                return;
            } catch (NoSuchAlgorithmException unused) {
                throw new IOException("SHA1 not supported");
            }
        }
        throw new IOException("PublicKey value is not a valid X.509 public key");
    }
}
