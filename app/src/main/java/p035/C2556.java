package p035;

import android.R;
import android.util.Base64;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.DexFileFactory;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import p005.C1946;
import p005.C1962;
import p005.C1963;
import p029.C2515;
import p030.C2517;
import p030.C2518;
import p031.C2521;
import p031.C2522;
import p037.C2604;
import p038.C2692;
import p085.C3069;
import ru.aaaaabai.installer.PkgName;
import sun.security.pkcs.PKCS7;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʼˊ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2556 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String f6943 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f6944 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static String f6945 = "cc.binmt.signature.PmsHookApplication";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String f6946 = "cc/binmt/signature/PmsHookApplication";

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static String f6947 = "Lcom/chelpus/utils/EmulUtils;";

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static String f6948 = "";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static String f6949 = "Lcom/chelpus/utils/XActivity;";

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static String f6950 = "";

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static String f6951 = "Lcc/binmt/signature/UnpackerApplication;";

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static String f6952 = "";

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static String f6953 = "Lcc/binmt/signature/LocalFileObserver;";

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String f6954 = "";

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static String f6955 = "Lcom/chelpus/utils/Parcel;";

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static String f6956 = "";

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static String f6957 = "Landroid/content/pn/SigningInfo;";

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static String f6958 = "";

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static boolean f6959 = false;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static boolean f6960 = true;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static ArrayList<String> f6961 = new ArrayList<>();

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    static int f6962 = R.attr.targetSdkVersion;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    static int f6963 = R.attr.minSdkVersion;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    static int f6964 = R.attr.compileSdkVersion;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    static int f6965 = R.attr.versionCode;

    /* JADX INFO: renamed from: ʼˊ.ʻ$ʻ, reason: contains not printable characters */
    class C2557 implements Comparator<File> {
        C2557() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            if (file.getName().equals(file2.getName())) {
                return 0;
            }
            if (file.getName().length() < file2.getName().length()) {
                return -1;
            }
            if (file.getName().length() > file2.getName().length()) {
                return 1;
            }
            if (file.getName().length() == file2.getName().length()) {
                return file.getName().compareTo(file2.getName());
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ʼ, reason: contains not printable characters */
    class C2558 extends ArrayList<String[]> {
        C2558() {
            add(new String[]{C2556.f6957, C2556.f6958});
            add(new String[]{"### Signatures Data ###", Base64.encodeToString(C3069.f9226, 0).replace("\n", "")});
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ʽ, reason: contains not printable characters */
    class C2559 extends ArrayList<String[]> {
        C2559() {
            add(new String[]{C2556.f6947, C2556.f6948});
            add(new String[]{"### pkgName ###", PkgName.getPkgName()});
            add(new String[]{"### public key ###", C2604.f7081});
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ʾ, reason: contains not printable characters */
    class C2560 extends ArrayList<String[]> {
        C2560() {
            add(new String[]{C2556.f6949, C2556.f6950});
            add(new String[]{"### pkgName ###", PkgName.getPkgName()});
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ʿ, reason: contains not printable characters */
    class C2561 extends ArrayList<String[]> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f6966;

        C2561(String str) {
            this.f6966 = str;
            add(new String[]{C2556.f6955, C2556.f6956});
            add(new String[]{"%%%LICENSE_DATA%%%", str});
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ˆ, reason: contains not printable characters */
    class C2562 extends ArrayList<String[]> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C2692 f6967;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f6968;

        C2562(C2692 c2692, String str) {
            this.f6967 = c2692;
            this.f6968 = str;
            add(new String[]{"Lcc/binmt/signature/CustomPatchApplier;", "L" + C2556.f6946 + ";"});
            add(new String[]{"Lcc/binmt/signature/CustomPatchApplier$1;", "L" + C2556.f6946 + "$1;"});
            if (c2692.f7290) {
                add(new String[]{"### preferences edit data ###", c2692.f7293});
            }
            if (c2692.f7292) {
                add(new String[]{"### assets files for save ###", c2692.f7291});
            }
            String str2 = C3069.f9225;
            if (str2 != null) {
                add(new String[]{"Landroid/app/Application;", str2});
            }
            if (c2692.f7282) {
                add(new String[]{"### Signatures Data ###", Base64.encodeToString(C3069.f9226, 0).replace("\n", "")});
            }
            if (c2692.f7284) {
                add(new String[]{"### Signatures Data ###", Base64.encodeToString(C3069.f9226, 0).replace("\n", "")});
                add(new String[]{"### asset file ###", str});
            }
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ˈ, reason: contains not printable characters */
    class C2563 extends ArrayList<String[]> {
        C2563() {
            add(new String[]{"Lcc/binmt/signature/PmsHookApplication;", "L" + C2556.f6946 + ";"});
            String str = C3069.f9225;
            if (str != null) {
                add(new String[]{"Landroid/app/Application;", str});
            }
            add(new String[]{"### Signatures Data ###", Base64.encodeToString(C3069.f9226, 0).replace("\n", "")});
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ˉ, reason: contains not printable characters */
    class C2564 extends ArrayList<String[]> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f6969;

        C2564(String str) {
            this.f6969 = str;
            add(new String[]{"Lcc/binmt/signature/PmsDexHookApplication;", "L" + C2556.f6946 + ";"});
            String str2 = C3069.f9225;
            if (str2 != null) {
                add(new String[]{"Landroid/app/Application;", str2});
            }
            add(new String[]{"### Signatures Data ###", Base64.encodeToString(C3069.f9226, 0).replace("\n", "")});
            add(new String[]{"### asset file ###", str});
        }
    }

    /* JADX INFO: renamed from: ʼˊ.ʻ$ˊ, reason: contains not printable characters */
    class C2565 extends ArrayList<String[]> {
        C2565() {
            add(new String[]{C2556.f6951, C2556.f6952});
            add(new String[]{C2556.f6953, C2556.f6954});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x05fb A[PHI: r14
  0x05fb: PHI (r14v8 ʻﹳ.ᐧᐧ) = (r14v7 ʻﹳ.ᐧᐧ), (r14v24 ʻﹳ.ᐧᐧ) binds: [B:134:0x043c, B:138:0x044b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0931 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0028, B:5:0x002d, B:8:0x0034, B:10:0x003a, B:11:0x0059, B:13:0x005f, B:17:0x0074, B:18:0x0080, B:20:0x0086, B:22:0x0090, B:24:0x009a, B:26:0x00a8, B:28:0x00b4, B:40:0x00e8, B:43:0x00ee, B:46:0x00fa, B:51:0x010a, B:53:0x012e, B:54:0x0138, B:55:0x0141, B:58:0x0147, B:60:0x0153, B:63:0x0161, B:33:0x00c5, B:35:0x00cf, B:37:0x00db, B:67:0x0188, B:70:0x018d, B:73:0x0193, B:77:0x019d, B:80:0x01cf, B:82:0x01de, B:84:0x01e6, B:85:0x0216, B:86:0x0240, B:88:0x0246, B:90:0x024e, B:91:0x0274, B:92:0x027c, B:94:0x0282, B:100:0x02b6, B:101:0x02bf, B:103:0x02c3, B:105:0x02cb, B:108:0x032c, B:109:0x0354, B:111:0x035a, B:113:0x0362, B:114:0x0388, B:115:0x0390, B:117:0x0396, B:118:0x03bc, B:119:0x03e3, B:121:0x03e9, B:123:0x03f1, B:124:0x03f5, B:125:0x03fd, B:127:0x0403, B:107:0x02d3, B:128:0x0429, B:130:0x042d, B:133:0x0433, B:136:0x0440, B:137:0x0449, B:139:0x044d, B:141:0x0455, B:142:0x0482, B:143:0x0583, B:145:0x0589, B:147:0x0591, B:148:0x05bb, B:149:0x05c7, B:151:0x05cd, B:155:0x05ff, B:158:0x0609, B:207:0x0794, B:209:0x0798, B:212:0x07a0, B:213:0x07a9, B:214:0x07d1, B:216:0x07d7, B:221:0x07e3, B:222:0x07ea, B:224:0x07ee, B:227:0x07f6, B:228:0x0800, B:229:0x086e, B:231:0x0874, B:236:0x0880, B:239:0x088b, B:240:0x0894, B:242:0x0898, B:243:0x0917, B:245:0x091d, B:247:0x0929, B:250:0x0931, B:251:0x093a, B:252:0x093e, B:254:0x0944, B:255:0x094e, B:163:0x061b, B:166:0x0623, B:167:0x062c, B:169:0x0635, B:170:0x0676, B:172:0x067a, B:174:0x0688, B:176:0x0692, B:178:0x0695, B:180:0x069b, B:182:0x06a7, B:184:0x06ad, B:186:0x06bc, B:189:0x071f, B:193:0x0734, B:196:0x0743, B:197:0x076b, B:199:0x0771, B:204:0x0781, B:194:0x073c, B:217:0x07dd, B:232:0x087a, B:200:0x0777), top: B:259:0x0028, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0944 A[Catch: all -> 0x0030, LOOP:13: B:252:0x093e->B:254:0x0944, LOOP_END, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0028, B:5:0x002d, B:8:0x0034, B:10:0x003a, B:11:0x0059, B:13:0x005f, B:17:0x0074, B:18:0x0080, B:20:0x0086, B:22:0x0090, B:24:0x009a, B:26:0x00a8, B:28:0x00b4, B:40:0x00e8, B:43:0x00ee, B:46:0x00fa, B:51:0x010a, B:53:0x012e, B:54:0x0138, B:55:0x0141, B:58:0x0147, B:60:0x0153, B:63:0x0161, B:33:0x00c5, B:35:0x00cf, B:37:0x00db, B:67:0x0188, B:70:0x018d, B:73:0x0193, B:77:0x019d, B:80:0x01cf, B:82:0x01de, B:84:0x01e6, B:85:0x0216, B:86:0x0240, B:88:0x0246, B:90:0x024e, B:91:0x0274, B:92:0x027c, B:94:0x0282, B:100:0x02b6, B:101:0x02bf, B:103:0x02c3, B:105:0x02cb, B:108:0x032c, B:109:0x0354, B:111:0x035a, B:113:0x0362, B:114:0x0388, B:115:0x0390, B:117:0x0396, B:118:0x03bc, B:119:0x03e3, B:121:0x03e9, B:123:0x03f1, B:124:0x03f5, B:125:0x03fd, B:127:0x0403, B:107:0x02d3, B:128:0x0429, B:130:0x042d, B:133:0x0433, B:136:0x0440, B:137:0x0449, B:139:0x044d, B:141:0x0455, B:142:0x0482, B:143:0x0583, B:145:0x0589, B:147:0x0591, B:148:0x05bb, B:149:0x05c7, B:151:0x05cd, B:155:0x05ff, B:158:0x0609, B:207:0x0794, B:209:0x0798, B:212:0x07a0, B:213:0x07a9, B:214:0x07d1, B:216:0x07d7, B:221:0x07e3, B:222:0x07ea, B:224:0x07ee, B:227:0x07f6, B:228:0x0800, B:229:0x086e, B:231:0x0874, B:236:0x0880, B:239:0x088b, B:240:0x0894, B:242:0x0898, B:243:0x0917, B:245:0x091d, B:247:0x0929, B:250:0x0931, B:251:0x093a, B:252:0x093e, B:254:0x0944, B:255:0x094e, B:163:0x061b, B:166:0x0623, B:167:0x062c, B:169:0x0635, B:170:0x0676, B:172:0x067a, B:174:0x0688, B:176:0x0692, B:178:0x0695, B:180:0x069b, B:182:0x06a7, B:184:0x06ad, B:186:0x06bc, B:189:0x071f, B:193:0x0734, B:196:0x0743, B:197:0x076b, B:199:0x0771, B:204:0x0781, B:194:0x073c, B:217:0x07dd, B:232:0x087a, B:200:0x0777), top: B:259:0x0028, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019b A[PHI: r14 r17
  0x019b: PHI (r14v2 boolean) = (r14v1 boolean), (r14v34 boolean) binds: [B:66:0x0186, B:74:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x019b: PHI (r17v2 boolean) = (r17v1 boolean), (r17v4 boolean) binds: [B:66:0x0186, B:74:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p023.C2288 m6889(java.io.File r32, p038.C2692 r33, boolean r34, java.util.ArrayList<p005.C1946> r35, java.io.File r36) {
        /*
            Method dump skipped, instruction units count: 2391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p035.C2556.m6889(java.io.File, ʼˏ.ʼ, boolean, java.util.ArrayList, java.io.File):ʻﹳ.ᐧᐧ");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m6890() {
        String strM7113 = C2604.m7113(2);
        String strM71132 = C2604.m7113(5);
        String strM71133 = C2604.m7113(9);
        String strM71134 = C2604.m7113(18);
        f6945 = strM7113 + "." + strM71132 + "." + strM71133 + "." + strM71134;
        f6946 = strM7113 + InternalZipConstants.ZIP_FILE_SEPARATOR + strM71132 + InternalZipConstants.ZIP_FILE_SEPARATOR + strM71133 + InternalZipConstants.ZIP_FILE_SEPARATOR + strM71134;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static byte[] m6891(File file) throws Exception {
        C2522 c2522 = new C2522(file);
        Enumeration<C2521> enumerationM6714 = c2522.m6714();
        while (enumerationM6714.hasMoreElements()) {
            C2521 c2521NextElement = enumerationM6714.nextElement();
            String upperCase = c2521NextElement.getName().toUpperCase();
            if (upperCase.startsWith("META-INF/") && (upperCase.endsWith(".RSA") || upperCase.endsWith(".DSA"))) {
                X509Certificate[] certificates = new PKCS7(C2515.m6641(c2522.m6716(c2521NextElement))).getCertificates();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.write(certificates.length);
                int i = 0;
                while (i < certificates.length) {
                    byte[] encoded = certificates[i].getEncoded();
                    String strReplace = Base64.encodeToString(encoded, 0).replace("\n", "");
                    if (strReplace.equals("MIIEqDCCA5CgAwIBAgIJAJNurL4H8gHfMA0GCSqGSIb3DQEBBQUAMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTAeFw0wODAyMjkwMTMzNDZaFw0zNTA3MTcwMTMzNDZaMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTCCASAwDQYJKoZIhvcNAQEBBQADggENADCCAQgCggEBANaTGQTexgskse3HYuDZ2CU+Ps1s6x3i/waMqOi8qM1r03hupwqnbOYOuw+ZNVn/2T53qUPn6D1LZLjk/qLT5lbx4meoG7+yMLV4wgRDvkxyGLhG9SEVhvA4oU6Jwr44f46+z4/Kw9oe4zDJ6pPQp8PcSvNQIg1QCAcy4ICXF+5qBTNZ5qaU7Cyz8oSgpGbIepTYOzEJOmc3Li9kEsBubULxWBjf/gOBzAzURNps3cO4JFgZSAGzJWQTT7/emMkod0jb9WdqVA2BVMi7yge54kdVMxHEa5r3b97szI5p58ii0I54JiCUP5lyfTwE/nKZHZnfm644oLIXf6MdW2r+6R8CAQOjgfwwgfkwHQYDVR0OBBYEFEhZAFY9JyxGrhGGBaR0GawJyowRMIHJBgNVHSMEgcEwgb6AFEhZAFY9JyxGrhGGBaR0GawJyowRoYGapIGXMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbYIJAJNurL4H8gHfMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADggEBAHqvlozrUMRBBVEY0NqrrwFbinZaJ6cVosK0TyIUFf/azgMJWr+kLfcHCHJsIGnlw27drgQAvilFLAhLwn62oX6snb4YLCBOsVMR9FXYJLZW2+TcIkCRLXWG/oiVHQGo/rWuWkJgU134NDEFJCJGjDbiLCpe+ZTWHdcwauTJ9pUbo8EvHRkU3cYfGmLaLfgn9gP+pWA7LFQNvXwBnDa6sppCccEX31I828XzgXpJ4O+mDL1/dBd+ek8ZPUP0IgdyZm5MTYPhvVqGCHzzTy3sIeJFymwrsBbmg2OAUNLEMO6nwmocSdN2ClirfxqCzJOLSDE4QyS9BAH6EhY6UFcOaE0=") || strReplace.equals("MIIDkKADAgECAgkAk26svgfyAd8wDQYJKoZIhvcNAQEFBQAwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMB4XDTA4MDIyOTAxMzM0NloXDTM1MDcxNzAxMzM0NlowgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMIIBIDANBgkqhkiG9w0BAQEFAAOCAQ0AMIIBCAKCAQEA1pMZBN7GCySx7cdi4NnYJT4+zWzrHeL/Boyo6LyozWvTeG6nCqds5g67D5k1Wf/ZPnepQ+foPUtkuOT+otPmVvHiZ6gbv7IwtXjCBEO+THIYuEb1IRWG8DihTonCvjh/jr7Pj8rD2h7jMMnqk9Cnw9xK81AiDVAIBzLggJcX7moFM1nmppTsLLPyhKCkZsh6lNg7MQk6ZzcuL2QSwG5tQvFYGN/+A4HMDNRE2mzdw7gkWBlIAbMlZBNPv96YySh3SNv1Z2pUDYFUyLvKB7niR1UzEcRrmvdv3uzMjmnnyKLQjngmIJQ/mXJ9PAT+cpkdmd+brjigshd/ox1bav7pHwIBA6OB/DCB+TAdBgNVHQ4EFgQUSFkAVj0nLEauEYYFpHQZrAnKjBEwgckGA1UdIwSBwTCBvoAUSFkAVj0nLEauEYYFpHQZrAnKjBGhgZqkgZcwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tggkAk26svgfyAd8wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQUFAAOCAQEAeq+WjOtQxEEFURjQ2quvAVuKdlonpxWiwrRPIhQV/9rOAwlav6Qt9wcIcmwgaeXDbt2uBAC+KUUsCEvCfrahfqydvhgsIE6xUxH0Vdgktlbb5NwiQJEtdYb+iJUdAaj+ta5aQmBTXfg0MQUkIkaMNuIsKl75lNYd1zBq5Mn2lRujwS8dGRTdxh8aYtot+Cf2A/6lYDssVA29fAGcNrqymkJxwRffUjzbxfOBekng76YMvX90F356Txk9Q/QiB3JmbkxNg+G9WoYIfPNPLewh4kXKbCuwFuaDY4BQ0sQw7qfCahxJ03YKWKt/GoLMk4tIMThDJL0EAfoSFjpQVw5oTQ==")) {
                        throw new Exception("Signature is test, skip integrate code to apk.");
                    }
                    System.out.printf("  --SignatureHash[%d]: %08x\n", Integer.valueOf(i), Integer.valueOf(Arrays.hashCode(encoded)));
                    dataOutputStream.writeInt(encoded.length);
                    dataOutputStream.write(encoded);
                    i++;
                    certificates = certificates;
                }
                C3069.f9226 = byteArrayOutputStream.toByteArray();
                return byteArrayOutputStream.toByteArray();
            }
        }
        try {
            List<X509Certificate> listM7133 = C2604.m7133(file);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            dataOutputStream2.write(listM7133.size());
            for (int i2 = 0; i2 < listM7133.size(); i2++) {
                byte[] encoded2 = listM7133.get(i2).getEncoded();
                String strReplace2 = Base64.encodeToString(encoded2, 0).replace("\n", "");
                if (strReplace2.equals("MIIEqDCCA5CgAwIBAgIJAJNurL4H8gHfMA0GCSqGSIb3DQEBBQUAMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTAeFw0wODAyMjkwMTMzNDZaFw0zNTA3MTcwMTMzNDZaMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbTCCASAwDQYJKoZIhvcNAQEBBQADggENADCCAQgCggEBANaTGQTexgskse3HYuDZ2CU+Ps1s6x3i/waMqOi8qM1r03hupwqnbOYOuw+ZNVn/2T53qUPn6D1LZLjk/qLT5lbx4meoG7+yMLV4wgRDvkxyGLhG9SEVhvA4oU6Jwr44f46+z4/Kw9oe4zDJ6pPQp8PcSvNQIg1QCAcy4ICXF+5qBTNZ5qaU7Cyz8oSgpGbIepTYOzEJOmc3Li9kEsBubULxWBjf/gOBzAzURNps3cO4JFgZSAGzJWQTT7/emMkod0jb9WdqVA2BVMi7yge54kdVMxHEa5r3b97szI5p58ii0I54JiCUP5lyfTwE/nKZHZnfm644oLIXf6MdW2r+6R8CAQOjgfwwgfkwHQYDVR0OBBYEFEhZAFY9JyxGrhGGBaR0GawJyowRMIHJBgNVHSMEgcEwgb6AFEhZAFY9JyxGrhGGBaR0GawJyowRoYGapIGXMIGUMQswCQYDVQQGEwJVUzETMBEGA1UECBMKQ2FsaWZvcm5pYTEWMBQGA1UEBxMNTW91bnRhaW4gVmlldzEQMA4GA1UEChMHQW5kcm9pZDEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDEiMCAGCSqGSIb3DQEJARYTYW5kcm9pZEBhbmRyb2lkLmNvbYIJAJNurL4H8gHfMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADggEBAHqvlozrUMRBBVEY0NqrrwFbinZaJ6cVosK0TyIUFf/azgMJWr+kLfcHCHJsIGnlw27drgQAvilFLAhLwn62oX6snb4YLCBOsVMR9FXYJLZW2+TcIkCRLXWG/oiVHQGo/rWuWkJgU134NDEFJCJGjDbiLCpe+ZTWHdcwauTJ9pUbo8EvHRkU3cYfGmLaLfgn9gP+pWA7LFQNvXwBnDa6sppCccEX31I828XzgXpJ4O+mDL1/dBd+ek8ZPUP0IgdyZm5MTYPhvVqGCHzzTy3sIeJFymwrsBbmg2OAUNLEMO6nwmocSdN2ClirfxqCzJOLSDE4QyS9BAH6EhY6UFcOaE0=") || strReplace2.equals("MIIDkKADAgECAgkAk26svgfyAd8wDQYJKoZIhvcNAQEFBQAwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMB4XDTA4MDIyOTAxMzM0NloXDTM1MDcxNzAxMzM0NlowgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMIIBIDANBgkqhkiG9w0BAQEFAAOCAQ0AMIIBCAKCAQEA1pMZBN7GCySx7cdi4NnYJT4+zWzrHeL/Boyo6LyozWvTeG6nCqds5g67D5k1Wf/ZPnepQ+foPUtkuOT+otPmVvHiZ6gbv7IwtXjCBEO+THIYuEb1IRWG8DihTonCvjh/jr7Pj8rD2h7jMMnqk9Cnw9xK81AiDVAIBzLggJcX7moFM1nmppTsLLPyhKCkZsh6lNg7MQk6ZzcuL2QSwG5tQvFYGN/+A4HMDNRE2mzdw7gkWBlIAbMlZBNPv96YySh3SNv1Z2pUDYFUyLvKB7niR1UzEcRrmvdv3uzMjmnnyKLQjngmIJQ/mXJ9PAT+cpkdmd+brjigshd/ox1bav7pHwIBA6OB/DCB+TAdBgNVHQ4EFgQUSFkAVj0nLEauEYYFpHQZrAnKjBEwgckGA1UdIwSBwTCBvoAUSFkAVj0nLEauEYYFpHQZrAnKjBGhgZqkgZcwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tggkAk26svgfyAd8wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQUFAAOCAQEAeq+WjOtQxEEFURjQ2quvAVuKdlonpxWiwrRPIhQV/9rOAwlav6Qt9wcIcmwgaeXDbt2uBAC+KUUsCEvCfrahfqydvhgsIE6xUxH0Vdgktlbb5NwiQJEtdYb+iJUdAaj+ta5aQmBTXfg0MQUkIkaMNuIsKl75lNYd1zBq5Mn2lRujwS8dGRTdxh8aYtot+Cf2A/6lYDssVA29fAGcNrqymkJxwRffUjzbxfOBekng76YMvX90F356Txk9Q/QiB3JmbkxNg+G9WoYIfPNPLewh4kXKbCuwFuaDY4BQ0sQw7qfCahxJ03YKWKt/GoLMk4tIMThDJL0EAfoSFjpQVw5oTQ==")) {
                    throw new Exception("Signature is test, skip integrate code to apk.");
                }
                System.out.printf("  --SignatureHash[%d]: %08x\n", Integer.valueOf(i2), Integer.valueOf(Arrays.hashCode(encoded2)));
                dataOutputStream2.writeInt(encoded2.length);
                dataOutputStream2.write(encoded2);
            }
            C3069.f9226 = byteArrayOutputStream2.toByteArray();
            return byteArrayOutputStream2.toByteArray();
        } catch (Throwable th) {
            th.printStackTrace();
            throw new Exception("META-INF/XXX.RSA (DSA) file not found.");
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m6892(C1946 c1946) {
        Iterator<? extends C1962> it = c1946.getFields().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static int m6893(C1946 c1946) {
        Iterator<? extends C1963> it = c1946.getMethods().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static byte[] m6894(File file) throws IOException {
        boolean z = false;
        C3069.f9224 = false;
        C3069.f9225 = null;
        m6890();
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                throw new IOException();
            }
            if (iM6673 == 2) {
                if (c2518.m6672().equals("manifest")) {
                    int iM6664 = c2518.m6664();
                    for (int i = 0; i < iM6664; i++) {
                        if (c2518.m6666(i).equals("package")) {
                            f6943 = c2518.m6669(i);
                        }
                    }
                } else if (c2518.m6672().equals("application")) {
                    int iM66642 = c2518.m6664();
                    for (int i2 = 0; i2 < iM66642; i2++) {
                        if (c2518.m6667(i2) == 16842755) {
                            C3069.f9224 = true;
                            C3069.f9225 = c2518.m6669(i2);
                            int iM6648 = c2517M6653.f6740.m6648();
                            byte[] bArrM6655 = c2517M6653.m6655();
                            int iM6665 = c2518.f6744 + (c2518.m6665() * 4 * i2);
                            m6903(bArrM6655, iM6665 + 8, iM6648);
                            m6903(bArrM6655, iM6665 + 16, iM6648);
                            ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
                            c2517M6653.f6740.m6650(arrayList);
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                if (((String) arrayList.get(i3)).equals(C3069.f9225)) {
                                    if (C3069.f9225.startsWith("L")) {
                                        arrayList.set(i3, f6946);
                                    } else {
                                        arrayList.set(i3, f6945);
                                    }
                                }
                            }
                            c2517M6653.m6657(arrayList, new FileOutputStream(file));
                        }
                    }
                    if (!C3069.f9224) {
                        int iM66652 = c2518.f6744;
                        byte[] bArrM66552 = c2517M6653.m6655();
                        byte[] bArr = new byte[bArrM66552.length + (c2518.m6665() * 4)];
                        System.arraycopy(bArrM66552, 0, bArr, 0, iM66652);
                        System.arraycopy(bArrM66552, iM66652, bArr, (c2518.m6665() * 4) + iM66652, bArrM66552.length - iM66652);
                        int i4 = iM66652 - 32;
                        m6903(bArr, i4, m6901(bArr, i4) + (c2518.m6665() * 4));
                        m6903(bArr, iM66652 - 8, iM66642 + 1);
                        int iM6663 = c2518.m6663(R.attr.name);
                        if (iM6663 == -1) {
                            throw new IOException("idIndex == -1");
                        }
                        int i5 = 0;
                        while (true) {
                            if (i5 >= iM66642) {
                                z = true;
                                break;
                            }
                            if (c2518.m6667(i5) <= 16842755) {
                                i5++;
                            } else if (i5 != 0) {
                                System.arraycopy(bArr, (c2518.m6665() * 4) + iM66652, bArr, iM66652, c2518.m6665() * 4 * i5);
                                iM66652 += c2518.m6665() * 4 * i5;
                            }
                        }
                        if (z) {
                            System.arraycopy(bArr, (c2518.m6665() * 4) + iM66652, bArr, iM66652, c2518.m6665() * 4 * iM66642);
                            iM66652 += c2518.m6665() * 4 * iM66642;
                        }
                        m6903(bArr, iM66652, c2517M6653.f6740.m6647("http://schemas.android.com/apk/res/android"));
                        m6903(bArr, iM66652 + 4, iM6663);
                        m6903(bArr, iM66652 + 8, c2517M6653.f6740.m6648());
                        m6903(bArr, iM66652 + 12, 50331656);
                        m6903(bArr, iM66652 + 16, c2517M6653.f6740.m6648());
                        c2517M6653.m6656(bArr);
                    }
                    ArrayList arrayList2 = new ArrayList(c2517M6653.f6740.m6648());
                    c2517M6653.f6740.m6650(arrayList2);
                    arrayList2.add(f6945);
                    c2517M6653.m6657(arrayList2, new FileOutputStream(file));
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static byte[] m6895(File file, String str) throws IOException {
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
                c2517M6653.f6740.m6650(arrayList);
                arrayList.add(str);
                c2517M6653.m6657(arrayList, new FileOutputStream(file));
                return null;
            }
            if (iM6673 == 2 && (c2518.m6672().equals("application") || c2518.m6672().equals("activity"))) {
                int iM6664 = c2518.m6664();
                for (int i = 0; i < iM6664; i++) {
                    if (c2518.m6667(i) == 16842753) {
                        int iM6648 = c2517M6653.f6740.m6648();
                        byte[] bArrM6655 = c2517M6653.m6655();
                        int iM6665 = c2518.f6744 + (c2518.m6665() * 4 * i);
                        m6903(bArrM6655, iM6665 + 8, iM6648);
                        m6903(bArrM6655, iM6665 + 12, 50331656);
                        m6903(bArrM6655, iM6665 + 16, iM6648);
                        ArrayList arrayList2 = new ArrayList(c2517M6653.f6740.m6648());
                        c2517M6653.f6740.m6650(arrayList2);
                        c2517M6653.m6657(arrayList2, new FileOutputStream(file));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static byte[] m6896(File file, int i) throws IOException {
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                return null;
            }
            if (iM6673 == 2 && c2518.m6672().equals("manifest")) {
                int iM6664 = c2518.m6664();
                for (int i2 = 0; i2 < iM6664; i2++) {
                    if (c2518.m6667(i2) == f6964 || c2518.m6666(i2).equals("platformBuildVersionCode") || c2518.m6666(i2).equals("compileSdkVersion")) {
                        m6903(c2517M6653.m6655(), c2518.f6744 + (c2518.m6665() * 4 * i2) + 16, i);
                        ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
                        c2517M6653.f6740.m6650(arrayList);
                        c2517M6653.m6657(arrayList, new FileOutputStream(file));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static byte[] m6897(File file, int i) throws IOException {
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        boolean z = false;
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                return null;
            }
            if (iM6673 == 2) {
                if (c2518.m6672().equals("uses-sdk")) {
                    int iM6664 = c2518.m6664();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= iM6664) {
                            break;
                        }
                        if (c2518.m6667(i2) == f6963) {
                            m6903(c2517M6653.m6655(), c2518.f6744 + (c2518.m6665() * 4 * i2) + 16, i);
                            ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
                            c2517M6653.f6740.m6650(arrayList);
                            c2517M6653.m6657(arrayList, new FileOutputStream(file));
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (z) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static byte[] m6898(File file, int i) throws IOException {
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        boolean z = false;
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                return null;
            }
            if (iM6673 == 2) {
                if (c2518.m6672().equals("uses-sdk")) {
                    int iM6664 = c2518.m6664();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= iM6664) {
                            break;
                        }
                        C3069.m8102("id:" + c2518.m6667(i2) + " " + c2518.m6666(i2));
                        if (c2518.m6667(i2) == f6962) {
                            m6903(c2517M6653.m6655(), c2518.f6744 + (c2518.m6665() * 4 * i2) + 16, i);
                            ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
                            c2517M6653.f6740.m6650(arrayList);
                            c2517M6653.m6657(arrayList, new FileOutputStream(file));
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (z) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static byte[] m6899(File file, int i) throws IOException {
        C2517 c2517M6653 = C2517.m6653(new FileInputStream(file));
        C2518 c2518 = new C2518();
        c2518.m6674(new ByteArrayInputStream(c2517M6653.m6655()), c2517M6653.f6740);
        boolean z = false;
        while (true) {
            int iM6673 = c2518.m6673();
            if (iM6673 == 1) {
                return null;
            }
            C3069.m8102(c2518.m6672());
            C3069.m8102(c2518.m6671());
            if (iM6673 == 2) {
                if (c2518.m6672().equals("manifest")) {
                    int iM6664 = c2518.m6664();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= iM6664) {
                            break;
                        }
                        if (c2518.m6667(i2) == f6965) {
                            m6903(c2517M6653.m6655(), c2518.f6744 + (c2518.m6665() * 4 * i2) + 16, i);
                            ArrayList arrayList = new ArrayList(c2517M6653.f6740.m6648());
                            c2517M6653.f6740.m6650(arrayList);
                            c2517M6653.m6657(arrayList, new FileOutputStream(file));
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (z) {
                    return null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x050c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m6900(p038.C2692 r21) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1993
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p035.C2556.m6900(ʼˏ.ʼ):boolean");
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static int m6901(byte[] bArr, int i) {
        return (bArr[i] & 255) | (bArr[i + 3] << DerValue.tag_GeneralizedTime) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static File m6902(int i, String str, ArrayList<String[]> arrayList) {
        try {
            InputStream inputStreamOpenRawResource = C3069.m8093().openRawResource(i);
            try {
                Iterator<String[]> it = arrayList.iterator();
                while (it.hasNext()) {
                    C3069.f9337.add(it.next());
                }
                DexBackedDexFile dexBackedDexFileFromInputStream = DexBackedDexFile.fromInputStream(Opcodes.getDefault(), new BufferedInputStream(inputStreamOpenRawResource));
                File file = new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C2604.m7113(4) + ".dex");
                DexFileFactory.writeDexFile(file.getAbsolutePath(), dexBackedDexFileFromInputStream);
                C3069.f9337.clear();
                if (inputStreamOpenRawResource != null) {
                    inputStreamOpenRawResource.close();
                }
                return file;
            } finally {
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static void m6903(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >>> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >>> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >>> 24) & 255);
    }
}
