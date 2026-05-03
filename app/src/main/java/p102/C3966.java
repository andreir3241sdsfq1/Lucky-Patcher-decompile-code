package p102;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: ʿʿ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C3966 extends ClickableSpan {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f10807;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C3968 f10808;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f10809;

    public C3966(int i, C3968 c3968, int i2) {
        this.f10807 = i;
        this.f10808 = c3968;
        this.f10809 = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f10807);
        this.f10808.m8789(this.f10809, bundle);
    }
}
