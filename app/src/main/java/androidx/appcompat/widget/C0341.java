package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: renamed from: androidx.appcompat.widget.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0341 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static InputConnection m1140(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                }
                if (parent instanceof InterfaceC0311) {
                    editorInfo.hintText = ((InterfaceC0311) parent).m1070();
                    break;
                }
                parent = parent.getParent();
            }
        }
        return inputConnection;
    }
}
