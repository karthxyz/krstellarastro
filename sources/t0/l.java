package t0;

import f1.g;
import java.util.concurrent.Executor;

public enum l implements Executor {
    ;

    public final void execute(Runnable runnable) {
        g.e(runnable, "command");
        runnable.run();
    }

    public final String toString() {
        return "DirectExecutor";
    }
}
