package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1658 {

    /* JADX INFO: renamed from: javaroot.utils.ʻᵔ$ʻ, reason: contains not printable characters */
    class C1659 {
        C1659() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1659());
        String str = strArr[0];
        if (str == null) {
            str = "";
        }
        if (!str.equals("none")) {
            try {
                String str2 = str + "/files/supersu.cfg";
                String str3 = str + "/shared_prefs/eu.chainfire.supersu_preferences.xml";
                if (new File(str2).exists()) {
                    String strM7219 = C2604.m7219(new File(str2));
                    if (strM7219.contains("enablemountnamespaceseparation=1")) {
                        PrintStream printStream = System.out;
                        printStream.println("Mount name space separation in SuperSu detected.");
                        printStream.println("Try disable.");
                        C2604.m7250(new File(str2), strM7219.replace("enablemountnamespaceseparation=1", "enablemountnamespaceseparation=0"));
                        printStream.println("supersu.cfg fixed.");
                        if (new File(str3).exists()) {
                            String strM72192 = C2604.m7219(new File(str3));
                            if (strM72192.contains("<boolean name=\"config_default_enablemountnamespaceseparation\" value=\"true\" />")) {
                                printStream.println("Try disable to prefs.");
                                C2604.m7250(new File(str3), strM72192.replace("<boolean name=\"config_default_enablemountnamespaceseparation\" value=\"true\" />", "<boolean name=\"config_default_enablemountnamespaceseparation\" value=\"false\" />"));
                                printStream.println("supersu prefs fixed.");
                                C2604.m7220();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        C2604.m7016();
    }
}
