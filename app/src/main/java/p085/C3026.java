package p085;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import p030.C2517;
import p030.C2518;
import p037.C2604;

/* JADX INFO: renamed from: ʾˈ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3026 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean f9111 = false;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m8043(File file, String str, boolean z) throws IOException {
        C3069.m8102("disable component");
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
        c2517M6653.f6740.m6650(arrayList);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                c2517M6653.m6657(arrayList, new FileOutputStream(file));
                c2518.m6662();
                return;
            }
            if (iM6673 == 2) {
                int iM6664 = c2518.m6664();
                for (int i = 0; i < iM6664; i++) {
                    if (c2518.m6666(i).equals("name") && c2518.m6670(i) == 3) {
                        try {
                            String strM6669 = c2518.m6669(i);
                            if (!strM6669.equals("") && strM6669.equals(str.replace("chelpus_", "").replace("disabled_", ""))) {
                                C3069.m8102("Found component:" + strM6669);
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (((String) arrayList.get(i2)).equals(strM6669)) {
                                        if (z && strM6669.replace("chelpus_", "").startsWith("disabled_")) {
                                            arrayList.set(i2, strM6669.replace("disabled_", ""));
                                        } else if (!z) {
                                            arrayList.set(i2, "disabled_" + strM6669.replace("chelpus_", "").replace("disabled_", ""));
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean m8044(File file, String str) throws IOException {
        f9111 = false;
        C3069.m8102("changeProvidersAndPermissions");
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
        c2517M6653.f6740.m6650(arrayList);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                c2517M6653.m6657(arrayList, new FileOutputStream(file));
                c2518.m6662();
                return f9111;
            }
            if (iM6673 == 2) {
                if (c2518.m6672().equals("permission")) {
                    int iM6664 = c2518.m6664();
                    for (int i = 0; i < iM6664; i++) {
                        if (c2518.m6670(i) == 3 && c2518.m6666(i).equals("name")) {
                            try {
                                String strM6669 = c2518.m6669(i);
                                if (!strM6669.contains(str)) {
                                    String strM7292 = C2604.m7292(strM6669);
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= arrayList.size()) {
                                            break;
                                        }
                                        if (((String) arrayList.get(i2)).equals(strM6669)) {
                                            arrayList.set(i2, strM7292);
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
                if (c2518.m6672().equals("provider")) {
                    int iM66642 = c2518.m6664();
                    for (int i3 = 0; i3 < iM66642; i3++) {
                        if (c2518.m6670(i3) == 3 && c2518.m6666(i3).equals("authorities")) {
                            try {
                                String strM66692 = c2518.m6669(i3);
                                String strM72922 = "";
                                if (strM66692.contains(";")) {
                                    String[] strArrSplit = strM66692.split(";");
                                    if (strArrSplit != null && strArrSplit.length > 0) {
                                        strM72922 = strArrSplit[0].contains(str) ? strArrSplit[0] : C2604.m7292(strArrSplit[0]);
                                        for (int i4 = 1; i4 < strArrSplit.length; i4++) {
                                            strM72922 = strArrSplit[i4].contains(str) ? strM72922 + ";" + strArrSplit[i4] : strM72922 + ";" + C2604.m7292(strArrSplit[i4]);
                                        }
                                    }
                                } else {
                                    strM72922 = strM66692.contains(str) ? strM66692 : C2604.m7292(strM66692);
                                }
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= arrayList.size()) {
                                        break;
                                    }
                                    if (((String) arrayList.get(i5)).equals(strM66692)) {
                                        arrayList.set(i5, strM72922);
                                        f9111 = true;
                                        break;
                                    }
                                    i5++;
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean m8045(File file) throws IOException {
        f9111 = false;
        C3069.m8102("changeSharedUser");
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
        c2517M6653.f6740.m6650(arrayList);
        c2517M6653.m6657(arrayList, new FileOutputStream(file));
        c2518.m6662();
        C2517 c2517M66532 = C2517.m6653(new FileInputStream(file));
        C2518 c25182 = new C2518();
        c25182.m6674(new ByteArrayInputStream(c2517M66532.m6655()), c2517M66532.f6740);
        ArrayList arrayList2 = new ArrayList(c2517M66532.f6740.m6648());
        c2517M66532.f6740.m6650(arrayList2);
        while (true) {
            int iM6673 = c25182.m6673();
            if (iM6673 == 1) {
                c2517M66532.m6657(arrayList2, new FileOutputStream(file));
                c25182.m6662();
                return f9111;
            }
            if (iM6673 == 2 && c25182.m6672().equals("manifest")) {
                int iM6664 = c25182.m6664();
                for (int i = 0; i < iM6664; i++) {
                    if (c25182.m6666(i).equals("sharedUserId")) {
                        try {
                            byte[] bArrM6655 = c2517M66532.m6655();
                            int iM6665 = c25182.f6744 + (c25182.m6665() * 4 * i);
                            m8046(bArrM6655, iM6665 + 8, c2517M66532.f6740.m6648());
                            m8046(bArrM6655, iM6665 + 16, c2517M66532.f6740.m6648());
                            String strM6669 = c25182.m6669(i);
                            C3069.m8102("modify sharedUserID");
                            arrayList2.add(C2604.m7292(strM6669));
                            c2517M66532.m6657(arrayList2, new FileOutputStream(file));
                            break;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static void m8046(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >>> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >>> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m8047(File file, String str, String str2) throws IOException {
        int i;
        boolean z;
        char c = 0;
        f9111 = false;
        C3069.m8102("changePackageName");
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
        c2517M6653.f6740.m6650(arrayList);
        while (true) {
            int iM6673 = c2518.m6673();
            i = 2;
            z = true;
            if (iM6673 == 1) {
                break;
            }
            if (iM6673 == 2) {
                int iM6664 = c2518.m6664();
                for (int i2 = 0; i2 < iM6664; i2++) {
                    if (c2518.m6670(i2) == 3 && c2518.m6669(i2).startsWith(".") && c2518.m6666(i2).equals("name")) {
                        String strM6669 = c2518.m6669(i2);
                        String str3 = str + strM6669;
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            if (((String) arrayList.get(i3)).equals(strM6669)) {
                                arrayList.set(i3, str3);
                                f9111 = true;
                            }
                        }
                    }
                }
            }
        }
        c2517M6653.m6657(arrayList, new FileOutputStream(file));
        c2518.m6662();
        C2517 c2517M66532 = C2517.m6653(new FileInputStream(file));
        C2518 c25182 = new C2518();
        c25182.m6674(new ByteArrayInputStream(c2517M66532.m6655()), c2517M66532.f6740);
        ArrayList arrayList2 = new ArrayList(c2517M66532.f6740.m6648());
        c2517M66532.f6740.m6650(arrayList2);
        while (true) {
            int iM66732 = c25182.m6673();
            if (iM66732 == z) {
                c2517M66532.m6657(arrayList2, new FileOutputStream(file));
                c25182.m6662();
                return f9111;
            }
            if (iM66732 == i) {
                if (c25182.m6672().equals("manifest")) {
                    int iM66642 = c25182.m6664();
                    for (int i4 = 0; i4 < iM66642; i4++) {
                        if (c25182.m6666(i4).equals("package")) {
                            try {
                                String strM66692 = c25182.m6669(i4);
                                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                    if (((String) arrayList2.get(i5)).equals(strM66692)) {
                                        try {
                                            arrayList2.set(i5, strM66692.replaceAll(str, str2));
                                            f9111 = z;
                                            break;
                                        } catch (Throwable th) {
                                            th = th;
                                            th.printStackTrace();
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                if (c25182.m6672().equals("permission")) {
                    int iM66643 = c25182.m6664();
                    for (int i6 = 0; i6 < iM66643; i6++) {
                        if (c25182.m6670(i6) == 3 && c25182.m6666(i6).equals("name")) {
                            try {
                                String strM66693 = c25182.m6669(i6);
                                String strM7292 = C2604.m7292(strM66693);
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= arrayList2.size()) {
                                        break;
                                    }
                                    if (((String) arrayList2.get(i7)).equals(strM66693)) {
                                        arrayList2.set(i7, strM7292);
                                        break;
                                    }
                                    i7++;
                                }
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                    }
                }
                if (c25182.m6672().equals("provider")) {
                    int iM66644 = c25182.m6664();
                    int i8 = 0;
                    while (i8 < iM66644) {
                        if (c25182.m6670(i8) == 3 && c25182.m6666(i8).equals("authorities")) {
                            try {
                                String strM66694 = c25182.m6669(i8);
                                String strM72922 = "";
                                if (strM66694.contains(";")) {
                                    String[] strArrSplit = strM66694.split(";");
                                    if (strArrSplit != null && strArrSplit.length > 0) {
                                        strM72922 = C2604.m7292(strArrSplit[c]);
                                        for (int i9 = 1; i9 < strArrSplit.length; i9++) {
                                            strM72922 = strM72922 + ";" + C2604.m7292(strArrSplit[i9]);
                                        }
                                    }
                                } else {
                                    strM72922 = C2604.m7292(strM66694);
                                }
                                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                                    if (((String) arrayList2.get(i10)).equals(strM66694)) {
                                        arrayList2.set(i10, strM72922);
                                        try {
                                            f9111 = true;
                                            break;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th.printStackTrace();
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                        i8++;
                        c = 0;
                    }
                }
                i = 2;
                z = true;
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m8048(File file, ArrayList<String> arrayList, ArrayList<String> arrayList2) throws IOException {
        C3069.m8102("disable permissions and activities");
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        ArrayList arrayList3 = new ArrayList(c2517M6653.f6740.m6648());
        c2517M6653.f6740.m6650(arrayList3);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                c2517M6653.m6657(arrayList3, new FileOutputStream(file));
                c2518.m6662();
                return;
            }
            if (iM6673 == 2) {
                int i = 3;
                if (c2518.m6672().equals("uses-permission")) {
                    int iM6664 = c2518.m6664();
                    for (int i2 = 0; i2 < iM6664; i2++) {
                        if (c2518.m6666(i2).equals("name") && c2518.m6670(i2) == 3) {
                            try {
                                String strM6669 = c2518.m6669(i2);
                                for (String str : arrayList) {
                                    if (!strM6669.equals("") && strM6669.contains(str)) {
                                        C3069.m8102("Found permission:" + strM6669);
                                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                            if (((String) arrayList3.get(i3)).equals(strM6669)) {
                                                if (strM6669.replace("chelpus_", "").startsWith("disabled_")) {
                                                    arrayList3.set(i3, strM6669.replace("disabled_", ""));
                                                } else {
                                                    arrayList3.set(i3, "disabled_" + strM6669);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
                if (c2518.m6672().equals("activity") || c2518.m6672().equals("activity-alias")) {
                    int iM66642 = c2518.m6664();
                    int i4 = 0;
                    while (i4 < iM66642) {
                        if (c2518.m6670(i4) == i && c2518.m6666(i4).equals("name")) {
                            try {
                                String strM66692 = c2518.m6669(i4);
                                for (String str2 : arrayList2) {
                                    if (!strM66692.equals("") && str2.replace("chelpus_", "").contains(strM66692)) {
                                        C3069.m8102("Found activity:" + str2);
                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                            if (((String) arrayList3.get(i5)).equals(strM66692)) {
                                                if (strM66692.replace("chelpus_", "").startsWith("disabled_")) {
                                                    arrayList3.set(i5, strM66692.replace("disabled_", ""));
                                                } else {
                                                    arrayList3.set(i5, "disabled_" + strM66692);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        i4++;
                        i = 3;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public String[] m8049(File file) throws IOException {
        ArrayList arrayList = new ArrayList();
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                c2518.m6662();
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                return strArr;
            }
            if (iM6673 == 2 && c2518.m6672().equals("permission")) {
                int iM6664 = c2518.m6664();
                for (int i = 0; i < iM6664; i++) {
                    if (c2518.m6666(i).equals("name")) {
                        try {
                            if (c2518.m6669(i) != null && !c2518.m6669(i).equals("")) {
                                C3069.m8102("permission add:" + c2518.m6669(i));
                                arrayList.add(c2518.m6669(i));
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public String[] m8050(File file) throws IOException {
        ArrayList arrayList = new ArrayList();
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                c2518.m6662();
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                return strArr;
            }
            if (iM6673 == 2 && c2518.m6672().equals("provider")) {
                int iM6664 = c2518.m6664();
                for (int i = 0; i < iM6664; i++) {
                    if (c2518.m6666(i).equals("authorities")) {
                        try {
                            if (c2518.m6669(i) != null && !c2518.m6669(i).equals("")) {
                                C3069.m8102("provider autorities add:" + c2518.m6669(i));
                                arrayList.add(c2518.m6669(i));
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
    }
}
