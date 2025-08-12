package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class f implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4220a;

    public /* synthetic */ f(int i2) {
        this.f4220a = i2;
    }

    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.f4220a) {
            case 0:
                return MaterialDynamicColors.lambda$onTertiary$83(dynamicScheme);
            case 1:
                return dynamicScheme.secondaryPalette;
            case 2:
                return MaterialDynamicColors.lambda$secondaryFixed$118(dynamicScheme);
            case 3:
                return dynamicScheme.primaryPalette;
            case 4:
                return MaterialDynamicColors.lambda$onPrimaryFixedVariant$114(dynamicScheme);
            case 5:
                return dynamicScheme.tertiaryPalette;
            case 6:
                return MaterialDynamicColors.lambda$tertiaryFixedDim$135(dynamicScheme);
            case 7:
                return dynamicScheme.errorPalette;
            case 8:
                return MaterialDynamicColors.lambda$onError$95(dynamicScheme);
            case 9:
                return dynamicScheme.neutralPalette;
            case 10:
                return MaterialDynamicColors.lambda$textPrimaryInverseDisableOnly$157(dynamicScheme);
            case 11:
                return dynamicScheme.primaryPalette;
            case 12:
                return dynamicScheme.secondaryPalette;
            case 13:
                return MaterialDynamicColors.lambda$secondaryFixedDim$121(dynamicScheme);
            case 14:
                return dynamicScheme.neutralPalette;
            case 15:
                return dynamicScheme.neutralVariantPalette;
            case 16:
                return MaterialDynamicColors.lambda$surfaceVariant$34(dynamicScheme);
            case 17:
                return dynamicScheme.neutralVariantPalette;
            case 18:
                return Double.valueOf(dynamicScheme.neutralVariantPalette.getKeyColor().getTone());
            case 19:
                return dynamicScheme.neutralPalette;
            case 20:
                return MaterialDynamicColors.lambda$textHintInverse$161(dynamicScheme);
            case 21:
                return dynamicScheme.neutralPalette;
            case 22:
                return Double.valueOf(0.0d);
            case 23:
                return dynamicScheme.neutralPalette;
            case 24:
                return MaterialDynamicColors.lambda$onSurface$32(dynamicScheme);
            case 25:
                return MaterialDynamicColors.lambda$surfaceContainerHighest$30(dynamicScheme);
            case 26:
                return dynamicScheme.primaryPalette;
            case 27:
                return MaterialDynamicColors.lambda$primaryFixed$104(dynamicScheme);
            case 28:
                return dynamicScheme.primaryPalette;
            default:
                return MaterialDynamicColors.lambda$primaryFixedDim$107(dynamicScheme);
        }
    }
}
