package p038;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.analysis.RegisterType;
import p037.C2604;
import p039.C2698;
import p040.C2706;
import p040.C2707;
import p040.C2711;
import p040.C2713;
import p040.C2717;
import p040.C2718;
import p040.C2726;
import p040.C2727;
import p040.C2728;
import p040.C2729;
import p085.C3026;
import p085.C3069;
import p086.C3651;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʼˏ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2692 {

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public static String f7268 = "Error LP:";

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean f7269 = false;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean f7295 = false;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean f7301 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean f7303 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean f7305 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean f7307 = false;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f7309 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean f7311 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean f7313 = false;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean f7315 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean f7317 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean f7319 = false;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean f7321 = false;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public File f7323 = null;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public File[] f7325 = null;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public File[] f7327 = null;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public File[] f7329 = null;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public ArrayList<File> f7331 = null;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public ArrayList<File> f7333 = new ArrayList<>();

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public ArrayList<File> f7335 = new ArrayList<>();

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public String f7337 = "";

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public String f7339 = "";

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public String f7341 = "";

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public String f7343 = "";

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public File f7345 = null;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public int f7346 = 0;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public int f7330 = 0;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public int f7332 = 0;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public File f7270 = null;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public String f7302 = "not_system";

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public String f7297 = "";

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public String f7306 = "";

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public String f7304 = "";

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public String f7326 = "";

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public String f7308 = "";

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public String f7312 = "";

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public String f7310 = "";

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public String f7316 = "";

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public String f7314 = "";

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public String f7320 = "";

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public String f7318 = "";

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public String f7322 = "";

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public boolean f7336 = false;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public boolean f7324 = false;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public boolean f7334 = false;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public boolean f7338 = false;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public ArrayList<File> f7340 = new ArrayList<>();

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public File f7342 = null;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public String f7328 = "";

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public int f7344 = -1;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public int f7271 = -1;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public int f7272 = -1;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public int f7273 = -1;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public boolean f7274 = false;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public ArrayList<String> f7275 = new ArrayList<>();

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public ArrayList<String> f7276 = new ArrayList<>();

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public ArrayList<String> f7277 = new ArrayList<>();

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public File f7278 = null;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public ArrayList<C2717> f7279 = new ArrayList<>();

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public String f7280 = "";

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public boolean f7281 = false;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public boolean f7282 = false;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public boolean f7283 = false;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public boolean f7284 = false;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public boolean f7285 = false;

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public boolean f7286 = false;

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    public boolean f7287 = false;

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public boolean f7288 = false;

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public boolean f7289 = false;

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public boolean f7290 = false;

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public String f7291 = "";

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public boolean f7292 = false;

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public String f7293 = "";

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    public boolean f7294 = false;

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public File f7296 = null;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public boolean f7298 = false;

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public File f7299 = null;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public ArrayList<C2726> f7300 = new ArrayList<>();

    /* JADX INFO: renamed from: ʼˏ.ʼ$ʻ, reason: contains not printable characters */
    class RunnableC2693 implements Runnable {
        RunnableC2693() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = C3069.f9219;
            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messageAndroidManifest));
            C3069.f9267 = "";
            C3069.m8111(23);
            C3069.m8130();
        }
    }

    /* JADX INFO: renamed from: ʼˏ.ʼ$ʼ, reason: contains not printable characters */
    class RunnableC2694 implements Runnable {
        RunnableC2694() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = C3069.f9219;
            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.messageAndroidManifest));
            C3069.f9267 = "";
            C3069.m8111(23);
            C3069.m8130();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m7384(int i, ArrayList<String> arrayList, String str, String str2, String str3) {
        if (i >= arrayList.size()) {
            arrayList.add(i, "");
        }
        arrayList.set(i, arrayList.get(i).replace(str, str2) + str3);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m7385(String str) {
        try {
            C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_step6), "", 6, 6, false);
            if (this.f7278.getName().contains("patch.by.sanx_com.maxmpz.audioplayer")) {
                C3069.f9230.m8198();
            }
            if (this.f7278.getName().contains("patch_ren.by.ramzezzz_com.maxmpz.audioplayer.txt")) {
                C3069.f9230.m8199();
            }
            if (this.f7278.getName().contains("patch.by.sanx_com.emulator.fpse")) {
                C3069.f9230.m8172();
            }
            C2604.m7198(this.f7339);
        } catch (Exception e) {
            e.printStackTrace();
            C3069.m8102("luuuuu " + e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean m7386(File file, FileChannel fileChannel, MappedByteBuffer mappedByteBuffer, byte[] bArr, int i, C2727[] c2727Arr, int i2, C2707 c2707) throws IOException {
        byte[] bArr2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        MappedByteBuffer map = mappedByteBuffer;
        int i6 = 0;
        byte b3 = bArr[i];
        int i7 = 0;
        while (true) {
            C2727 c2727 = c2727Arr[i2];
            if (b3 != c2727.f7539[i7] && (i5 = c2727.f7540[i7]) != 1 && (i5 <= 1 || b3 != c2707.f7434.get(i5 - 2).byteValue())) {
                return false;
            }
            C2727 c27272 = c2727Arr[i2];
            byte[] bArr3 = c27272.f7541;
            if (i7 < bArr3.length) {
                byte[] bArr4 = c27272.f7542;
                bArr4[i7] = bArr3[i7];
                try {
                    int i8 = c27272.f7543[i7];
                    if (i8 == 0) {
                        bArr4[i7] = b3;
                    }
                    if (i8 > 1 && i8 < 253) {
                        byte b4 = bArr3[i7];
                        if (b4 == 0) {
                            try {
                                bArr4[i7] = (byte) (b3 - (i8 - 2));
                            } catch (Exception e) {
                                e.printStackTrace();
                                c2707.m7420(f7268 + "Cannot read subtract a number.", file);
                            }
                        } else if (b4 == 1) {
                            try {
                                bArr4[i7] = (byte) ((i8 - 2) + b3);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                c2707.m7420(f7268 + "Cannot read addition a number.", file);
                            }
                        } else if (b4 == 96) {
                            try {
                                bArr4[i7] = c2707.f7434.get(i8 - 2).byteValue();
                            } catch (Exception unused) {
                                int i9 = c2727Arr[i2].f7543[i7] - 2;
                                c2707.m7420("Byte N" + i9 + " not found! Please edit search pattern for byte " + i9 + ".", file);
                            }
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                C2727 c27273 = c2727Arr[i2];
                int i10 = c27273.f7543[i7];
                if (i10 == 253) {
                    byte[] bArr5 = c27273.f7542;
                    int i11 = b3 & RegisterType.DOUBLE_HI;
                    bArr5[i7] = (byte) (i11 + (i11 * 16));
                }
                if (i10 == 255) {
                    int i12 = c27273.f7544[i7];
                    if (b3 < 16) {
                        c27273.f7542[i7] = (byte) ((b3 & RegisterType.DOUBLE_HI) + (i12 * 16));
                    } else {
                        if (i7 >= 7 && (((b = (bArr2 = c27273.f7539)[i7 - 1]) == 10 || b == 12) && ((b2 = bArr2[i7 - 7]) == 110 || b2 == 111 || b2 == 113 || b2 == 114 || b2 == 116 || b2 == 117 || b2 == 118 || b2 == 119 || b2 == 120))) {
                            byte[] bArr6 = c27273.f7542;
                            bArr6[i4] = 0;
                            bArr6[i7 - 6] = 0;
                            bArr6[i7 - 5] = 0;
                            bArr6[i7 - 4] = 0;
                            bArr6[i7 - 3] = 19;
                            bArr6[i7 - 2] = b3;
                            bArr6[i3] = (byte) ((b3 & RegisterType.DOUBLE_HI) + (i12 * 16));
                            bArr6[i7] = 0;
                        }
                        byte b5 = c27273.f7539[i7 - 1];
                        if (b5 != 10 && b5 != 12) {
                            c27273.f7542[i7] = (byte) ((b3 & RegisterType.DOUBLE_HI) + (i12 * 16));
                        }
                    }
                }
            }
            i7++;
            C2727 c27274 = c2727Arr[i2];
            byte[] bArr7 = c27274.f7539;
            if (i7 == bArr7.length) {
                if (c27274.f7548 || c27274.f7541.length != bArr7.length) {
                    C3069.m8102("run insert logic patch");
                    try {
                        map.position((i + i7) - 1);
                        int size = ((int) fileChannel.size()) - mappedByteBuffer.position();
                        byte[] bArr8 = new byte[size];
                        map.get(bArr8, 0, size);
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr8);
                        C2727 c27275 = c2727Arr[i2];
                        int length = c27275.f7541.length;
                        int length2 = c27275.f7539.length;
                        if (length >= length2) {
                            while (true) {
                                C2727 c27276 = c2727Arr[i2];
                                byte[] bArr9 = c27276.f7541;
                                if (i7 >= bArr9.length) {
                                    break;
                                }
                                c27276.f7542[i7] = bArr9[i7];
                                i7++;
                            }
                            fileChannel.position(r0 + (length - length2));
                        } else {
                            i6 = length2 - length;
                            fileChannel.position(r0 - i6);
                        }
                        fileChannel.write(byteBufferWrap);
                        fileChannel.truncate(fileChannel.size() - ((long) i6));
                        map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) fileChannel.size());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                fileChannel.position(i);
                fileChannel.write(ByteBuffer.wrap(c2727Arr[i2].f7542));
                map.force();
                return true;
            }
            int i13 = i + i7;
            if (i13 >= bArr.length) {
                return false;
            }
            b3 = bArr[i13];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m7387() {
        String strM7292;
        ArrayList arrayList;
        ?? r2 = ";";
        C2604.m7198(this.f7339);
        try {
            C2604.m6986(this.f7345, new File(this.f7318 + InternalZipConstants.ZIP_FILE_SEPARATOR + this.f7339 + ".apk"));
            strM7292 = C2604.m7292(this.f7339);
            arrayList = new ArrayList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!this.f7342.exists()) {
            throw new FileNotFoundException();
        }
        int i = 0;
        ?? r9 = 0;
        try {
            try {
                if (this.f7320.contains("DeepWork")) {
                    String[] strArrM8049 = new C3026().m8049(this.f7342);
                    String[] strArrM8050 = new C3026().m8050(this.f7342);
                    C3026.m8044(this.f7342, this.f7339);
                    if (strArrM8049 != null && strArrM8049.length > 0) {
                        for (int i2 = 0; i2 < strArrM8049.length; i2++) {
                            if (!strArrM8049[i2].contains(this.f7339)) {
                                arrayList.add(strArrM8049[i2]);
                            }
                        }
                    }
                    if (strArrM8050 != null && strArrM8050.length > 0) {
                        for (int i3 = 0; i3 < strArrM8050.length; i3++) {
                            if (strArrM8050[i3].contains(";")) {
                                String[] strArrSplit = strArrM8050[i3].split(";");
                                if (strArrSplit != null && strArrSplit.length > 0) {
                                    for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                                        if (!strArrSplit[i4].contains(this.f7339)) {
                                            arrayList.add(strArrSplit[i4]);
                                        }
                                    }
                                }
                            } else if (!strArrM8050[i3].contains(this.f7339)) {
                                arrayList.add(strArrM8050[i3]);
                            }
                        }
                    }
                    arrayList.add(this.f7339);
                    arrayList.add("Java_" + this.f7339.replaceAll("\\.", "_"));
                    arrayList.add(this.f7339.replaceAll("\\.", "\\/"));
                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    C2604.m7234(this.f7342.getAbsolutePath(), strArr);
                    r2 = strArr;
                } else {
                    C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_progress_strings_analisis), "%1d/%2d", 3, 6, false);
                    String[] strArrM80492 = new C3026().m8049(this.f7342);
                    String[] strArrM80502 = new C3026().m8050(this.f7342);
                    if (strArrM80492 != null && strArrM80492.length > 0) {
                        for (String str : strArrM80492) {
                            arrayList.add(str);
                        }
                    }
                    if (strArrM80502 != null && strArrM80502.length > 0) {
                        for (String str2 : strArrM80502) {
                            arrayList.add(str2);
                        }
                    }
                    String[] strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    r2 = strArr2;
                    if (!new C3026().m8047(this.f7342, this.f7339, strM7292)) {
                        C3069.m8102("LP error: package name not changed:(");
                        r2 = strArr2;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                r9 = r2;
                e.printStackTrace();
                r2 = r9;
            }
        } catch (Exception e3) {
            e = e3;
        }
        if (this.f7320.contains("DeepWork")) {
            C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_progress_strings_analisis), "%1d/%2d", 3, 6, false);
            for (File file : this.f7325) {
                C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_progress_strings_analisis), "%1d/%2d", 3, 6, false);
                C3069.m8102("String analysis.");
                if (C2604.m7337(file.getAbsolutePath(), this.f7339, strM7292) > 0) {
                    C3069.m8102("classes.dex changed!");
                }
                if (C2604.m7234(file.getAbsolutePath(), r2) > 0) {
                    C3069.m8102("global classes.dex changed!");
                }
                C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_step3), "%1d/%2d", 3, 6, false);
                if (!this.f7335.contains(file)) {
                    this.f7335.add(file);
                }
            }
            for (File file2 : this.f7327) {
                if (C2604.m7234(file2.getAbsolutePath(), r2) > 0) {
                    C3069.m8102(file2.getName() + " resource changed!");
                    if (!this.f7335.contains(file2)) {
                        this.f7335.add(file2);
                    }
                }
            }
            File[] fileArr = this.f7329;
            if (fileArr != null) {
                int length = fileArr.length;
                while (i < length) {
                    File file3 = fileArr[i];
                    if (C2604.m7234(file3.getAbsolutePath(), r2) > 0) {
                        C3069.m8102(file3.getName() + " lib changed!");
                        if (!this.f7335.contains(file3)) {
                            this.f7335.add(file3);
                        }
                    }
                    i++;
                }
            }
        } else {
            File[] fileArr2 = this.f7325;
            int length2 = fileArr2.length;
            while (i < length2) {
                File file4 = fileArr2[i];
                C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_progress_strings_analisis), "%1d/%2d", 3, 6, false);
                C3069.m8102("String analysis.");
                if (C2604.m7234(file4.getAbsolutePath(), r2) > 0) {
                    C3069.m8102("classes.dex changed!");
                }
                C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_step3), "%1d/%2d", 3, 6, false);
                if (!this.f7335.contains(file4)) {
                    this.f7335.add(file4);
                }
                i++;
            }
        }
        C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_step3), "%1d/%2d", 3, 6, false);
        if (this.f7342.exists()) {
            C3069.m8102("Found androidmanifest");
            if (this.f7320.contains("ChangeSharedUserId")) {
                try {
                    C3026.m8045(this.f7342);
                } catch (IOException e4) {
                    throw new RuntimeException(e4);
                }
            }
            if (this.f7335.contains(this.f7342)) {
                return;
            }
            this.f7335.add(this.f7342);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0187 A[Catch: Exception -> 0x0195, TryCatch #1 {Exception -> 0x0195, blocks: (B:51:0x0184, B:53:0x0187, B:55:0x018f, B:59:0x019d, B:58:0x019a), top: B:552:0x0184 }] */
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList<p040.C2728> m7388(p040.C2730 r40, java.io.File r41) {
        /*
            Method dump skipped, instruction units count: 4901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7388(ʼי.ﾞﾞ, java.io.File):java.util.ArrayList");
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m7389() {
        if (!this.f7342.exists()) {
            if (C3069.f9230 != null) {
                C3069.m8114(new RunnableC2693());
                return;
            }
            return;
        }
        try {
            new C3026().m8048(this.f7342, this.f7275, this.f7276);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
            if (C3069.f9230 != null) {
                C3069.m8114(new RunnableC2694());
                return;
            }
            return;
        }
        if (this.f7335.contains(this.f7342)) {
            return;
        }
        C3069.m8102("add androidManifest to patchedFiles.");
        this.f7335.add(this.f7342);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0147 A[Catch: IOException -> 0x0106, TryCatch #2 {IOException -> 0x0106, blocks: (B:25:0x00c0, B:27:0x00d2, B:29:0x00d8, B:30:0x00dc, B:32:0x00e2, B:43:0x0119, B:45:0x011f, B:52:0x0135, B:55:0x013d, B:57:0x0147, B:58:0x014b, B:62:0x0173, B:48:0x012d), top: B:102:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014b A[Catch: IOException -> 0x0106, TRY_LEAVE, TryCatch #2 {IOException -> 0x0106, blocks: (B:25:0x00c0, B:27:0x00d2, B:29:0x00d8, B:30:0x00dc, B:32:0x00e2, B:43:0x0119, B:45:0x011f, B:52:0x0135, B:55:0x013d, B:57:0x0147, B:58:0x014b, B:62:0x0173, B:48:0x012d), top: B:102:0x00c0 }] */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7390(java.lang.String r27) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7390(java.lang.String):void");
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m7391(boolean z) {
        for (File file : this.f7335) {
            if (file.getName().endsWith(".dex")) {
                if (!C3069.f9309.booleanValue()) {
                    C3651.m8359(C2604.m7144(R.string.wait), C2604.m7144(R.string.patch_step3) + "\n" + file.getName(), "%1d/%2d", 3, 6, false);
                }
                C2604.m7027(file, z);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(7:1063|681|(1:754)(12:993|685|686|688|689|1067|690|(3:1039|692|(1:703)(1:706))(1:708)|709|(1:711)|712|(9:714|(2:716|(2:718|(6:720|737|(1:739)|740|(1:742)|743)(8:721|722|1023|723|(1:725)|731|(1:733)|734))(0))(1:744)|745|1049|746|747|943|755|(10:757|1075|758|(6:760|(12:1077|762|763|767|768|1065|769|770|1059|771|772|(8:985|774|(1:785)(1:779)|965|786|(1:788)|789|(15:791|792|969|793|(2:795|(2:797|(2:799|807)(3:800|801|802))(0))(1:808)|809|1045|810|811|935|826|(1:888)(13:1081|832|838|839|927|840|1013|841|(1:842)|850|(1:852)|853|(10:855|856|1015|857|(2:859|(2:861|(2:863|876)(7:864|865|1001|866|867|991|868))(0))(1:877)|878|1071|879|880|1097))|885|889|1098)(1:815))(0))(1:823)|816|935|826|(5:828|888|885|889|1098)(0))(6:824|825|816|935|826|(0)(0))|820|783|784|999|905|1096)(5:825|816|935|826|(0)(0)))(1:750))|751|943|755|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:975|607|(1:639)(8:947|611|612|614|615|1033|616|(1:618)(7:623|(6:625|1047|626|627|1037|628)(1:635)|967|640|(2:997|646)|649|(8:658|957|659|(3:925|661|(2:937|665))|670|(2:945|676)|679|(7:1063|681|(1:754)(12:993|685|686|688|689|1067|690|(3:1039|692|(1:703)(1:706))(1:708)|709|(1:711)|712|(9:714|(2:716|(2:718|(6:720|737|(1:739)|740|(1:742)|743)(8:721|722|1023|723|(1:725)|731|(1:733)|734))(0))(1:744)|745|1049|746|747|943|755|(10:757|1075|758|(6:760|(12:1077|762|763|767|768|1065|769|770|1059|771|772|(8:985|774|(1:785)(1:779)|965|786|(1:788)|789|(15:791|792|969|793|(2:795|(2:797|(2:799|807)(3:800|801|802))(0))(1:808)|809|1045|810|811|935|826|(1:888)(13:1081|832|838|839|927|840|1013|841|(1:842)|850|(1:852)|853|(10:855|856|1015|857|(2:859|(2:861|(2:863|876)(7:864|865|1001|866|867|991|868))(0))(1:877)|878|1071|879|880|1097))|885|889|1098)(1:815))(0))(1:823)|816|935|826|(5:828|888|885|889|1098)(0))(6:824|825|816|935|826|(0)(0))|820|783|784|999|905|1096)(5:825|816|935|826|(0)(0)))(1:750))|751|943|755|(0)(0))(0))(10:1025|655|656|957|659|(0)|670|(4:672|674|945|676)|679|(0)(0))))|619|967|640|(4:642|644|997|646)|649|(9:651|658|957|659|(0)|670|(0)|679|(0)(0))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:890:0x1646, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:891:0x1647, code lost:
    
        r18 = r5;
        r10 = r44;
        r5 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:895:0x1662, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x1663, code lost:
    
        r10 = r2;
        r18 = r5;
        r5 = r1;
        r1 = r0;
        r4 = r9;
        r15 = r20;
     */
    /* JADX WARN: Removed duplicated region for block: B:1003:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x0aab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1063:0x0f85 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[Catch: IOException -> 0x0044, TryCatch #89 {IOException -> 0x0044, blocks: (B:3:0x000e, B:5:0x0032, B:8:0x003a, B:15:0x0049, B:17:0x0051, B:18:0x0056, B:20:0x005c, B:21:0x0062, B:24:0x006a, B:27:0x0072, B:29:0x0079, B:352:0x0860, B:355:0x0866, B:363:0x0894, B:365:0x089c, B:368:0x08a2, B:370:0x08ab, B:372:0x08b9, B:373:0x08bf, B:375:0x08c7, B:378:0x08cd, B:380:0x08d7, B:382:0x08e5, B:383:0x08ec, B:385:0x08f4, B:388:0x08fa, B:390:0x0904, B:392:0x0912, B:393:0x0919, B:395:0x0921, B:398:0x0927, B:400:0x0931, B:402:0x093f, B:403:0x0946, B:405:0x094e, B:408:0x0954, B:410:0x095e, B:412:0x096c, B:413:0x0973, B:416:0x0981, B:417:0x0988, B:420:0x0996, B:421:0x099d, B:424:0x09ab, B:425:0x09b2, B:428:0x09c0, B:429:0x09c7, B:432:0x09d5, B:433:0x09dc, B:436:0x09ea, B:437:0x09f1, B:440:0x09ff, B:441:0x0a06, B:444:0x0a14, B:445:0x0a27, B:448:0x0a35, B:449:0x0a3c, B:452:0x0a4a, B:453:0x0a51, B:456:0x0a5f, B:458:0x0a68, B:460:0x0a70, B:462:0x0a76, B:464:0x0a7c, B:466:0x0a89, B:469:0x0a8e, B:357:0x086f, B:359:0x087d, B:361:0x088b), top: B:1055:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x07c2 A[Catch: IOException -> 0x00e4, TryCatch #55 {IOException -> 0x00e4, blocks: (B:34:0x0092, B:306:0x0785, B:309:0x078f, B:311:0x07a6, B:314:0x07b0, B:315:0x07b6, B:317:0x07c2, B:319:0x07cd, B:321:0x07d9, B:322:0x07df, B:324:0x07eb, B:325:0x07f1, B:328:0x07fb, B:329:0x0802, B:332:0x080c, B:333:0x0813, B:336:0x081d, B:337:0x0824, B:340:0x082e, B:341:0x0835, B:344:0x083f, B:345:0x0846, B:348:0x0851, B:349:0x0856, B:38:0x00b7, B:40:0x00bd, B:42:0x00c3, B:44:0x00c9, B:46:0x00cf, B:51:0x00ea, B:52:0x0102, B:54:0x0108, B:56:0x010e, B:58:0x0114, B:60:0x011a, B:64:0x0131, B:65:0x014a, B:67:0x0150, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:77:0x0170, B:78:0x0187, B:80:0x018f, B:82:0x0195, B:84:0x019b, B:86:0x01a1, B:88:0x01ba, B:89:0x01d2, B:91:0x01d8, B:93:0x01de, B:95:0x01e4, B:97:0x01ea, B:101:0x01f8, B:102:0x020f, B:104:0x0215, B:106:0x021b, B:108:0x0221, B:110:0x0227, B:112:0x023e, B:113:0x0256, B:115:0x025e, B:119:0x0272, B:120:0x028d, B:122:0x0295, B:127:0x02c6, B:129:0x02ce, B:131:0x02d4, B:133:0x02da, B:135:0x02e0, B:137:0x02e8, B:139:0x0305, B:126:0x02ad, B:140:0x031d, B:142:0x0327, B:144:0x032d, B:146:0x0333, B:148:0x0339, B:152:0x034b, B:153:0x0364, B:156:0x0370, B:158:0x0376, B:160:0x037c, B:162:0x0382, B:166:0x03c1, B:167:0x03d8, B:169:0x03e4, B:171:0x03ea, B:173:0x03f0, B:175:0x03f6, B:179:0x0437, B:180:0x044e, B:182:0x045a, B:184:0x0460, B:186:0x0466, B:188:0x046c, B:190:0x0474, B:194:0x0492, B:195:0x04ab, B:197:0x04b7, B:199:0x04bd, B:201:0x04c3, B:203:0x04c9, B:205:0x04d1, B:209:0x04f0, B:210:0x050b, B:212:0x0517, B:214:0x051d, B:216:0x0523, B:218:0x0529, B:222:0x054b, B:223:0x0564, B:225:0x0570, B:227:0x0576, B:229:0x057c, B:231:0x0582, B:235:0x05a0, B:236:0x05bb, B:238:0x05c1, B:240:0x05c7, B:242:0x05cd, B:244:0x05d3, B:248:0x05e1, B:249:0x05f8, B:251:0x05fe, B:253:0x0604, B:255:0x060a, B:257:0x0610, B:259:0x0627, B:260:0x063f, B:262:0x0645, B:267:0x066a, B:269:0x0672, B:271:0x0678, B:273:0x067e, B:275:0x0684, B:277:0x069d, B:266:0x0653, B:278:0x06b5, B:280:0x06bd, B:283:0x06e1, B:285:0x06e9, B:287:0x06f8, B:289:0x06fe, B:292:0x0710, B:282:0x06cb, B:294:0x072a, B:295:0x0730, B:297:0x0738, B:299:0x073e, B:301:0x0746, B:303:0x075c, B:304:0x0773), top: B:1003:0x0092, inners: #3, #4, #7, #13, #17, #21, #22, #41, #43, #46, #47, #59, #62, #63, #67, #72, #74, #76, #79, #87, #91, #93 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x07d9 A[Catch: IOException -> 0x00e4, TryCatch #55 {IOException -> 0x00e4, blocks: (B:34:0x0092, B:306:0x0785, B:309:0x078f, B:311:0x07a6, B:314:0x07b0, B:315:0x07b6, B:317:0x07c2, B:319:0x07cd, B:321:0x07d9, B:322:0x07df, B:324:0x07eb, B:325:0x07f1, B:328:0x07fb, B:329:0x0802, B:332:0x080c, B:333:0x0813, B:336:0x081d, B:337:0x0824, B:340:0x082e, B:341:0x0835, B:344:0x083f, B:345:0x0846, B:348:0x0851, B:349:0x0856, B:38:0x00b7, B:40:0x00bd, B:42:0x00c3, B:44:0x00c9, B:46:0x00cf, B:51:0x00ea, B:52:0x0102, B:54:0x0108, B:56:0x010e, B:58:0x0114, B:60:0x011a, B:64:0x0131, B:65:0x014a, B:67:0x0150, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:77:0x0170, B:78:0x0187, B:80:0x018f, B:82:0x0195, B:84:0x019b, B:86:0x01a1, B:88:0x01ba, B:89:0x01d2, B:91:0x01d8, B:93:0x01de, B:95:0x01e4, B:97:0x01ea, B:101:0x01f8, B:102:0x020f, B:104:0x0215, B:106:0x021b, B:108:0x0221, B:110:0x0227, B:112:0x023e, B:113:0x0256, B:115:0x025e, B:119:0x0272, B:120:0x028d, B:122:0x0295, B:127:0x02c6, B:129:0x02ce, B:131:0x02d4, B:133:0x02da, B:135:0x02e0, B:137:0x02e8, B:139:0x0305, B:126:0x02ad, B:140:0x031d, B:142:0x0327, B:144:0x032d, B:146:0x0333, B:148:0x0339, B:152:0x034b, B:153:0x0364, B:156:0x0370, B:158:0x0376, B:160:0x037c, B:162:0x0382, B:166:0x03c1, B:167:0x03d8, B:169:0x03e4, B:171:0x03ea, B:173:0x03f0, B:175:0x03f6, B:179:0x0437, B:180:0x044e, B:182:0x045a, B:184:0x0460, B:186:0x0466, B:188:0x046c, B:190:0x0474, B:194:0x0492, B:195:0x04ab, B:197:0x04b7, B:199:0x04bd, B:201:0x04c3, B:203:0x04c9, B:205:0x04d1, B:209:0x04f0, B:210:0x050b, B:212:0x0517, B:214:0x051d, B:216:0x0523, B:218:0x0529, B:222:0x054b, B:223:0x0564, B:225:0x0570, B:227:0x0576, B:229:0x057c, B:231:0x0582, B:235:0x05a0, B:236:0x05bb, B:238:0x05c1, B:240:0x05c7, B:242:0x05cd, B:244:0x05d3, B:248:0x05e1, B:249:0x05f8, B:251:0x05fe, B:253:0x0604, B:255:0x060a, B:257:0x0610, B:259:0x0627, B:260:0x063f, B:262:0x0645, B:267:0x066a, B:269:0x0672, B:271:0x0678, B:273:0x067e, B:275:0x0684, B:277:0x069d, B:266:0x0653, B:278:0x06b5, B:280:0x06bd, B:283:0x06e1, B:285:0x06e9, B:287:0x06f8, B:289:0x06fe, B:292:0x0710, B:282:0x06cb, B:294:0x072a, B:295:0x0730, B:297:0x0738, B:299:0x073e, B:301:0x0746, B:303:0x075c, B:304:0x0773), top: B:1003:0x0092, inners: #3, #4, #7, #13, #17, #21, #22, #41, #43, #46, #47, #59, #62, #63, #67, #72, #74, #76, #79, #87, #91, #93 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x07eb A[Catch: IOException -> 0x00e4, TryCatch #55 {IOException -> 0x00e4, blocks: (B:34:0x0092, B:306:0x0785, B:309:0x078f, B:311:0x07a6, B:314:0x07b0, B:315:0x07b6, B:317:0x07c2, B:319:0x07cd, B:321:0x07d9, B:322:0x07df, B:324:0x07eb, B:325:0x07f1, B:328:0x07fb, B:329:0x0802, B:332:0x080c, B:333:0x0813, B:336:0x081d, B:337:0x0824, B:340:0x082e, B:341:0x0835, B:344:0x083f, B:345:0x0846, B:348:0x0851, B:349:0x0856, B:38:0x00b7, B:40:0x00bd, B:42:0x00c3, B:44:0x00c9, B:46:0x00cf, B:51:0x00ea, B:52:0x0102, B:54:0x0108, B:56:0x010e, B:58:0x0114, B:60:0x011a, B:64:0x0131, B:65:0x014a, B:67:0x0150, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:77:0x0170, B:78:0x0187, B:80:0x018f, B:82:0x0195, B:84:0x019b, B:86:0x01a1, B:88:0x01ba, B:89:0x01d2, B:91:0x01d8, B:93:0x01de, B:95:0x01e4, B:97:0x01ea, B:101:0x01f8, B:102:0x020f, B:104:0x0215, B:106:0x021b, B:108:0x0221, B:110:0x0227, B:112:0x023e, B:113:0x0256, B:115:0x025e, B:119:0x0272, B:120:0x028d, B:122:0x0295, B:127:0x02c6, B:129:0x02ce, B:131:0x02d4, B:133:0x02da, B:135:0x02e0, B:137:0x02e8, B:139:0x0305, B:126:0x02ad, B:140:0x031d, B:142:0x0327, B:144:0x032d, B:146:0x0333, B:148:0x0339, B:152:0x034b, B:153:0x0364, B:156:0x0370, B:158:0x0376, B:160:0x037c, B:162:0x0382, B:166:0x03c1, B:167:0x03d8, B:169:0x03e4, B:171:0x03ea, B:173:0x03f0, B:175:0x03f6, B:179:0x0437, B:180:0x044e, B:182:0x045a, B:184:0x0460, B:186:0x0466, B:188:0x046c, B:190:0x0474, B:194:0x0492, B:195:0x04ab, B:197:0x04b7, B:199:0x04bd, B:201:0x04c3, B:203:0x04c9, B:205:0x04d1, B:209:0x04f0, B:210:0x050b, B:212:0x0517, B:214:0x051d, B:216:0x0523, B:218:0x0529, B:222:0x054b, B:223:0x0564, B:225:0x0570, B:227:0x0576, B:229:0x057c, B:231:0x0582, B:235:0x05a0, B:236:0x05bb, B:238:0x05c1, B:240:0x05c7, B:242:0x05cd, B:244:0x05d3, B:248:0x05e1, B:249:0x05f8, B:251:0x05fe, B:253:0x0604, B:255:0x060a, B:257:0x0610, B:259:0x0627, B:260:0x063f, B:262:0x0645, B:267:0x066a, B:269:0x0672, B:271:0x0678, B:273:0x067e, B:275:0x0684, B:277:0x069d, B:266:0x0653, B:278:0x06b5, B:280:0x06bd, B:283:0x06e1, B:285:0x06e9, B:287:0x06f8, B:289:0x06fe, B:292:0x0710, B:282:0x06cb, B:294:0x072a, B:295:0x0730, B:297:0x0738, B:299:0x073e, B:301:0x0746, B:303:0x075c, B:304:0x0773), top: B:1003:0x0092, inners: #3, #4, #7, #13, #17, #21, #22, #41, #43, #46, #47, #59, #62, #63, #67, #72, #74, #76, #79, #87, #91, #93 }] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x089c A[Catch: IOException -> 0x0044, TryCatch #89 {IOException -> 0x0044, blocks: (B:3:0x000e, B:5:0x0032, B:8:0x003a, B:15:0x0049, B:17:0x0051, B:18:0x0056, B:20:0x005c, B:21:0x0062, B:24:0x006a, B:27:0x0072, B:29:0x0079, B:352:0x0860, B:355:0x0866, B:363:0x0894, B:365:0x089c, B:368:0x08a2, B:370:0x08ab, B:372:0x08b9, B:373:0x08bf, B:375:0x08c7, B:378:0x08cd, B:380:0x08d7, B:382:0x08e5, B:383:0x08ec, B:385:0x08f4, B:388:0x08fa, B:390:0x0904, B:392:0x0912, B:393:0x0919, B:395:0x0921, B:398:0x0927, B:400:0x0931, B:402:0x093f, B:403:0x0946, B:405:0x094e, B:408:0x0954, B:410:0x095e, B:412:0x096c, B:413:0x0973, B:416:0x0981, B:417:0x0988, B:420:0x0996, B:421:0x099d, B:424:0x09ab, B:425:0x09b2, B:428:0x09c0, B:429:0x09c7, B:432:0x09d5, B:433:0x09dc, B:436:0x09ea, B:437:0x09f1, B:440:0x09ff, B:441:0x0a06, B:444:0x0a14, B:445:0x0a27, B:448:0x0a35, B:449:0x0a3c, B:452:0x0a4a, B:453:0x0a51, B:456:0x0a5f, B:458:0x0a68, B:460:0x0a70, B:462:0x0a76, B:464:0x0a7c, B:466:0x0a89, B:469:0x0a8e, B:357:0x086f, B:359:0x087d, B:361:0x088b), top: B:1055:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x08c7 A[Catch: IOException -> 0x0044, TryCatch #89 {IOException -> 0x0044, blocks: (B:3:0x000e, B:5:0x0032, B:8:0x003a, B:15:0x0049, B:17:0x0051, B:18:0x0056, B:20:0x005c, B:21:0x0062, B:24:0x006a, B:27:0x0072, B:29:0x0079, B:352:0x0860, B:355:0x0866, B:363:0x0894, B:365:0x089c, B:368:0x08a2, B:370:0x08ab, B:372:0x08b9, B:373:0x08bf, B:375:0x08c7, B:378:0x08cd, B:380:0x08d7, B:382:0x08e5, B:383:0x08ec, B:385:0x08f4, B:388:0x08fa, B:390:0x0904, B:392:0x0912, B:393:0x0919, B:395:0x0921, B:398:0x0927, B:400:0x0931, B:402:0x093f, B:403:0x0946, B:405:0x094e, B:408:0x0954, B:410:0x095e, B:412:0x096c, B:413:0x0973, B:416:0x0981, B:417:0x0988, B:420:0x0996, B:421:0x099d, B:424:0x09ab, B:425:0x09b2, B:428:0x09c0, B:429:0x09c7, B:432:0x09d5, B:433:0x09dc, B:436:0x09ea, B:437:0x09f1, B:440:0x09ff, B:441:0x0a06, B:444:0x0a14, B:445:0x0a27, B:448:0x0a35, B:449:0x0a3c, B:452:0x0a4a, B:453:0x0a51, B:456:0x0a5f, B:458:0x0a68, B:460:0x0a70, B:462:0x0a76, B:464:0x0a7c, B:466:0x0a89, B:469:0x0a8e, B:357:0x086f, B:359:0x087d, B:361:0x088b), top: B:1055:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x08f4 A[Catch: IOException -> 0x0044, TryCatch #89 {IOException -> 0x0044, blocks: (B:3:0x000e, B:5:0x0032, B:8:0x003a, B:15:0x0049, B:17:0x0051, B:18:0x0056, B:20:0x005c, B:21:0x0062, B:24:0x006a, B:27:0x0072, B:29:0x0079, B:352:0x0860, B:355:0x0866, B:363:0x0894, B:365:0x089c, B:368:0x08a2, B:370:0x08ab, B:372:0x08b9, B:373:0x08bf, B:375:0x08c7, B:378:0x08cd, B:380:0x08d7, B:382:0x08e5, B:383:0x08ec, B:385:0x08f4, B:388:0x08fa, B:390:0x0904, B:392:0x0912, B:393:0x0919, B:395:0x0921, B:398:0x0927, B:400:0x0931, B:402:0x093f, B:403:0x0946, B:405:0x094e, B:408:0x0954, B:410:0x095e, B:412:0x096c, B:413:0x0973, B:416:0x0981, B:417:0x0988, B:420:0x0996, B:421:0x099d, B:424:0x09ab, B:425:0x09b2, B:428:0x09c0, B:429:0x09c7, B:432:0x09d5, B:433:0x09dc, B:436:0x09ea, B:437:0x09f1, B:440:0x09ff, B:441:0x0a06, B:444:0x0a14, B:445:0x0a27, B:448:0x0a35, B:449:0x0a3c, B:452:0x0a4a, B:453:0x0a51, B:456:0x0a5f, B:458:0x0a68, B:460:0x0a70, B:462:0x0a76, B:464:0x0a7c, B:466:0x0a89, B:469:0x0a8e, B:357:0x086f, B:359:0x087d, B:361:0x088b), top: B:1055:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0921 A[Catch: IOException -> 0x0044, TryCatch #89 {IOException -> 0x0044, blocks: (B:3:0x000e, B:5:0x0032, B:8:0x003a, B:15:0x0049, B:17:0x0051, B:18:0x0056, B:20:0x005c, B:21:0x0062, B:24:0x006a, B:27:0x0072, B:29:0x0079, B:352:0x0860, B:355:0x0866, B:363:0x0894, B:365:0x089c, B:368:0x08a2, B:370:0x08ab, B:372:0x08b9, B:373:0x08bf, B:375:0x08c7, B:378:0x08cd, B:380:0x08d7, B:382:0x08e5, B:383:0x08ec, B:385:0x08f4, B:388:0x08fa, B:390:0x0904, B:392:0x0912, B:393:0x0919, B:395:0x0921, B:398:0x0927, B:400:0x0931, B:402:0x093f, B:403:0x0946, B:405:0x094e, B:408:0x0954, B:410:0x095e, B:412:0x096c, B:413:0x0973, B:416:0x0981, B:417:0x0988, B:420:0x0996, B:421:0x099d, B:424:0x09ab, B:425:0x09b2, B:428:0x09c0, B:429:0x09c7, B:432:0x09d5, B:433:0x09dc, B:436:0x09ea, B:437:0x09f1, B:440:0x09ff, B:441:0x0a06, B:444:0x0a14, B:445:0x0a27, B:448:0x0a35, B:449:0x0a3c, B:452:0x0a4a, B:453:0x0a51, B:456:0x0a5f, B:458:0x0a68, B:460:0x0a70, B:462:0x0a76, B:464:0x0a7c, B:466:0x0a89, B:469:0x0a8e, B:357:0x086f, B:359:0x087d, B:361:0x088b), top: B:1055:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x094e A[Catch: IOException -> 0x0044, TryCatch #89 {IOException -> 0x0044, blocks: (B:3:0x000e, B:5:0x0032, B:8:0x003a, B:15:0x0049, B:17:0x0051, B:18:0x0056, B:20:0x005c, B:21:0x0062, B:24:0x006a, B:27:0x0072, B:29:0x0079, B:352:0x0860, B:355:0x0866, B:363:0x0894, B:365:0x089c, B:368:0x08a2, B:370:0x08ab, B:372:0x08b9, B:373:0x08bf, B:375:0x08c7, B:378:0x08cd, B:380:0x08d7, B:382:0x08e5, B:383:0x08ec, B:385:0x08f4, B:388:0x08fa, B:390:0x0904, B:392:0x0912, B:393:0x0919, B:395:0x0921, B:398:0x0927, B:400:0x0931, B:402:0x093f, B:403:0x0946, B:405:0x094e, B:408:0x0954, B:410:0x095e, B:412:0x096c, B:413:0x0973, B:416:0x0981, B:417:0x0988, B:420:0x0996, B:421:0x099d, B:424:0x09ab, B:425:0x09b2, B:428:0x09c0, B:429:0x09c7, B:432:0x09d5, B:433:0x09dc, B:436:0x09ea, B:437:0x09f1, B:440:0x09ff, B:441:0x0a06, B:444:0x0a14, B:445:0x0a27, B:448:0x0a35, B:449:0x0a3c, B:452:0x0a4a, B:453:0x0a51, B:456:0x0a5f, B:458:0x0a68, B:460:0x0a70, B:462:0x0a76, B:464:0x0a7c, B:466:0x0a89, B:469:0x0a8e, B:357:0x086f, B:359:0x087d, B:361:0x088b), top: B:1055:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0b18  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0c0b  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0c19 A[Catch: all -> 0x0b3e, TRY_ENTER, TryCatch #8 {all -> 0x0b3e, blocks: (B:504:0x0b39, B:543:0x0c19, B:545:0x0c21, B:547:0x0c27, B:549:0x0c2d, B:551:0x0c45, B:552:0x0c5e, B:558:0x0c86, B:560:0x0c8c, B:562:0x0c92, B:565:0x0cb7, B:564:0x0c9f), top: B:941:0x0b39, inners: #14, #50, #99 }] */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0e74  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0ef7  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0f49 A[Catch: all -> 0x0f21, TRY_ENTER, TryCatch #0 {all -> 0x0f21, blocks: (B:661:0x0f03, B:663:0x0f09, B:665:0x0f0f, B:669:0x0f2b, B:672:0x0f49, B:674:0x0f4f, B:676:0x0f55, B:678:0x0f67, B:685:0x0f91), top: B:925:0x0f03, inners: #6, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:720:0x1069  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x1218  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x1227  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x1287  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x1319  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x1432 A[PHI: r42
  0x1432: PHI (r42v4 java.lang.CharSequence) = (r42v3 java.lang.CharSequence), (r42v7 java.lang.CharSequence) binds: [B:756:0x1225, B:824:0x1430] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:828:0x1447 A[Catch: all -> 0x1635, TryCatch #5 {all -> 0x1635, blocks: (B:826:0x143d, B:828:0x1447, B:830:0x144f, B:838:0x1487, B:837:0x146f, B:832:0x1457), top: B:935:0x143d, inners: #42, #97 }] */
    /* JADX WARN: Removed duplicated region for block: B:863:0x154b  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x1639  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x1693  */
    /* JADX WARN: Removed duplicated region for block: B:925:0x0f03 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:983:0x0c78 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type update failed for variable: r1v0 ??, new type: ʼˏ.ʼ
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 59281. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:58)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Type update failed for variable: r45v0 'this'  ??, new type: ʼˏ.ʼ
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 59281. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:58)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Type update failed for variable: r45v0 'this'  ??, new type: ʼˏ.ʼ
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 59281. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:72)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7392() {
        /*
            Method dump skipped, instruction units count: 5928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7392():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ee A[PHI: r13
  0x00ee: PHI (r13v2 int) = (r13v1 int), (r13v11 int) binds: [B:20:0x006c, B:22:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7393() {
        /*
            Method dump skipped, instruction units count: 3148
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7393():void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m7394() {
        String str;
        String str2;
        this.f7312 = "SU Java-Code Running! javaroot.utils.custompatch\n";
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        while (i < this.f7279.size()) {
            C2717 c2717 = this.f7279.get(i);
            if (c2717.f7500) {
                z = true;
            }
            if (!c2717.f7499) {
                z2 = false;
            }
            String str3 = "";
            if (c2717.f7481 == 12) {
                if (i + 1 != this.f7279.size()) {
                    this.f7312 += ("next_custom_patch_maker_for_split\n");
                }
                z = false;
                z2 = true;
            }
            int i2 = c2717.f7481;
            String str4 = "---------------------------------\n";
            if (i2 == 2 || i2 == 6 || i2 == 7 || i2 == 11 || i2 == 8 || i2 == 27 || i2 == 9) {
                Iterator<C2707> it = c2717.f7486.iterator();
                while (it.hasNext()) {
                    C2707 next = it.next();
                    Iterator<File> it2 = next.f7431.iterator();
                    while (true) {
                        Iterator<C2707> it3 = it;
                        int i3 = i;
                        boolean z3 = z2;
                        if (it2.hasNext()) {
                            Iterator<File> it4 = it2;
                            File next2 = it2.next();
                            boolean z4 = z;
                            String str5 = str3 + str4;
                            String str6 = str4;
                            int i4 = c2717.f7481;
                            String str7 = str3;
                            if (i4 == 2) {
                                str5 = str5 + C2698.m7414("Patch for libraries") + " " + next2.getName() + ":\n";
                            } else if (i4 == 11) {
                                str5 = str5 + C2698.m7414("Patch for libraries") + " (arm64-v8a)\n" + next2.getName() + ":\n";
                            } else if (i4 != 27) {
                                switch (i4) {
                                    case 6:
                                        str5 = str5 + C2698.m7414("Patch for libraries") + " (armeabi)\n" + next2.getName() + ":\n";
                                        break;
                                    case 7:
                                        str5 = str5 + C2698.m7414("Patch for libraries") + " (armeabi-v7a)\n" + next2.getName() + ":\n";
                                        break;
                                    case 8:
                                        str5 = str5 + C2698.m7414("Patch for libraries") + " (MIPS)\n" + next2.getName() + ":\n";
                                        break;
                                    case 9:
                                        str5 = str5 + C2698.m7414("Patch for libraries") + " (x86)\n" + next2.getName() + ":\n";
                                        break;
                                }
                            } else {
                                str5 = str5 + C2698.m7414("Patch for libraries") + " (x86_64)\n" + next2.getName() + ":\n";
                            }
                            this.f7312 += (((str5 + "---------------------------------\n\n") + c2717.f7484) + next.m7421(next2));
                            z = z4;
                            it = it3;
                            i = i3;
                            z2 = z3;
                            it2 = it4;
                            str4 = str6;
                            str3 = str7;
                        } else {
                            boolean z5 = z;
                            String str8 = str3;
                            String str9 = str4;
                            if (next.f7431.size() == 0) {
                                StringBuilder sb = new StringBuilder();
                                str = str8;
                                sb.append(str);
                                sb.append(str9);
                                String string = sb.toString();
                                int i5 = c2717.f7481;
                                if (i5 == 2) {
                                    string = string + C2698.m7414("Patch for libraries") + " " + next.f7427 + ":\n";
                                } else if (i5 == 11) {
                                    string = string + C2698.m7414("Patch for libraries") + " (arm64-v8a)\n" + next.f7427 + ":\n";
                                } else if (i5 != 27) {
                                    switch (i5) {
                                        case 6:
                                            string = string + C2698.m7414("Patch for libraries") + " (armeabi)\n" + next.f7427 + ":\n";
                                            break;
                                        case 7:
                                            string = string + C2698.m7414("Patch for libraries") + " (armeabi-v7a)\n" + next.f7427 + ":\n";
                                            break;
                                        case 8:
                                            string = string + C2698.m7414("Patch for libraries") + " (MIPS)\n" + next.f7427 + ":\n";
                                            break;
                                        case 9:
                                            string = string + C2698.m7414("Patch for libraries") + " (x86)\n" + next.f7427 + ":\n";
                                            break;
                                    }
                                } else {
                                    string = string + C2698.m7414("Patch for libraries") + " (x86_64)\n" + next.f7427 + ":\n";
                                }
                                this.f7312 += (((string + "---------------------------------\n\n") + c2717.f7484) + next.f7441);
                            } else {
                                str = str8;
                            }
                            str3 = str;
                            z = z5;
                            it = it3;
                            i = i3;
                            z2 = z3;
                            str4 = str9;
                        }
                    }
                }
            }
            int i6 = i;
            boolean z6 = z;
            boolean z7 = z2;
            String str10 = str3;
            String str11 = str4;
            if (c2717.f7481 == 18) {
                for (C2707 c2707 : c2717.f7486) {
                    for (File file : c2707.f7431) {
                        this.f7312 += (((((str10 + str11) + C2698.m7414("Patch for") + " " + file.getName() + ":\n") + "---------------------------------\n\n") + c2717.f7484) + c2707.m7421(file));
                    }
                    String str12 = str11;
                    if (c2707.f7431.size() == 0) {
                        this.f7312 += (((((str10 + str12) + C2698.m7414("Patch for") + " " + c2707.f7427 + ":\n") + "---------------------------------\n\n") + c2717.f7484) + c2707.f7441);
                    }
                    str11 = str12;
                }
            }
            String str13 = str11;
            if (c2717.f7481 == 22) {
                this.f7312 += ((((str10 + str13) + C2698.m7414("Patch for files from directory") + "\n") + "---------------------------------\n\n") + c2717.f7484);
                for (C2707 c27072 : c2717.f7486) {
                    ArrayList<File> arrayList = c27072.f7431;
                    if (arrayList == null || arrayList.size() == 0) {
                        this.f7312 += c27072.f7441;
                    }
                    for (File file2 : c27072.f7431) {
                        this.f7312 += (((((str10 + str13) + C2698.m7414("Patch for") + " " + file2.getName() + ":\n") + "---------------------------------\n\n") + c2717.f7484) + c27072.m7421(file2));
                    }
                }
            }
            if (c2717.f7481 == 23) {
                this.f7312 += ((((str10 + str13) + C2698.m7414("Blocking internet hosts") + ":\n") + "---------------------------------\n\n") + c2717.f7484);
            }
            if (c2717.f7481 == 14) {
                for (C2707 c27073 : c2717.f7486) {
                    for (File file3 : c27073.f7431) {
                        this.f7312 += (((((str10 + str13) + C2698.m7414("Patch for") + " " + file3.getName() + ":\n") + "---------------------------------\n\n") + c2717.f7484) + c27073.m7421(file3));
                    }
                }
            }
            if (c2717.f7481 == 16) {
                for (C2713 c2713 : c2717.f7487) {
                    this.f7312 += ((((str10 + "---------------------------\n") + "Set permissions " + c2713.f7463 + " for file:\n" + c2713.f7462 + "\n") + "---------------------------\n\n") + c2717.f7484);
                }
            }
            if (c2717.f7481 == 17) {
                for (C2706 c2706 : c2717.f7488) {
                    this.f7312 += (((((str10 + "---------------------------\n") + "Copy file " + c2706.f7424 + " to:\n" + c2706.f7425 + "\n") + "---------------------------\n\n") + c2717.f7484 + c2706.f7426) + "\n");
                }
            }
            if (c2717.f7481 == 15) {
                String str14 = str10;
                for (C2718 c2718 : c2717.f7495) {
                    if (str14.equals(c2718.f7501)) {
                        str2 = str10;
                    } else {
                        str14 = c2718.f7501;
                        str2 = (((str10 + "---------------------------\n") + "Open SqLite database\n" + c2718.f7501 + "\n") + "---------------------------\n\n") + c2717.f7484;
                    }
                    if (c2718.f7503) {
                        str2 = str2 + "Execute:\n" + c2718.f7502 + "\n";
                    }
                    this.f7312 += (str2 + "\n");
                }
            }
            if (c2717.f7481 == 21) {
                String str15 = str10;
                for (C2711 c2711 : c2717.f7496) {
                    if (!str15.equals(c2711.f7449)) {
                        String str16 = c2711.f7449;
                        File file4 = c2711.f7450;
                        if (file4 == null || !file4.exists()) {
                            c2711.f7457 = false;
                        } else {
                            this.f7312 += "\nfound_pref_file_for_edit_" + c2717.f7498 + "\n" + c2711.f7450.getAbsolutePath() + "\n";
                        }
                        str15 = str16;
                    }
                }
            }
            if (c2717.f7481 == 4) {
                if (z6 && !z7) {
                    this.f7312 += "for_insert_result_not_all_patch_" + c2717.f7498 + "\n";
                }
                if (!z7 && !z6) {
                    this.f7312 += "for_insert_result_all_not_patch_" + c2717.f7498 + "\n";
                }
            }
            i = i6 + 1;
            z = z6;
            z2 = z7;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public C2729 m7395(C2717 c2717, String str, int i) {
        String str2;
        C2717 c27172;
        String str3;
        C2717 c27173 = c2717;
        int i2 = i;
        String str4 = "+";
        String strTrim = str.trim();
        String[] strArr = new String[strTrim.split("[ \t]+").length];
        String[] strArrSplit = strTrim.split("[ \t]+");
        int[] iArr = new int[strArrSplit.length];
        byte[] bArr = new byte[strArrSplit.length];
        int[] iArr2 = new int[strArrSplit.length];
        int i3 = 0;
        int i4 = 0;
        while (i4 < strArrSplit.length) {
            iArr2[i4] = i3;
            if (strArrSplit[i4].contains("*") && !strArrSplit[i4].contains("**")) {
                ArrayList<C2707> arrayList = c27173.f7486;
                arrayList.get(arrayList.size() - 1).f7436 = true;
                strArrSplit[i4] = "60";
            }
            byte[] bArr2 = bArr;
            if (i2 != 0) {
                str2 = str4;
                if (i2 == 1) {
                    c27172 = c2717;
                    str3 = str2;
                    try {
                        if (strArrSplit[i4].contains("**") || strArrSplit[i4].matches("\\?+")) {
                            strArrSplit[i4] = "60";
                            iArr[i4] = 1;
                        } else {
                            iArr[i4] = 0;
                        }
                        if (strArrSplit[i4].toUpperCase().contains("R")) {
                            iArr[i4] = Integer.valueOf(strArrSplit[i4].replace("R", "")).intValue() + 2;
                            strArrSplit[i4] = "60";
                        }
                        bArr2[i4] = Integer.valueOf(strArrSplit[i4], 16).byteValue();
                    } catch (Exception e) {
                        e.printStackTrace();
                        c27172.m7426("search pattern read: " + e);
                    }
                } else if (i2 != 2) {
                    c27172 = c2717;
                } else {
                    try {
                        if (strArrSplit[i4].contains("**") || strArrSplit[i4].matches("\\?+")) {
                            strArrSplit[i4] = "60";
                            iArr[i4] = 0;
                        } else {
                            iArr[i4] = 1;
                        }
                        if (strArrSplit[i4].toLowerCase().contains("sq")) {
                            strArrSplit[i4] = "60";
                            iArr[i4] = 253;
                        }
                        if (strArrSplit[i4].toUpperCase().contains("S") && !strArrSplit[i4].toUpperCase().contains("SQ")) {
                            iArr[i4] = 255;
                            iArr2[i4] = Integer.valueOf(strArrSplit[i4].toUpperCase().replace("S", ""), 10).intValue();
                            strArrSplit[i4] = "60";
                        }
                        if (strArrSplit[i4].contains("W") || strArrSplit[i4].contains("w") || strArrSplit[i4].contains("R") || strArrSplit[i4].contains("R")) {
                            iArr[i4] = Integer.valueOf(strArrSplit[i4].toLowerCase().replace("w", "").replace(InternalZipConstants.READ_MODE, "")).intValue() + 2;
                            strArrSplit[i4] = "60";
                        }
                        if (strArrSplit[i4].contains("-")) {
                            iArr[i4] = Integer.valueOf(strArrSplit[i4].toLowerCase().replace("-", "")).intValue() + 2;
                            strArrSplit[i4] = "0";
                        }
                        str3 = str2;
                    } catch (Exception e2) {
                        e = e2;
                        str3 = str2;
                    }
                    try {
                        if (strArrSplit[i4].contains(str3)) {
                            iArr[i4] = Integer.valueOf(strArrSplit[i4].toLowerCase().replace(str3, "")).intValue() + 2;
                            strArrSplit[i4] = "1";
                        }
                        bArr2[i4] = Integer.valueOf(strArrSplit[i4], 16).byteValue();
                        c27172 = c2717;
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        c27172 = c2717;
                        c27172.m7426("Exception " + e.toString());
                    }
                }
                str2 = str3;
            } else {
                str2 = str4;
                c27172 = c2717;
                try {
                    if (strArrSplit[i4].contains("**") || strArrSplit[i4].matches("\\?+")) {
                        strArrSplit[i4] = "60";
                        iArr[i4] = 1;
                    } else {
                        try {
                            iArr[i4] = 0;
                        } catch (Exception e4) {
                            e = e4;
                            e.printStackTrace();
                            c27172.m7426(" " + e);
                        }
                    }
                    if (strArrSplit[i4].contains("W") || strArrSplit[i4].contains("w") || strArrSplit[i4].contains("R") || strArrSplit[i4].contains(InternalZipConstants.READ_MODE)) {
                        iArr[i4] = Integer.valueOf(strArrSplit[i4].toLowerCase().replace("w", "").replace(InternalZipConstants.READ_MODE, "")).intValue() + 2;
                        strArrSplit[i4] = "60";
                    }
                    bArr2[i4] = Integer.valueOf(strArrSplit[i4], 16).byteValue();
                } catch (Exception e5) {
                    e = e5;
                }
            }
            i4++;
            i2 = i;
            c27173 = c27172;
            bArr = bArr2;
            str4 = str2;
            i3 = 0;
        }
        return new C2729(bArr, iArr, iArr2);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public ArrayList<File> m7396() {
        ArrayList<File> arrayList = new ArrayList<>();
        try {
            for (File file : new File(this.f7318).listFiles()) {
                if (file.getName().toLowerCase().startsWith("classes") && file.getName().endsWith(".dex")) {
                    arrayList.add(file);
                }
            }
        } catch (FileNotFoundException unused) {
            C3069.m8102(f7268 + " unzip classes.dex fault!\n\n");
        } catch (Exception e) {
            C3069.m8102("Extract classes.dex error: " + e.toString());
        }
        if (arrayList.size() == 0) {
            throw new FileNotFoundException();
        }
        if (arrayList.size() > 0) {
            Iterator<File> it = arrayList.iterator();
            while (it.hasNext()) {
                if (!it.next().exists()) {
                    throw new FileNotFoundException();
                }
            }
        }
        C3069.m8102("get classes.dex " + arrayList.size());
        return arrayList;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public String m7397(String str) {
        try {
            return new C2691(this.f7345, new File(this.f7318)).m7383(str);
        } catch (Exception e) {
            C3069.m8102("File select error: " + e.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean m7398() {
        Iterator<C2717> it = this.f7279.iterator();
        while (it.hasNext()) {
            int i = it.next().f7481;
            if (i == 2 || i == 6 || i == 7 || i == 9 || i == 27 || i == 8 || i == 11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public boolean m7399() {
        Iterator<C2717> it = this.f7279.iterator();
        while (it.hasNext()) {
            int i = it.next().f7481;
            if (i == 1 || i == 21 || i == 17 || this.f7284 || this.f7282) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00ae, code lost:
    
        p037.C2604.m7236(r13.f7432);
        p037.C2604.m6977(r11, r13);
        p037.C2604.m7061(r11, r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0716 A[Catch: BufferUnderflowException | Exception -> 0x0806, IndexOutOfBoundsException -> 0x080d, TRY_LEAVE, TryCatch #56 {IndexOutOfBoundsException -> 0x080d, BufferUnderflowException | Exception -> 0x0806, blocks: (B:225:0x0713, B:227:0x0716), top: B:415:0x0713 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x086b A[Catch: BufferUnderflowException -> 0x00c0, FileNotFoundException -> 0x00c4, Exception -> 0x0862, TRY_ENTER, TryCatch #45 {FileNotFoundException -> 0x00c4, BufferUnderflowException -> 0x00c0, Exception -> 0x0862, blocks: (B:268:0x083c, B:270:0x0844, B:278:0x086b, B:280:0x0871, B:282:0x087b, B:284:0x087f, B:286:0x088d), top: B:425:0x083c }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x08a4 A[Catch: Exception -> 0x0911, BufferUnderflowException -> 0x0915, FileNotFoundException -> 0x0918, TryCatch #44 {FileNotFoundException -> 0x0918, BufferUnderflowException -> 0x0915, Exception -> 0x0911, blocks: (B:294:0x08a1, B:296:0x08a4, B:298:0x08aa, B:301:0x08b6, B:303:0x08bc, B:305:0x08c0, B:307:0x08d2, B:309:0x08d8, B:317:0x0964, B:319:0x0968, B:321:0x097a, B:322:0x09b6, B:324:0x09ba, B:326:0x09be, B:328:0x09c4, B:329:0x09f7, B:314:0x091b, B:333:0x0a3d, B:335:0x0a49, B:336:0x0a7c), top: B:427:0x08a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0a36  */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7400(java.io.File r41, p040.C2717 r42, p040.C2707 r43) {
        /*
            Method dump skipped, instruction units count: 2839
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7400(java.io.File, ʼי.ـ, ʼי.ʿ):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x029a  */
    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7401(p040.C2707 r22, p040.C2717 r23) {
        /*
            Method dump skipped, instruction units count: 1217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7401(ʼי.ʿ, ʼי.ـ):void");
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public C2728[] m7402(ArrayList<C2728> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f7594) {
                arrayList.remove(size);
            }
        }
        return (C2728[]) arrayList.toArray(new C2728[arrayList.size()]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:229|(2:560|230)|(8:231|232|(6:556|234|235|(10:238|239|568|240|(1:285)(7:243|244|616|245|(0)(5:249|(16:251|252|612|253|254|610|255|256|606|257|258|600|259|260|586|261)(1:276)|277|(1:279)|280)|281|286)|282|281|286|594|236)|650|289)(1:649)|264|265|451|647|452)|292|(7:608|296|(8:299|300|590|301|(1:322)(5:304|305|592|306|(5:310|(1:312)|315|(1:317)|318))|319|323|297)|652|326|293|294)|651|327|(5:558|330|(5:333|(1:354)(5:336|337|562|338|(5:342|(1:344)|347|(1:349)|350))|351|355|331)|654|328)|653|356|(8:359|360|572|361|(5:364|(1:385)(5:367|368|582|369|(5:373|(1:375)|378|(1:380)|381))|382|386|362)|656|387|357)|655|388|(8:391|392|588|393|(5:396|(1:415)(4:399|400|401|(5:405|(1:407)|408|(1:410)|411))|412|416|394)|658|417|389)|657|418|419|584|420|(6:423|(1:442)(6:431|432|574|433|(1:435)(1:438)|439)|443|(2:445|660)(1:661)|446|421)|659|447|648|452|227) */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0c3b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0c3c, code lost:
    
        r15 = r34;
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x042b  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7403() {
        /*
            Method dump skipped, instruction units count: 4154
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7403():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x054f A[Catch: all -> 0x0509, IOException -> 0x0563, TryCatch #7 {all -> 0x0509, blocks: (B:206:0x0506, B:214:0x0513, B:216:0x051b, B:218:0x051f, B:223:0x0545, B:224:0x0548, B:226:0x054f, B:228:0x0555, B:230:0x055d), top: B:250:0x0506 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0580 A[LOOP:1: B:14:0x002d->B:243:0x0580, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0591 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x057d A[EDGE_INSN: B:299:0x057d->B:241:0x057d BREAK  A[LOOP:8: B:225:0x054d->B:234:0x0565], SYNTHETIC] */
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7404(p040.C2730 r37, java.io.File r38) {
        /*
            Method dump skipped, instruction units count: 1431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7404(ʼי.ﾞﾞ, java.io.File):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0524  */
    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7405() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1739
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7405():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x0327, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0333 A[LOOP:0: B:6:0x0016->B:224:0x0333, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0337 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m7406(java.nio.MappedByteBuffer r19, byte[] r20, p040.C2728[] r21, p040.C2728 r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7406(java.nio.MappedByteBuffer, byte[], ʼי.ﹶ[], ʼי.ﹶ, int, int):boolean");
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void m7407(C2707 c2707, C2717 c2717) {
        try {
            new C2604("").m7350(c2707.f7431, new File(c2707.f7427), c2707.f7428);
        } catch (Throwable th) {
            th.printStackTrace();
            c2717.m7426(f7268 + "no access to directory.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x026d A[Catch: Exception -> 0x02cb, BufferUnderflowException -> 0x02ce, FileNotFoundException -> 0x0479, TRY_ENTER, TryCatch #9 {FileNotFoundException -> 0x0479, BufferUnderflowException -> 0x02ce, Exception -> 0x02cb, blocks: (B:106:0x0266, B:109:0x026d, B:111:0x0273, B:114:0x027f, B:116:0x0285, B:118:0x0289, B:120:0x029b, B:125:0x02d1, B:127:0x02d5, B:129:0x02e7, B:130:0x0316, B:132:0x031a, B:134:0x031e, B:137:0x034f, B:138:0x037e, B:140:0x0382, B:142:0x0385, B:144:0x038b, B:146:0x03ae, B:148:0x03b5, B:155:0x03d9, B:157:0x03df, B:160:0x041c, B:154:0x03ca, B:161:0x041e, B:163:0x0425), top: B:184:0x0266 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0385 A[Catch: Exception -> 0x02cb, BufferUnderflowException -> 0x02ce, FileNotFoundException -> 0x0479, TryCatch #9 {FileNotFoundException -> 0x0479, BufferUnderflowException -> 0x02ce, Exception -> 0x02cb, blocks: (B:106:0x0266, B:109:0x026d, B:111:0x0273, B:114:0x027f, B:116:0x0285, B:118:0x0289, B:120:0x029b, B:125:0x02d1, B:127:0x02d5, B:129:0x02e7, B:130:0x0316, B:132:0x031a, B:134:0x031e, B:137:0x034f, B:138:0x037e, B:140:0x0382, B:142:0x0385, B:144:0x038b, B:146:0x03ae, B:148:0x03b5, B:155:0x03d9, B:157:0x03df, B:160:0x041c, B:154:0x03ca, B:161:0x041e, B:163:0x0425), top: B:184:0x0266 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0181 A[Catch: Exception -> 0x0154, TRY_LEAVE, TryCatch #9 {Exception -> 0x0154, blocks: (B:30:0x010e, B:32:0x0114, B:35:0x0122, B:41:0x0175, B:42:0x017e, B:44:0x0181, B:47:0x018a, B:49:0x0190, B:54:0x019b, B:56:0x01a1, B:57:0x01a5, B:81:0x01fc, B:60:0x01b5, B:61:0x01ba, B:63:0x01c2, B:67:0x01ce, B:69:0x01d4, B:70:0x01d8, B:72:0x01df, B:77:0x01f2, B:73:0x01e4, B:76:0x01eb, B:65:0x01c8, B:40:0x0159), top: B:180:0x010e }] */
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7408(java.io.File r23, p040.C2717 r24, p040.C2707 r25) {
        /*
            Method dump skipped, instruction units count: 1168
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7408(java.io.File, ʼי.ـ, ʼי.ʿ):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01fb A[Catch: Exception -> 0x002b, FileNotFoundException -> 0x038b, TryCatch #5 {FileNotFoundException -> 0x038b, Exception -> 0x002b, blocks: (B:3:0x000b, B:6:0x001a, B:8:0x0022, B:11:0x002e, B:13:0x0036, B:16:0x0042, B:19:0x0062, B:21:0x007e, B:24:0x0088, B:34:0x00d6, B:36:0x00dc, B:37:0x00fd, B:39:0x0103, B:40:0x011f, B:42:0x0125, B:43:0x0143, B:45:0x0149, B:46:0x0167, B:48:0x016d, B:49:0x018b, B:51:0x0191, B:52:0x01af, B:54:0x01b5, B:56:0x01e7, B:57:0x01ed, B:60:0x01f5, B:61:0x01fa, B:62:0x01fb, B:64:0x0217, B:65:0x022b, B:67:0x0247, B:68:0x025b, B:71:0x0264, B:77:0x02ab, B:80:0x02b3, B:81:0x02b8, B:82:0x02b9, B:83:0x02e3, B:85:0x02e9, B:101:0x0363, B:104:0x036b, B:105:0x0370), top: B:116:0x000b }] */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.File m7409(p040.C2717 r9) {
        /*
            Method dump skipped, instruction units count: 941
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2692.m7409(ʼי.ـ):java.io.File");
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void m7410(C2707 c2707, C2717 c2717) {
        try {
            if (c2707.f7427.trim().equals("*")) {
                c2707.f7437 = true;
                ArrayList<File> arrayList = new ArrayList<>();
                new C2604("").m7348(new File(this.f7318 + "/lib/"), ".so", arrayList);
                if (arrayList.size() > 0) {
                    for (File file : arrayList) {
                        if (file.length() > 0) {
                            c2707.f7431.add(file);
                        }
                    }
                    return;
                }
                return;
            }
            int i = c2717.f7481;
            if (i == 2) {
                String str = this.f7318 + "/lib/armeabi/" + c2707.f7427;
                if (new File(str).exists()) {
                    c2707.f7431.add(new File(str));
                }
                String str2 = this.f7318 + "/lib/armeabi-v7a/" + c2707.f7427;
                if (new File(str2).exists()) {
                    c2707.f7431.add(new File(str2));
                }
                String str3 = this.f7318 + "/lib/mips/" + c2707.f7427;
                if (new File(str3).exists()) {
                    c2707.f7431.add(new File(str3));
                }
                String str4 = this.f7318 + "/lib/x86/" + c2707.f7427;
                if (new File(str4).exists()) {
                    c2707.f7431.add(new File(str4));
                }
                String str5 = this.f7318 + "/lib/x86_64/" + c2707.f7427;
                if (new File(str5).exists()) {
                    c2707.f7431.add(new File(str5));
                }
                String str6 = this.f7318 + "/lib/arm64-v8a/" + c2707.f7427;
                if (new File(str6).exists()) {
                    c2707.f7431.add(new File(str6));
                    return;
                }
                return;
            }
            if (i == 11) {
                c2707.f7431.clear();
                String str7 = this.f7318 + "/lib/arm64-v8a/" + c2707.f7427;
                if (!new File(this.f7318 + "/lib/arm64-v8a/" + c2707.f7427).exists()) {
                    throw new FileNotFoundException();
                }
                c2707.f7431.add(new File(str7));
                return;
            }
            if (i == 27) {
                c2707.f7431.clear();
                String str8 = this.f7318 + "/lib/x86_64/" + c2707.f7427;
                if (!new File(this.f7318 + "/lib/x86_64/" + c2707.f7427).exists()) {
                    throw new FileNotFoundException();
                }
                c2707.f7431.add(new File(str8));
                return;
            }
            switch (i) {
                case 6:
                    c2707.f7431.clear();
                    String str9 = this.f7318 + "/lib/armeabi/" + c2707.f7427;
                    if (!new File(this.f7318 + "/lib/armeabi/" + c2707.f7427).exists()) {
                        throw new FileNotFoundException();
                    }
                    c2707.f7431.add(new File(str9));
                    return;
                case 7:
                    c2707.f7431.clear();
                    String str10 = this.f7318 + "/lib/armeabi-v7a/" + c2707.f7427;
                    if (!new File(this.f7318 + "/lib/armeabi-v7a/" + c2707.f7427).exists()) {
                        throw new FileNotFoundException();
                    }
                    c2707.f7431.add(new File(str10));
                    return;
                case 8:
                    c2707.f7431.clear();
                    String str11 = this.f7318 + "/lib/mips/" + c2707.f7427;
                    if (!new File(this.f7318 + "/lib/mips/" + c2707.f7427).exists()) {
                        throw new FileNotFoundException();
                    }
                    c2707.f7431.add(new File(str11));
                    return;
                case 9:
                    c2707.f7431.clear();
                    String str12 = this.f7318 + "/lib/x86/" + c2707.f7427;
                    if (!new File(this.f7318 + "/lib/x86/" + c2707.f7427).exists()) {
                        throw new FileNotFoundException();
                    }
                    c2707.f7431.add(new File(str12));
                    return;
                default:
                    return;
            }
        } catch (FileNotFoundException e) {
            C3069.m8102(f7268 + "Lib not found!" + e.toString());
        } catch (Exception e2) {
            C3069.m8102(f7268 + "Lib select error: " + e2.toString());
        }
    }
}
