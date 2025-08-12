package androidx.core.view;

import android.view.WindowInsets;
import java.util.List;

/* renamed from: androidx.core.view.p0  reason: case insensitive filesystem */
public abstract class C0172p0 {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static final int DISPATCH_MODE_STOP = 0;
    WindowInsets mDispachedInsets;
    private final int mDispatchMode = 0;

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public abstract void onEnd(x0 x0Var);

    public abstract void onPrepare(x0 x0Var);

    public abstract L0 onProgress(L0 l02, List list);

    public abstract C0170o0 onStart(x0 x0Var, C0170o0 o0Var);
}
