package androidx.appcompat.widget;

import androidx.emoji2.text.h;
import java.lang.ref.WeakReference;

public final class g1 extends h {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f2418a;

    public g1(h1 h1Var) {
        this.f2418a = new WeakReference(h1Var);
    }

    public final void a() {
        h1 h1Var = (h1) this.f2418a.get();
        if (h1Var != null) {
            h1Var.onEmojiCompatInitializedForSwitchText();
        }
    }

    public final void b() {
        h1 h1Var = (h1) this.f2418a.get();
        if (h1Var != null) {
            h1Var.onEmojiCompatInitializedForSwitchText();
        }
    }
}
