package com.google.android.material.color.utilities;

public final class CorePalette {

    /* renamed from: a1  reason: collision with root package name */
    public TonalPalette f4202a1;

    /* renamed from: a2  reason: collision with root package name */
    public TonalPalette f4203a2;
    public TonalPalette a3;
    public TonalPalette error;

    /* renamed from: n1  reason: collision with root package name */
    public TonalPalette f4204n1;
    public TonalPalette n2;

    private CorePalette(int i2, boolean z2) {
        TonalPalette fromHueAndChroma;
        Hct fromInt = Hct.fromInt(i2);
        double hue = fromInt.getHue();
        double chroma = fromInt.getChroma();
        if (z2) {
            this.f4202a1 = TonalPalette.fromHueAndChroma(hue, chroma);
            this.f4203a2 = TonalPalette.fromHueAndChroma(hue, chroma / 3.0d);
            this.a3 = TonalPalette.fromHueAndChroma(60.0d + hue, chroma / 2.0d);
            this.f4204n1 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 12.0d, 4.0d));
            fromHueAndChroma = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 6.0d, 8.0d));
        } else {
            this.f4202a1 = TonalPalette.fromHueAndChroma(hue, Math.max(48.0d, chroma));
            this.f4203a2 = TonalPalette.fromHueAndChroma(hue, 16.0d);
            this.a3 = TonalPalette.fromHueAndChroma(60.0d + hue, 24.0d);
            this.f4204n1 = TonalPalette.fromHueAndChroma(hue, 4.0d);
            fromHueAndChroma = TonalPalette.fromHueAndChroma(hue, 8.0d);
        }
        this.n2 = fromHueAndChroma;
        this.error = TonalPalette.fromHueAndChroma(25.0d, 84.0d);
    }

    public static CorePalette contentOf(int i2) {
        return new CorePalette(i2, true);
    }

    public static CorePalette of(int i2) {
        return new CorePalette(i2, false);
    }
}
