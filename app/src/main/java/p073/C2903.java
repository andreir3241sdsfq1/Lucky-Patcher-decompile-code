package p073;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p053.C2796;
import p105.C4051;

/* JADX INFO: renamed from: ʽᵢ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2903 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final int[] f8958 = {R.attr.theme, C2796.f8148};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final int[] f8959 = {C2796.f8170};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int m7824(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8958);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m7825(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8959, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static Context m7826(Context context, AttributeSet attributeSet, int i, int i2) {
        int iM7825 = m7825(context, attributeSet, i, i2);
        boolean z = (context instanceof C4051) && ((C4051) context).m8887() == iM7825;
        if (iM7825 == 0 || z) {
            return context;
        }
        C4051 c4051 = new C4051(context, iM7825);
        int iM7824 = m7824(context, attributeSet);
        if (iM7824 != 0) {
            c4051.getTheme().applyStyle(iM7824, true);
        }
        return c4051;
    }
}
