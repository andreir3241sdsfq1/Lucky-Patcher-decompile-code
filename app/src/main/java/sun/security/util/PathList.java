package sun.security.util;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.StringTokenizer;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class PathList {
    public static String appendPath(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str2;
        }
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + File.pathSeparator + str2;
    }

    private static URL fileToURL(File file) {
        String absolutePath;
        try {
            absolutePath = file.getCanonicalPath();
        } catch (IOException unused) {
            absolutePath = file.getAbsolutePath();
        }
        String strReplace = absolutePath.replace(File.separatorChar, '/');
        if (!strReplace.startsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            strReplace = InternalZipConstants.ZIP_FILE_SEPARATOR + strReplace;
        }
        if (!file.isFile()) {
            strReplace = strReplace + InternalZipConstants.ZIP_FILE_SEPARATOR;
        }
        try {
            return new URL("file", "", strReplace);
        } catch (MalformedURLException unused2) {
            throw new IllegalArgumentException("file");
        }
    }

    public static URL[] pathToURLs(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, File.pathSeparator);
        int iCountTokens = stringTokenizer.countTokens();
        URL[] urlArr = new URL[iCountTokens];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            URL urlFileToURL = fileToURL(new File(stringTokenizer.nextToken()));
            if (urlFileToURL != null) {
                urlArr[i] = urlFileToURL;
                i++;
            }
        }
        if (iCountTokens == i) {
            return urlArr;
        }
        URL[] urlArr2 = new URL[i];
        System.arraycopy(urlArr, 0, urlArr2, 0, i);
        return urlArr2;
    }
}
