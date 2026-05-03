package p096;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p093.C3881;
import p094.AbstractC3883;
import p094.C3895;
import p094.C3896;

/* JADX INFO: renamed from: ʾᴵ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3916 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Charset f10726 = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int m8595(ByteBuffer byteBuffer) {
        short sM8585 = C3913.m8585(byteBuffer);
        return (sM8585 & 128) != 0 ? ((sM8585 & 127) << 8) + C3913.m8585(byteBuffer) : sM8585;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m8596(ByteBuffer byteBuffer) {
        int iM8587 = C3913.m8587(byteBuffer);
        return (32768 & iM8587) != 0 ? ((iM8587 & 32767) << 16) + C3913.m8587(byteBuffer) : iM8587;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static AbstractC3883 m8597(ByteBuffer byteBuffer, C3895 c3895) {
        C3913.m8587(byteBuffer);
        C3913.m8585(byteBuffer);
        short sM8585 = C3913.m8585(byteBuffer);
        if (sM8585 == 0) {
            return AbstractC3883.m8473();
        }
        if (sM8585 == 1) {
            return AbstractC3883.m8475(byteBuffer.getInt());
        }
        if (sM8585 == 3) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                return AbstractC3883.m8477(i, c3895);
            }
            return null;
        }
        if (sM8585 == 5) {
            return AbstractC3883.m8470(byteBuffer.getInt());
        }
        if (sM8585 == 6) {
            return AbstractC3883.m8471(byteBuffer.getInt());
        }
        switch (sM8585) {
            case 16:
                return AbstractC3883.m8469(byteBuffer.getInt());
            case 17:
                return AbstractC3883.m8472(byteBuffer.getInt());
            case 18:
                return AbstractC3883.m8468(byteBuffer.getInt());
            default:
                switch (sM8585) {
                    case 28:
                    case 30:
                        return AbstractC3883.m8476(byteBuffer.getInt(), 8);
                    case 29:
                    case 31:
                        return AbstractC3883.m8476(byteBuffer.getInt(), 6);
                    default:
                        return AbstractC3883.m8474(byteBuffer.getInt(), sM8585);
                }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String m8598(ByteBuffer byteBuffer, boolean z) {
        if (!z) {
            String strM8584 = C3913.m8584(byteBuffer, m8596(byteBuffer));
            C3913.m8587(byteBuffer);
            return strM8584;
        }
        m8595(byteBuffer);
        String str = new String(C3913.m8583(byteBuffer, m8595(byteBuffer)), f10726);
        C3913.m8585(byteBuffer);
        return str;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static C3895 m8599(ByteBuffer byteBuffer, C3896 c3896) {
        long jPosition = byteBuffer.position();
        int iM8485 = c3896.m8485();
        int[] iArr = new int[iM8485];
        if (c3896.m8485() > 0) {
            for (int i = 0; i < c3896.m8485(); i++) {
                iArr[i] = C3917.m8605(C3913.m8586(byteBuffer));
            }
        }
        c3896.m8484();
        boolean z = (c3896.m8484() & 256) != 0;
        long jM8486 = (c3896.m8486() + jPosition) - ((long) c3896.m8467());
        C3913.m8582(byteBuffer, jM8486);
        C3881[] c3881Arr = new C3881[iM8485];
        for (int i2 = 0; i2 < iM8485; i2++) {
            c3881Arr[i2] = new C3881(i2, C3917.m8602(iArr[i2]) + jM8486);
        }
        C3895 c3895 = new C3895(c3896.m8485());
        String strM8598 = null;
        long jM8464 = -1;
        for (int i3 = 0; i3 < iM8485; i3++) {
            C3881 c3881 = c3881Arr[i3];
            if (c3881.m8464() == jM8464) {
                c3895.m8483(c3881.m8463(), strM8598);
            } else {
                C3913.m8582(byteBuffer, c3881.m8464());
                jM8464 = c3881.m8464();
                strM8598 = m8598(byteBuffer, z);
                c3895.m8483(c3881.m8463(), strM8598);
            }
        }
        c3896.m8487();
        C3913.m8582(byteBuffer, jPosition + ((long) c3896.m8465()));
        return c3895;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static String m8600(ByteBuffer byteBuffer, int i) {
        String strM8584 = C3913.m8584(byteBuffer, i);
        for (int i2 = 0; i2 < strM8584.length(); i2++) {
            if (strM8584.charAt(i2) == 0) {
                return strM8584.substring(0, i2);
            }
        }
        return strM8584;
    }
}
