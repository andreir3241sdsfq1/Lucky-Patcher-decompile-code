package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.analysis.RegisterType;
import p037.C2604;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: javaroot.utils.ʼʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1676 {

    /* JADX INFO: renamed from: javaroot.utils.ʼʽ$ʻ, reason: contains not printable characters */
    class C1677 {
        C1677() {
        }
    }

    public static void main(String[] strArr) {
        String str;
        File file;
        File file2;
        String str2 = "Error: core.odex not found!\n\nPlease Odex core.jar and try again!";
        C2604.m7291(new C1677());
        byte[] bArr = {57, 102, 8, 0, 57, 102, 4, 0, RegisterType.REFERENCE, DerValue.tag_IA5String, RegisterType.REFERENCE, 6, RegisterType.REFERENCE, 6, RegisterType.DOUBLE_HI, 6};
        byte[] bArr2 = {0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {RegisterType.REFERENCE, 102, 56, 102, 102, 102, 26, 102, 102, 102, 26, 102, 102, 102, 113, 102, 102, 102, 102, 102, 19, 102, -19, -1};
        byte[] bArr4 = {0, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 0, 0};
        byte[] bArr5 = {DerValue.TAG_CONTEXT, 0, 57, 102, 102, 102, 102, 102, 102, 102, 102, 102, 102, 102, 53, -120, 102, 102, 26};
        byte[] bArr6 = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 0};
        File file3 = null;
        try {
            file2 = new File("/system/framework/core.odex");
        } catch (FileNotFoundException unused) {
        } catch (Exception e) {
            e = e;
        }
        try {
            if (file2.exists()) {
                file3 = file2;
            } else {
                String[] strArr2 = {"/data/dalvik-cache/", "/data/dalvik-cache/arm/", "/sd-ext/data/dalvik-cache/", "/cache/dalvik-cache/", "/sd-ext/data/cache/dalvik-cache/", "/data/cache/dalvik-cache/"};
                file3 = file2;
                int i = 0;
                for (int i2 = 6; i < i2; i2 = 6) {
                    File file4 = new File(strArr2[i] + "system@framework@core.jar@classes.dex");
                    if (file4.exists()) {
                        System.out.println("Dalvik Cache (" + file4.toString() + ")!");
                        file3 = file4;
                    }
                    i++;
                }
            }
        } catch (FileNotFoundException unused2) {
            file3 = file2;
            System.out.println("Error: core.odex not found!\n\nPlease Odex core.jar and try again!");
        } catch (Exception e2) {
            e = e2;
            file3 = file2;
            System.out.println("Exception e" + e.toString());
        }
        if (!file3.exists()) {
            throw new FileNotFoundException();
        }
        File file5 = new File("/system/framework/patch1.done");
        File file6 = new File("/system/framework/patch2.done");
        File file7 = new File("/system/framework/patch1.2.done");
        File file8 = new File("/system/framework/patch3.done");
        file5.delete();
        file6.delete();
        file7.delete();
        file8.delete();
        try {
            try {
                if (C2604.m7071("/system/framework/services.jar").exists()) {
                    file = file3;
                } else {
                    file = new File("/system/framework/services.odex");
                    if (!file.exists()) {
                        throw new FileNotFoundException();
                    }
                }
                File file9 = new File("/system/framework/patch3.done");
                file9.delete();
                FileChannel channel = new RandomAccessFile(file, InternalZipConstants.READ_MODE).getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, (int) channel.size());
                while (map.hasRemaining()) {
                    try {
                        int iPosition = map.position();
                        byte b = map.get();
                        if (b == bArr[0]) {
                            int i3 = iPosition + 1;
                            map.position(i3);
                            str = str2;
                            byte b2 = map.get();
                            int i4 = 1;
                            while (true) {
                                try {
                                    if (b2 != bArr[i4] && bArr2[i4] != 1) {
                                        break;
                                    }
                                    int i5 = i4 + 1;
                                    if (i5 == 16) {
                                        System.out.println("Core patch3 found!\n");
                                        file9.createNewFile();
                                        break;
                                    } else {
                                        b2 = map.get();
                                        i4 = i5;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    try {
                                        System.out.println("" + e);
                                        channel.close();
                                    } catch (FileNotFoundException unused3) {
                                        System.out.println(str);
                                    }
                                    C2604.m7016();
                                }
                            }
                            map.position(i3);
                        } else {
                            str = str2;
                        }
                        if (b == bArr3[0]) {
                            int i6 = iPosition + 1;
                            map.position(i6);
                            byte b3 = map.get();
                            int i7 = 1;
                            while (true) {
                                if (b3 != bArr3[i7] && bArr4[i7] != 1) {
                                    break;
                                }
                                int i8 = i7 + 1;
                                if (i8 == 24) {
                                    System.out.println("Core patch3 found!\n");
                                    file9.createNewFile();
                                    break;
                                } else {
                                    i7 = i8;
                                    b3 = map.get();
                                }
                            }
                            map.position(i6);
                        }
                        if (b == bArr5[0]) {
                            byte b4 = 1;
                            int i9 = iPosition + 1;
                            map.position(i9);
                            byte b5 = map.get();
                            int i10 = 1;
                            while (true) {
                                if (b5 != bArr5[i10] && bArr6[i10] != b4) {
                                    break;
                                }
                                int i11 = i10 + 1;
                                if (i11 == 19) {
                                    System.out.println("Core patch3 found!\n");
                                    file9.createNewFile();
                                    break;
                                } else {
                                    i10 = i11;
                                    b5 = map.get();
                                    b4 = 1;
                                }
                            }
                            map.position(i9);
                        }
                        map.position(iPosition + 1);
                        str2 = str;
                    } catch (Exception e4) {
                        e = e4;
                        str = str2;
                    }
                }
                str = str2;
                channel.close();
            } catch (Exception e5) {
                System.out.println("Exception e" + e5.toString());
            }
        } catch (FileNotFoundException unused4) {
            str = "Error: core.odex not found!\n\nPlease Odex core.jar and try again!";
        }
        C2604.m7016();
    }
}
