package sun.security.pkcs;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Vector;
import sun.security.util.Debug;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;
import sun.security.util.ObjectIdentifier;
import sun.security.x509.AlgorithmId;
import sun.security.x509.X500Name;
import sun.security.x509.X509CertImpl;
import sun.security.x509.X509CertInfo;

/* JADX INFO: loaded from: classes.dex */
public class PKCS7 {
    private Principal[] certIssuerNames;
    private X509Certificate[] certificates;
    private ContentInfo contentInfo;
    private ObjectIdentifier contentType;
    private X509CRL[] crls;
    private AlgorithmId[] digestAlgorithmIds;
    private boolean oldStyle;
    private SignerInfo[] signerInfos;
    private BigInteger version;

    public PKCS7(InputStream inputStream) throws Throwable {
        this.version = null;
        this.digestAlgorithmIds = null;
        this.contentInfo = null;
        this.certificates = null;
        this.crls = null;
        this.signerInfos = null;
        this.oldStyle = false;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte[] bArr = new byte[dataInputStream.available()];
        dataInputStream.readFully(bArr);
        parse(new DerInputStream(bArr));
    }

    private void parse(DerInputStream derInputStream) throws Throwable {
        try {
            try {
                derInputStream.mark(derInputStream.available());
                parse(derInputStream, false);
            } catch (IOException unused) {
                derInputStream.reset();
                parse(derInputStream, true);
                this.oldStyle = true;
            }
        } catch (IOException e) {
            ParsingException parsingException = new ParsingException(e.getMessage());
            parsingException.initCause(e);
            throw parsingException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parseNetscapeCertChain(sun.security.util.DerValue r7) throws java.lang.Throwable {
        /*
            r6 = this;
            sun.security.util.DerInputStream r0 = new sun.security.util.DerInputStream
            byte[] r7 = r7.toByteArray()
            r0.<init>(r7)
            r7 = 2
            sun.security.util.DerValue[] r7 = r0.getSequence(r7)
            int r0 = r7.length
            java.security.cert.X509Certificate[] r0 = new java.security.cert.X509Certificate[r0]
            r6.certificates = r0
            r0 = 0
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: java.security.cert.CertificateException -> L1b
            goto L1c
        L1b:
            r1 = r0
        L1c:
            r2 = 0
        L1d:
            int r3 = r7.length
            if (r2 >= r3) goto L78
            if (r1 != 0) goto L34
            java.security.cert.X509Certificate[] r3 = r6.certificates     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            sun.security.x509.X509CertImpl r4 = new sun.security.x509.X509CertImpl     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            r5 = r7[r2]     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            r3[r2] = r4     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            goto L4c
        L2e:
            r7 = move-exception
            goto L72
        L30:
            r7 = move-exception
            goto L58
        L32:
            r7 = move-exception
            goto L65
        L34:
            r3 = r7[r2]     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            byte[] r3 = r3.toByteArray()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.security.cert.CertificateException -> L32
            java.security.cert.X509Certificate[] r3 = r6.certificates     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52 java.security.cert.CertificateException -> L55
            java.security.cert.Certificate r5 = r1.generateCertificate(r4)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52 java.security.cert.CertificateException -> L55
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52 java.security.cert.CertificateException -> L55
            r3[r2] = r5     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52 java.security.cert.CertificateException -> L55
            r4.close()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52 java.security.cert.CertificateException -> L55
        L4c:
            int r2 = r2 + 1
            goto L1d
        L4f:
            r7 = move-exception
            r0 = r4
            goto L72
        L52:
            r7 = move-exception
            r0 = r4
            goto L58
        L55:
            r7 = move-exception
            r0 = r4
            goto L65
        L58:
            sun.security.pkcs.ParsingException r1 = new sun.security.pkcs.ParsingException     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = r7.getMessage()     // Catch: java.lang.Throwable -> L2e
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2e
            r1.initCause(r7)     // Catch: java.lang.Throwable -> L2e
            throw r1     // Catch: java.lang.Throwable -> L2e
        L65:
            sun.security.pkcs.ParsingException r1 = new sun.security.pkcs.ParsingException     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = r7.getMessage()     // Catch: java.lang.Throwable -> L2e
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2e
            r1.initCause(r7)     // Catch: java.lang.Throwable -> L2e
            throw r1     // Catch: java.lang.Throwable -> L2e
        L72:
            if (r0 == 0) goto L77
            r0.close()
        L77:
            throw r7
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.pkcs.PKCS7.parseNetscapeCertChain(sun.security.util.DerValue):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parseOldSignedData(sun.security.util.DerValue r11) throws java.lang.Throwable {
        /*
            r10 = this;
            sun.security.util.DerInputStream r11 = r11.toDerInputStream()
            java.math.BigInteger r0 = r11.getBigInteger()
            r10.version = r0
            r0 = 1
            sun.security.util.DerValue[] r1 = r11.getSet(r0)
            int r2 = r1.length
            sun.security.x509.AlgorithmId[] r3 = new sun.security.x509.AlgorithmId[r2]
            r10.digestAlgorithmIds = r3
            r3 = 0
            r4 = 0
        L16:
            if (r4 >= r2) goto L2d
            r5 = r1[r4]     // Catch: java.io.IOException -> L25
            sun.security.x509.AlgorithmId[] r6 = r10.digestAlgorithmIds     // Catch: java.io.IOException -> L25
            sun.security.x509.AlgorithmId r5 = sun.security.x509.AlgorithmId.parse(r5)     // Catch: java.io.IOException -> L25
            r6[r4] = r5     // Catch: java.io.IOException -> L25
            int r4 = r4 + 1
            goto L16
        L25:
            sun.security.pkcs.ParsingException r11 = new sun.security.pkcs.ParsingException
            java.lang.String r0 = "Error parsing digest AlgorithmId IDs"
            r11.<init>(r0)
            throw r11
        L2d:
            sun.security.pkcs.ContentInfo r1 = new sun.security.pkcs.ContentInfo
            r1.<init>(r11, r0)
            r10.contentInfo = r1
            r1 = 0
            java.lang.String r2 = "X.509"
            java.security.cert.CertificateFactory r2 = java.security.cert.CertificateFactory.getInstance(r2)     // Catch: java.security.cert.CertificateException -> L3c
            goto L3d
        L3c:
            r2 = r1
        L3d:
            r4 = 2
            sun.security.util.DerValue[] r4 = r11.getSet(r4)
            int r5 = r4.length
            java.security.cert.X509Certificate[] r6 = new java.security.cert.X509Certificate[r5]
            r10.certificates = r6
            r6 = 0
        L48:
            if (r6 >= r5) goto La2
            if (r2 != 0) goto L5e
            java.security.cert.X509Certificate[] r7 = r10.certificates     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            sun.security.x509.X509CertImpl r8 = new sun.security.x509.X509CertImpl     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            r9 = r4[r6]     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            r7[r6] = r8     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            goto L76
        L58:
            r11 = move-exception
            goto L9c
        L5a:
            r11 = move-exception
            goto L82
        L5c:
            r11 = move-exception
            goto L8f
        L5e:
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            byte[] r7 = r7.toByteArray()     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            java.io.ByteArrayInputStream r8 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a java.security.cert.CertificateException -> L5c
            java.security.cert.X509Certificate[] r7 = r10.certificates     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.security.cert.CertificateException -> L7f
            java.security.cert.Certificate r9 = r2.generateCertificate(r8)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.security.cert.CertificateException -> L7f
            java.security.cert.X509Certificate r9 = (java.security.cert.X509Certificate) r9     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.security.cert.CertificateException -> L7f
            r7[r6] = r9     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.security.cert.CertificateException -> L7f
            r8.close()     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.security.cert.CertificateException -> L7f
        L76:
            int r6 = r6 + 1
            goto L48
        L79:
            r11 = move-exception
            r1 = r8
            goto L9c
        L7c:
            r11 = move-exception
            r1 = r8
            goto L82
        L7f:
            r11 = move-exception
            r1 = r8
            goto L8f
        L82:
            sun.security.pkcs.ParsingException r0 = new sun.security.pkcs.ParsingException     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = r11.getMessage()     // Catch: java.lang.Throwable -> L58
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L58
            r0.initCause(r11)     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L8f:
            sun.security.pkcs.ParsingException r0 = new sun.security.pkcs.ParsingException     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = r11.getMessage()     // Catch: java.lang.Throwable -> L58
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L58
            r0.initCause(r11)     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L9c:
            if (r1 == 0) goto La1
            r1.close()
        La1:
            throw r11
        La2:
            r11.getSet(r3)
            sun.security.util.DerValue[] r11 = r11.getSet(r0)
            int r1 = r11.length
            sun.security.pkcs.SignerInfo[] r2 = new sun.security.pkcs.SignerInfo[r1]
            r10.signerInfos = r2
        Lae:
            if (r3 >= r1) goto Lc2
            r2 = r11[r3]
            sun.security.util.DerInputStream r2 = r2.toDerInputStream()
            sun.security.pkcs.SignerInfo[] r4 = r10.signerInfos
            sun.security.pkcs.SignerInfo r5 = new sun.security.pkcs.SignerInfo
            r5.<init>(r2, r0)
            r4[r3] = r5
            int r3 = r3 + 1
            goto Lae
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.pkcs.PKCS7.parseOldSignedData(sun.security.util.DerValue):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parseSignedData(sun.security.util.DerValue r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.pkcs.PKCS7.parseSignedData(sun.security.util.DerValue):void");
    }

    private void populateCertIssuerNames() {
        X509Certificate[] x509CertificateArr = this.certificates;
        if (x509CertificateArr == null) {
            return;
        }
        this.certIssuerNames = new Principal[x509CertificateArr.length];
        int i = 0;
        while (true) {
            X509Certificate[] x509CertificateArr2 = this.certificates;
            if (i >= x509CertificateArr2.length) {
                return;
            }
            X509Certificate x509Certificate = x509CertificateArr2[i];
            Principal issuerDN = x509Certificate.getIssuerDN();
            if (!(issuerDN instanceof X500Name)) {
                try {
                    issuerDN = (Principal) new X509CertInfo(x509Certificate.getTBSCertificate()).get("issuer.dname");
                } catch (Exception unused) {
                }
            }
            this.certIssuerNames[i] = issuerDN;
            i++;
        }
    }

    public void encodeSignedData(OutputStream outputStream) throws IOException {
        DerOutputStream derOutputStream = new DerOutputStream();
        encodeSignedData(derOutputStream);
        outputStream.write(derOutputStream.toByteArray());
    }

    public X509CRL[] getCRLs() {
        X509CRL[] x509crlArr = this.crls;
        if (x509crlArr != null) {
            return (X509CRL[]) x509crlArr.clone();
        }
        return null;
    }

    public X509Certificate getCertificate(BigInteger bigInteger, X500Name x500Name) {
        if (this.certificates == null) {
            return null;
        }
        if (this.certIssuerNames == null) {
            populateCertIssuerNames();
        }
        int i = 0;
        while (true) {
            X509Certificate[] x509CertificateArr = this.certificates;
            if (i >= x509CertificateArr.length) {
                return null;
            }
            X509Certificate x509Certificate = x509CertificateArr[i];
            if (bigInteger.equals(x509Certificate.getSerialNumber()) && x500Name.equals(this.certIssuerNames[i])) {
                return x509Certificate;
            }
            i++;
        }
    }

    public X509Certificate[] getCertificates() {
        X509Certificate[] x509CertificateArr = this.certificates;
        if (x509CertificateArr != null) {
            return (X509Certificate[]) x509CertificateArr.clone();
        }
        return null;
    }

    public ContentInfo getContentInfo() {
        return this.contentInfo;
    }

    public AlgorithmId[] getDigestAlgorithmIds() {
        return this.digestAlgorithmIds;
    }

    public byte[] getEncodeSignedData() throws IOException {
        DerOutputStream derOutputStream = new DerOutputStream();
        encodeSignedData(derOutputStream);
        return derOutputStream.toByteArray();
    }

    public SignerInfo[] getSignerInfos() {
        return this.signerInfos;
    }

    public BigInteger getVersion() {
        return this.version;
    }

    public boolean isOldStyle() {
        return this.oldStyle;
    }

    public String toString() {
        String str = "" + this.contentInfo + "\n";
        if (this.version != null) {
            str = str + "PKCS7 :: version: " + Debug.toHexString(this.version) + "\n";
        }
        if (this.digestAlgorithmIds != null) {
            str = str + "PKCS7 :: digest AlgorithmIds: \n";
            for (int i = 0; i < this.digestAlgorithmIds.length; i++) {
                str = str + "\t" + this.digestAlgorithmIds[i] + "\n";
            }
        }
        if (this.certificates != null) {
            str = str + "PKCS7 :: certificates: \n";
            for (int i2 = 0; i2 < this.certificates.length; i2++) {
                str = str + "\t" + i2 + ".   " + this.certificates[i2] + "\n";
            }
        }
        if (this.crls != null) {
            str = str + "PKCS7 :: crls: \n";
            for (int i3 = 0; i3 < this.crls.length; i3++) {
                str = str + "\t" + i3 + ".   " + this.crls[i3] + "\n";
            }
        }
        if (this.signerInfos != null) {
            str = str + "PKCS7 :: signer infos: \n";
            for (int i4 = 0; i4 < this.signerInfos.length; i4++) {
                str = str + "\t" + i4 + ".  " + this.signerInfos[i4] + "\n";
            }
        }
        return str;
    }

    public SignerInfo verify(SignerInfo signerInfo, byte[] bArr) throws NoSuchAlgorithmException, SignatureException {
        return signerInfo.verify(this, bArr);
    }

    public SignerInfo[] verify(byte[] bArr) throws NoSuchAlgorithmException, SignatureException {
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            SignerInfo[] signerInfoArr = this.signerInfos;
            if (i >= signerInfoArr.length) {
                break;
            }
            SignerInfo signerInfoVerify = verify(signerInfoArr[i], bArr);
            if (signerInfoVerify != null) {
                vector.addElement(signerInfoVerify);
            }
            i++;
        }
        if (vector.size() == 0) {
            return null;
        }
        SignerInfo[] signerInfoArr2 = new SignerInfo[vector.size()];
        vector.copyInto(signerInfoArr2);
        return signerInfoArr2;
    }

    public void encodeSignedData(DerOutputStream derOutputStream) throws IOException {
        DerOutputStream derOutputStream2 = new DerOutputStream();
        derOutputStream2.putInteger(this.version);
        derOutputStream2.putOrderedSetOf((byte) 49, this.digestAlgorithmIds);
        this.contentInfo.encode(derOutputStream2);
        X509Certificate[] x509CertificateArr = this.certificates;
        if (x509CertificateArr != null && x509CertificateArr.length != 0) {
            X509CertImpl[] x509CertImplArr = new X509CertImpl[x509CertificateArr.length];
            int i = 0;
            while (true) {
                X509Certificate[] x509CertificateArr2 = this.certificates;
                if (i >= x509CertificateArr2.length) {
                    break;
                }
                X509Certificate x509Certificate = x509CertificateArr2[i];
                if (x509Certificate instanceof X509CertImpl) {
                    x509CertImplArr[i] = (X509CertImpl) x509Certificate;
                } else {
                    try {
                        x509CertImplArr[i] = new X509CertImpl(x509Certificate.getEncoded());
                    } catch (CertificateException e) {
                        IOException iOException = new IOException(e.getMessage());
                        iOException.initCause(e);
                        throw iOException;
                    }
                }
                i++;
            }
            derOutputStream2.putOrderedSetOf((byte) -96, x509CertImplArr);
        }
        derOutputStream2.putOrderedSetOf((byte) 49, this.signerInfos);
        new ContentInfo(ContentInfo.SIGNED_DATA_OID, new DerValue((byte) 48, derOutputStream2.toByteArray())).encode(derOutputStream);
    }

    public SignerInfo[] verify() throws NoSuchAlgorithmException, SignatureException {
        return verify(null);
    }

    private void parse(DerInputStream derInputStream, boolean z) throws Throwable {
        ContentInfo contentInfo = new ContentInfo(derInputStream, z);
        this.contentInfo = contentInfo;
        this.contentType = contentInfo.contentType;
        DerValue content = contentInfo.getContent();
        if (this.contentType.equals(ContentInfo.SIGNED_DATA_OID)) {
            parseSignedData(content);
            return;
        }
        if (this.contentType.equals(ContentInfo.OLD_SIGNED_DATA_OID)) {
            parseOldSignedData(content);
            return;
        }
        if (this.contentType.equals(ContentInfo.NETSCAPE_CERT_SEQUENCE_OID)) {
            parseNetscapeCertChain(content);
            return;
        }
        throw new ParsingException("content type " + this.contentType + " not supported.");
    }

    public PKCS7(DerInputStream derInputStream) throws Throwable {
        this.version = null;
        this.digestAlgorithmIds = null;
        this.contentInfo = null;
        this.certificates = null;
        this.crls = null;
        this.signerInfos = null;
        this.oldStyle = false;
        parse(derInputStream);
    }

    public PKCS7(byte[] bArr) throws Throwable {
        this.version = null;
        this.digestAlgorithmIds = null;
        this.contentInfo = null;
        this.certificates = null;
        this.crls = null;
        this.signerInfos = null;
        this.oldStyle = false;
        try {
            parse(new DerInputStream(bArr));
        } catch (IOException e) {
            ParsingException parsingException = new ParsingException("Unable to parse the encoded bytes");
            parsingException.initCause(e);
            throw parsingException;
        }
    }

    public PKCS7(AlgorithmId[] algorithmIdArr, ContentInfo contentInfo, X509Certificate[] x509CertificateArr, SignerInfo[] signerInfoArr) {
        this.version = null;
        this.digestAlgorithmIds = null;
        this.contentInfo = null;
        this.certificates = null;
        this.crls = null;
        this.signerInfos = null;
        this.oldStyle = false;
        this.version = BigInteger.ONE;
        this.digestAlgorithmIds = algorithmIdArr;
        this.contentInfo = contentInfo;
        this.certificates = x509CertificateArr;
        this.signerInfos = signerInfoArr;
    }
}
