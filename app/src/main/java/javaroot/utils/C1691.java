package javaroot.utils;

import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1691 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f4975;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f4976;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String f4977;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String f4978;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public String f4979;

    public C1691(String str, String str2, String str3, String str4, String str5) {
        this.f4975 = str;
        this.f4976 = str2;
        this.f4977 = str3;
        this.f4978 = str4;
        this.f4979 = str5;
    }

    public C1691(String str, String str2) {
        String str3 = "";
        this.f4975 = "";
        this.f4976 = "";
        this.f4977 = "";
        this.f4978 = "";
        this.f4979 = "";
        String strSubstring = str.substring(str.indexOf(" ") + 1, str.indexOf("("));
        String str4 = "L" + strSubstring.substring(0, strSubstring.lastIndexOf(".")).replaceAll("\\.", InternalZipConstants.ZIP_FILE_SEPARATOR) + ";";
        this.f4975 = str4;
        C3069.m8102(str4);
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(".") + 1, strSubstring.length());
        this.f4976 = strSubstring2;
        C3069.m8102(strSubstring2);
        String strSubstring3 = str.substring(str.indexOf("(") + 1, str.indexOf(")"));
        C3069.m8102(strSubstring3);
        String[] strArrSplit = strSubstring3.split(",");
        for (int i = 0; i < strArrSplit.length; i++) {
            String strM6978 = C2604.m6978(strArrSplit[i].trim());
            str3 = i == 0 ? strM6978 : str3 + ", " + strM6978;
        }
        this.f4977 = str3;
        C3069.m8102(str3);
        String strM69782 = C2604.m6978(str.substring(0, str.indexOf(" ")).trim());
        this.f4978 = strM69782;
        C3069.m8102(strM69782);
        this.f4979 = str2;
    }
}
