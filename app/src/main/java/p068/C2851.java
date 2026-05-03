package p068;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: renamed from: ʽٴ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2851 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static TypedValue m7589(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m7590(Context context, int i, boolean z) {
        TypedValue typedValueM7589 = m7589(context, i);
        return (typedValueM7589 == null || typedValueM7589.type != 18) ? z : typedValueM7589.data != 0;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m7591(Context context, int i, String str) {
        TypedValue typedValueM7589 = m7589(context, i);
        if (typedValueM7589 != null) {
            return typedValueM7589.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m7592(View view, int i) {
        return m7591(view.getContext(), i, view.getClass().getCanonicalName());
    }
}
