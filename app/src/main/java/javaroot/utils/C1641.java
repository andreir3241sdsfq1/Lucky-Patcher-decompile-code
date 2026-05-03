package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1641 {

    /* JADX INFO: renamed from: javaroot.utils.ʻˎ$ʻ, reason: contains not printable characters */
    class C1642 {
        C1642() {
        }
    }

    public static void main(String[] strArr) {
        byte[] bArr = {112, 97, 116, 104, 95, 104, 97, 115, 104};
        byte[] bArr2 = {0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = new byte[9];
        bArr3[0] = 112;
        bArr3[1] = 97;
        bArr3[2] = 108;
        bArr3[3] = 104;
        bArr3[4] = 95;
        bArr3[5] = 104;
        bArr3[6] = 97;
        bArr3[7] = 115;
        bArr3[8] = 104;
        byte[] bArr4 = {0, 0, 1, 0, 0, 0, 0, 0, 0};
        try {
            C2604.m7291(new C1642());
            File file = new File("/data/data/com.maxmpz.audioplayer/databases/folders.db");
            if (!file.exists()) {
                throw new FileNotFoundException();
            }
            FileChannel channel = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE).getChannel();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, (int) channel.size());
            while (map.hasRemaining()) {
                try {
                    int iPosition = map.position();
                    byte b = map.get();
                    if (b == bArr[0]) {
                        if (bArr4[0] == 0) {
                            bArr3[0] = b;
                        }
                        int i = iPosition + 1;
                        map.position(i);
                        byte b2 = map.get();
                        int i2 = 1;
                        while (true) {
                            if (b2 != bArr[i2] && bArr2[i2] != 1) {
                                break;
                            }
                            if (bArr4[i2] == 0) {
                                bArr3[i2] = b2;
                            }
                            i2++;
                            if (i2 == 9) {
                                map.position(iPosition);
                                map.put(bArr3);
                                map.force();
                                break;
                            }
                            b2 = map.get();
                        }
                        map.position(i);
                    }
                    map.position(iPosition + 1);
                } catch (Exception e) {
                    System.out.println("" + e);
                }
            }
            channel.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C2604.m7016();
    }
}
