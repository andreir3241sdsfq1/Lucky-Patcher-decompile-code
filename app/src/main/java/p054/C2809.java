package p054;

import android.util.Property;
import android.view.ViewGroup;
import p053.C2800;

/* JADX INFO: renamed from: ʽʼ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2809 extends Property<ViewGroup, Float> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final Property<ViewGroup, Float> f8732 = new C2809("childrenAlpha");

    private C2809(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Float get(ViewGroup viewGroup) {
        Float f = (Float) viewGroup.getTag(C2800.f8276);
        return f != null ? f : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void set(ViewGroup viewGroup, Float f) {
        float fFloatValue = f.floatValue();
        viewGroup.setTag(C2800.f8276, f);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup.getChildAt(i).setAlpha(fFloatValue);
        }
    }
}
