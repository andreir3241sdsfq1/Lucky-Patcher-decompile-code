package p054;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: ʽʼ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2810 extends Property<Drawable, Integer> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final Property<Drawable, Integer> f8733 = new C2810();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final WeakHashMap<Drawable, Integer> f8734;

    private C2810() {
        super(Integer.class, "drawableAlphaCompat");
        this.f8734 = new WeakHashMap<>();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer get(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return Integer.valueOf(drawable.getAlpha());
        }
        if (this.f8734.containsKey(drawable)) {
            return this.f8734.get(drawable);
        }
        return 255;
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void set(Drawable drawable, Integer num) {
        if (Build.VERSION.SDK_INT < 19) {
            this.f8734.put(drawable, num);
        }
        drawable.setAlpha(num.intValue());
    }
}
