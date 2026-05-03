package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1629 {

    /* JADX INFO: renamed from: javaroot.utils.ʻʿ$ʻ, reason: contains not printable characters */
    class C1630 {
        C1630() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1630());
        String[] strArrSplit = strArr[1].split(" ");
        String[] strArrSplit2 = strArr[2].split(" ");
        int length = strArrSplit.length;
        byte[] bArr = new byte[length];
        int length2 = strArrSplit2.length;
        byte[] bArr2 = new byte[length2];
        int length3 = strArrSplit.length;
        byte[] bArr3 = new byte[length3];
        int length4 = strArrSplit2.length;
        byte[] bArr4 = new byte[length4];
        if (length4 != length3 || length != length2 || length2 <= 3 || length <= 3) {
            System.out.println("Error: Original & Replace hex-string not valid!\n\nOriginal.hex.length != Replacmant.hex.length.\nOR\nLength of hex-string < 4");
        } else {
            boolean z = false;
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains("*") && !strArrSplit[i].contains("**")) {
                    strArrSplit[i] = "00";
                    z = true;
                }
                if (strArrSplit2[i].contains("*") && !strArrSplit2[i].contains("**")) {
                    strArrSplit2[i] = "00";
                    z = true;
                }
                if (strArrSplit[i].contains("**")) {
                    strArrSplit[i] = "00";
                    bArr3[i] = 1;
                } else {
                    bArr3[i] = 0;
                }
                bArr[i] = Integer.valueOf(strArrSplit[i], 16).byteValue();
                if (strArrSplit2[i].contains("**")) {
                    strArrSplit2[i] = "00";
                    bArr4[i] = 0;
                } else {
                    bArr4[i] = 1;
                }
                bArr2[i] = Integer.valueOf(strArrSplit2[i], 16).byteValue();
            }
            if (z) {
                System.out.println("Error: Pattern not valid!\n\nPattern can not be \"*4\" or \"A*\", etc.\n\n It can only be ** ");
            } else {
                String str = strArr[0];
                try {
                    File file = new File(str);
                    File file2 = new File(str.replace("/data/data/", "/mnt/asec/"));
                    if (!file.exists()) {
                        file = file2;
                    }
                    if (!file.exists()) {
                        file = new File(str + "-1");
                    }
                    if (!file.exists()) {
                        file = new File(str.replace("-1", "-2"));
                    }
                    if (!file.exists()) {
                        throw new FileNotFoundException();
                    }
                    FileChannel channel = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE).getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
                    boolean z2 = false;
                    while (map.hasRemaining()) {
                        try {
                            int iPosition = map.position();
                            byte b = map.get();
                            if (b == bArr[0]) {
                                if (bArr4[0] == 0) {
                                    bArr2[0] = b;
                                }
                                map.position(iPosition + 1);
                                byte b2 = map.get();
                                int i2 = 1;
                                while (true) {
                                    if (b2 == bArr[i2] || bArr3[i2] == 1) {
                                        if (bArr4[i2] == 0) {
                                            bArr2[i2] = b2;
                                        }
                                        i2++;
                                        if (i2 == length) {
                                            map.position(iPosition);
                                            map.put(bArr2);
                                            map.force();
                                            System.out.println("Offset in file:" + Integer.toHexString(iPosition) + " - Patch done!\n");
                                            z2 = true;
                                            break;
                                        }
                                        b2 = map.get();
                                    }
                                }
                            }
                            map.position(iPosition + 1);
                        } catch (Exception e) {
                            System.out.println("" + e);
                        }
                    }
                    channel.close();
                    if (!z2) {
                        System.out.println("Error: Pattern not found!\nor patch is already applied?!\n");
                    }
                } catch (FileNotFoundException unused) {
                    System.out.println("Error: Program files are not found!\n\nMove Program to internal storage.");
                } catch (Exception unused2) {
                }
            }
        }
        C2604.m7016();
    }
}
