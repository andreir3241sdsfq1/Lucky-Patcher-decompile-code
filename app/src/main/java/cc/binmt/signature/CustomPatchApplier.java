package cc.binmt.signature;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

/* JADX INFO: loaded from: res/0i */
public class CustomPatchApplier extends Application implements InvocationHandler {
    private static String appPkgName = "";
    public static String assetFileName = "### asset file ###";
    public static String encodedSignature = "### Signatures Data ###";
    private static Signature[] signatures;
    private Object base;
    private String prefs_edit_data = "### preferences edit data ###";
    private String file_for_save = "### assets files for save ###";
    private File fileStreamPath = null;

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        hook(base);
        super.attachBaseContext(base);
    }

    private void hook(final Context base) {
        char c = 1;
        if (!this.file_for_save.startsWith("### ")) {
            if (!base.getSharedPreferences("" + this.file_for_save.length(), 0).getBoolean("" + this.file_for_save.length(), false)) {
                try {
                    String[] strArrSplit = this.file_for_save.split("%LP_Splitter%");
                    if (strArrSplit != null && strArrSplit.length > 0) {
                        for (String str : strArrSplit) {
                            final String[] strArrSplit2 = str.split(":");
                            if (strArrSplit2 != null) {
                                new File(base.getApplicationInfo().sourceDir).getName();
                                final File file = new File(strArrSplit2[1]);
                                new Thread(new Runnable() { // from class: cc.binmt.signature.CustomPatchApplier.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            InputStream inputStreamOpen = base.getAssets().open(strArrSplit2[0]);
                                            if (!file.getParentFile().exists()) {
                                                file.getParentFile().mkdirs();
                                            }
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            byte[] bArr = new byte[1024];
                                            for (int i = 0; i != -1; i = inputStreamOpen.read(bArr)) {
                                                fileOutputStream.write(bArr, 0, i);
                                                fileOutputStream.flush();
                                            }
                                            inputStreamOpen.close();
                                            fileOutputStream.close();
                                            base.getSharedPreferences("" + CustomPatchApplier.this.file_for_save.length(), 0).edit().putBoolean("" + CustomPatchApplier.this.file_for_save.length(), true).commit();
                                        } catch (Throwable th) {
                                            th.printStackTrace();
                                        }
                                    }
                                }).start();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        if (!this.prefs_edit_data.startsWith("### ")) {
            try {
                String[] strArrSplit3 = this.prefs_edit_data.split("%LP_Splitter%");
                if (strArrSplit3 != null && strArrSplit3.length > 0) {
                    int length = strArrSplit3.length;
                    int i = 0;
                    while (i < length) {
                        String[] strArrSplit4 = strArrSplit3[i].split(":");
                        if (strArrSplit4 != null) {
                            String str2 = strArrSplit4[0];
                            if (strArrSplit4[c].equals("+")) {
                                if (strArrSplit4[2].equals("string")) {
                                    base.getSharedPreferences(str2, 0).edit().putString(strArrSplit4[3], new String(Base64.decode(strArrSplit4[4], 0), "UTF-8")).commit();
                                    System.out.println(strArrSplit4[3] + " " + strArrSplit4[4]);
                                }
                                if (strArrSplit4[2].equals("int")) {
                                    base.getSharedPreferences(str2, 0).edit().putInt(strArrSplit4[3], Integer.valueOf(strArrSplit4[4]).intValue()).commit();
                                }
                                if (strArrSplit4[2].equals("float")) {
                                    base.getSharedPreferences(str2, 0).edit().putFloat(strArrSplit4[3], Float.valueOf(strArrSplit4[4]).floatValue()).commit();
                                }
                                if (strArrSplit4[2].equals("long")) {
                                    base.getSharedPreferences(str2, 0).edit().putLong(strArrSplit4[3], Long.valueOf(strArrSplit4[4]).longValue()).commit();
                                }
                                if (strArrSplit4[2].equals("boolean")) {
                                    base.getSharedPreferences(str2, 0).edit().putBoolean(strArrSplit4[3], Boolean.valueOf(strArrSplit4[4]).booleanValue()).commit();
                                }
                            } else if (strArrSplit4[c].equals("-")) {
                                base.getSharedPreferences(str2, 0).edit().remove(strArrSplit4[2]).commit();
                            }
                        }
                        i++;
                        c = 1;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (!encodedSignature.startsWith("### ")) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.decode(encodedSignature, 0)));
                int i2 = dataInputStream.read() & 255;
                byte[][] bArr = new byte[i2][];
                for (int i3 = 0; i3 < i2; i3++) {
                    bArr[i3] = new byte[dataInputStream.readInt()];
                    dataInputStream.readFully(bArr[i3]);
                }
                if (signatures == null) {
                    signatures = new Signature[i2];
                    int i4 = 0;
                    while (true) {
                        Signature[] signatureArr = signatures;
                        if (i4 >= signatureArr.length) {
                            break;
                        }
                        signatureArr[i4] = new Signature(bArr[i4]);
                        i4++;
                    }
                }
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("sPackageManager");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(objInvoke);
                Class<?> cls2 = Class.forName("android.content.pm.IPackageManager");
                this.base = obj;
                appPkgName = base.getPackageName();
                Object objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, this);
                declaredField.set(objInvoke, objNewProxyInstance);
                PackageManager packageManager = base.getPackageManager();
                Field declaredField2 = packageManager.getClass().getDeclaredField("mPM");
                declaredField2.setAccessible(true);
                declaredField2.set(packageManager, objNewProxyInstance);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        if (assetFileName.startsWith("### ")) {
            return;
        }
        try {
            File file2 = (File) base.getClass().getMethod("getFileStreamPath", String.class).invoke(base, new File(base.getApplicationInfo().sourceDir).getName());
            if (!file2.exists()) {
                AssetManager assetManager = (AssetManager) base.getClass().getMethod("getAssets", null).invoke(base, null);
                InputStream inputStream = (InputStream) assetManager.getClass().getMethod("open", String.class).invoke(assetManager, assetFileName);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr2 = new byte[1024];
                for (int i5 = 0; i5 != -1; i5 = inputStream.read(bArr2)) {
                    fileOutputStream.write(bArr2, 0, i5);
                    fileOutputStream.flush();
                }
                inputStream.close();
                fileOutputStream.close();
                this.fileStreamPath = file2;
            } else {
                this.fileStreamPath = file2;
            }
            File file3 = this.fileStreamPath;
            if (file3 == null || !file3.exists()) {
                return;
            }
            String path = this.fileStreamPath.getPath();
            Field declaredField3 = ClassLoader.getSystemClassLoader().loadClass("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField3.setAccessible(true);
            Object obj2 = declaredField3.get(null);
            Field declaredField4 = obj2.getClass().getDeclaredField("mPackages");
            declaredField4.setAccessible(true);
            Object obj3 = ((WeakReference) ((Map) declaredField4.get(obj2)).get(base.getPackageName())).get();
            Field declaredField5 = obj3.getClass().getDeclaredField("mAppDir");
            declaredField5.setAccessible(true);
            declaredField5.set(obj3, path);
            Field declaredField6 = obj3.getClass().getDeclaredField("mApplicationInfo");
            declaredField6.setAccessible(true);
            ApplicationInfo applicationInfo = (ApplicationInfo) declaredField6.get(obj3);
            applicationInfo.publicSourceDir = path;
            applicationInfo.sourceDir = path;
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method != null && "getPackageInfo".equals(method.getName())) {
            String str = (String) args[0];
            if ((((Number) args[1]).intValue() & 64) != 0 && appPkgName.equals(str)) {
                PackageInfo packageInfo = (PackageInfo) method.invoke(this.base, args);
                packageInfo.signatures = new Signature[signatures.length];
                System.arraycopy(signatures, 0, packageInfo.signatures, 0, signatures.length);
                return packageInfo;
            }
        }
        if (method != null && "getApplicationInfo".equals(method.getName()) && appPkgName.equals((String) args[0])) {
            ApplicationInfo applicationInfo = (ApplicationInfo) method.invoke(this.base, args);
            File file = this.fileStreamPath;
            if (file != null) {
                applicationInfo.sourceDir = file.getPath();
                applicationInfo.publicSourceDir = this.fileStreamPath.getPath();
            }
            return applicationInfo;
        }
        if ("getInstallerPackageName".equals(method.getName())) {
            return "com.android.vending";
        }
        return method.invoke(this.base, args);
    }
}
