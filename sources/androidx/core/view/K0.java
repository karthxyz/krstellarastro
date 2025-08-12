package androidx.core.view;

import android.view.WindowInsets;

public abstract class K0 {
    public static int a(int i2) {
        int x2;
        int i3 = 0;
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((i2 & i4) != 0) {
                if (i4 == 1) {
                    x2 = WindowInsets.Type.statusBars();
                } else if (i4 == 2) {
                    x2 = WindowInsets.Type.navigationBars();
                } else if (i4 == 4) {
                    x2 = WindowInsets.Type.captionBar();
                } else if (i4 == 8) {
                    x2 = WindowInsets.Type.ime();
                } else if (i4 == 16) {
                    x2 = WindowInsets.Type.systemGestures();
                } else if (i4 == 32) {
                    x2 = WindowInsets.Type.mandatorySystemGestures();
                } else if (i4 == 64) {
                    x2 = WindowInsets.Type.tappableElement();
                } else if (i4 == 128) {
                    x2 = WindowInsets.Type.displayCutout();
                }
                i3 |= x2;
            }
        }
        return i3;
    }
}
