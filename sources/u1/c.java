package u1;

import java.security.PrivilegedAction;

public final class c implements PrivilegedAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6720a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6721b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f6722c;

    public c(ClassLoader classLoader, int i2) {
        this.f6720a = i2;
        switch (i2) {
            case 2:
                this.f6721b = classLoader;
                this.f6722c = "commons-logging.properties";
                return;
            default:
                this.f6721b = classLoader;
                this.f6722c = "META-INF/services/org.apache.commons.logging.LogFactory";
                return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x0115 A[SYNTHETIC, Splitter:B:51:0x0115] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0167 A[Catch:{ Exception -> 0x0087 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0190 A[Catch:{ Exception -> 0x0087 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01b9 A[Catch:{ Exception -> 0x0087 }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01e6  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object run() {
        /*
            r15 = this;
            int r0 = r15.f6720a
            switch(r0) {
                case 0: goto L_0x005b;
                case 1: goto L_0x0049;
                case 2: goto L_0x0010;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = r15.f6722c
            java.lang.Object r1 = r15.f6721b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            return r0
        L_0x0010:
            java.lang.String r0 = r15.f6722c
            r1 = 0
            java.lang.Object r2 = r15.f6721b     // Catch:{ IOException -> 0x001e, NoSuchMethodError -> 0x0048 }
            java.lang.ClassLoader r2 = (java.lang.ClassLoader) r2     // Catch:{ IOException -> 0x001e, NoSuchMethodError -> 0x0048 }
            if (r2 == 0) goto L_0x0020
            java.util.Enumeration r1 = r2.getResources(r0)     // Catch:{ IOException -> 0x001e, NoSuchMethodError -> 0x0048 }
            goto L_0x0048
        L_0x001e:
            r2 = move-exception
            goto L_0x0025
        L_0x0020:
            java.util.Enumeration r1 = java.lang.ClassLoader.getSystemResources(r0)     // Catch:{ IOException -> 0x001e, NoSuchMethodError -> 0x0048 }
            goto L_0x0048
        L_0x0025:
            boolean r3 = u1.e.e()
            if (r3 == 0) goto L_0x0048
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            java.lang.String r4 = "Exception while trying to find configuration file "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ":"
            r3.append(r0)
            java.lang.String r0 = r2.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            u1.e.f(r0)
        L_0x0048:
            return r1
        L_0x0049:
            java.lang.String r0 = r15.f6722c
            java.lang.Object r1 = r15.f6721b
            java.lang.ClassLoader r1 = (java.lang.ClassLoader) r1
            if (r1 == 0) goto L_0x0056
            java.io.InputStream r0 = r1.getResourceAsStream(r0)
            goto L_0x005a
        L_0x0056:
            java.io.InputStream r0 = java.lang.ClassLoader.getSystemResourceAsStream(r0)
        L_0x005a:
            return r0
        L_0x005b:
            java.lang.ClassLoader r0 = u1.e.f6726c
            java.lang.String r1 = "Unable to load factory class via classloader "
            java.lang.String r2 = "Unable to locate any class called '"
            java.lang.String r3 = "' cannot be loaded via classloader "
            java.lang.String r4 = "Class '"
            java.lang.String r5 = "The conflict is caused by the presence of multiple LogFactory classes in incompatible classloaders. Background can be found in http://commons.apache.org/logging/tech.html. If you have not explicitly specified a custom LogFactory then it is likely that the container has set one without your knowledge. In this case, consider using the commons-logging-adapters.jar file or specifying the standard LogFactory from the command line. "
            java.lang.String r6 = "The application has specified that a custom LogFactory implementation should be used but Class '"
            java.lang.String r7 = "Factory class "
            java.lang.String r8 = "Loaded class "
            java.lang.Class<u1.e> r9 = u1.e.class
            java.lang.String r10 = r15.f6722c
            java.lang.Object r11 = r15.f6721b
            java.lang.ClassLoader r11 = (java.lang.ClassLoader) r11
            r12 = 0
            if (r11 == 0) goto L_0x01b2
            java.lang.Class r13 = r11.loadClass(r10)     // Catch:{ ClassNotFoundException -> 0x018c, NoClassDefFoundError -> 0x0163, ClassCastException -> 0x0112, Exception -> 0x010f }
            java.lang.Class r14 = u1.e.f6728e     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            if (r14 != 0) goto L_0x0091
            u1.e.a()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            u1.e.f6728e = r9     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r14 = r9
            goto L_0x0091
        L_0x0087:
            r0 = move-exception
            r12 = r13
            goto L_0x01e0
        L_0x008b:
            r2 = move-exception
            goto L_0x0165
        L_0x008e:
            r3 = move-exception
            goto L_0x018e
        L_0x0091:
            boolean r14 = r14.isAssignableFrom(r13)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            if (r14 == 0) goto L_0x00bd
            boolean r7 = u1.e.e()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            if (r7 == 0) goto L_0x0106
            java.lang.StringBuffer r7 = new java.lang.StringBuffer     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r7.<init>(r8)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r8 = r13.getName()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r7.append(r8)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r8 = " from classloader "
            r7.append(r8)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r8 = u1.e.i(r11)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r7.append(r8)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = r7.toString()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            u1.e.f(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            goto L_0x0106
        L_0x00bd:
            boolean r8 = u1.e.e()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            if (r8 == 0) goto L_0x0106
            java.lang.StringBuffer r8 = new java.lang.StringBuffer     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r8.<init>(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = r13.getName()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r8.append(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = " loaded from classloader "
            r8.append(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.ClassLoader r7 = r13.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = u1.e.i(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r8.append(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = " does not extend '"
            r8.append(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.Class r7 = u1.e.f6728e     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            if (r7 != 0) goto L_0x00ee
            u1.e.a()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            u1.e.f6728e = r9     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r7 = r9
        L_0x00ee:
            java.lang.String r7 = r7.getName()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            r8.append(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = "' as loaded by this classloader."
            r8.append(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = r8.toString()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            u1.e.f(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            java.lang.String r7 = "[BAD CL TREE] "
            u1.e.g(r11, r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
        L_0x0106:
            java.lang.Object r7 = r13.newInstance()     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            com.google.common.math.a.n(r7)     // Catch:{ ClassNotFoundException -> 0x008e, NoClassDefFoundError -> 0x008b, ClassCastException -> 0x0113 }
            goto L_0x020f
        L_0x010f:
            r0 = move-exception
            goto L_0x01e0
        L_0x0112:
            r13 = r12
        L_0x0113:
            if (r11 != r0) goto L_0x01b3
            boolean r0 = u1.e.d(r13)     // Catch:{ Exception -> 0x0087 }
            java.lang.StringBuffer r1 = new java.lang.StringBuffer     // Catch:{ Exception -> 0x0087 }
            r1.<init>(r6)     // Catch:{ Exception -> 0x0087 }
            r1.append(r10)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r2 = "' cannot be converted to '"
            r1.append(r2)     // Catch:{ Exception -> 0x0087 }
            java.lang.Class r2 = u1.e.f6728e     // Catch:{ Exception -> 0x0087 }
            if (r2 != 0) goto L_0x0130
            u1.e.a()     // Catch:{ Exception -> 0x0087 }
            u1.e.f6728e = r9     // Catch:{ Exception -> 0x0087 }
            r2 = r9
        L_0x0130:
            java.lang.String r2 = r2.getName()     // Catch:{ Exception -> 0x0087 }
            r1.append(r2)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r2 = "'. "
            r1.append(r2)     // Catch:{ Exception -> 0x0087 }
            if (r0 == 0) goto L_0x0142
            r1.append(r5)     // Catch:{ Exception -> 0x0087 }
            goto L_0x0147
        L_0x0142:
            java.lang.String r0 = "Please check the custom implementation. "
            r1.append(r0)     // Catch:{ Exception -> 0x0087 }
        L_0x0147:
            java.lang.String r0 = "Help can be found @http://commons.apache.org/logging/troubleshooting.html."
            r1.append(r0)     // Catch:{ Exception -> 0x0087 }
            boolean r0 = u1.e.e()     // Catch:{ Exception -> 0x0087 }
            if (r0 == 0) goto L_0x0159
            java.lang.String r0 = r1.toString()     // Catch:{ Exception -> 0x0087 }
            u1.e.f(r0)     // Catch:{ Exception -> 0x0087 }
        L_0x0159:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException     // Catch:{ Exception -> 0x0087 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0087 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0087 }
            throw r0     // Catch:{ Exception -> 0x0087 }
        L_0x0163:
            r2 = move-exception
            r13 = r12
        L_0x0165:
            if (r11 != r0) goto L_0x01b3
            boolean r0 = u1.e.e()     // Catch:{ Exception -> 0x0087 }
            if (r0 == 0) goto L_0x018b
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ Exception -> 0x0087 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x0087 }
            r0.append(r10)     // Catch:{ Exception -> 0x0087 }
            r0.append(r3)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r1 = u1.e.i(r11)     // Catch:{ Exception -> 0x0087 }
            r0.append(r1)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r1 = " - it depends on some other class that cannot be found."
            r0.append(r1)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0087 }
            u1.e.f(r0)     // Catch:{ Exception -> 0x0087 }
        L_0x018b:
            throw r2     // Catch:{ Exception -> 0x0087 }
        L_0x018c:
            r3 = move-exception
            r13 = r12
        L_0x018e:
            if (r11 != r0) goto L_0x01b3
            boolean r0 = u1.e.e()     // Catch:{ Exception -> 0x0087 }
            if (r0 == 0) goto L_0x01b1
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ Exception -> 0x0087 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0087 }
            r0.append(r10)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r1 = "' via classloader "
            r0.append(r1)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r1 = u1.e.i(r11)     // Catch:{ Exception -> 0x0087 }
            r0.append(r1)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0087 }
            u1.e.f(r0)     // Catch:{ Exception -> 0x0087 }
        L_0x01b1:
            throw r3     // Catch:{ Exception -> 0x0087 }
        L_0x01b2:
            r13 = r12
        L_0x01b3:
            boolean r0 = u1.e.e()     // Catch:{ Exception -> 0x0087 }
            if (r0 == 0) goto L_0x01d1
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ Exception -> 0x0087 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r1 = u1.e.i(r11)     // Catch:{ Exception -> 0x0087 }
            r0.append(r1)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r1 = " - trying the classloader associated with this LogFactory."
            r0.append(r1)     // Catch:{ Exception -> 0x0087 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0087 }
            u1.e.f(r0)     // Catch:{ Exception -> 0x0087 }
        L_0x01d1:
            java.lang.Class r0 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x0087 }
            java.lang.Object r1 = r0.newInstance()     // Catch:{ Exception -> 0x01dd }
            com.google.common.math.a.n(r1)     // Catch:{ Exception -> 0x01dd }
            goto L_0x020f
        L_0x01dd:
            r1 = move-exception
            r12 = r0
            r0 = r1
        L_0x01e0:
            boolean r1 = u1.e.e()
            if (r1 == 0) goto L_0x01eb
            java.lang.String r1 = "Unable to create LogFactory instance."
            u1.e.f(r1)
        L_0x01eb:
            if (r12 == 0) goto L_0x0206
            java.lang.Class r1 = u1.e.f6728e
            if (r1 != 0) goto L_0x01f7
            u1.e.a()
            u1.e.f6728e = r9
            goto L_0x01f8
        L_0x01f7:
            r9 = r1
        L_0x01f8:
            boolean r1 = r9.isAssignableFrom(r12)
            if (r1 != 0) goto L_0x0206
            u1.b r12 = new u1.b
            java.lang.String r1 = "The chosen LogFactory implementation does not extend LogFactory. Please check your configuration."
            r12.<init>(r1, r0)
            goto L_0x020f
        L_0x0206:
            u1.b r12 = new u1.b
            java.lang.String r1 = r0.toString()
            r12.<init>(r1, r0)
        L_0x020f:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.c.run():java.lang.Object");
    }

    public c(String str) {
        this.f6720a = 3;
        this.f6722c = str;
        this.f6721b = null;
    }

    public c(String str, ClassLoader classLoader) {
        this.f6720a = 0;
        this.f6722c = str;
        this.f6721b = classLoader;
    }
}
