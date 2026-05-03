package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import p028.C2473;
import p028.InterfaceC2472;

/* JADX INFO: renamed from: androidx.core.widget.יי, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0550 implements InterfaceC2472 {

    /* JADX INFO: renamed from: androidx.core.widget.יי$ʻ, reason: contains not printable characters */
    private static final class C0551 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static CharSequence m1684(Context context, ClipData.Item item, int i) {
            if ((i & 1) == 0) {
                return item.coerceToStyledText(context);
            }
            CharSequence charSequenceCoerceToText = item.coerceToText(context);
            return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.יי$ʼ, reason: contains not printable characters */
    private static final class C0552 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static CharSequence m1685(Context context, ClipData.Item item, int i) {
            CharSequence charSequenceCoerceToText = item.coerceToText(context);
            return ((i & 1) == 0 || !(charSequenceCoerceToText instanceof Spanned)) ? charSequenceCoerceToText : charSequenceCoerceToText.toString();
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static CharSequence m1679(ClipData clipData, Context context, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i2 = 0; i2 < clipData.getItemCount(); i2++) {
            CharSequence charSequenceM1680 = m1680(context, clipData.getItemAt(i2), i);
            if (charSequenceM1680 != null) {
                spannableStringBuilder.append(charSequenceM1680);
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static CharSequence m1680(Context context, ClipData.Item item, int i) {
        return Build.VERSION.SDK_INT >= 16 ? C0551.m1684(context, item, i) : C0552.m1685(context, item, i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m1681(TextView textView, C2473 c2473) {
        m1682((Editable) textView.getText(), m1679(c2473.m6565(), textView.getContext(), c2473.m6566()));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static void m1682(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // p028.InterfaceC2472
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C2473 mo1683(View view, C2473 c2473) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c2473);
        }
        int iM6567 = c2473.m6567();
        if (iM6567 == 2) {
            return c2473;
        }
        if (iM6567 == 3) {
            m1681((TextView) view, c2473);
            return null;
        }
        ClipData clipDataM6565 = c2473.m6565();
        int iM6566 = c2473.m6566();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z = false;
        for (int i = 0; i < clipDataM6565.getItemCount(); i++) {
            CharSequence charSequenceM1680 = m1680(context, clipDataM6565.getItemAt(i), iM6566);
            if (charSequenceM1680 != null) {
                if (z) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceM1680);
                } else {
                    m1682(editable, charSequenceM1680);
                    z = true;
                }
            }
        }
        return null;
    }
}
