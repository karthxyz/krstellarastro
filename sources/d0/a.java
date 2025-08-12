package D0;

import android.app.Application;
import f1.g;

public abstract class a {
    public static String a() {
        String processName = Application.getProcessName();
        g.d(processName, "getProcessName()");
        return processName;
    }
}
