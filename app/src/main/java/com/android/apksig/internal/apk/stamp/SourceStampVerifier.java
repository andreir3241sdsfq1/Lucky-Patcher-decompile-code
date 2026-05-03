package com.android.apksig.internal.apk.stamp;

import com.android.apksig.ApkVerifier;
import com.android.apksig.apk.ApkFormatException;
import com.android.apksig.internal.apk.ApkSigningBlockUtils;
import com.android.apksig.internal.apk.SignatureAlgorithm;
import com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate;
import com.android.apksig.internal.util.X509CertificateUtils;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class SourceStampVerifier {
    private SourceStampVerifier() {
    }

    private static X509Certificate verifySourceStampCertificate(ByteBuffer byteBuffer, CertificateFactory certificateFactory, byte[] bArr, ApkSigningBlockUtils.Result.SignerInfo signerInfo) throws NoSuchAlgorithmException, ApkFormatException {
        byte[] lengthPrefixedByteArray = ApkSigningBlockUtils.readLengthPrefixedByteArray(byteBuffer);
        try {
            GuaranteedEncodedFormX509Certificate guaranteedEncodedFormX509Certificate = new GuaranteedEncodedFormX509Certificate(X509CertificateUtils.generateCertificate(lengthPrefixedByteArray, certificateFactory), lengthPrefixedByteArray);
            signerInfo.certs.add(guaranteedEncodedFormX509Certificate);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(lengthPrefixedByteArray);
            byte[] bArrDigest = messageDigest.digest();
            if (Arrays.equals(bArr, bArrDigest)) {
                return guaranteedEncodedFormX509Certificate;
            }
            signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_CERTIFICATE_MISMATCH_BETWEEN_SIGNATURE_BLOCK_AND_APK, ApkSigningBlockUtils.toHex(bArrDigest), ApkSigningBlockUtils.toHex(bArr));
            return null;
        } catch (CertificateException e) {
            signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_CERTIFICATE, e);
            return null;
        }
    }

    private static void verifySourceStampSignature(byte[] bArr, int i, int i2, X509Certificate x509Certificate, ByteBuffer byteBuffer, ApkSigningBlockUtils.Result.SignerInfo signerInfo) throws ApkFormatException {
        ByteBuffer lengthPrefixedSlice = ApkSigningBlockUtils.getLengthPrefixedSlice(byteBuffer);
        ArrayList arrayList = new ArrayList(1);
        int i3 = 0;
        while (lengthPrefixedSlice.hasRemaining()) {
            i3++;
            try {
                ByteBuffer lengthPrefixedSlice2 = ApkSigningBlockUtils.getLengthPrefixedSlice(lengthPrefixedSlice);
                int i4 = lengthPrefixedSlice2.getInt();
                byte[] lengthPrefixedByteArray = ApkSigningBlockUtils.readLengthPrefixedByteArray(lengthPrefixedSlice2);
                SignatureAlgorithm signatureAlgorithmFindById = SignatureAlgorithm.findById(i4);
                if (signatureAlgorithmFindById == null) {
                    signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_UNKNOWN_SIG_ALGORITHM, Integer.valueOf(i4));
                } else {
                    arrayList.add(new ApkSigningBlockUtils.SupportedSignature(signatureAlgorithmFindById, lengthPrefixedByteArray));
                }
            } catch (ApkFormatException | BufferUnderflowException unused) {
                signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_SIGNATURE, Integer.valueOf(i3));
                return;
            }
        }
        if (arrayList.isEmpty()) {
            signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_NO_SIGNATURE, new Object[0]);
            return;
        }
        try {
            for (ApkSigningBlockUtils.SupportedSignature supportedSignature : ApkSigningBlockUtils.getSignaturesToVerify(arrayList, i, i2)) {
                SignatureAlgorithm signatureAlgorithm = supportedSignature.algorithm;
                String first = signatureAlgorithm.getJcaSignatureAlgorithmAndParams().getFirst();
                AlgorithmParameterSpec second = signatureAlgorithm.getJcaSignatureAlgorithmAndParams().getSecond();
                PublicKey publicKey = x509Certificate.getPublicKey();
                try {
                    Signature signature = Signature.getInstance(first);
                    signature.initVerify(publicKey);
                    if (second != null) {
                        signature.setParameter(second);
                    }
                    signature.update(bArr);
                    if (!signature.verify(supportedSignature.signature)) {
                        signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_DID_NOT_VERIFY, signatureAlgorithm);
                        return;
                    }
                } catch (InvalidAlgorithmParameterException e) {
                    e = e;
                    signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_VERIFY_EXCEPTION, signatureAlgorithm, e);
                    return;
                } catch (InvalidKeyException e2) {
                    e = e2;
                    signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_VERIFY_EXCEPTION, signatureAlgorithm, e);
                    return;
                } catch (NoSuchAlgorithmException e3) {
                    e = e3;
                    signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_VERIFY_EXCEPTION, signatureAlgorithm, e);
                    return;
                } catch (SignatureException e4) {
                    e = e4;
                    signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_VERIFY_EXCEPTION, signatureAlgorithm, e);
                    return;
                }
            }
        } catch (ApkSigningBlockUtils.NoSupportedSignaturesException unused2) {
            signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_NO_SUPPORTED_SIGNATURE, new Object[0]);
        }
    }

    public static void verifyV1SourceStamp(ByteBuffer byteBuffer, CertificateFactory certificateFactory, ApkSigningBlockUtils.Result.SignerInfo signerInfo, byte[] bArr, byte[] bArr2, int i, int i2) throws NoSuchAlgorithmException, ApkFormatException {
        X509Certificate x509CertificateVerifySourceStampCertificate = verifySourceStampCertificate(byteBuffer, certificateFactory, bArr2, signerInfo);
        if (signerInfo.containsWarnings() || signerInfo.containsErrors()) {
            return;
        }
        verifySourceStampSignature(bArr, i, i2, x509CertificateVerifySourceStampCertificate, byteBuffer, signerInfo);
    }

    public static void verifyV2SourceStamp(ByteBuffer byteBuffer, CertificateFactory certificateFactory, ApkSigningBlockUtils.Result.SignerInfo signerInfo, Map<Integer, byte[]> map, byte[] bArr, int i, int i2) throws NoSuchAlgorithmException, ApkFormatException {
        X509Certificate x509CertificateVerifySourceStampCertificate = verifySourceStampCertificate(byteBuffer, certificateFactory, bArr, signerInfo);
        if (signerInfo.containsWarnings() || signerInfo.containsErrors()) {
            return;
        }
        ByteBuffer lengthPrefixedSlice = ApkSigningBlockUtils.getLengthPrefixedSlice(byteBuffer);
        HashMap map2 = new HashMap();
        while (lengthPrefixedSlice.hasRemaining()) {
            ByteBuffer lengthPrefixedSlice2 = ApkSigningBlockUtils.getLengthPrefixedSlice(lengthPrefixedSlice);
            map2.put(Integer.valueOf(lengthPrefixedSlice2.getInt()), lengthPrefixedSlice2);
        }
        for (Map.Entry<Integer, byte[]> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey())) {
                signerInfo.addWarning(ApkVerifier.Issue.SOURCE_STAMP_NO_SIGNATURE, new Object[0]);
                return;
            }
            verifySourceStampSignature(entry.getValue(), i, i2, x509CertificateVerifySourceStampCertificate, (ByteBuffer) map2.get(entry.getKey()), signerInfo);
            if (signerInfo.containsWarnings() || signerInfo.containsWarnings()) {
                return;
            }
        }
    }
}
