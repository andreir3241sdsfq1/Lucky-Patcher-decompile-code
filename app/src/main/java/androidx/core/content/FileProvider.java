package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import org.xmlpull.v1.XmlPullParserException;
import p131.C4362;

/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final String[] f1952 = {"_display_name", "_size"};

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final File f1953 = new File(InternalZipConstants.ZIP_FILE_SEPARATOR);

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static HashMap<String, InterfaceC0515> f1954 = new HashMap<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private InterfaceC0515 f1955;

    /* JADX INFO: renamed from: androidx.core.content.FileProvider$ʻ, reason: contains not printable characters */
    interface InterfaceC0515 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        File mo1550(Uri uri);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        Uri mo1551(File file);
    }

    /* JADX INFO: renamed from: androidx.core.content.FileProvider$ʼ, reason: contains not printable characters */
    static class C0516 implements InterfaceC0515 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final String f1956;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final HashMap<String, File> f1957 = new HashMap<>();

        C0516(String str) {
            this.f1956 = str;
        }

        @Override // androidx.core.content.FileProvider.InterfaceC0515
        /* JADX INFO: renamed from: ʻ */
        public File mo1550(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.f1957.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // androidx.core.content.FileProvider.InterfaceC0515
        /* JADX INFO: renamed from: ʼ */
        public Uri mo1551(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f1957.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = entry.getValue().getPath();
                return new Uri.Builder().scheme("content").authority(this.f1956).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(path2.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR) ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), InternalZipConstants.ZIP_FILE_SEPARATOR)).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m1552(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f1957.put(str, file.getCanonicalFile());
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static File m1543(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Object[] m1544(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static String[] m1545(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static InterfaceC0515 m1546(Context context, String str) {
        InterfaceC0515 interfaceC0515M1549;
        synchronized (f1954) {
            try {
                interfaceC0515M1549 = f1954.get(str);
                if (interfaceC0515M1549 == null) {
                    try {
                        interfaceC0515M1549 = m1549(context, str);
                        f1954.put(str, interfaceC0515M1549);
                    } catch (IOException e) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0515M1549;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static Uri m1547(Context context, String str, File file) {
        return m1546(context, str).mo1551(file);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static int m1548(String str) {
        if (InternalZipConstants.READ_MODE.equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if (InternalZipConstants.WRITE_MODE.equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static InterfaceC0515 m1549(Context context, String str) throws XmlPullParserException, IOException {
        C0516 c0516 = new C0516(str);
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, Opcode.VOLATILE_FIELD_ACCESSOR);
        if (providerInfoResolveContentProvider == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                return c0516;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    externalStorageDirectory = f1953;
                } else if ("files-path".equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] fileArrM9751 = C4362.m9751(context, null);
                    if (fileArrM9751.length > 0) {
                        externalStorageDirectory = fileArrM9751[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] fileArrM9750 = C4362.m9750(context);
                    if (fileArrM9750.length > 0) {
                        externalStorageDirectory = fileArrM9750[0];
                    }
                } else if (Build.VERSION.SDK_INT >= 21 && "external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        externalStorageDirectory = externalMediaDirs[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    c0516.m1552(attributeValue, m1543(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        this.f1955 = m1546(context, providerInfo.authority.split(";")[0]);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f1955.mo1550(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileMo1550 = this.f1955.mo1550(uri);
        int iLastIndexOf = fileMo1550.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo1550.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"UnknownNullness"})
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(this.f1955.mo1550(uri), m1548(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        File fileMo1550 = this.f1955.mo1550(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = f1952;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = queryParameter == null ? fileMo1550.getName() : queryParameter;
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileMo1550.length());
            }
            i2 = i;
        }
        String[] strArrM1545 = m1545(strArr3, i2);
        Object[] objArrM1544 = m1544(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM1545, 1);
        matrixCursor.addRow(objArrM1544);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
