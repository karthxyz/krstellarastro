package H0;

import java.io.File;
import java.io.FilenameFilter;

public final /* synthetic */ class E1 implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f395a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f396b;

    public /* synthetic */ E1(int i2) {
        this.f395a = i2;
        this.f396b = ".brahmaved";
    }

    public final boolean accept(File file, String str) {
        switch (this.f395a) {
            case 0:
                return str.toLowerCase().endsWith(this.f396b);
            case 1:
                return str.toLowerCase().endsWith(this.f396b);
            case 2:
                return str.toLowerCase().endsWith(this.f396b);
            case 3:
                return str.toLowerCase().endsWith(this.f396b);
            default:
                return str.toLowerCase().endsWith(this.f396b);
        }
    }

    public /* synthetic */ E1(String str) {
        this.f395a = 4;
        this.f396b = str;
    }
}
