package u1;

import com.google.common.math.a;
import java.io.PrintStream;
import java.security.AccessController;
import java.util.Hashtable;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final PrintStream f6724a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f6725b;

    /* renamed from: c  reason: collision with root package name */
    public static final ClassLoader f6726c;

    /* renamed from: d  reason: collision with root package name */
    public static final Hashtable f6727d;

    /* renamed from: e  reason: collision with root package name */
    public static /* synthetic */ Class f6728e;

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007e A[SYNTHETIC, Splitter:B:30:0x007e] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    static {
        /*
            java.lang.Class r0 = f6728e
            java.lang.Class<u1.e> r1 = u1.e.class
            if (r0 != 0) goto L_0x000c
            a()
            f6728e = r1
            r0 = r1
        L_0x000c:
            java.lang.ClassLoader r0 = b(r0)
            f6726c = r0
            if (r0 != 0) goto L_0x0017
            java.lang.String r0 = "BOOTLOADER"
            goto L_0x001e
        L_0x0017:
            java.lang.String r0 = i(r0)     // Catch:{ SecurityException -> 0x001c }
            goto L_0x001e
        L_0x001c:
            java.lang.String r0 = "UNKNOWN"
        L_0x001e:
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            java.lang.String r3 = "[LogFactory from "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = "] "
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            f6725b = r0
            r0 = 0
            java.lang.String r2 = "org.apache.commons.logging.diagnostics.dest"
            u1.c r3 = new u1.c     // Catch:{ SecurityException -> 0x0043 }
            r3.<init>(r2)     // Catch:{ SecurityException -> 0x0043 }
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r3)     // Catch:{ SecurityException -> 0x0043 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ SecurityException -> 0x0043 }
            if (r2 != 0) goto L_0x0045
        L_0x0043:
            r2 = r0
            goto L_0x0066
        L_0x0045:
            java.lang.String r3 = "STDOUT"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x0050
            java.io.PrintStream r2 = java.lang.System.out
            goto L_0x0066
        L_0x0050:
            java.lang.String r3 = "STDERR"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x005b
            java.io.PrintStream r2 = java.lang.System.err
            goto L_0x0066
        L_0x005b:
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{  }
            r4 = 1
            r3.<init>(r2, r4)     // Catch:{  }
            java.io.PrintStream r2 = new java.io.PrintStream     // Catch:{  }
            r2.<init>(r3)     // Catch:{  }
        L_0x0066:
            f6724a = r2
            java.lang.Class r2 = f6728e
            if (r2 != 0) goto L_0x0072
            a()
            f6728e = r1
            goto L_0x0073
        L_0x0072:
            r1 = r2
        L_0x0073:
            java.lang.String r2 = "[ENV] Application classpath (java.class.path): "
            java.lang.String r3 = "[ENV] Extension directories (java.ext.dir): "
            boolean r4 = e()
            if (r4 != 0) goto L_0x007e
            goto L_0x00f3
        L_0x007e:
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch:{ SecurityException -> 0x00a9 }
            r4.<init>(r3)     // Catch:{ SecurityException -> 0x00a9 }
            java.lang.String r3 = "java.ext.dir"
            java.lang.String r3 = java.lang.System.getProperty(r3)     // Catch:{ SecurityException -> 0x00a9 }
            r4.append(r3)     // Catch:{ SecurityException -> 0x00a9 }
            java.lang.String r3 = r4.toString()     // Catch:{ SecurityException -> 0x00a9 }
            f(r3)     // Catch:{ SecurityException -> 0x00a9 }
            java.lang.StringBuffer r3 = new java.lang.StringBuffer     // Catch:{ SecurityException -> 0x00a9 }
            r3.<init>(r2)     // Catch:{ SecurityException -> 0x00a9 }
            java.lang.String r2 = "java.class.path"
            java.lang.String r2 = java.lang.System.getProperty(r2)     // Catch:{ SecurityException -> 0x00a9 }
            r3.append(r2)     // Catch:{ SecurityException -> 0x00a9 }
            java.lang.String r2 = r3.toString()     // Catch:{ SecurityException -> 0x00a9 }
            f(r2)     // Catch:{ SecurityException -> 0x00a9 }
            goto L_0x00ae
        L_0x00a9:
            java.lang.String r2 = "[ENV] Security setting prevent interrogation of system classpaths."
            f(r2)
        L_0x00ae:
            java.lang.String r2 = r1.getName()
            java.lang.ClassLoader r1 = b(r1)     // Catch:{ SecurityException -> 0x00ea }
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            java.lang.String r4 = "[ENV] Class "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r4 = " was loaded via classloader "
            r3.append(r4)
            java.lang.String r4 = i(r1)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            f(r3)
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            java.lang.String r4 = "[ENV] Ancestry of classloader which loaded "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " is "
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            g(r1, r2)
            goto L_0x00f3
        L_0x00ea:
            java.lang.String r1 = "[ENV] Security forbids determining the classloader for "
            java.lang.String r1 = r1.concat(r2)
            f(r1)
        L_0x00f3:
            java.lang.String r1 = "org.apache.commons.logging.LogFactory.HashtableImpl"
            u1.c r2 = new u1.c     // Catch:{ SecurityException -> 0x0101 }
            r2.<init>(r1)     // Catch:{ SecurityException -> 0x0101 }
            java.lang.Object r1 = java.security.AccessController.doPrivileged(r2)     // Catch:{ SecurityException -> 0x0101 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ SecurityException -> 0x0101 }
            goto L_0x0102
        L_0x0101:
            r1 = r0
        L_0x0102:
            java.lang.String r2 = "org.apache.commons.logging.impl.WeakHashtable"
            if (r1 != 0) goto L_0x0107
            r1 = r2
        L_0x0107:
            java.lang.Class r3 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x0113 }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ all -> 0x0113 }
            java.util.Hashtable r3 = (java.util.Hashtable) r3     // Catch:{ all -> 0x0113 }
            r0 = r3
            goto L_0x0133
        L_0x0113:
            r3 = move-exception
            boolean r4 = r3 instanceof java.lang.ThreadDeath
            if (r4 != 0) goto L_0x014b
            boolean r4 = r3 instanceof java.lang.VirtualMachineError
            if (r4 != 0) goto L_0x0148
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0133
            boolean r1 = e()
            java.lang.String r2 = "[ERROR] LogFactory: Load of custom hashtable failed"
            if (r1 == 0) goto L_0x012e
            f(r2)
            goto L_0x0133
        L_0x012e:
            java.io.PrintStream r1 = java.lang.System.err
            r1.println(r2)
        L_0x0133:
            if (r0 != 0) goto L_0x013a
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
        L_0x013a:
            f6727d = r0
            boolean r0 = e()
            if (r0 == 0) goto L_0x0147
            java.lang.String r0 = "BOOTSTRAP COMPLETED"
            f(r0)
        L_0x0147:
            return
        L_0x0148:
            java.lang.VirtualMachineError r3 = (java.lang.VirtualMachineError) r3
            throw r3
        L_0x014b:
            java.lang.ThreadDeath r3 = (java.lang.ThreadDeath) r3
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.e.<clinit>():void");
    }

    public static /* synthetic */ Class a() {
        return e.class;
    }

    public static ClassLoader b(Class cls) {
        try {
            return cls.getClassLoader();
        } catch (SecurityException e2) {
            if (e()) {
                StringBuffer stringBuffer = new StringBuffer("Unable to get classloader for class '");
                stringBuffer.append(cls);
                stringBuffer.append("' due to security restrictions - ");
                stringBuffer.append(e2.getMessage());
                f(stringBuffer.toString());
            }
            throw e2;
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:128:0x0268 */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01e7 A[Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0259 A[SYNTHETIC, Splitter:B:125:0x0259] */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x02ae A[Catch:{ Exception -> 0x0266 }] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x031b  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0326  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01aa  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01bc A[Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c() {
        /*
            java.lang.String r1 = "META-INF/services/org.apache.commons.logging.LogFactory"
            java.lang.String r2 = "]. Trying alternative implementations..."
            java.lang.String r3 = "[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: ["
            java.lang.String r4 = "'"
            java.lang.String r5 = "org.apache.commons.logging.LogFactory"
            a2.a r0 = new a2.a
            r6 = 1
            r0.<init>(r6)
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)
            r6 = r0
            java.lang.ClassLoader r6 = (java.lang.ClassLoader) r6
            if (r6 != 0) goto L_0x0024
            boolean r0 = e()
            if (r0 == 0) goto L_0x0024
            java.lang.String r0 = "Context classloader is null."
            f(r0)
        L_0x0024:
            if (r6 != 0) goto L_0x0027
            goto L_0x0030
        L_0x0027:
            java.util.Hashtable r0 = f6727d
            java.lang.Object r0 = r0.get(r6)
            com.google.common.math.a.n(r0)
        L_0x0030:
            boolean r0 = e()
            if (r0 == 0) goto L_0x0050
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.lang.String r7 = "[LOOKUP] LogFactory implementation requested for the first time for context classloader "
            r0.<init>(r7)
            java.lang.String r7 = i(r6)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            f(r0)
            java.lang.String r0 = "[LOOKUP] "
            g(r6, r0)
        L_0x0050:
            u1.c r0 = new u1.c     // Catch:{ SecurityException -> 0x015c }
            r8 = 2
            r0.<init>((java.lang.ClassLoader) r6, (int) r8)     // Catch:{ SecurityException -> 0x015c }
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch:{ SecurityException -> 0x015c }
            java.util.Enumeration r0 = (java.util.Enumeration) r0     // Catch:{ SecurityException -> 0x015c }
            r10 = 0
            if (r0 != 0) goto L_0x0061
            goto L_0x018b
        L_0x0061:
            r11 = 0
            r12 = 0
        L_0x0064:
            boolean r14 = r0.hasMoreElements()     // Catch:{ SecurityException -> 0x0149 }
            if (r14 == 0) goto L_0x0159
            java.lang.Object r14 = r0.nextElement()     // Catch:{ SecurityException -> 0x0149 }
            java.net.URL r14 = (java.net.URL) r14     // Catch:{ SecurityException -> 0x0149 }
            u1.d r15 = new u1.d     // Catch:{ SecurityException -> 0x0156 }
            r15.<init>(r14)     // Catch:{ SecurityException -> 0x0156 }
            java.lang.Object r15 = java.security.AccessController.doPrivileged(r15)     // Catch:{ SecurityException -> 0x0156 }
            java.util.Properties r15 = (java.util.Properties) r15     // Catch:{ SecurityException -> 0x0156 }
            if (r15 == 0) goto L_0x014c
            java.lang.String r7 = "priority"
            java.lang.String r8 = " with priority "
            if (r10 != 0) goto L_0x00be
            java.lang.String r7 = r15.getProperty(r7)     // Catch:{ SecurityException -> 0x008f }
            if (r7 == 0) goto L_0x0093
            double r9 = java.lang.Double.parseDouble(r7)     // Catch:{ SecurityException -> 0x008f }
            r12 = r9
            goto L_0x0095
        L_0x008f:
            r11 = r14
            r10 = r15
            goto L_0x015e
        L_0x0093:
            r12 = 0
        L_0x0095:
            boolean r7 = e()     // Catch:{ SecurityException -> 0x008f }
            if (r7 == 0) goto L_0x00b8
            java.lang.StringBuffer r7 = new java.lang.StringBuffer     // Catch:{ SecurityException -> 0x008f }
            r7.<init>()     // Catch:{ SecurityException -> 0x008f }
            java.lang.String r9 = "[LOOKUP] Properties file found at '"
            r7.append(r9)     // Catch:{ SecurityException -> 0x008f }
            r7.append(r14)     // Catch:{ SecurityException -> 0x008f }
            r7.append(r4)     // Catch:{ SecurityException -> 0x008f }
            r7.append(r8)     // Catch:{ SecurityException -> 0x008f }
            r7.append(r12)     // Catch:{ SecurityException -> 0x008f }
            java.lang.String r7 = r7.toString()     // Catch:{ SecurityException -> 0x008f }
            f(r7)     // Catch:{ SecurityException -> 0x008f }
        L_0x00b8:
            r17 = r0
        L_0x00ba:
            r11 = r14
            r10 = r15
            goto L_0x0152
        L_0x00be:
            java.lang.String r7 = r15.getProperty(r7)     // Catch:{ SecurityException -> 0x0149 }
            if (r7 == 0) goto L_0x00cc
            double r16 = java.lang.Double.parseDouble(r7)     // Catch:{ SecurityException -> 0x015e }
            r7 = r10
            r9 = r16
            goto L_0x00cf
        L_0x00cc:
            r7 = r10
            r9 = 0
        L_0x00cf:
            int r16 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            r17 = r0
            java.lang.String r0 = "[LOOKUP] Properties file at '"
            if (r16 <= 0) goto L_0x0114
            boolean r16 = e()     // Catch:{ SecurityException -> 0x0111 }
            if (r16 == 0) goto L_0x010f
            r16 = r7
            java.lang.StringBuffer r7 = new java.lang.StringBuffer     // Catch:{ SecurityException -> 0x010c }
            r7.<init>()     // Catch:{ SecurityException -> 0x010c }
            r7.append(r0)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r14)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r4)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r8)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r9)     // Catch:{ SecurityException -> 0x010c }
            java.lang.String r0 = " overrides file at '"
            r7.append(r0)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r11)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r4)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r8)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r12)     // Catch:{ SecurityException -> 0x010c }
            java.lang.String r0 = r7.toString()     // Catch:{ SecurityException -> 0x010c }
            f(r0)     // Catch:{ SecurityException -> 0x010c }
            goto L_0x010f
        L_0x010c:
            r10 = r16
            goto L_0x015e
        L_0x010f:
            r12 = r9
            goto L_0x00ba
        L_0x0111:
            r16 = r7
            goto L_0x010c
        L_0x0114:
            r16 = r7
            boolean r7 = e()     // Catch:{ SecurityException -> 0x010c }
            if (r7 == 0) goto L_0x0150
            java.lang.StringBuffer r7 = new java.lang.StringBuffer     // Catch:{ SecurityException -> 0x010c }
            r7.<init>()     // Catch:{ SecurityException -> 0x010c }
            r7.append(r0)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r14)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r4)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r8)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r9)     // Catch:{ SecurityException -> 0x010c }
            java.lang.String r0 = " does not override file at '"
            r7.append(r0)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r11)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r4)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r8)     // Catch:{ SecurityException -> 0x010c }
            r7.append(r12)     // Catch:{ SecurityException -> 0x010c }
            java.lang.String r0 = r7.toString()     // Catch:{ SecurityException -> 0x010c }
            f(r0)     // Catch:{ SecurityException -> 0x010c }
            goto L_0x0150
        L_0x0149:
            r16 = r10
            goto L_0x015e
        L_0x014c:
            r17 = r0
            r16 = r10
        L_0x0150:
            r10 = r16
        L_0x0152:
            r0 = r17
            goto L_0x0064
        L_0x0156:
            r16 = r10
            goto L_0x010c
        L_0x0159:
            r16 = r10
            goto L_0x0169
        L_0x015c:
            r10 = 0
            r11 = 0
        L_0x015e:
            boolean r0 = e()
            if (r0 == 0) goto L_0x0169
            java.lang.String r0 = "SecurityException thrown while trying to find/read config files."
            f(r0)
        L_0x0169:
            boolean r0 = e()
            if (r0 == 0) goto L_0x018b
            if (r10 != 0) goto L_0x0177
            java.lang.String r0 = "[LOOKUP] No properties file of name 'commons-logging.properties' found."
        L_0x0173:
            f(r0)
            goto L_0x018b
        L_0x0177:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.lang.String r7 = "[LOOKUP] Properties file of name 'commons-logging.properties' found at '"
            r0.<init>(r7)
            r0.append(r11)
            r7 = 34
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            goto L_0x0173
        L_0x018b:
            java.lang.ClassLoader r7 = f6726c
            if (r10 == 0) goto L_0x01a3
            java.lang.String r0 = "use_tccl"
            java.lang.String r0 = r10.getProperty(r0)
            if (r0 == 0) goto L_0x01a3
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x01a3
            r8 = r7
            goto L_0x01a4
        L_0x01a3:
            r8 = r6
        L_0x01a4:
            boolean r0 = e()
            if (r0 == 0) goto L_0x01af
            java.lang.String r0 = "[LOOKUP] Looking for system property [org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use..."
            f(r0)
        L_0x01af:
            u1.c r0 = new u1.c     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            r0.<init>(r5)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            if (r0 == 0) goto L_0x01e7
            boolean r9 = e()     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            if (r9 == 0) goto L_0x01e3
            java.lang.StringBuffer r9 = new java.lang.StringBuffer     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            r9.<init>()     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            java.lang.String r11 = "[LOOKUP] Creating an instance of LogFactory class '"
            r9.append(r11)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            r9.append(r0)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            java.lang.String r11 = "' as specified by system property "
            r9.append(r11)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            r9.append(r5)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            java.lang.String r9 = r9.toString()     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            f(r9)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            goto L_0x01e3
        L_0x01df:
            r0 = move-exception
            goto L_0x01f3
        L_0x01e1:
            r0 = move-exception
            goto L_0x021c
        L_0x01e3:
            h(r0, r8, r6)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            goto L_0x0240
        L_0x01e7:
            boolean r0 = e()     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            if (r0 == 0) goto L_0x0240
            java.lang.String r0 = "[LOOKUP] No system property [org.apache.commons.logging.LogFactory] defined."
            f(r0)     // Catch:{ SecurityException -> 0x01e1, RuntimeException -> 0x01df }
            goto L_0x0240
        L_0x01f3:
            boolean r1 = e()
            if (r1 == 0) goto L_0x021b
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            java.lang.String r2 = "[LOOKUP] An exception occurred while trying to create an instance of the custom factory class: ["
            r1.<init>(r2)
            java.lang.String r2 = r0.getMessage()
            if (r2 != 0) goto L_0x0208
            r7 = 0
            goto L_0x020c
        L_0x0208:
            java.lang.String r7 = r2.trim()
        L_0x020c:
            r1.append(r7)
            java.lang.String r2 = "] as specified by a system property."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            f(r1)
        L_0x021b:
            throw r0
        L_0x021c:
            boolean r9 = e()
            if (r9 == 0) goto L_0x0240
            java.lang.StringBuffer r9 = new java.lang.StringBuffer
            r9.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L_0x022f
            r0 = 0
            goto L_0x0233
        L_0x022f:
            java.lang.String r0 = r0.trim()
        L_0x0233:
            r9.append(r0)
            r9.append(r2)
            java.lang.String r0 = r9.toString()
            f(r0)
        L_0x0240:
            boolean r0 = e()
            if (r0 == 0) goto L_0x024b
            java.lang.String r0 = "[LOOKUP] Looking for a resource file of name [META-INF/services/org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use..."
            f(r0)
        L_0x024b:
            u1.c r0 = new u1.c     // Catch:{ Exception -> 0x0266 }
            r9 = 1
            r0.<init>((java.lang.ClassLoader) r6, (int) r9)     // Catch:{ Exception -> 0x0266 }
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch:{ Exception -> 0x0266 }
            java.io.InputStream r0 = (java.io.InputStream) r0     // Catch:{ Exception -> 0x0266 }
            if (r0 == 0) goto L_0x02ae
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch:{ UnsupportedEncodingException -> 0x0268 }
            java.io.InputStreamReader r11 = new java.io.InputStreamReader     // Catch:{ UnsupportedEncodingException -> 0x0268 }
            java.lang.String r12 = "UTF-8"
            r11.<init>(r0, r12)     // Catch:{ UnsupportedEncodingException -> 0x0268 }
            r9.<init>(r11)     // Catch:{ UnsupportedEncodingException -> 0x0268 }
            goto L_0x0272
        L_0x0266:
            r0 = move-exception
            goto L_0x02ba
        L_0x0268:
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0266 }
            java.io.InputStreamReader r11 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x0266 }
            r11.<init>(r0)     // Catch:{ Exception -> 0x0266 }
            r9.<init>(r11)     // Catch:{ Exception -> 0x0266 }
        L_0x0272:
            java.lang.String r0 = r9.readLine()     // Catch:{ Exception -> 0x0266 }
            r9.close()     // Catch:{ Exception -> 0x0266 }
            if (r0 == 0) goto L_0x02de
            java.lang.String r9 = ""
            boolean r9 = r9.equals(r0)     // Catch:{ Exception -> 0x0266 }
            if (r9 != 0) goto L_0x02de
            boolean r9 = e()     // Catch:{ Exception -> 0x0266 }
            if (r9 == 0) goto L_0x02aa
            java.lang.StringBuffer r9 = new java.lang.StringBuffer     // Catch:{ Exception -> 0x0266 }
            r9.<init>()     // Catch:{ Exception -> 0x0266 }
            java.lang.String r11 = "[LOOKUP]  Creating an instance of LogFactory class "
            r9.append(r11)     // Catch:{ Exception -> 0x0266 }
            r9.append(r0)     // Catch:{ Exception -> 0x0266 }
            java.lang.String r11 = " as specified by file '"
            r9.append(r11)     // Catch:{ Exception -> 0x0266 }
            r9.append(r1)     // Catch:{ Exception -> 0x0266 }
            java.lang.String r1 = "' which was present in the path of the context classloader."
            r9.append(r1)     // Catch:{ Exception -> 0x0266 }
            java.lang.String r1 = r9.toString()     // Catch:{ Exception -> 0x0266 }
            f(r1)     // Catch:{ Exception -> 0x0266 }
        L_0x02aa:
            h(r0, r8, r6)     // Catch:{ Exception -> 0x0266 }
            goto L_0x02de
        L_0x02ae:
            boolean r0 = e()     // Catch:{ Exception -> 0x0266 }
            if (r0 == 0) goto L_0x02de
            java.lang.String r0 = "[LOOKUP] No resource file with name 'META-INF/services/org.apache.commons.logging.LogFactory' found."
            f(r0)     // Catch:{ Exception -> 0x0266 }
            goto L_0x02de
        L_0x02ba:
            boolean r1 = e()
            if (r1 == 0) goto L_0x02de
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L_0x02cd
            r0 = 0
            goto L_0x02d1
        L_0x02cd:
            java.lang.String r0 = r0.trim()
        L_0x02d1:
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            f(r0)
        L_0x02de:
            boolean r0 = e()
            if (r10 == 0) goto L_0x031b
            if (r0 == 0) goto L_0x02eb
            java.lang.String r0 = "[LOOKUP] Looking in properties file for entry with key 'org.apache.commons.logging.LogFactory' to define the LogFactory subclass to use..."
            f(r0)
        L_0x02eb:
            java.lang.String r0 = r10.getProperty(r5)
            if (r0 == 0) goto L_0x030f
            boolean r1 = e()
            if (r1 == 0) goto L_0x030b
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            java.lang.String r2 = "[LOOKUP] Properties file specifies LogFactory subclass '"
            r1.<init>(r2)
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            f(r1)
        L_0x030b:
            h(r0, r8, r6)
            goto L_0x0320
        L_0x030f:
            boolean r0 = e()
            if (r0 == 0) goto L_0x0320
            java.lang.String r0 = "[LOOKUP] Properties file has no entry specifying LogFactory subclass."
        L_0x0317:
            f(r0)
            goto L_0x0320
        L_0x031b:
            if (r0 == 0) goto L_0x0320
            java.lang.String r0 = "[LOOKUP] No properties file available to determine LogFactory subclass from.."
            goto L_0x0317
        L_0x0320:
            boolean r0 = e()
            if (r0 == 0) goto L_0x032b
            java.lang.String r0 = "[LOOKUP] Loading the default LogFactory implementation 'org.apache.commons.logging.impl.LogFactoryImpl' via the same classloader that loaded this LogFactory class (ie not looking in the context classloader)."
            f(r0)
        L_0x032b:
            java.lang.String r0 = "org.apache.commons.logging.impl.LogFactoryImpl"
            h(r0, r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.e.c():void");
    }

    public static boolean d(Class cls) {
        StringBuffer stringBuffer;
        String stringBuffer2;
        String stringBuffer3;
        boolean z2 = false;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    stringBuffer3 = "[CUSTOM LOG FACTORY] was loaded by the boot classloader";
                } else {
                    g(classLoader, "[CUSTOM LOG FACTORY] ");
                    z2 = Class.forName("u1.e", false, classLoader).isAssignableFrom(cls);
                    if (z2) {
                        StringBuffer stringBuffer4 = new StringBuffer("[CUSTOM LOG FACTORY] ");
                        stringBuffer4.append(cls.getName());
                        stringBuffer4.append(" implements LogFactory but was loaded by an incompatible classloader.");
                        stringBuffer3 = stringBuffer4.toString();
                    } else {
                        StringBuffer stringBuffer5 = new StringBuffer("[CUSTOM LOG FACTORY] ");
                        stringBuffer5.append(cls.getName());
                        stringBuffer5.append(" does not implement LogFactory.");
                        stringBuffer3 = stringBuffer5.toString();
                    }
                }
                f(stringBuffer3);
            } catch (SecurityException e2) {
                e = e2;
                stringBuffer = new StringBuffer("[CUSTOM LOG FACTORY] SecurityException thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer.append(e.getMessage());
                stringBuffer2 = stringBuffer.toString();
                f(stringBuffer2);
                return z2;
            } catch (LinkageError e3) {
                e = e3;
                stringBuffer = new StringBuffer("[CUSTOM LOG FACTORY] LinkageError thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer.append(e.getMessage());
                stringBuffer2 = stringBuffer.toString();
                f(stringBuffer2);
                return z2;
            } catch (ClassNotFoundException unused) {
                stringBuffer2 = "[CUSTOM LOG FACTORY] LogFactory class cannot be loaded by classloader which loaded the custom LogFactory implementation. Is the custom factory in the right classloader?";
                f(stringBuffer2);
                return z2;
            }
        }
        return z2;
    }

    public static boolean e() {
        if (f6724a != null) {
            return true;
        }
        return false;
    }

    public static final void f(String str) {
        PrintStream printStream = f6724a;
        if (printStream != null) {
            printStream.print(f6725b);
            printStream.println(str);
            printStream.flush();
        }
    }

    public static void g(ClassLoader classLoader, String str) {
        String str2;
        if (e()) {
            if (classLoader != null) {
                String obj = classLoader.toString();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append(i(classLoader));
                stringBuffer.append(" == '");
                stringBuffer.append(obj);
                stringBuffer.append("'");
                f(stringBuffer.toString());
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (classLoader != null) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(str);
                    stringBuffer2.append("ClassLoader tree:");
                    StringBuffer stringBuffer3 = new StringBuffer(stringBuffer2.toString());
                    do {
                        stringBuffer3.append(i(classLoader));
                        if (classLoader == systemClassLoader) {
                            stringBuffer3.append(" (SYSTEM) ");
                        }
                        try {
                            classLoader = classLoader.getParent();
                            stringBuffer3.append(" --> ");
                        } catch (SecurityException unused) {
                            str2 = " --> SECRET";
                        }
                    } while (classLoader != null);
                    str2 = "BOOT";
                    stringBuffer3.append(str2);
                    f(stringBuffer3.toString());
                }
            } catch (SecurityException unused2) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(str);
                stringBuffer4.append("Security forbids determining the system classloader.");
                f(stringBuffer4.toString());
            }
        }
    }

    public static void h(String str, ClassLoader classLoader, ClassLoader classLoader2) {
        Object doPrivileged = AccessController.doPrivileged(new c(str, classLoader));
        if (doPrivileged instanceof b) {
            b bVar = (b) doPrivileged;
            if (e()) {
                StringBuffer stringBuffer = new StringBuffer("An error occurred while loading the factory class:");
                stringBuffer.append(bVar.getMessage());
                f(stringBuffer.toString());
            }
            throw bVar;
        }
        if (e()) {
            StringBuffer stringBuffer2 = new StringBuffer("Created object ");
            stringBuffer2.append(i(doPrivileged));
            stringBuffer2.append(" to manage classloader ");
            stringBuffer2.append(i(classLoader2));
            f(stringBuffer2.toString());
        }
        a.n(doPrivileged);
    }

    public static String i(Object obj) {
        if (obj == null) {
            return "null";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append("@");
        stringBuffer.append(System.identityHashCode(obj));
        return stringBuffer.toString();
    }
}
