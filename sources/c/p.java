package C;

import B.g;
import B.h;
import H.j;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.support.v4.media.session.b;
import com.google.api.client.http.HttpStatusCodes;
import java.io.IOException;
import java.io.InputStream;

public final class p extends b {
    public static Font H(FontFamily fontFamily, int i2) {
        int i3;
        int i4;
        if ((i2 & 1) != 0) {
            i3 = 700;
        } else {
            i3 = HttpStatusCodes.STATUS_CODE_BAD_REQUEST;
        }
        if ((i2 & 2) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        FontStyle fontStyle = new FontStyle(i3, i4);
        Font font = fontFamily.getFont(0);
        int I2 = I(fontStyle, font.getStyle());
        for (int i5 = 1; i5 < fontFamily.getSize(); i5++) {
            Font font2 = fontFamily.getFont(i5);
            int I3 = I(fontStyle, font2.getStyle());
            if (I3 < I2) {
                font = font2;
                I2 = I3;
            }
        }
        return font;
    }

    public static int I(FontStyle fontStyle, FontStyle fontStyle2) {
        int i2;
        int abs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
        if (fontStyle.getSlant() == fontStyle2.getSlant()) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        return abs + i2;
    }

    public final Typeface e(Context context, g gVar, Resources resources, int i2) {
        try {
            FontFamily.Builder builder = null;
            for (h hVar : gVar.f45a) {
                try {
                    Font build = new Font.Builder(resources, hVar.f51f).setWeight(hVar.f47b).setSlant(hVar.f48c ? 1 : 0).setTtcIndex(hVar.f50e).setFontVariationSettings(hVar.f49d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(H(build2, i2).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    public final Typeface f(Context context, j[] jVarArr, int i2) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (j jVar : jVarArr) {
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(jVar.f319a, "r", (CancellationSignal) null);
                    if (openFileDescriptor != null) {
                        Font build = new Font.Builder(openFileDescriptor).setWeight(jVar.f321c).setSlant(jVar.f322d ? 1 : 0).setTtcIndex(jVar.f320b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(build);
                        } else {
                            builder.addFont(build);
                        }
                    } else if (openFileDescriptor == null) {
                    }
                    openFileDescriptor.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(H(build2, i2).getStyle()).build();
            throw th;
        } catch (Exception unused2) {
            return null;
        }
    }

    public final Typeface g(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final Typeface h(Context context, Resources resources, int i2, String str, int i3) {
        try {
            Font build = new Font.Builder(resources, i2).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    public final j m(int i2, j[] jVarArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
