package p040;

import p085.C3069;

/* JADX INFO: renamed from: ʼי.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2725 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public byte[] f7531;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public byte[] f7532;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean f7533 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String f7534;

    public C2725(String str, String str2, String str3, boolean z) {
        this.f7534 = str3;
        if (z) {
            str2 = str;
            str = str2;
        }
        String strTrim = str.trim();
        String[] strArr = new String[strTrim.split("[ \t]+").length];
        String[] strArrSplit = strTrim.split("[ \t]+");
        this.f7531 = new byte[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.f7531[i] = Integer.valueOf(strArrSplit[i], 16).byteValue();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String strTrim2 = str2.trim();
        String[] strArr2 = new String[strTrim2.split("[ \t]+").length];
        String[] strArrSplit2 = strTrim2.split("[ \t]+");
        this.f7532 = new byte[strArrSplit2.length];
        for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
            try {
                this.f7532[i2] = Integer.valueOf(strArrSplit2[i2], 16).byteValue();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (this.f7531.length == this.f7532.length) {
            return;
        }
        C3069.m8102("Error: Patterns original and replaced not valid!\n- Dimensions of the original hex-string and repleced must be >3.\n- Dimensions of the original hex-string and repleced must be equal.\n- Pattern hex must be: AF 11 4B ** AA **\nCheck the template file and try again!");
        try {
            throw new Exception("Bad pattern initialization!");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
