package sun.security.x509;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.security.Certificate;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.util.Date;
import sun.security.util.Debug;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class X509Cert implements Certificate, Serializable {
    static final long serialVersionUID = -52595524744692374L;
    protected transient AlgorithmId algid;
    private transient X500Name issuer;
    private transient AlgorithmId issuerSigAlg;
    private transient Date notafter;
    private transient Date notbefore;
    private transient boolean parsed = false;
    private transient PublicKey pubkey;
    private transient byte[] rawCert;
    private transient BigInteger serialnum;
    private transient byte[] signature;
    private transient byte[] signedCert;
    private transient X500Name subject;
    private transient int version;

    public X509Cert() {
    }

    private byte[] DERencode() throws IOException {
        DerOutputStream derOutputStream = new DerOutputStream();
        encode(derOutputStream);
        return derOutputStream.toByteArray();
    }

    private void parse(DerValue derValue) throws IOException {
        if (this.parsed) {
            throw new IOException("Certificate already parsed");
        }
        DerValue[] derValueArr = {derValue.data.getDerValue(), derValue.data.getDerValue(), derValue.data.getDerValue()};
        if (derValue.data.available() != 0) {
            throw new CertParseError("signed overrun, bytes = " + derValue.data.available());
        }
        DerValue derValue2 = derValueArr[0];
        if (derValue2.tag != 48) {
            throw new CertParseError("signed fields invalid");
        }
        this.rawCert = derValue2.toByteArray();
        this.issuerSigAlg = AlgorithmId.parse(derValueArr[1]);
        this.signature = derValueArr[2].getBitString();
        if (derValueArr[1].data.available() != 0) {
            throw new CertParseError("algid field overrun");
        }
        if (derValueArr[2].data.available() != 0) {
            throw new CertParseError("signed fields overrun");
        }
        DerInputStream derInputStream = derValueArr[0].data;
        this.version = 0;
        DerValue derValue3 = derInputStream.getDerValue();
        if (derValue3.isConstructed() && derValue3.isContextSpecific()) {
            this.version = derValue3.data.getInteger();
            if (derValue3.data.available() != 0) {
                throw new IOException("X.509 version, bad format");
            }
            derValue3 = derInputStream.getDerValue();
        }
        this.serialnum = derValue3.getBigInteger();
        AlgorithmId algorithmId = AlgorithmId.parse(derInputStream.getDerValue());
        if (!algorithmId.equals(this.issuerSigAlg)) {
            throw new CertParseError("CA Algorithm mismatch!");
        }
        this.algid = algorithmId;
        this.issuer = new X500Name(derInputStream);
        DerValue derValue4 = derInputStream.getDerValue();
        if (derValue4.tag != 48) {
            throw new CertParseError("corrupt validity field");
        }
        this.notbefore = derValue4.data.getUTCTime();
        this.notafter = derValue4.data.getUTCTime();
        if (derValue4.data.available() != 0) {
            throw new CertParseError("excess validity data");
        }
        this.subject = new X500Name(derInputStream);
        this.pubkey = X509Key.parse(derInputStream.getDerValue());
        derInputStream.available();
        this.parsed = true;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        decode(objectInputStream);
    }

    private byte[] sign(X500Signer x500Signer, byte[] bArr) throws SignatureException, IOException {
        DerOutputStream derOutputStream = new DerOutputStream();
        DerOutputStream derOutputStream2 = new DerOutputStream();
        derOutputStream2.write(bArr);
        x500Signer.getAlgorithmId().encode(derOutputStream2);
        x500Signer.update(bArr, 0, bArr.length);
        byte[] bArrSign = x500Signer.sign();
        this.signature = bArrSign;
        derOutputStream2.putBitString(bArrSign);
        derOutputStream.write((byte) 48, derOutputStream2);
        return derOutputStream.toByteArray();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        encode(objectOutputStream);
    }

    @Override // java.security.Certificate
    public void decode(InputStream inputStream) throws IOException {
        DerValue derValue = new DerValue(inputStream);
        parse(derValue);
        this.signedCert = derValue.toByteArray();
    }

    @Override // java.security.Certificate
    public void encode(OutputStream outputStream) throws IOException {
        outputStream.write(getSignedCert());
    }

    public byte[] encodeAndSign(BigInteger bigInteger, X500Signer x500Signer) throws SignatureException, IOException {
        this.rawCert = null;
        this.version = 0;
        this.serialnum = bigInteger;
        this.issuer = x500Signer.getSigner();
        this.issuerSigAlg = x500Signer.getAlgorithmId();
        if (this.subject == null || this.pubkey == null || this.notbefore == null || this.notafter == null) {
            throw new IOException("not enough cert parameters");
        }
        byte[] bArrDERencode = DERencode();
        this.rawCert = bArrDERencode;
        byte[] bArrSign = sign(x500Signer, bArrDERencode);
        this.signedCert = bArrSign;
        return bArrSign;
    }

    public boolean equals(Object obj) {
        if (obj instanceof X509Cert) {
            return equals((X509Cert) obj);
        }
        return false;
    }

    @Override // java.security.Certificate
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.Certificate
    public Principal getGuarantor() {
        return getIssuerName();
    }

    public AlgorithmId getIssuerAlgorithmId() {
        return this.issuerSigAlg;
    }

    public X500Name getIssuerName() {
        return this.issuer;
    }

    public Date getNotAfter() {
        return new Date(this.notafter.getTime());
    }

    public Date getNotBefore() {
        return new Date(this.notbefore.getTime());
    }

    @Override // java.security.Certificate
    public Principal getPrincipal() {
        return getSubjectName();
    }

    @Override // java.security.Certificate
    public PublicKey getPublicKey() {
        return this.pubkey;
    }

    public BigInteger getSerialNumber() {
        return this.serialnum;
    }

    public byte[] getSignedCert() {
        return (byte[]) this.signedCert.clone();
    }

    public X500Signer getSigner(AlgorithmId algorithmId, PrivateKey privateKey) throws NoSuchAlgorithmException, InvalidKeyException {
        if (!(privateKey instanceof Key)) {
            throw new InvalidKeyException("private key not a key!");
        }
        String algorithm = privateKey.getAlgorithm();
        Signature signature = Signature.getInstance(algorithmId.getName());
        if (this.pubkey.getAlgorithm().equals(algorithm)) {
            signature.initSign(privateKey);
            return new X500Signer(signature, this.subject);
        }
        throw new InvalidKeyException("Private key algorithm " + algorithm + " incompatible with certificate " + this.pubkey.getAlgorithm());
    }

    public X500Name getSubjectName() {
        return this.subject;
    }

    public Signature getVerifier(String str) throws NoSuchAlgorithmException, InvalidKeyException {
        Signature signature = Signature.getInstance(str);
        signature.initVerify(this.pubkey);
        return signature;
    }

    public int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.signedCert;
            if (i >= bArr.length) {
                return i2;
            }
            i2 += bArr[i] * i;
            i++;
        }
    }

    public String toString() {
        if (this.subject == null || this.pubkey == null || this.notbefore == null || this.notafter == null || this.issuer == null || this.issuerSigAlg == null || this.serialnum == null) {
            throw new NullPointerException("X.509 cert is incomplete");
        }
        return "[\n" + ((((((("  X.509v" + (this.version + 1) + " certificate,\n") + "  Subject is " + this.subject + "\n") + "  Key:  " + this.pubkey) + "  Validity <" + this.notbefore + "> until <" + this.notafter + ">\n") + "  Issuer is " + this.issuer + "\n") + "  Issuer signature used " + this.issuerSigAlg.toString() + "\n") + "  Serial number = " + Debug.toHexString(this.serialnum) + "\n") + "]";
    }

    public void verify(PublicKey publicKey) throws CertException {
        Date date = new Date();
        if (date.before(this.notbefore)) {
            throw new CertException(3);
        }
        if (date.after(this.notafter)) {
            throw new CertException(4);
        }
        if (this.signedCert == null) {
            throw new CertException(1, "?? certificate is not signed yet ??");
        }
        String name = null;
        try {
            name = this.issuerSigAlg.getName();
            Signature signature = Signature.getInstance(name);
            signature.initVerify(publicKey);
            byte[] bArr = this.rawCert;
            signature.update(bArr, 0, bArr.length);
            if (signature.verify(this.signature)) {
                return;
            }
            throw new CertException(1, "Signature ... by <" + this.issuer + "> for <" + this.subject + ">");
        } catch (InvalidKeyException unused) {
            throw new CertException(9, "Algorithm (" + name + ") rejected public key");
        } catch (NoSuchAlgorithmException unused2) {
            throw new CertException(1, "Unsupported signature algorithm (" + name + ")");
        } catch (SignatureException unused3) {
            throw new CertException(1, "Signature by <" + this.issuer + "> for <" + this.subject + ">");
        }
    }

    private void encode(DerOutputStream derOutputStream) throws IOException {
        DerOutputStream derOutputStream2 = new DerOutputStream();
        derOutputStream2.putInteger(this.serialnum);
        this.issuerSigAlg.encode(derOutputStream2);
        this.issuer.encode(derOutputStream2);
        DerOutputStream derOutputStream3 = new DerOutputStream();
        derOutputStream3.putUTCTime(this.notbefore);
        derOutputStream3.putUTCTime(this.notafter);
        derOutputStream2.write((byte) 48, derOutputStream3);
        this.subject.encode(derOutputStream2);
        derOutputStream2.write(this.pubkey.getEncoded());
        derOutputStream.write((byte) 48, derOutputStream2);
    }

    public X509Cert(byte[] bArr) throws IOException {
        DerValue derValue = new DerValue(bArr);
        parse(derValue);
        if (derValue.data.available() == 0) {
            this.signedCert = bArr;
            return;
        }
        throw new CertParseError("garbage at end");
    }

    public boolean equals(X509Cert x509Cert) {
        byte[] bArr;
        if (this == x509Cert) {
            return true;
        }
        byte[] bArr2 = this.signedCert;
        if (bArr2 == null || (bArr = x509Cert.signedCert) == null || bArr2.length != bArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            byte[] bArr3 = this.signedCert;
            if (i >= bArr3.length) {
                return true;
            }
            if (bArr3[i] != x509Cert.signedCert[i]) {
                return false;
            }
            i++;
        }
    }

    public X509Cert(byte[] bArr, int i, int i2) throws IOException {
        DerValue derValue = new DerValue(bArr, i, i2);
        parse(derValue);
        if (derValue.data.available() == 0) {
            byte[] bArr2 = new byte[i2];
            this.signedCert = bArr2;
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return;
        }
        throw new CertParseError("garbage at end");
    }

    @Override // java.security.Certificate
    public String toString(boolean z) {
        return toString();
    }

    public X509Cert(DerValue derValue) throws IOException {
        parse(derValue);
        if (derValue.data.available() == 0) {
            this.signedCert = derValue.toByteArray();
            return;
        }
        throw new CertParseError("garbage at end");
    }

    public X509Cert(X500Name x500Name, X509Key x509Key, Date date, Date date2) throws CertException {
        this.subject = x500Name;
        if (x509Key instanceof PublicKey) {
            this.pubkey = x509Key;
            this.notbefore = date;
            this.notafter = date2;
            this.version = 0;
            return;
        }
        throw new CertException(9, "Doesn't implement PublicKey interface");
    }
}
