package u1;

import java.net.URL;
import java.security.PrivilegedAction;

public final class d implements PrivilegedAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ URL f6723a;

    public d(URL url) {
        this.f6723a = url;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:20|21|(1:23)|(2:25|26)) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0047, code lost:
        if (u1.e.e() != false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0049, code lost:
        r5 = new java.lang.StringBuffer("Unable to read URL ");
        r5.append(r1);
        u1.e.f(r5.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0058, code lost:
        if (r4 != null) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0062, code lost:
        if (u1.e.e() != false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0064, code lost:
        r2 = new java.lang.StringBuffer("Unable to close stream for URL ");
        r2.append(r1);
        r0 = r2.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x007c, code lost:
        if (u1.e.e() != false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x007e, code lost:
        r3 = new java.lang.StringBuffer("Unable to close stream for URL ");
        r3.append(r1);
        u1.e.f(r3.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0021, code lost:
        r2 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        r3 = r4;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0043 */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0074 A[SYNTHETIC, Splitter:B:33:0x0074] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object run() {
        /*
            r6 = this;
            java.lang.String r0 = "Unable to close stream for URL "
            java.net.URL r1 = r6.f6723a
            java.lang.String r2 = "Unable to read URL "
            r3 = 0
            java.net.URLConnection r4 = r1.openConnection()     // Catch:{ IOException -> 0x0042, all -> 0x0040 }
            r5 = 0
            r4.setUseCaches(r5)     // Catch:{ IOException -> 0x0042, all -> 0x0040 }
            java.io.InputStream r4 = r4.getInputStream()     // Catch:{ IOException -> 0x0042, all -> 0x0040 }
            if (r4 == 0) goto L_0x0024
            java.util.Properties r5 = new java.util.Properties     // Catch:{ IOException -> 0x0043 }
            r5.<init>()     // Catch:{ IOException -> 0x0043 }
            r5.load(r4)     // Catch:{ IOException -> 0x0043 }
            r4.close()     // Catch:{ IOException -> 0x0043 }
            return r5
        L_0x0021:
            r2 = move-exception
            r3 = r4
            goto L_0x0072
        L_0x0024:
            if (r4 == 0) goto L_0x0071
            r4.close()     // Catch:{ IOException -> 0x002a }
            goto L_0x0071
        L_0x002a:
            boolean r2 = u1.e.e()
            if (r2 == 0) goto L_0x0071
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
        L_0x003c:
            u1.e.f(r0)
            goto L_0x0071
        L_0x0040:
            r2 = move-exception
            goto L_0x0072
        L_0x0042:
            r4 = r3
        L_0x0043:
            boolean r5 = u1.e.e()     // Catch:{ all -> 0x0021 }
            if (r5 == 0) goto L_0x0058
            java.lang.StringBuffer r5 = new java.lang.StringBuffer     // Catch:{ all -> 0x0021 }
            r5.<init>(r2)     // Catch:{ all -> 0x0021 }
            r5.append(r1)     // Catch:{ all -> 0x0021 }
            java.lang.String r2 = r5.toString()     // Catch:{ all -> 0x0021 }
            u1.e.f(r2)     // Catch:{ all -> 0x0021 }
        L_0x0058:
            if (r4 == 0) goto L_0x0071
            r4.close()     // Catch:{ IOException -> 0x005e }
            goto L_0x0071
        L_0x005e:
            boolean r2 = u1.e.e()
            if (r2 == 0) goto L_0x0071
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            goto L_0x003c
        L_0x0071:
            return r3
        L_0x0072:
            if (r3 == 0) goto L_0x008d
            r3.close()     // Catch:{ IOException -> 0x0078 }
            goto L_0x008d
        L_0x0078:
            boolean r3 = u1.e.e()
            if (r3 == 0) goto L_0x008d
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            u1.e.f(r0)
        L_0x008d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.d.run():java.lang.Object");
    }
}
