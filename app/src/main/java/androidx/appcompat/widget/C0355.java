package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import p139.InterfaceC4454;

/* JADX INFO: renamed from: androidx.appcompat.widget.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0355 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final int[] f1200 = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ProgressBar f1201;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Bitmap f1202;

    C0355(ProgressBar progressBar) {
        this.f1201 = progressBar;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Shape m1167() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Drawable m1168(Drawable drawable, boolean z) {
        if (drawable instanceof InterfaceC4454) {
            InterfaceC4454 interfaceC4454 = (InterfaceC4454) drawable;
            Drawable drawableMo9993 = interfaceC4454.mo9993();
            if (drawableMo9993 != null) {
                interfaceC4454.mo9994(m1168(drawableMo9993, z));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = m1168(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f1202 == null) {
                    this.f1202 = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(m1167());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Drawable m1169(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i = 0; i < numberOfFrames; i++) {
            Drawable drawableM1168 = m1168(animationDrawable.getFrame(i), true);
            drawableM1168.setLevel(10000);
            animationDrawable2.addFrame(drawableM1168, animationDrawable.getDuration(i));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Bitmap m1170() {
        return this.f1202;
    }

    /* JADX INFO: renamed from: ʽ */
    void mo1156(AttributeSet attributeSet, int i) {
        C0298 c0298M1016 = C0298.m1016(this.f1201.getContext(), attributeSet, f1200, i, 0);
        Drawable drawableM1024 = c0298M1016.m1024(0);
        if (drawableM1024 != null) {
            this.f1201.setIndeterminateDrawable(m1169(drawableM1024));
        }
        Drawable drawableM10242 = c0298M1016.m1024(1);
        if (drawableM10242 != null) {
            this.f1201.setProgressDrawable(m1168(drawableM10242, false));
        }
        c0298M1016.m1036();
    }
}
