package Y1;

import C0.m;
import W1.d;
import a2.b;
import com.google.common.net.HttpHeaders;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

public final class p extends m {

    /* renamed from: f  reason: collision with root package name */
    public static final p f6177f;
    public static final d g;

    /* renamed from: h  reason: collision with root package name */
    public static final d f6178h;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ Class f6179i;

    /* JADX WARNING: type inference failed for: r0v0, types: [C0.m, Y1.p] */
    static {
        ? mVar = new m();
        f6177f = mVar;
        g = mVar.q(1, "close");
        mVar.q(2, "chunked");
        mVar.q(3, "gzip");
        mVar.q(4, "identity");
        f6178h = mVar.q(5, "keep-alive");
        mVar.q(6, "100-continue");
        mVar.q(7, "102-processing");
        mVar.q(8, HttpHeaders.TE);
        mVar.q(9, "bytes");
        mVar.q(10, "no-cache");
        mVar.q(100, "gzip");
        mVar.q(101, "gzip,deflate");
        mVar.q(102, "deflate");
        try {
            Class<p> cls = f6179i;
            if (cls == null) {
                cls = p.class;
                f6179i = cls;
            }
            InputStream resourceAsStream = cls.getResourceAsStream("/org/mortbay/jetty/useragents");
            if (resourceAsStream != null) {
                LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(resourceAsStream));
                String readLine = lineNumberReader.readLine();
                int i2 = 103;
                while (readLine != null) {
                    int i3 = i2 + 1;
                    f6177f.q(i2, readLine);
                    readLine = lineNumberReader.readLine();
                    i2 = i3;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            b.d(e2);
        }
    }
}
