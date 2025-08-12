package androidx.profileinstaller;

import T1.g;
import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import n0.b;

public class ProfileInstallerInitializer implements b {
    public final Object a(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new g(19);
        }
        Choreographer.getInstance().postFrameCallback(new e0.g(this, context.getApplicationContext()));
        return new g(19);
    }

    public final List dependencies() {
        return Collections.emptyList();
    }
}
