package sun.security.util;

/* JADX INFO: loaded from: classes.dex */
public class SignatureFileVerifier {
    public static boolean isBlockOrSF(String str) {
        return str.endsWith(".SF") || str.endsWith(".DSA") || str.endsWith(".RSA");
    }
}
