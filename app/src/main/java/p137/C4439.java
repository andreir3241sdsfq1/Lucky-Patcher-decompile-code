package p137;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.lingala.zip4j.util.InternalZipConstants;
import p128.C4245;

/* JADX INFO: renamed from: ﹳ.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4439 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m9958(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static ByteBuffer m9959(Context context, Resources resources, int i) {
        File fileM9962 = m9962(context);
        if (fileM9962 == null) {
            return null;
        }
        try {
            if (m9960(fileM9962, resources, i)) {
                return m9964(fileM9962);
            }
            return null;
        } finally {
            fileM9962.delete();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean m9960(File file, Resources resources, int i) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i);
        } catch (Throwable th) {
            th = th;
            inputStreamOpenRawResource = null;
        }
        try {
            boolean zM9961 = m9961(file, inputStreamOpenRawResource);
            m9958(inputStreamOpenRawResource);
            return zM9961;
        } catch (Throwable th2) {
            th = th2;
            m9958(inputStreamOpenRawResource);
            throw th;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean m9961(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            m9958(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    m9958(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    m9958(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static File m9962(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static ByteBuffer m9963(Context context, CancellationSignal cancellationSignal, Uri uri) throws IllegalAccessException, InvocationTargetException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, InternalZipConstants.READ_MODE, cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static ByteBuffer m9964(File file) throws IllegalAccessException, InvocationTargetException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                return map;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static Map<Uri, ByteBuffer> m9965(Context context, C4245.C4247[] c4247Arr, CancellationSignal cancellationSignal) {
        HashMap map = new HashMap();
        for (C4245.C4247 c4247 : c4247Arr) {
            if (c4247.m9541() == 0) {
                Uri uriM9543 = c4247.m9543();
                if (!map.containsKey(uriM9543)) {
                    map.put(uriM9543, m9963(context, cancellationSignal, uriM9543));
                }
            }
        }
        return Collections.unmodifiableMap(map);
    }
}
