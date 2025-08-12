package androidx.emoji2.text;

import T1.g;
import android.content.pm.PackageManager;
import android.content.pm.Signature;

public final class c extends g {
    public final Signature[] e(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
