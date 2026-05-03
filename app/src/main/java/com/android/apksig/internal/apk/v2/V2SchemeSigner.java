package com.android.apksig.internal.apk.v2;

import com.android.apksig.ApkSigner;
import com.android.apksig.internal.apk.ApkSigningBlockUtils;
import com.android.apksig.internal.util.Pair;
import com.android.apksig.util.DataSource;
import com.android.apksig.util.RunnablesExecutor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class V2SchemeSigner {
    public static final int APK_SIGNATURE_SCHEME_V2_BLOCK_ID = 1896449818;
    protected static final int STRIPPING_PROTECTION_ATTR_ID = -1091571699;

    private static final class V2SignatureSchemeBlock {

        private static final class SignedData {
            public byte[] additionalAttributes;
            public List<byte[]> certificates;
            public List<Pair<Integer, byte[]>> digests;

            private SignedData() {
            }
        }

        private static final class Signer {
            public byte[] publicKey;
            public List<Pair<Integer, byte[]>> signatures;
            public byte[] signedData;

            private Signer() {
            }
        }

        private V2SignatureSchemeBlock() {
        }
    }

    private V2SchemeSigner() {
    }

    private static byte[] generateAdditionalAttributes(boolean z) {
        if (!z) {
            return new byte[0];
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(8);
        byteBufferAllocate.putInt(STRIPPING_PROTECTION_ATTR_ID);
        byteBufferAllocate.putInt(3);
        return byteBufferAllocate.array();
    }

    public static ApkSigningBlockUtils.SigningSchemeBlockAndDigests generateApkSignatureSchemeV2Block(RunnablesExecutor runnablesExecutor, DataSource dataSource, DataSource dataSource2, DataSource dataSource3, List<ApkSigningBlockUtils.SignerConfig> list, boolean z) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException {
        Pair<List<ApkSigningBlockUtils.SignerConfig>, Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> pairComputeContentDigests = ApkSigningBlockUtils.computeContentDigests(runnablesExecutor, dataSource, dataSource2, dataSource3, list);
        return new ApkSigningBlockUtils.SigningSchemeBlockAndDigests(generateApkSignatureSchemeV2Block(pairComputeContentDigests.getFirst(), pairComputeContentDigests.getSecond(), z), pairComputeContentDigests.getSecond());
    }

    private static byte[] generateSignerBlock(ApkSigningBlockUtils.SignerConfig signerConfig, Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> map, boolean z) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (signerConfig.certificates.isEmpty()) {
            throw new SignatureException("No certificates configured for signer");
        }
        if (ApkSigner.use_original_signature) {
            ApkSigner.entry_old_for_cert.toUpperCase().endsWith(".DSA");
        }
        byte[] bArrEncodePublicKey = ApkSigningBlockUtils.encodePublicKey(signerConfig.certificates.get(0).getPublicKey());
        V2SignatureSchemeBlock.SignedData signedData = new V2SignatureSchemeBlock.SignedData();
        try {
            signedData.certificates = ApkSigningBlockUtils.encodeCertificates(signerConfig.certificates);
            ArrayList arrayList = new ArrayList(signerConfig.signatureAlgorithms.size());
            for (com.android.apksig.internal.apk.SignatureAlgorithm signatureAlgorithm : signerConfig.signatureAlgorithms) {
                com.android.apksig.internal.apk.ContentDigestAlgorithm contentDigestAlgorithm = signatureAlgorithm.getContentDigestAlgorithm();
                byte[] bArr = map.get(contentDigestAlgorithm);
                if (bArr == null) {
                    throw new RuntimeException(contentDigestAlgorithm + " content digest for " + signatureAlgorithm + " not computed");
                }
                arrayList.add(Pair.of(Integer.valueOf(signatureAlgorithm.getId()), bArr));
            }
            signedData.digests = arrayList;
            signedData.additionalAttributes = generateAdditionalAttributes(z);
            V2SignatureSchemeBlock.Signer signer = new V2SignatureSchemeBlock.Signer();
            if (ApkSigner.use_original_signature) {
                V2SignatureSchemeBlock.SignedData signedData2 = new V2SignatureSchemeBlock.SignedData();
                try {
                    signedData2.certificates = ApkSigningBlockUtils.encodeCertificates(ApkSigner.orig_certificates);
                } catch (CertificateEncodingException e) {
                    e.printStackTrace();
                }
                signedData2.digests = arrayList;
                signedData2.additionalAttributes = generateAdditionalAttributes(z);
                signer.signedData = ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(new byte[][]{ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(signedData.digests), ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(signedData2.certificates), signedData.additionalAttributes, new byte[0]});
                signer.publicKey = ApkSigner.orig_certificates.get(0).getPublicKey().getEncoded();
            } else {
                signer.signedData = ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(new byte[][]{ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(signedData.digests), ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(signedData.certificates), signedData.additionalAttributes, new byte[0]});
                signer.publicKey = bArrEncodePublicKey;
            }
            signer.signatures = new ArrayList();
            List<Pair<Integer, byte[]>> listGenerateSignaturesOverData = ApkSigningBlockUtils.generateSignaturesOverData(signerConfig, signer.signedData);
            signer.signatures = listGenerateSignaturesOverData;
            return ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(new byte[][]{signer.signedData, ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(listGenerateSignaturesOverData), signer.publicKey});
        } catch (CertificateEncodingException e2) {
            throw new SignatureException("Failed to encode certificates", e2);
        }
    }

    public static List<com.android.apksig.internal.apk.SignatureAlgorithm> getSuggestedSignatureAlgorithms(PublicKey publicKey, int i, boolean z) throws InvalidKeyException {
        String algorithm = publicKey.getAlgorithm();
        if (ApkSigner.use_original_signature && ApkSigner.entry_old_for_cert.toUpperCase().endsWith(".DSA")) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(com.android.apksig.internal.apk.SignatureAlgorithm.DSA_WITH_SHA256);
            return arrayList;
        }
        if ("RSA".equalsIgnoreCase(algorithm)) {
            if (((RSAKey) publicKey).getModulus().bitLength() > 3072) {
                return Collections.singletonList(com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA512);
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(com.android.apksig.internal.apk.SignatureAlgorithm.RSA_PKCS1_V1_5_WITH_SHA256);
            if (z) {
                arrayList2.add(com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_RSA_PKCS1_V1_5_WITH_SHA256);
            }
            return arrayList2;
        }
        if ("DSA".equalsIgnoreCase(algorithm)) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(com.android.apksig.internal.apk.SignatureAlgorithm.DSA_WITH_SHA256);
            if (z) {
                arrayList3.add(com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_DSA_WITH_SHA256);
            }
            return arrayList3;
        }
        if (!"EC".equalsIgnoreCase(algorithm)) {
            throw new InvalidKeyException("Unsupported key algorithm: " + algorithm);
        }
        if (((ECKey) publicKey).getParams().getOrder().bitLength() > 256) {
            return Collections.singletonList(com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA512);
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(com.android.apksig.internal.apk.SignatureAlgorithm.ECDSA_WITH_SHA256);
        if (z) {
            arrayList4.add(com.android.apksig.internal.apk.SignatureAlgorithm.VERITY_ECDSA_WITH_SHA256);
        }
        return arrayList4;
    }

    private static Pair<byte[], Integer> generateApkSignatureSchemeV2Block(List<ApkSigningBlockUtils.SignerConfig> list, Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> map, boolean z) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ApkSigningBlockUtils.SignerConfig> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            try {
                arrayList.add(generateSignerBlock(it.next(), map, z));
            } catch (InvalidKeyException e) {
                throw new InvalidKeyException("Signer #" + i + " failed", e);
            } catch (SignatureException e2) {
                throw new SignatureException("Signer #" + i + " failed", e2);
            }
        }
        return Pair.of(ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(new byte[][]{ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(arrayList)}), Integer.valueOf(APK_SIGNATURE_SCHEME_V2_BLOCK_ID));
    }
}
