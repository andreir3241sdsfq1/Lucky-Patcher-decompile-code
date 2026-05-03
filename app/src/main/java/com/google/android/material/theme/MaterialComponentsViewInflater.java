package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.app.C0110;
import androidx.appcompat.widget.C0194;
import androidx.appcompat.widget.C0324;
import androidx.appcompat.widget.C0328;
import androidx.appcompat.widget.C0330;
import androidx.appcompat.widget.C0357;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.C1234;
import com.google.android.material.textview.MaterialTextView;
import p057.C2828;
import p067.C2848;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends C0110 {
    @Override // androidx.appcompat.app.C0110
    /* JADX INFO: renamed from: ʼ */
    protected C0324 mo322(Context context, AttributeSet attributeSet) {
        return new C1234(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0110
    /* JADX INFO: renamed from: ʽ */
    protected C0328 mo323(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0110
    /* JADX INFO: renamed from: ʾ */
    protected C0330 mo324(Context context, AttributeSet attributeSet) {
        return new C2828(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0110
    /* JADX INFO: renamed from: ˋ */
    protected C0357 mo330(Context context, AttributeSet attributeSet) {
        return new C2848(context, attributeSet);
    }

    @Override // androidx.appcompat.app.C0110
    /* JADX INFO: renamed from: י */
    protected C0194 mo334(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
