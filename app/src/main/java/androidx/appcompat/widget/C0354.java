package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import p055.C2825;

/* JADX INFO: renamed from: androidx.appcompat.widget.ᵔᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0354 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private TextView f1198;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private TextClassifier f1199;

    C0354(TextView textView) {
        this.f1198 = (TextView) C2825.m7553(textView);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public TextClassifier m1165() {
        TextClassifier textClassifier = this.f1199;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManagerM1137 = C0338.m1137(this.f1198.getContext().getSystemService(C0333.m1110()));
        return textClassificationManagerM1137 != null ? textClassificationManagerM1137.getTextClassifier() : TextClassifier.NO_OP;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m1166(TextClassifier textClassifier) {
        this.f1199 = textClassifier;
    }
}
