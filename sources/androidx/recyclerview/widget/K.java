package androidx.recyclerview.widget;

import android.view.View;

public abstract class K {
    public static void a(View view, float f2) {
        try {
            view.setFrameContentVelocity(f2);
        } catch (LinkageError unused) {
        }
    }
}
