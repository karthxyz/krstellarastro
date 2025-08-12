package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.C0170o0;
import androidx.core.view.C0172p0;
import androidx.core.view.L0;
import androidx.core.view.x0;
import com.google.android.material.animation.AnimationUtils;
import java.util.Iterator;
import java.util.List;

class InsetsAnimationCallback extends C0172p0 {
    private int startTranslationY;
    private int startY;
    private final int[] tmpLocation = new int[2];
    private final View view;

    public InsetsAnimationCallback(View view2) {
        this.view = view2;
    }

    public void onEnd(x0 x0Var) {
        this.view.setTranslationY(0.0f);
    }

    public void onPrepare(x0 x0Var) {
        this.view.getLocationOnScreen(this.tmpLocation);
        this.startY = this.tmpLocation[1];
    }

    public L0 onProgress(L0 l02, List<x0> list) {
        Iterator<x0> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x0 next = it.next();
            if ((next.f2987a.c() & 8) != 0) {
                this.view.setTranslationY((float) AnimationUtils.lerp(this.startTranslationY, 0, next.f2987a.b()));
                break;
            }
        }
        return l02;
    }

    public C0170o0 onStart(x0 x0Var, C0170o0 o0Var) {
        this.view.getLocationOnScreen(this.tmpLocation);
        int i2 = this.startY - this.tmpLocation[1];
        this.startTranslationY = i2;
        this.view.setTranslationY((float) i2);
        return o0Var;
    }
}
