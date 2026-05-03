package p089;

import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.PrivateKey;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import org.jf.dexlib2.analysis.RegisterType;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʾˎ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3872 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    byte[] f10592 = {48, 33};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    byte[] f10593 = {48, 9, 6, 5, 43, RegisterType.DOUBLE_LO, 3, 2, 26, 5, 0};

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    byte[] f10594 = {4, DerValue.tag_T61String};

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    MessageDigest f10596 = MessageDigest.getInstance("SHA1");

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    Cipher f10595 = Cipher.getInstance("RSA/ECB/PKCS1Padding");

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8418(PrivateKey privateKey) throws InvalidKeyException {
        this.f10595.init(1, privateKey);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public byte[] m8419() throws BadPaddingException, IllegalBlockSizeException {
        this.f10595.update(this.f10592);
        this.f10595.update(this.f10593);
        this.f10595.update(this.f10594);
        this.f10595.update(this.f10596.digest());
        return this.f10595.doFinal();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8420(byte[] bArr) {
        this.f10596.update(bArr);
    }
}
