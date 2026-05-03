package com.android.apksig.internal.apk.v2;

import com.android.apksig.internal.apk.AndroidBinXmlParser;
import com.android.apksig.internal.util.Pair;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RSA_PSS_WITH_SHA256' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class SignatureAlgorithm {
    private static final /* synthetic */ SignatureAlgorithm[] $VALUES;
    public static final SignatureAlgorithm DSA_WITH_SHA256;
    public static final SignatureAlgorithm ECDSA_WITH_SHA256;
    public static final SignatureAlgorithm ECDSA_WITH_SHA512;
    public static final SignatureAlgorithm RSA_PKCS1_V1_5_WITH_SHA256;
    public static final SignatureAlgorithm RSA_PKCS1_V1_5_WITH_SHA512;
    public static final SignatureAlgorithm RSA_PSS_WITH_SHA256;
    public static final SignatureAlgorithm RSA_PSS_WITH_SHA512;
    private final ContentDigestAlgorithm mContentDigestAlgorithm;
    private final int mId;
    private final String mJcaKeyAlgorithm;
    private final Pair<String, ? extends AlgorithmParameterSpec> mJcaSignatureAlgAndParams;

    private static /* synthetic */ SignatureAlgorithm[] $values() {
        return new SignatureAlgorithm[]{RSA_PSS_WITH_SHA256, RSA_PSS_WITH_SHA512, RSA_PKCS1_V1_5_WITH_SHA256, RSA_PKCS1_V1_5_WITH_SHA512, ECDSA_WITH_SHA256, ECDSA_WITH_SHA512, DSA_WITH_SHA256};
    }

    static {
        ContentDigestAlgorithm contentDigestAlgorithm = ContentDigestAlgorithm.CHUNKED_SHA256;
        RSA_PSS_WITH_SHA256 = new SignatureAlgorithm("RSA_PSS_WITH_SHA256", 0, 257, contentDigestAlgorithm, "RSA", Pair.of("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1)));
        ContentDigestAlgorithm contentDigestAlgorithm2 = ContentDigestAlgorithm.CHUNKED_SHA512;
        RSA_PSS_WITH_SHA512 = new SignatureAlgorithm("RSA_PSS_WITH_SHA512", 1, AndroidBinXmlParser.Chunk.RES_XML_TYPE_START_ELEMENT, contentDigestAlgorithm2, "RSA", Pair.of("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1)));
        RSA_PKCS1_V1_5_WITH_SHA256 = new SignatureAlgorithm("RSA_PKCS1_V1_5_WITH_SHA256", 2, AndroidBinXmlParser.Chunk.RES_XML_TYPE_END_ELEMENT, contentDigestAlgorithm, "RSA", Pair.of("SHA256withRSA", null));
        RSA_PKCS1_V1_5_WITH_SHA512 = new SignatureAlgorithm("RSA_PKCS1_V1_5_WITH_SHA512", 3, 260, contentDigestAlgorithm2, "RSA", Pair.of("SHA512withRSA", null));
        ECDSA_WITH_SHA256 = new SignatureAlgorithm("ECDSA_WITH_SHA256", 4, 513, contentDigestAlgorithm, "EC", Pair.of("SHA256withECDSA", null));
        ECDSA_WITH_SHA512 = new SignatureAlgorithm("ECDSA_WITH_SHA512", 5, 514, contentDigestAlgorithm2, "EC", Pair.of("SHA512withECDSA", null));
        DSA_WITH_SHA256 = new SignatureAlgorithm("DSA_WITH_SHA256", 6, 769, contentDigestAlgorithm, "DSA", Pair.of("SHA256withDSA", null));
        $VALUES = $values();
    }

    private SignatureAlgorithm(String str, int i, int i2, ContentDigestAlgorithm contentDigestAlgorithm, String str2, Pair pair) {
        this.mId = i2;
        this.mContentDigestAlgorithm = contentDigestAlgorithm;
        this.mJcaKeyAlgorithm = str2;
        this.mJcaSignatureAlgAndParams = pair;
    }

    static SignatureAlgorithm findById(int i) {
        for (SignatureAlgorithm signatureAlgorithm : values()) {
            if (signatureAlgorithm.getId() == i) {
                return signatureAlgorithm;
            }
        }
        return null;
    }

    public static SignatureAlgorithm valueOf(String str) {
        return (SignatureAlgorithm) Enum.valueOf(SignatureAlgorithm.class, str);
    }

    public static SignatureAlgorithm[] values() {
        return (SignatureAlgorithm[]) $VALUES.clone();
    }

    ContentDigestAlgorithm getContentDigestAlgorithm() {
        return this.mContentDigestAlgorithm;
    }

    int getId() {
        return this.mId;
    }

    String getJcaKeyAlgorithm() {
        return this.mJcaKeyAlgorithm;
    }

    Pair<String, ? extends AlgorithmParameterSpec> getJcaSignatureAlgorithmAndParams() {
        return this.mJcaSignatureAlgAndParams;
    }
}
