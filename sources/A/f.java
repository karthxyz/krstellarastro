package A;

import android.content.Context;
import java.util.concurrent.Executor;

public abstract class f {
    public static Executor a(Context context) {
        return context.getMainExecutor();
    }
}
