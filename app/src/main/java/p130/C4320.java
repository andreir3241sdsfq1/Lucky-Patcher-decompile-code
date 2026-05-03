package p130;

import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;

/* JADX INFO: renamed from: ᵎᵎ.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4320 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static PropertyValuesHolder m9642(Property<?, PointF> property, Path path) {
        return Build.VERSION.SDK_INT >= 21 ? PropertyValuesHolder.ofObject(property, (TypeConverter) null, path) : PropertyValuesHolder.ofFloat(new C4316(property, path), 0.0f, 1.0f);
    }
}
