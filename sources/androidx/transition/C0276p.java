package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;

/* renamed from: androidx.transition.p  reason: case insensitive filesystem */
public final class C0276p extends C0275o {

    /* renamed from: a  reason: collision with root package name */
    public final Path f3852a;

    /* renamed from: b  reason: collision with root package name */
    public final Matrix f3853b;

    public C0276p(Path path) {
        Path path2 = new Path();
        this.f3852a = path2;
        Matrix matrix = new Matrix();
        this.f3853b = matrix;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, (float[]) null);
        float f2 = fArr[0];
        float f3 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, (float[]) null);
        float f4 = fArr[0];
        float f5 = fArr[1];
        if (f4 == f2 && f5 == f3) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        matrix.setTranslate(-f4, -f5);
        float f6 = f2 - f4;
        float f7 = f3 - f5;
        float sqrt = 1.0f / ((float) Math.sqrt((double) ((f7 * f7) + (f6 * f6))));
        matrix.postScale(sqrt, sqrt);
        matrix.postRotate((float) Math.toDegrees(-Math.atan2((double) f7, (double) f6)));
        path.transform(matrix, path2);
    }

    public final Path getPath(float f2, float f3, float f4, float f5) {
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        float sqrt = (float) Math.sqrt((double) ((f7 * f7) + (f6 * f6)));
        double atan2 = Math.atan2((double) f7, (double) f6);
        Matrix matrix = this.f3853b;
        matrix.setScale(sqrt, sqrt);
        matrix.postRotate((float) Math.toDegrees(atan2));
        matrix.postTranslate(f2, f3);
        Path path = new Path();
        this.f3852a.transform(matrix, path);
        return path;
    }
}
