package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class g implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4221a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialDynamicColors f4222b;

    public /* synthetic */ g(MaterialDynamicColors materialDynamicColors, int i2) {
        this.f4221a = i2;
        this.f4222b = materialDynamicColors;
    }

    public final Object apply(Object obj) {
        switch (this.f4221a) {
            case 0:
                return this.f4222b.lambda$onPrimaryFixedVariant$116((DynamicScheme) obj);
            case 1:
                return this.f4222b.lambda$tertiaryFixedDim$136((DynamicScheme) obj);
            case 2:
                return this.f4222b.lambda$onTertiary$84((DynamicScheme) obj);
            case 3:
                return this.f4222b.lambda$onError$96((DynamicScheme) obj);
            case 4:
                return this.f4222b.lambda$onPrimaryContainer$62((DynamicScheme) obj);
            case 5:
                return this.f4222b.lambda$onPrimaryContainer$63((DynamicScheme) obj);
            case 6:
                return this.f4222b.lambda$secondaryFixedDim$122((DynamicScheme) obj);
            case 7:
                return this.f4222b.lambda$primaryFixed$105((DynamicScheme) obj);
            case 8:
                return this.f4222b.lambda$primaryFixedDim$108((DynamicScheme) obj);
            case 9:
                return this.f4222b.lambda$tertiaryContainer$87((DynamicScheme) obj);
            default:
                return this.f4222b.highestSurface((DynamicScheme) obj);
        }
    }
}
