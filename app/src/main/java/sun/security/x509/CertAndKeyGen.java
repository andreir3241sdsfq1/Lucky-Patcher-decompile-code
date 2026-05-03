package sun.security.x509;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Date;
import sun.security.pkcs.PKCS10;

/* JADX INFO: loaded from: classes.dex */
public final class CertAndKeyGen {
    private KeyPairGenerator keyGen;
    private PrivateKey privateKey;
    private SecureRandom prng;
    private PublicKey publicKey;
    private String sigAlg;

    public CertAndKeyGen(String str, String str2) throws NoSuchAlgorithmException {
        this.keyGen = KeyPairGenerator.getInstance(str);
        this.sigAlg = str2;
    }

    private X500Signer getSigner(X500Name x500Name) throws NoSuchAlgorithmException, InvalidKeyException {
        Signature signature = Signature.getInstance(this.sigAlg);
        signature.initSign(this.privateKey);
        return new X500Signer(signature, x500Name);
    }

    public void generate(int i) throws InvalidKeyException {
        try {
            if (this.prng == null) {
                this.prng = new SecureRandom();
            }
            this.keyGen.initialize(i, this.prng);
            KeyPair keyPairGenerateKeyPair = this.keyGen.generateKeyPair();
            this.publicKey = keyPairGenerateKeyPair.getPublic();
            this.privateKey = keyPairGenerateKeyPair.getPrivate();
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public PKCS10 getCertRequest(X500Name x500Name) throws SignatureException, InvalidKeyException {
        PKCS10 pkcs10 = new PKCS10(this.publicKey);
        try {
            pkcs10.encodeAndSign(getSigner(x500Name));
            return pkcs10;
        } catch (IOException unused) {
            throw new SignatureException(this.sigAlg + " IOException");
        } catch (NoSuchAlgorithmException unused2) {
            throw new SignatureException(this.sigAlg + " unavailable?");
        } catch (CertificateException unused3) {
            throw new SignatureException(this.sigAlg + " CertificateException");
        }
    }

    public PrivateKey getPrivateKey() {
        return this.privateKey;
    }

    public X509Key getPublicKey() {
        PublicKey publicKey = this.publicKey;
        if (publicKey instanceof X509Key) {
            return (X509Key) publicKey;
        }
        return null;
    }

    @Deprecated
    public X509Cert getSelfCert(X500Name x500Name, long j) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            return new X509Cert(getSelfCertificate(x500Name, j).getEncoded());
        } catch (IOException e) {
            throw new SignatureException(e.getMessage());
        } catch (NoSuchProviderException e2) {
            throw new NoSuchAlgorithmException(e2.getMessage());
        } catch (CertificateException e3) {
            throw new SignatureException(e3.getMessage());
        }
    }

    public X509Certificate getSelfCertificate(X500Name x500Name, Date date, long j) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        try {
            X500Signer signer = getSigner(x500Name);
            Date date2 = new Date();
            date2.setTime(date.getTime() + (j * 1000));
            CertificateValidity certificateValidity = new CertificateValidity(date, date2);
            X509CertInfo x509CertInfo = new X509CertInfo();
            x509CertInfo.set("version", new CertificateVersion(2));
            x509CertInfo.set("serialNumber", new CertificateSerialNumber((int) (date.getTime() / 1000)));
            x509CertInfo.set("algorithmID", new CertificateAlgorithmId(signer.getAlgorithmId()));
            x509CertInfo.set("subject", new CertificateSubjectName(x500Name));
            x509CertInfo.set("key", new CertificateX509Key(this.publicKey));
            x509CertInfo.set("validity", certificateValidity);
            x509CertInfo.set("issuer", new CertificateIssuerName(signer.getSigner()));
            if (System.getProperty("sun.security.internal.keytool.skid") != null) {
                CertificateExtensions certificateExtensions = new CertificateExtensions();
                certificateExtensions.set(SubjectKeyIdentifierExtension.NAME, new SubjectKeyIdentifierExtension(new KeyIdentifier(this.publicKey).getIdentifier()));
                x509CertInfo.set("extensions", certificateExtensions);
            }
            X509CertImpl x509CertImpl = new X509CertImpl(x509CertInfo);
            x509CertImpl.sign(this.privateKey, this.sigAlg);
            return x509CertImpl;
        } catch (IOException e) {
            throw new CertificateEncodingException("getSelfCert: " + e.getMessage());
        }
    }

    public void setRandom(SecureRandom secureRandom) {
        this.prng = secureRandom;
    }

    public CertAndKeyGen(String str, String str2, String str3) throws NoSuchAlgorithmException, NoSuchProviderException {
        if (str3 == null) {
            this.keyGen = KeyPairGenerator.getInstance(str);
        } else {
            try {
                this.keyGen = KeyPairGenerator.getInstance(str, str3);
            } catch (Exception unused) {
                this.keyGen = KeyPairGenerator.getInstance(str);
            }
        }
        this.sigAlg = str2;
    }

    public X509Certificate getSelfCertificate(X500Name x500Name, long j) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException, CertificateException, NoSuchProviderException {
        return getSelfCertificate(x500Name, new Date(), j);
    }
}
