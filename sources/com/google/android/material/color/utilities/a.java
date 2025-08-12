package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class a implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4213a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4214b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f4213a = i2;
        this.f4214b = obj;
    }

    public final Object apply(Object obj) {
        switch (this.f4213a) {
            case 0:
                return DynamicColor.lambda$fromArgb$0((TonalPalette) this.f4214b, (DynamicScheme) obj);
            case 1:
                return Double.valueOf(((Hct) this.f4214b).getTone());
            default:
                return ((TemperatureCache) this.f4214b).lambda$getHctsByTemp$0((Hct) obj);
        }
    }
}
