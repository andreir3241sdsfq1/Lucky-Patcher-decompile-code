package p082;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import p055.C2825;

/* JADX INFO: renamed from: ʾʾ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2988 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final String[] f9053 = new String[0];

    /* JADX INFO: renamed from: ʾʾ.ʾ$ʻ, reason: contains not printable characters */
    private static class C2989 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static void m7985(EditorInfo editorInfo, CharSequence charSequence, int i) {
            editorInfo.setInitialSurroundingSubText(charSequence, i);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String[] m7977(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f9053;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return f9053;
        }
        String[] stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (stringArray == null) {
            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        }
        return stringArray != null ? stringArray : f9053;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean m7978(CharSequence charSequence, int i, int i2) {
        if (i2 == 0) {
            return Character.isLowSurrogate(charSequence.charAt(i));
        }
        if (i2 != 1) {
            return false;
        }
        return Character.isHighSurrogate(charSequence.charAt(i));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean m7979(int i) {
        int i2 = i & 4095;
        return i2 == 129 || i2 == 225 || i2 == 18;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m7980(EditorInfo editorInfo, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
        editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m7981(EditorInfo editorInfo, CharSequence charSequence, int i) {
        C2825.m7553(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            C2989.m7985(editorInfo, charSequence, i);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 - i : i2 - i;
        int i5 = i2 > i3 ? i2 - i : i3 - i;
        int length = charSequence.length();
        if (i < 0 || i4 < 0 || i5 > length) {
            m7983(editorInfo, null, 0, 0);
            return;
        }
        if (m7979(editorInfo.inputType)) {
            m7983(editorInfo, null, 0, 0);
        } else if (length <= 2048) {
            m7983(editorInfo, charSequence, i4, i5);
        } else {
            m7984(editorInfo, charSequence, i4, i5);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m7982(EditorInfo editorInfo, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            C2989.m7985(editorInfo, charSequence, 0);
        } else {
            m7981(editorInfo, charSequence, 0);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static void m7983(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static void m7984(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        int i3 = i2 - i;
        int i4 = i3 > 1024 ? 0 : i3;
        int length = charSequence.length() - i2;
        int i5 = 2048 - i4;
        double d = i5;
        Double.isNaN(d);
        int iMin = Math.min(length, i5 - Math.min(i, (int) (d * 0.8d)));
        int iMin2 = Math.min(i, i5 - iMin);
        int i6 = i - iMin2;
        if (m7978(charSequence, i6, 0)) {
            i6++;
            iMin2--;
        }
        if (m7978(charSequence, (i2 + iMin) - 1, 1)) {
            iMin--;
        }
        m7983(editorInfo, i4 != i3 ? TextUtils.concat(charSequence.subSequence(i6, i6 + iMin2), charSequence.subSequence(i2, iMin + i2)) : charSequence.subSequence(i6, iMin2 + i4 + iMin + i6), iMin2, i4 + iMin2);
    }
}
