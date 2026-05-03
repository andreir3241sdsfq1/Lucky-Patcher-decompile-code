package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import android.widget.TextView;
import p028.C2377;
import p028.C2473;
import p082.C2990;
import p082.C2994;

/* JADX INFO: renamed from: androidx.appcompat.widget.ﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0363 {

    /* JADX INFO: renamed from: androidx.appcompat.widget.ﾞ$ʻ, reason: contains not printable characters */
    class C0364 implements C2990.InterfaceC2993 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f1207;

        C0364(View view) {
            this.f1207 = view;
        }

        @Override // p082.C2990.InterfaceC2993
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean mo1180(C2994 c2994, int i, Bundle bundle) {
            if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
                try {
                    c2994.m7992();
                    InputContentInfo inputContentInfoM1174 = C0361.m1174(c2994.m7993());
                    bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                    bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfoM1174);
                } catch (Exception e) {
                    Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e);
                    return false;
                }
            }
            return C2377.m6305(this.f1207, new C2473.C2474(new ClipData(c2994.m7990(), new ClipData.Item(c2994.m7989())), 2).m6571(c2994.m7991()).m6569(bundle).m6568()) == null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ﾞ$ʼ, reason: contains not printable characters */
    private static final class C0365 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static boolean m1181(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                C2377.m6305(textView, new C2473.C2474(dragEvent.getClipData(), 3).m6568());
                textView.endBatchEdit();
                return true;
            } catch (Throwable th) {
                textView.endBatchEdit();
                throw th;
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static boolean m1182(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            C2377.m6305(view, new C2473.C2474(dragEvent.getClipData(), 3).m6568());
            return true;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static C2990.InterfaceC2993 m1176(View view) {
        return new C0364(view);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static boolean m1177(View view, DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT >= 24 && dragEvent.getLocalState() == null && C2377.m6341(view) != null) {
            Activity activityM1179 = m1179(view);
            if (activityM1179 == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? C0365.m1181(dragEvent, (TextView) view, activityM1179) : C0365.m1182(dragEvent, view, activityM1179);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static boolean m1178(TextView textView, int i) {
        if ((i != 16908322 && i != 16908337) || C2377.m6341(textView) == null) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C2377.m6305(textView, new C2473.C2474(primaryClip, 1).m6570(i != 16908322 ? 1 : 0).m6568());
        }
        return true;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static Activity m1179(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
