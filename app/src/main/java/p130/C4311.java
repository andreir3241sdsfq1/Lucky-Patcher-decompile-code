package p130;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;

/* JADX INFO: renamed from: ᵎᵎ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4311 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static <T> ObjectAnimator m9632(T t, Property<T, PointF> property, Path path) {
        return Build.VERSION.SDK_INT >= 21 ? ObjectAnimator.ofObject(t, (Property<Object, V>) property, (TypeConverter) null, path) : ObjectAnimator.ofFloat(t, new C4316(property, path), 0.0f, 1.0f);
    }
}
