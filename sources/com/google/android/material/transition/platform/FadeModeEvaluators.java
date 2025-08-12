package com.google.android.material.transition.platform;

import com.google.common.math.a;

class FadeModeEvaluators {
    private static final FadeModeEvaluator CROSS = new FadeModeEvaluator() {
        public FadeModeResult evaluate(float f2, float f3, float f4, float f5) {
            return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f3, f4, f2), TransitionUtils.lerp(0, 255, f3, f4, f2));
        }
    };
    private static final FadeModeEvaluator IN = new FadeModeEvaluator() {
        public FadeModeResult evaluate(float f2, float f3, float f4, float f5) {
            return FadeModeResult.endOnTop(255, TransitionUtils.lerp(0, 255, f3, f4, f2));
        }
    };
    private static final FadeModeEvaluator OUT = new FadeModeEvaluator() {
        public FadeModeResult evaluate(float f2, float f3, float f4, float f5) {
            return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f3, f4, f2), 255);
        }
    };
    private static final FadeModeEvaluator THROUGH = new FadeModeEvaluator() {
        public FadeModeResult evaluate(float f2, float f3, float f4, float f5) {
            float e2 = a.e(f4, f3, f5, f3);
            return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f3, e2, f2), TransitionUtils.lerp(0, 255, e2, f4, f2));
        }
    };

    private FadeModeEvaluators() {
    }

    public static FadeModeEvaluator get(int i2, boolean z2) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return CROSS;
                }
                if (i2 == 3) {
                    return THROUGH;
                }
                throw new IllegalArgumentException(A.a.n(i2, "Invalid fade mode: "));
            } else if (z2) {
                return OUT;
            } else {
                return IN;
            }
        } else if (z2) {
            return IN;
        } else {
            return OUT;
        }
    }
}
