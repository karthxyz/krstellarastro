package d0;

import A.a;
import android.content.Context;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.StringTokenizer;

/* renamed from: d0.a  reason: case insensitive filesystem */
public abstract class C0305a {

    /* renamed from: a  reason: collision with root package name */
    public static final HashSet f4595a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f4596b;

    static {
        String str;
        String str2;
        String property = System.getProperty("java.vm.version");
        boolean z2 = false;
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ".");
            String str3 = null;
            if (stringTokenizer.hasMoreTokens()) {
                str2 = stringTokenizer.nextToken();
            } else {
                str2 = null;
            }
            if (stringTokenizer.hasMoreTokens()) {
                str3 = stringTokenizer.nextToken();
            }
            if (!(str2 == null || str3 == null)) {
                try {
                    int parseInt = Integer.parseInt(str2);
                    int parseInt2 = Integer.parseInt(str3);
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z2 = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        StringBuilder sb = new StringBuilder("VM with version ");
        sb.append(property);
        if (z2) {
            str = " has multidex support";
        } else {
            str = " does not have multidex support";
        }
        sb.append(str);
        Log.i("MultiDex", sb.toString());
        f4596b = z2;
    }

    public static void a(Context context) {
        File file = new File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            Log.i("MultiDex", "Clearing old secondary dex dir (" + file.getPath() + ").");
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                Log.w("MultiDex", "Failed to list secondary dex dir content (" + file.getPath() + ").");
                return;
            }
            for (File file2 : listFiles) {
                Log.i("MultiDex", "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (!file2.delete()) {
                    Log.w("MultiDex", "Failed to delete old file " + file2.getPath());
                } else {
                    Log.i("MultiDex", "Deleted old file " + file2.getPath());
                }
            }
            if (!file.delete()) {
                Log.w("MultiDex", "Failed to delete secondary dex dir " + file.getPath());
                return;
            }
            Log.i("MultiDex", "Deleted old secondary dex dir " + file.getPath());
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(17:24|25|30|31|32|33|34|35|36|37|38|39|40|41|46|47|(3:50|51|52)(1:53)) */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0070 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00b5 */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0057 A[Catch:{ RuntimeException -> 0x004e, all -> 0x0011 }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0059 A[SYNTHETIC, Splitter:B:24:0x0059] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(android.content.Context r7, java.io.File r8, java.io.File r9) {
        /*
            java.lang.String r0 = "secondary-dexes"
            java.lang.String r1 = ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\""
            java.lang.String r2 = "MultiDex is not guaranteed to work in SDK version "
            java.util.HashSet r3 = f4595a
            monitor-enter(r3)
            boolean r4 = r3.contains(r8)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0014
            monitor-exit(r3)     // Catch:{ all -> 0x0011 }
            return
        L_0x0011:
            r7 = move-exception
            goto L_0x00b6
        L_0x0014:
            r3.add(r8)     // Catch:{ all -> 0x0011 }
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "MultiDex"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0011 }
            r6.<init>(r2)     // Catch:{ all -> 0x0011 }
            r6.append(r4)     // Catch:{ all -> 0x0011 }
            r6.append(r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "java.vm.version"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch:{ all -> 0x0011 }
            r6.append(r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "\""
            r6.append(r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = r6.toString()     // Catch:{ all -> 0x0011 }
            android.util.Log.w(r5, r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "MultiDex"
            r2 = 0
            java.lang.ClassLoader r4 = r7.getClassLoader()     // Catch:{ RuntimeException -> 0x004e }
            boolean r5 = r4 instanceof dalvik.system.BaseDexClassLoader     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0047
            goto L_0x0055
        L_0x0047:
            java.lang.String r4 = "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching."
            android.util.Log.e(r1, r4)     // Catch:{ all -> 0x0011 }
        L_0x004c:
            r4 = r2
            goto L_0x0055
        L_0x004e:
            r4 = move-exception
            java.lang.String r5 = "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching."
            android.util.Log.w(r1, r5, r4)     // Catch:{ all -> 0x0011 }
            goto L_0x004c
        L_0x0055:
            if (r4 != 0) goto L_0x0059
            monitor-exit(r3)     // Catch:{ all -> 0x0011 }
            return
        L_0x0059:
            a(r7)     // Catch:{ all -> 0x005d }
            goto L_0x0065
        L_0x005d:
            r1 = move-exception
            java.lang.String r5 = "MultiDex"
            java.lang.String r6 = "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning."
            android.util.Log.w(r5, r6, r1)     // Catch:{ all -> 0x0011 }
        L_0x0065:
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "code_cache"
            r1.<init>(r9, r5)     // Catch:{ all -> 0x0011 }
            e(r1)     // Catch:{ IOException -> 0x0070 }
            goto L_0x007c
        L_0x0070:
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x0011 }
            java.io.File r9 = r7.getFilesDir()     // Catch:{ all -> 0x0011 }
            r1.<init>(r9, r5)     // Catch:{ all -> 0x0011 }
            e(r1)     // Catch:{ all -> 0x0011 }
        L_0x007c:
            java.io.File r9 = new java.io.File     // Catch:{ all -> 0x0011 }
            r9.<init>(r1, r0)     // Catch:{ all -> 0x0011 }
            e(r9)     // Catch:{ all -> 0x0011 }
            d0.d r0 = new d0.d     // Catch:{ all -> 0x0011 }
            r0.<init>(r8, r9)     // Catch:{ all -> 0x0011 }
            r8 = 0
            java.util.ArrayList r8 = r0.f(r7, r8)     // Catch:{ all -> 0x00b1 }
            r1 = r4
            dalvik.system.BaseDexClassLoader r1 = (dalvik.system.BaseDexClassLoader) r1     // Catch:{ IOException -> 0x0095 }
            d(r1, r9, r8)     // Catch:{ IOException -> 0x0095 }
            goto L_0x00a7
        L_0x0095:
            r8 = move-exception
            java.lang.String r1 = "MultiDex"
            java.lang.String r5 = "Failed to install extracted secondary dex files, retrying with forced extraction"
            android.util.Log.w(r1, r5, r8)     // Catch:{ all -> 0x00b1 }
            r8 = 1
            java.util.ArrayList r7 = r0.f(r7, r8)     // Catch:{ all -> 0x00b1 }
            dalvik.system.BaseDexClassLoader r4 = (dalvik.system.BaseDexClassLoader) r4     // Catch:{ all -> 0x00b1 }
            d(r4, r9, r7)     // Catch:{ all -> 0x00b1 }
        L_0x00a7:
            r0.close()     // Catch:{ IOException -> 0x00ab }
            goto L_0x00ac
        L_0x00ab:
            r2 = move-exception
        L_0x00ac:
            if (r2 != 0) goto L_0x00b0
            monitor-exit(r3)     // Catch:{ all -> 0x0011 }
            return
        L_0x00b0:
            throw r2     // Catch:{ all -> 0x0011 }
        L_0x00b1:
            r7 = move-exception
            r0.close()     // Catch:{ IOException -> 0x00b5 }
        L_0x00b5:
            throw r7     // Catch:{ all -> 0x0011 }
        L_0x00b6:
            monitor-exit(r3)     // Catch:{ all -> 0x0011 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.C0305a.b(android.content.Context, java.io.File, java.io.File):void");
    }

    public static Field c(Object obj, String str) {
        Class cls = obj.getClass();
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        StringBuilder t2 = a.t("Field ", str, " not found in ");
        t2.append(obj.getClass());
        throw new NoSuchFieldException(t2.toString());
    }

    public static void d(BaseDexClassLoader baseDexClassLoader, File file, ArrayList arrayList) {
        IOException[] iOExceptionArr;
        if (!arrayList.isEmpty()) {
            Object obj = c(baseDexClassLoader, "pathList").get(baseDexClassLoader);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Class<ArrayList> cls = ArrayList.class;
            Class[] clsArr = {cls, File.class, cls};
            Class cls2 = obj.getClass();
            while (cls2 != null) {
                try {
                    Method declaredMethod = cls2.getDeclaredMethod("makeDexElements", clsArr);
                    if (!declaredMethod.isAccessible()) {
                        declaredMethod.setAccessible(true);
                    }
                    Object[] objArr = (Object[]) declaredMethod.invoke(obj, new Object[]{arrayList3, file, arrayList2});
                    Field c3 = c(obj, "dexElements");
                    Object[] objArr2 = (Object[]) c3.get(obj);
                    Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
                    System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
                    System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
                    c3.set(obj, objArr3);
                    if (arrayList2.size() > 0) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Log.w("MultiDex", "Exception in makeDexElement", (IOException) it.next());
                        }
                        Field c4 = c(obj, "dexElementsSuppressedExceptions");
                        IOException[] iOExceptionArr2 = (IOException[]) c4.get(obj);
                        if (iOExceptionArr2 == null) {
                            iOExceptionArr = (IOException[]) arrayList2.toArray(new IOException[arrayList2.size()]);
                        } else {
                            IOException[] iOExceptionArr3 = new IOException[(arrayList2.size() + iOExceptionArr2.length)];
                            arrayList2.toArray(iOExceptionArr3);
                            System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList2.size(), iOExceptionArr2.length);
                            iOExceptionArr = iOExceptionArr3;
                        }
                        c4.set(obj, iOExceptionArr);
                        IOException iOException = new IOException("I/O exception during makeDexElement");
                        iOException.initCause((Throwable) arrayList2.get(0));
                        throw iOException;
                    }
                    return;
                } catch (NoSuchMethodException unused) {
                    cls2 = cls2.getSuperclass();
                }
            }
            throw new NoSuchMethodException("Method makeDexElements with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
        }
    }

    public static void e(File file) {
        String str;
        file.mkdir();
        if (!file.isDirectory()) {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                str = "Failed to create dir " + file.getPath() + ". Parent file is null.";
            } else {
                str = "Failed to create dir " + file.getPath() + ". parent file is a dir " + parentFile.isDirectory() + ", a file " + parentFile.isFile() + ", exists " + parentFile.exists() + ", readable " + parentFile.canRead() + ", writable " + parentFile.canWrite();
            }
            Log.e("MultiDex", str);
            throw new IOException("Failed to create directory " + file.getPath());
        }
    }
}
