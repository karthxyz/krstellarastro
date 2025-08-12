package C;

import a.C0073a;
import android.graphics.Path;
import android.util.Log;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public char f98a;

    /* renamed from: b  reason: collision with root package name */
    public final float[] f99b;

    public i(char c3, float[] fArr) {
        this.f98a = c3;
        this.f99b = fArr;
    }

    public static void a(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z2, boolean z3) {
        double d2;
        double d3;
        float f9 = f2;
        float f10 = f4;
        float f11 = f6;
        boolean z4 = z3;
        double radians = Math.toRadians((double) f8);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d4 = (double) f9;
        double d5 = (double) f3;
        double d6 = (d5 * sin) + (d4 * cos);
        double d7 = d4;
        double d8 = (double) f11;
        double d9 = d6 / d8;
        double d10 = radians;
        double d11 = (double) f7;
        double d12 = ((d5 * cos) + (((double) (-f9)) * sin)) / d11;
        double d13 = d5;
        double d14 = (double) f5;
        double d15 = ((d14 * sin) + (((double) f10) * cos)) / d8;
        double d16 = ((d14 * cos) + (((double) (-f10)) * sin)) / d11;
        double d17 = d9 - d15;
        double d18 = d12 - d16;
        double d19 = (d9 + d15) / 2.0d;
        double d20 = (d12 + d16) / 2.0d;
        double d21 = sin;
        double d22 = (d18 * d18) + (d17 * d17);
        if (d22 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d23 = (1.0d / d22) - 0.25d;
        if (d23 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d22);
            float sqrt = (float) (Math.sqrt(d22) / 1.99999d);
            a(path, f2, f3, f4, f5, f11 * sqrt, f7 * sqrt, f8, z2, z3);
            return;
        }
        double sqrt2 = Math.sqrt(d23);
        double d24 = d17 * sqrt2;
        double d25 = sqrt2 * d18;
        if (z2 == z4) {
            d3 = d19 - d25;
            d2 = d20 + d24;
        } else {
            d3 = d19 + d25;
            d2 = d20 - d24;
        }
        double atan2 = Math.atan2(d12 - d2, d9 - d3);
        double atan22 = Math.atan2(d16 - d2, d15 - d3) - atan2;
        int i2 = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
        if (z4 != (i2 >= 0)) {
            atan22 = i2 > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d26 = d3 * d8;
        double d27 = d2 * d11;
        double d28 = (d26 * cos) - (d27 * d21);
        double d29 = (d27 * cos) + (d26 * d21);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(d10);
        double sin2 = Math.sin(d10);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d30 = -d8;
        double d31 = d30 * cos2;
        double d32 = d11 * sin2;
        double d33 = (d31 * sin3) - (d32 * cos3);
        double d34 = d30 * sin2;
        double d35 = d11 * cos2;
        double d36 = (cos3 * d35) + (sin3 * d34);
        double d37 = d35;
        double d38 = atan22 / ((double) ceil);
        int i3 = 0;
        while (i3 < ceil) {
            double d39 = atan2 + d38;
            double sin4 = Math.sin(d39);
            double cos4 = Math.cos(d39);
            double d40 = d38;
            double d41 = (((d8 * cos2) * cos4) + d28) - (d32 * sin4);
            double d42 = d37;
            double d43 = d28;
            double d44 = (d42 * sin4) + (d8 * sin2 * cos4) + d29;
            double d45 = (d31 * sin4) - (d32 * cos4);
            double d46 = (cos4 * d42) + (sin4 * d34);
            double d47 = d39 - atan2;
            double tan = Math.tan(d47 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d47)) / 3.0d;
            double d48 = d39;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d33 * sqrt3) + d7), (float) ((d36 * sqrt3) + d13), (float) (d41 - (sqrt3 * d45)), (float) (d44 - (sqrt3 * d46)), (float) d41, (float) d44);
            i3++;
            atan2 = d48;
            d34 = d34;
            cos2 = cos2;
            ceil = ceil;
            d36 = d46;
            d8 = d8;
            d33 = d45;
            d7 = d41;
            d13 = d44;
            d28 = d43;
            d38 = d40;
            d37 = d42;
        }
    }

    public i(i iVar) {
        this.f98a = iVar.f98a;
        float[] fArr = iVar.f99b;
        this.f99b = C0073a.i(fArr, fArr.length);
    }
}
