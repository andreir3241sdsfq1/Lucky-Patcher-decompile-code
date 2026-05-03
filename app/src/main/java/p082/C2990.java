package p082;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: ʾʾ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2990 {

    /* JADX INFO: renamed from: ʾʾ.ʿ$ʻ, reason: contains not printable characters */
    class C2991 extends InputConnectionWrapper {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2993 f9054;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2991(InputConnection inputConnection, boolean z, InterfaceC2993 interfaceC2993) {
            super(inputConnection, z);
            this.f9054 = interfaceC2993;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
            if (this.f9054.mo1180(C2994.m7988(inputContentInfo), i, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i, bundle);
        }
    }

    /* JADX INFO: renamed from: ʾʾ.ʿ$ʼ, reason: contains not printable characters */
    class C2992 extends InputConnectionWrapper {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2993 f9055;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2992(InputConnection inputConnection, boolean z, InterfaceC2993 interfaceC2993) {
            super(inputConnection, z);
            this.f9055 = interfaceC2993;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (C2990.m7987(str, bundle, this.f9055)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* JADX INFO: renamed from: ʾʾ.ʿ$ʽ, reason: contains not printable characters */
    public interface InterfaceC2993 {
        /* JADX INFO: renamed from: ʻ */
        boolean mo1180(C2994 c2994, int i, Bundle bundle);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InputConnection m7986(InputConnection inputConnection, EditorInfo editorInfo, InterfaceC2993 interfaceC2993) {
        if (inputConnection == null) {
            throw new IllegalArgumentException("inputConnection must be non-null");
        }
        if (editorInfo == null) {
            throw new IllegalArgumentException("editorInfo must be non-null");
        }
        if (interfaceC2993 != null) {
            return Build.VERSION.SDK_INT >= 25 ? new C2991(inputConnection, false, interfaceC2993) : C2988.m7977(editorInfo).length == 0 ? inputConnection : new C2992(inputConnection, false, interfaceC2993);
        }
        throw new IllegalArgumentException("onCommitContentListener must be non-null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static boolean m7987(String str, Bundle bundle, InterfaceC2993 interfaceC2993) throws Throwable {
        boolean z;
        ResultReceiver resultReceiver;
        ResultReceiver resultReceiver2;
        ?? Mo1180 = 0;
        Mo1180 = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
            z = false;
        } else {
            if (!TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                return false;
            }
            z = true;
        }
        try {
            resultReceiver2 = (ResultReceiver) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
        } catch (Throwable th) {
            th = th;
            resultReceiver = null;
        }
        try {
            Uri uri = (Uri) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
            ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
            Uri uri2 = (Uri) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
            int i = bundle.getInt(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
            Bundle bundle2 = (Bundle) bundle.getParcelable(z ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
            if (uri != null && clipDescription != null) {
                Mo1180 = interfaceC2993.mo1180(new C2994(uri, clipDescription, uri2), i, bundle2);
            }
            if (resultReceiver2 != 0) {
                resultReceiver2.send(Mo1180, null);
            }
            return Mo1180;
        } catch (Throwable th2) {
            th = th2;
            resultReceiver = resultReceiver2;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            }
            throw th;
        }
    }
}
