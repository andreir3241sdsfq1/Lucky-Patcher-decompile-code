package p089;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import p088.C3868;
import p088.InterfaceC3867;

/* JADX INFO: renamed from: ʾˎ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3871 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static Method f10586;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static Method f10587;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static Object f10588;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static Method f10589;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static Method f10590;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static InterfaceC3867 f10591 = C3868.m8416(C3871.class.getName());

    static {
        try {
            Class<?> cls = Class.forName("android.util.Base64");
            Class<?> cls2 = Integer.TYPE;
            f10586 = cls.getMethod("encode", byte[].class, cls2);
            f10587 = cls.getMethod("decode", byte[].class, cls2);
            f10591.mo8415(cls.getName() + " is available.");
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            f10591.mo8414("Failed to initialize use of android.util.Base64", e);
        }
        try {
            Class<?> cls3 = Class.forName("org.bouncycastle.util.encoders.Base64Encoder");
            f10588 = cls3.newInstance();
            Class<?> cls4 = Integer.TYPE;
            f10589 = cls3.getMethod("encode", byte[].class, cls4, cls4, OutputStream.class);
            f10591.mo8415(cls3.getName() + " is available.");
            f10590 = cls3.getMethod("decode", byte[].class, cls4, cls4, OutputStream.class);
        } catch (ClassNotFoundException unused2) {
        } catch (Exception e2) {
            f10591.mo8414("Failed to initialize use of org.bouncycastle.util.encoders.Base64Encoder", e2);
        }
        if (f10586 == null && f10589 == null) {
            throw new IllegalStateException("No base64 encoder implementation is available.");
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String m8417(byte[] bArr) {
        try {
            Method method = f10586;
            if (method != null) {
                return new String((byte[]) method.invoke(null, bArr, 2));
            }
            if (f10589 == null) {
                throw new IllegalStateException("No base64 encoder implementation is available.");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f10589.invoke(f10588, bArr, 0, Integer.valueOf(bArr.length), byteArrayOutputStream);
            return new String(byteArrayOutputStream.toByteArray());
        } catch (Exception e) {
            throw new IllegalStateException(e.getClass().getName() + ": " + e.getMessage());
        }
    }
}
