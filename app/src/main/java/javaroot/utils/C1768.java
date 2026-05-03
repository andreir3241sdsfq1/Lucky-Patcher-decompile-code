package javaroot.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ᵢᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1768 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f5864 = "/sdcard/app.apk";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f5865 = "/data/data/";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String f5866 = "";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String f5867 = "";

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static String f5868 = "";

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static String f5869 = "";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static boolean f5870 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static ArrayList<File> f5871 = new ArrayList<>();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static ArrayList<File> f5872 = new ArrayList<>();

    /* JADX INFO: renamed from: javaroot.utils.ᵢᵢ$ʻ, reason: contains not printable characters */
    class C1769 {
        C1769() {
        }
    }

    /* JADX INFO: renamed from: javaroot.utils.ᵢᵢ$ʼ, reason: contains not printable characters */
    public static class C1770 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private String f5873;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private String f5874;

        public C1770(String str, String str2) {
            this.f5873 = str;
            this.f5874 = str2;
            m5502("");
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private void m5502(String str) {
            File file = new File(this.f5874 + str);
            if (file.isDirectory()) {
                return;
            }
            file.mkdirs();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m5503() {
            try {
                FileInputStream fileInputStream = new FileInputStream(this.f5873);
                ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    if (nextEntry.isDirectory()) {
                        m5502(nextEntry.getName());
                    } else if (nextEntry.getName().endsWith(".so") && !C2604.m7178(nextEntry.getName())) {
                        String[] strArrSplit = nextEntry.getName().split("\\/+");
                        String str = "";
                        for (int i = 0; i < strArrSplit.length - 1; i++) {
                            if (!strArrSplit[i].equals("")) {
                                str = str + InternalZipConstants.ZIP_FILE_SEPARATOR + strArrSplit[i];
                            }
                        }
                        m5502(str);
                        FileOutputStream fileOutputStream = new FileOutputStream(this.f5874 + nextEntry.getName());
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = zipInputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i2);
                            }
                        }
                        zipInputStream.closeEntry();
                        fileOutputStream.close();
                    }
                }
            } catch (Exception e) {
                System.out.println("Decompressunzip " + e);
                e.printStackTrace();
                try {
                    ZipFile zipFile = new ZipFile(this.f5873);
                    for (FileHeader fileHeader : zipFile.getFileHeaders()) {
                        if (fileHeader.getFileName().endsWith(".so") && !C2604.m7178(fileHeader.getFileName())) {
                            System.out.println(fileHeader.getFileName());
                            zipFile.extractFile(fileHeader.getFileName(), this.f5874);
                        }
                    }
                } catch (ZipException e2) {
                    e2.printStackTrace();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:82|(6:85|86|393|87|(14:341|89|(4:91|92|369|93)(1:100)|381|101|(1:105)|106|(1:110)|111|(1:115)|(8:117|(1:121)|122|(1:126)|127|(1:131)|132|(1:136))|(27:138|(9:353|140|141|347|142|143|144|339|145)(1:153)|146|373|154|(2:379|156)|160|161|371|162|163|164|165|166|167|168|169|170|(1:172)(10:397|174|(3:177|400|175)|399|179|180|389|181|200|(8:202|359|203|(1:216)(4:207|208|355|209)|323|(3:325|367|326)|331|(1:333))(0))|186|184|195|(2:198|196)|401|199|200|(0)(0))(1:191)|173|192)(0)|83)|398|217|383|218|219|365|220|(1:222)|225|(1:227)|232|(8:234|(1:236)|237|(4:240|(4:242|(1:(3:245|(2:247|(1:249)(2:250|404))|251)(1:253))(1:254)|252|405)(2:255|(4:257|345|258|(2:252|405)(8:262|263|391|264|361|265|272|407))(4:277|(1:279)|280|403))|281|238)|402|282|(4:285|(5:410|287|(4:289|363|290|(4:294|385|295|302))|305|413)(3:409|306|412)|411|283)|408)(5:307|(2:310|308)|414|311|(4:313|377|314|(1:318)))|323|(0)|331|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x06a6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x06a7, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x06c0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x06c1, code lost:
    
        r12 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x06c4, code lost:
    
        java.lang.System.out.println(r7);
        new java.io.File(r12).delete();
        r1.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0613 A[Catch: Exception -> 0x0136, LOOP:4: B:196:0x060d->B:198:0x0613, LOOP_END, TryCatch #6 {Exception -> 0x0136, blocks: (B:3:0x001e, B:36:0x0128, B:38:0x012c, B:42:0x0147, B:51:0x017e, B:54:0x018e, B:56:0x01ae, B:60:0x01e6, B:62:0x0209, B:63:0x0211, B:66:0x0231, B:68:0x023d, B:73:0x0258, B:75:0x0264, B:79:0x027e, B:82:0x0292, B:83:0x029b, B:85:0x02a1, B:200:0x0622, B:202:0x0644, B:323:0x098e, B:325:0x09ac, B:326:0x09b1, B:330:0x09c1, B:331:0x09c4, B:333:0x09dc, B:215:0x0677, B:195:0x0606, B:196:0x060d, B:198:0x0613, B:199:0x061d, B:217:0x0680, B:232:0x06d4, B:234:0x06e5, B:236:0x070e, B:237:0x0711, B:238:0x0717, B:240:0x071d, B:242:0x0727, B:245:0x072f, B:247:0x0737, B:251:0x0760, B:254:0x07cc, B:255:0x080c, B:257:0x0817, B:276:0x0869, B:277:0x086d, B:279:0x0883, B:280:0x0886, B:282:0x08a1, B:283:0x08a9, B:285:0x08af, B:287:0x08bb, B:289:0x08c1, B:304:0x0904, B:306:0x0909, B:307:0x091e, B:308:0x092f, B:310:0x0935, B:311:0x095e, B:313:0x0964, B:322:0x098b, B:231:0x06c4, B:77:0x026c, B:72:0x0249, B:50:0x017b, B:41:0x013a, B:28:0x0109, B:18:0x00b6, B:290:0x08c5, B:292:0x08cf, B:294:0x08d9, B:295:0x08ef, B:302:0x0900, B:301:0x08fd, B:19:0x00b9, B:21:0x00d6, B:22:0x00e2, B:24:0x00e8, B:314:0x0969, B:316:0x0973, B:318:0x097d, B:43:0x0161, B:45:0x016c), top: B:351:0x001e, inners: #12, #14, #18, #19, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0644 A[Catch: Exception -> 0x0136, TRY_LEAVE, TryCatch #6 {Exception -> 0x0136, blocks: (B:3:0x001e, B:36:0x0128, B:38:0x012c, B:42:0x0147, B:51:0x017e, B:54:0x018e, B:56:0x01ae, B:60:0x01e6, B:62:0x0209, B:63:0x0211, B:66:0x0231, B:68:0x023d, B:73:0x0258, B:75:0x0264, B:79:0x027e, B:82:0x0292, B:83:0x029b, B:85:0x02a1, B:200:0x0622, B:202:0x0644, B:323:0x098e, B:325:0x09ac, B:326:0x09b1, B:330:0x09c1, B:331:0x09c4, B:333:0x09dc, B:215:0x0677, B:195:0x0606, B:196:0x060d, B:198:0x0613, B:199:0x061d, B:217:0x0680, B:232:0x06d4, B:234:0x06e5, B:236:0x070e, B:237:0x0711, B:238:0x0717, B:240:0x071d, B:242:0x0727, B:245:0x072f, B:247:0x0737, B:251:0x0760, B:254:0x07cc, B:255:0x080c, B:257:0x0817, B:276:0x0869, B:277:0x086d, B:279:0x0883, B:280:0x0886, B:282:0x08a1, B:283:0x08a9, B:285:0x08af, B:287:0x08bb, B:289:0x08c1, B:304:0x0904, B:306:0x0909, B:307:0x091e, B:308:0x092f, B:310:0x0935, B:311:0x095e, B:313:0x0964, B:322:0x098b, B:231:0x06c4, B:77:0x026c, B:72:0x0249, B:50:0x017b, B:41:0x013a, B:28:0x0109, B:18:0x00b6, B:290:0x08c5, B:292:0x08cf, B:294:0x08d9, B:295:0x08ef, B:302:0x0900, B:301:0x08fd, B:19:0x00b9, B:21:0x00d6, B:22:0x00e2, B:24:0x00e8, B:314:0x0969, B:316:0x0973, B:318:0x097d, B:43:0x0161, B:45:0x016c), top: B:351:0x001e, inners: #12, #14, #18, #19, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x06a2 A[Catch: Exception -> 0x06a6, TryCatch #13 {Exception -> 0x06a6, blocks: (B:220:0x0695, B:222:0x06a2, B:225:0x06a9, B:227:0x06b2), top: B:365:0x0695 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06b2 A[Catch: Exception -> 0x06a6, TRY_LEAVE, TryCatch #13 {Exception -> 0x06a6, blocks: (B:220:0x0695, B:222:0x06a2, B:225:0x06a9, B:227:0x06b2), top: B:365:0x0695 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x06e5 A[Catch: Exception -> 0x0136, TryCatch #6 {Exception -> 0x0136, blocks: (B:3:0x001e, B:36:0x0128, B:38:0x012c, B:42:0x0147, B:51:0x017e, B:54:0x018e, B:56:0x01ae, B:60:0x01e6, B:62:0x0209, B:63:0x0211, B:66:0x0231, B:68:0x023d, B:73:0x0258, B:75:0x0264, B:79:0x027e, B:82:0x0292, B:83:0x029b, B:85:0x02a1, B:200:0x0622, B:202:0x0644, B:323:0x098e, B:325:0x09ac, B:326:0x09b1, B:330:0x09c1, B:331:0x09c4, B:333:0x09dc, B:215:0x0677, B:195:0x0606, B:196:0x060d, B:198:0x0613, B:199:0x061d, B:217:0x0680, B:232:0x06d4, B:234:0x06e5, B:236:0x070e, B:237:0x0711, B:238:0x0717, B:240:0x071d, B:242:0x0727, B:245:0x072f, B:247:0x0737, B:251:0x0760, B:254:0x07cc, B:255:0x080c, B:257:0x0817, B:276:0x0869, B:277:0x086d, B:279:0x0883, B:280:0x0886, B:282:0x08a1, B:283:0x08a9, B:285:0x08af, B:287:0x08bb, B:289:0x08c1, B:304:0x0904, B:306:0x0909, B:307:0x091e, B:308:0x092f, B:310:0x0935, B:311:0x095e, B:313:0x0964, B:322:0x098b, B:231:0x06c4, B:77:0x026c, B:72:0x0249, B:50:0x017b, B:41:0x013a, B:28:0x0109, B:18:0x00b6, B:290:0x08c5, B:292:0x08cf, B:294:0x08d9, B:295:0x08ef, B:302:0x0900, B:301:0x08fd, B:19:0x00b9, B:21:0x00d6, B:22:0x00e2, B:24:0x00e8, B:314:0x0969, B:316:0x0973, B:318:0x097d, B:43:0x0161, B:45:0x016c), top: B:351:0x001e, inners: #12, #14, #18, #19, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x091e A[Catch: Exception -> 0x0136, TryCatch #6 {Exception -> 0x0136, blocks: (B:3:0x001e, B:36:0x0128, B:38:0x012c, B:42:0x0147, B:51:0x017e, B:54:0x018e, B:56:0x01ae, B:60:0x01e6, B:62:0x0209, B:63:0x0211, B:66:0x0231, B:68:0x023d, B:73:0x0258, B:75:0x0264, B:79:0x027e, B:82:0x0292, B:83:0x029b, B:85:0x02a1, B:200:0x0622, B:202:0x0644, B:323:0x098e, B:325:0x09ac, B:326:0x09b1, B:330:0x09c1, B:331:0x09c4, B:333:0x09dc, B:215:0x0677, B:195:0x0606, B:196:0x060d, B:198:0x0613, B:199:0x061d, B:217:0x0680, B:232:0x06d4, B:234:0x06e5, B:236:0x070e, B:237:0x0711, B:238:0x0717, B:240:0x071d, B:242:0x0727, B:245:0x072f, B:247:0x0737, B:251:0x0760, B:254:0x07cc, B:255:0x080c, B:257:0x0817, B:276:0x0869, B:277:0x086d, B:279:0x0883, B:280:0x0886, B:282:0x08a1, B:283:0x08a9, B:285:0x08af, B:287:0x08bb, B:289:0x08c1, B:304:0x0904, B:306:0x0909, B:307:0x091e, B:308:0x092f, B:310:0x0935, B:311:0x095e, B:313:0x0964, B:322:0x098b, B:231:0x06c4, B:77:0x026c, B:72:0x0249, B:50:0x017b, B:41:0x013a, B:28:0x0109, B:18:0x00b6, B:290:0x08c5, B:292:0x08cf, B:294:0x08d9, B:295:0x08ef, B:302:0x0900, B:301:0x08fd, B:19:0x00b9, B:21:0x00d6, B:22:0x00e2, B:24:0x00e8, B:314:0x0969, B:316:0x0973, B:318:0x097d, B:43:0x0161, B:45:0x016c), top: B:351:0x001e, inners: #12, #14, #18, #19, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x09ac A[Catch: Exception -> 0x0136, TRY_LEAVE, TryCatch #6 {Exception -> 0x0136, blocks: (B:3:0x001e, B:36:0x0128, B:38:0x012c, B:42:0x0147, B:51:0x017e, B:54:0x018e, B:56:0x01ae, B:60:0x01e6, B:62:0x0209, B:63:0x0211, B:66:0x0231, B:68:0x023d, B:73:0x0258, B:75:0x0264, B:79:0x027e, B:82:0x0292, B:83:0x029b, B:85:0x02a1, B:200:0x0622, B:202:0x0644, B:323:0x098e, B:325:0x09ac, B:326:0x09b1, B:330:0x09c1, B:331:0x09c4, B:333:0x09dc, B:215:0x0677, B:195:0x0606, B:196:0x060d, B:198:0x0613, B:199:0x061d, B:217:0x0680, B:232:0x06d4, B:234:0x06e5, B:236:0x070e, B:237:0x0711, B:238:0x0717, B:240:0x071d, B:242:0x0727, B:245:0x072f, B:247:0x0737, B:251:0x0760, B:254:0x07cc, B:255:0x080c, B:257:0x0817, B:276:0x0869, B:277:0x086d, B:279:0x0883, B:280:0x0886, B:282:0x08a1, B:283:0x08a9, B:285:0x08af, B:287:0x08bb, B:289:0x08c1, B:304:0x0904, B:306:0x0909, B:307:0x091e, B:308:0x092f, B:310:0x0935, B:311:0x095e, B:313:0x0964, B:322:0x098b, B:231:0x06c4, B:77:0x026c, B:72:0x0249, B:50:0x017b, B:41:0x013a, B:28:0x0109, B:18:0x00b6, B:290:0x08c5, B:292:0x08cf, B:294:0x08d9, B:295:0x08ef, B:302:0x0900, B:301:0x08fd, B:19:0x00b9, B:21:0x00d6, B:22:0x00e2, B:24:0x00e8, B:314:0x0969, B:316:0x0973, B:318:0x097d, B:43:0x0161, B:45:0x016c), top: B:351:0x001e, inners: #12, #14, #18, #19, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x09dc A[Catch: Exception -> 0x0136, TRY_LEAVE, TryCatch #6 {Exception -> 0x0136, blocks: (B:3:0x001e, B:36:0x0128, B:38:0x012c, B:42:0x0147, B:51:0x017e, B:54:0x018e, B:56:0x01ae, B:60:0x01e6, B:62:0x0209, B:63:0x0211, B:66:0x0231, B:68:0x023d, B:73:0x0258, B:75:0x0264, B:79:0x027e, B:82:0x0292, B:83:0x029b, B:85:0x02a1, B:200:0x0622, B:202:0x0644, B:323:0x098e, B:325:0x09ac, B:326:0x09b1, B:330:0x09c1, B:331:0x09c4, B:333:0x09dc, B:215:0x0677, B:195:0x0606, B:196:0x060d, B:198:0x0613, B:199:0x061d, B:217:0x0680, B:232:0x06d4, B:234:0x06e5, B:236:0x070e, B:237:0x0711, B:238:0x0717, B:240:0x071d, B:242:0x0727, B:245:0x072f, B:247:0x0737, B:251:0x0760, B:254:0x07cc, B:255:0x080c, B:257:0x0817, B:276:0x0869, B:277:0x086d, B:279:0x0883, B:280:0x0886, B:282:0x08a1, B:283:0x08a9, B:285:0x08af, B:287:0x08bb, B:289:0x08c1, B:304:0x0904, B:306:0x0909, B:307:0x091e, B:308:0x092f, B:310:0x0935, B:311:0x095e, B:313:0x0964, B:322:0x098b, B:231:0x06c4, B:77:0x026c, B:72:0x0249, B:50:0x017b, B:41:0x013a, B:28:0x0109, B:18:0x00b6, B:290:0x08c5, B:292:0x08cf, B:294:0x08d9, B:295:0x08ef, B:302:0x0900, B:301:0x08fd, B:19:0x00b9, B:21:0x00d6, B:22:0x00e2, B:24:0x00e8, B:314:0x0969, B:316:0x0973, B:318:0x097d, B:43:0x0161, B:45:0x016c), top: B:351:0x001e, inners: #12, #14, #18, #19, #24 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1768.main(java.lang.String[]):void");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static ArrayList<File> m5501(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        String str = f5866 + "/tmp/";
        File file2 = new File(f5866 + "/tmp/lib/");
        if (file2.exists()) {
            try {
                new C2604("").m7345(file2);
                file2.delete();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (!file2.exists()) {
            new C1770(file.getAbsolutePath(), str).m5503();
        }
        File file3 = new File(f5866 + "/tmp/lib");
        if (file3.exists()) {
            File[] fileArrListFiles = file3.listFiles();
            for (File file4 : fileArrListFiles) {
                PrintStream printStream = System.out;
                printStream.println("LuckyPatcher: directory in lib found - " + file4);
                if (file4.isDirectory() && file4.getName().contains(f5868)) {
                    printStream.println("LuckyPatcher: - " + file4 + " " + file4.getName() + " " + f5868);
                    for (File file5 : file4.listFiles()) {
                        if (file5.isFile() && file5.toString().endsWith(".so")) {
                            PrintStream printStream2 = System.out;
                            printStream2.println(file5);
                            arrayList.add(file5);
                            printStream2.println("LuckyPatcher: found lib file - " + f5868 + " " + file5);
                        }
                    }
                }
            }
            System.out.println(arrayList.size());
            if (arrayList.size() == 0) {
                for (File file6 : fileArrListFiles) {
                    if (file6.isDirectory() && file6.getName().contains(f5869)) {
                        for (File file7 : file6.listFiles()) {
                            if (file7.isFile() && file7.getName().endsWith(".so")) {
                                arrayList.add(file7);
                                System.out.println("LuckyPatcher: found lib file - " + f5869 + " " + file7);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
