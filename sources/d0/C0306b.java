package d0;

import java.io.File;
import java.io.FileFilter;

/* renamed from: d0.b  reason: case insensitive filesystem */
public final class C0306b implements FileFilter {
    public final boolean accept(File file) {
        return !file.getName().equals("MultiDex.lock");
    }
}
