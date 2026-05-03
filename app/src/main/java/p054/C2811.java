package p054;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* JADX INFO: renamed from: ʽʼ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2811 extends Property<ImageView, Matrix> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Matrix f8735;

    public C2811() {
        super(Matrix.class, "imageMatrixProperty");
        this.f8735 = new Matrix();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Matrix get(ImageView imageView) {
        this.f8735.set(imageView.getImageMatrix());
        return this.f8735;
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
