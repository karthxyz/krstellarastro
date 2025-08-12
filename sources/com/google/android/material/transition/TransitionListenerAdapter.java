package com.google.android.material.transition;

import androidx.transition.C0282w;
import androidx.transition.C0284y;

abstract class TransitionListenerAdapter implements C0282w {
    public void onTransitionCancel(C0284y yVar) {
    }

    public void onTransitionEnd(C0284y yVar) {
    }

    public void onTransitionPause(C0284y yVar) {
    }

    public void onTransitionResume(C0284y yVar) {
    }

    public void onTransitionStart(C0284y yVar) {
    }

    public void onTransitionEnd(C0284y yVar, boolean z2) {
        onTransitionEnd(yVar);
    }

    public void onTransitionStart(C0284y yVar, boolean z2) {
        onTransitionStart(yVar);
    }
}
