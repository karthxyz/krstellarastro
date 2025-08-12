package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class h implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4223a;

    public /* synthetic */ h(int i2) {
        this.f4223a = i2;
    }

    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.f4223a) {
            case 0:
                return dynamicScheme.tertiaryPalette;
            default:
                return MaterialDynamicColors.lambda$tertiaryContainer$86(dynamicScheme);
        }
    }
}
