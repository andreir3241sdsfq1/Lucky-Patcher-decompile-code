package p137;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import net.lingala.zip4j.util.InternalZipConstants;
import p128.C4245;
import p135.C4397;

/* JADX INFO: renamed from: ﹳ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4433 extends C4434 {
    @Override // p137.C4434
    /* JADX INFO: renamed from: ʼ */
    public Typeface mo9923(Context context, C4397.C4399 c4399, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (C4397.C4400 c4400 : c4399.m9817()) {
                try {
                    Font fontBuild = new Font.Builder(resources, c4400.m9819()).setWeight(c4400.m9822()).setSlant(c4400.m9823() ? 1 : 0).setTtcIndex(c4400.m9820()).setFontVariationSettings(c4400.m9821()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʽ */
    public Typeface mo9924(Context context, CancellationSignal cancellationSignal, C4245.C4247[] c4247Arr, int i) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (C4245.C4247 c4247 : c4247Arr) {
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c4247.m9543(), InternalZipConstants.READ_MODE, cancellationSignal);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c4247.m9544()).setSlant(c4247.m9545() ? 1 : 0).setTtcIndex(c4247.m9542()).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected Typeface mo9944(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ʿ */
    public Typeface mo9935(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p137.C4434
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected C4245.C4247 mo9945(C4245.C4247[] c4247Arr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
