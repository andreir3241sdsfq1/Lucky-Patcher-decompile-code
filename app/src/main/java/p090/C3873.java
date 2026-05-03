package p090;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import sun.security.pkcs.ContentInfo;
import sun.security.pkcs.PKCS7;
import sun.security.pkcs.SignerInfo;
import sun.security.util.DerValue;
import sun.security.x509.AlgorithmId;
import sun.security.x509.X500Name;

/* JADX INFO: renamed from: ʾˏ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3873 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static byte[] m8421(byte[] bArr, X509Certificate x509Certificate) throws GeneralSecurityException, IOException {
        return new PKCS7(new AlgorithmId[]{AlgorithmId.get("SHA1")}, new ContentInfo(ContentInfo.DATA_OID, (DerValue) null), new X509Certificate[]{x509Certificate}, new SignerInfo[]{new SignerInfo(new X500Name(x509Certificate.getIssuerX500Principal().getName()), x509Certificate.getSerialNumber(), AlgorithmId.get("SHA1"), AlgorithmId.get("RSA"), bArr)}).getEncodeSignedData();
    }
}
