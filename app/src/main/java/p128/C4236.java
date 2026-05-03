package p128;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p128.C4245;
import p135.C4397;

/* JADX INFO: renamed from: ᴵᴵ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4236 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Comparator<byte[]> f11579 = new C4237();

    /* JADX INFO: renamed from: ᴵᴵ.ʾ$ʻ, reason: contains not printable characters */
    class C4237 implements Comparator<byte[]> {
        C4237() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            if (bArr.length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            for (int i = 0; i < bArr.length; i++) {
                byte b = bArr[i];
                byte b2 = bArr2[i];
                if (b != b2) {
                    return b - b2;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static List<byte[]> m9512(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean m9513(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static List<List<byte[]>> m9514(C4238 c4238, Resources resources) {
        return c4238.m9520() != null ? c4238.m9520() : C4397.m9811(resources, c4238.m9521());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static C4245.C4246 m9515(Context context, C4238 c4238, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoM9516 = m9516(context.getPackageManager(), c4238, context.getResources());
        return providerInfoM9516 == null ? C4245.C4246.m9537(1, null) : C4245.C4246.m9537(0, m9517(context, c4238, providerInfoM9516.authority, cancellationSignal));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static ProviderInfo m9516(PackageManager packageManager, C4238 c4238, Resources resources) throws PackageManager.NameNotFoundException {
        String strM9523 = c4238.m9523();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM9523, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + strM9523);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(c4238.m9524())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + strM9523 + ", but package was not " + c4238.m9524());
        }
        List<byte[]> listM9512 = m9512(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listM9512, f11579);
        List<List<byte[]>> listM9514 = m9514(c4238, resources);
        for (int i = 0; i < listM9514.size(); i++) {
            ArrayList arrayList = new ArrayList(listM9514.get(i));
            Collections.sort(arrayList, f11579);
            if (m9513(listM9512, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static C4245.C4247[] m9517(Context context, C4238 c4238, String str, CancellationSignal cancellationSignal) throws Throwable {
        Cursor cursorQuery;
        ArrayList arrayList;
        Uri uriWithAppendedId;
        ArrayList arrayList2 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            cursorQuery = Build.VERSION.SDK_INT > 16 ? context.getContentResolver().query(uriBuild, strArr, "query = ?", new String[]{c4238.m9525()}, null, cancellationSignal) : context.getContentResolver().query(uriBuild, strArr, "query = ?", new String[]{c4238.m9525()}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        int columnIndex = cursorQuery.getColumnIndex("result_code");
                        arrayList2 = new ArrayList();
                        int columnIndex2 = cursorQuery.getColumnIndex("_id");
                        int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                        int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                        int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                        while (cursorQuery.moveToNext()) {
                            int i = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                            int i2 = columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0;
                            if (columnIndex3 == -1) {
                                arrayList = arrayList2;
                                uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2));
                            } else {
                                arrayList = arrayList2;
                                uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3));
                            }
                            arrayList2 = arrayList;
                            arrayList2.add(C4245.C4247.m9540(uriWithAppendedId, i2, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i));
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return (C4245.C4247[]) arrayList2.toArray(new C4245.C4247[0]);
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }
}
