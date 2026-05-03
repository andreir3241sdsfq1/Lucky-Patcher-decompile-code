package p075;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.jf.dexlib2.analysis.RegisterType;
import p076.C2908;
import p076.C2909;
import p085.C3069;

/* JADX INFO: renamed from: ʽﹳ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2906 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static byte[] f8960 = {RegisterType.UNINIT_REF, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String f8961 = "com.android.vending.licensing.AESObfuscator-1|";

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Cipher f8962;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Cipher f8963;

    public C2906(byte[] bArr, String str, String str2) {
        if (C3069.f9357.getName().equals("com.google.android.vending.licensing.ServerManagedPolicy.xml")) {
            f8961 = "com.google.android.vending.licensing.AESObfuscator-1|";
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBEWITHSHAAND256BITAES-CBC-BC").generateSecret(new PBEKeySpec((str + str2).toCharArray(), bArr, 1024, 256)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.f8962 = cipher;
            cipher.init(1, secretKeySpec, new IvParameterSpec(f8960));
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.f8963 = cipher2;
            cipher2.init(2, secretKeySpec, new IvParameterSpec(f8960));
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Invalid environment", e);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String m7827(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return C2908.m7833(this.f8962.doFinal((f8961 + str2 + str).getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Invalid environment", e);
        } catch (GeneralSecurityException e2) {
            throw new RuntimeException("Invalid environment", e2);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String m7828(String str, String str2) throws C2907 {
        if (str == null) {
            return null;
        }
        try {
            String str3 = new String(this.f8963.doFinal(C2908.m7829(str)), "UTF-8");
            if (str3.indexOf(f8961 + str2) == 0) {
                return str3.substring(f8961.length() + str2.length(), str3.length());
            }
            throw new C2907("Header not found (invalid data or key):" + str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Invalid environment", e);
        } catch (BadPaddingException e2) {
            throw new C2907(e2.getMessage() + ":" + str);
        } catch (IllegalBlockSizeException e3) {
            throw new C2907(e3.getMessage() + ":" + str);
        } catch (C2909 e4) {
            throw new C2907(e4.getMessage() + ":" + str);
        }
    }
}
