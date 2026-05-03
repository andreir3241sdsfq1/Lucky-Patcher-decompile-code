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

/* JADX INFO: loaded from: res/g7 */
public class PmsDexHookApplication extends Application implements InvocationHandler {
    private static String appPkgName = "";
    private static Signature[] signatures;
    private Object base;
    private File fileStreamPath = null;

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.decode("### Signatures Data ###", 0)));
            int i = dataInputStream.read() & 255;
            byte[][] bArr = new byte[i][];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(bArr[i2]);
            }
            if (signatures == null) {
                signatures = new Signature[i];
                int i3 = 0;
                while (true) {
                    Signature[] signatureArr = signatures;
                    if (i3 >= signatureArr.length) {
                        break;
                    }
                    signatureArr[i3] = new Signature(bArr[i3]);
                    i3++;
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
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            File file = (File) base.getClass().getMethod("getFileStreamPath", String.class).invoke(base, new File(base.getApplicationInfo().sourceDir).getName());
            if (!file.exists()) {
                AssetManager assetManager = (AssetManager) base.getClass().getMethod("getAssets", null).invoke(base, null);
                InputStream inputStream = (InputStream) assetManager.getClass().getMethod("open", String.class).invoke(assetManager, "### asset file ###");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr2 = new byte[1024];
                for (int i4 = 0; i4 != -1; i4 = inputStream.read(bArr2)) {
                    fileOutputStream.write(bArr2, 0, i4);
                    fileOutputStream.flush();
                }
                inputStream.close();
                fileOutputStream.close();
                this.fileStreamPath = file;
            } else {
                this.fileStreamPath = file;
            }
            File file2 = this.fileStreamPath;
            if (file2 != null && file2.exists()) {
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
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        super.attachBaseContext(base);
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
