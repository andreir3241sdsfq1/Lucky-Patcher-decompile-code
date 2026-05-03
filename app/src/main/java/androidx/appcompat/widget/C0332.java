package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.core.widget.C0563;
import p078.C2966;

/* JADX INFO: renamed from: androidx.appcompat.widget.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0332 extends CheckedTextView {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final int[] f1158 = {R.attr.checkMark};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0191 f1159;

    public C0332(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0191 c0191 = this.f1159;
        if (c0191 != null) {
            c0191.m708();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0341.m1140(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(C2966.m7943(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0563.m1709(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0191 c0191 = this.f1159;
        if (c0191 != null) {
            c0191.m722(context, i);
        }
    }

    public C0332(Context context, AttributeSet attributeSet, int i) {
        super(C0295.m1012(context), attributeSet, i);
        C0293.m1005(this, getContext());
        C0191 c0191 = new C0191(this);
        this.f1159 = c0191;
        c0191.m718(attributeSet, i);
        c0191.m708();
        C0298 c0298M1016 = C0298.m1016(getContext(), attributeSet, f1158, i, 0);
        setCheckMarkDrawable(c0298M1016.m1023(0));
        c0298M1016.m1036();
    }
}
