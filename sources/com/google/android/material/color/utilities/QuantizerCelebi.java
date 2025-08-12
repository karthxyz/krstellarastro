package com.google.android.material.color.utilities;

import java.util.Map;
import java.util.Set;

public final class QuantizerCelebi {
    private QuantizerCelebi() {
    }

    public static Map<Integer, Integer> quantize(int[] iArr, int i2) {
        Set<Integer> keySet = new QuantizerWu().quantize(iArr, i2).colorToCount.keySet();
        int[] iArr2 = new int[keySet.size()];
        int i3 = 0;
        for (Integer intValue : keySet) {
            iArr2[i3] = intValue.intValue();
            i3++;
        }
        return QuantizerWsmeans.quantize(iArr, iArr2, i2);
    }
}
