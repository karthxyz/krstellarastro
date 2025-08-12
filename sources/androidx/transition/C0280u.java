package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;

/* renamed from: androidx.transition.u  reason: case insensitive filesystem */
public abstract class C0280u {
    public static long a(Animator animator) {
        return animator.getTotalDuration();
    }

    public static void b(Animator animator, long j2) {
        ((AnimatorSet) animator).setCurrentPlayTime(j2);
    }
}
