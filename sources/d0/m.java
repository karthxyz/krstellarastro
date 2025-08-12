package D0;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import t0.x;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final String f208a = x.g("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z2) {
        int i2;
        String str;
        String str2 = "disabled";
        String str3 = f208a;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z3 = false;
            if (componentEnabledSetting != 0) {
                if (componentEnabledSetting == 1) {
                    z3 = true;
                }
            }
            if (z2 == z3) {
                x.e().a(str3, "Skipping component enablement for ".concat(cls.getName()));
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z2) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i2, 1);
            x e2 = x.e();
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" ");
            if (z2) {
                str = "enabled";
            } else {
                str = str2;
            }
            sb.append(str);
            e2.a(str3, sb.toString());
        } catch (Exception e3) {
            x e4 = x.e();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            if (z2) {
                str2 = "enabled";
            }
            sb2.append(str2);
            e4.b(str3, sb2.toString(), e3);
        }
    }
}
