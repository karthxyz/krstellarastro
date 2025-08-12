package d0;

import A.a;
import K1.C0512d;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* renamed from: d0.d  reason: case insensitive filesystem */
public final class C0308d implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    public final File f4598c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4599d;

    /* renamed from: f  reason: collision with root package name */
    public final File f4600f;
    public final RandomAccessFile g;

    /* renamed from: i  reason: collision with root package name */
    public final FileChannel f4601i;

    /* renamed from: j  reason: collision with root package name */
    public final FileLock f4602j;

    public C0308d(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f4598c = file;
        this.f4600f = file2;
        this.f4599d = e(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.g = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f4601i = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f4602j = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e2) {
                e = e2;
                a(this.f4601i);
                throw e;
            } catch (RuntimeException e3) {
                e = e3;
                a(this.f4601i);
                throw e;
            } catch (Error e4) {
                e = e4;
                a(this.f4601i);
                throw e;
            }
        } catch (IOException e5) {
            e = e5;
            a(this.g);
            throw e;
        } catch (RuntimeException e6) {
            e = e6;
            a(this.g);
            throw e;
        } catch (Error e7) {
            e = e7;
            a(this.g);
            throw e;
        }
    }

    public static void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e2) {
            Log.w("MultiDex", "Failed to close resource", e2);
        }
    }

    public static void b(ZipFile zipFile, ZipEntry zipEntry, C0307c cVar, String str) {
        ZipOutputStream zipOutputStream;
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile(a.r("tmp-", str), ".zip", cVar.getParentFile());
        Log.i("MultiDex", "Extracting " + createTempFile.getPath());
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            ZipEntry zipEntry2 = new ZipEntry("classes.dex");
            zipEntry2.setTime(zipEntry.getTime());
            zipOutputStream.putNextEntry(zipEntry2);
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                zipOutputStream.write(bArr, 0, read);
            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            if (createTempFile.setReadOnly()) {
                Log.i("MultiDex", "Renaming to " + cVar.getPath());
                if (createTempFile.renameTo(cVar)) {
                    a(inputStream);
                    createTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + cVar.getAbsolutePath() + "\"");
            }
            throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + cVar.getAbsolutePath() + "\")");
        } catch (Throwable th) {
            a(inputStream);
            createTempFile.delete();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public static long e(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            C0309e j2 = C0512d.j(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j3 = j2.f4604b;
            randomAccessFile.seek(j2.f4603a);
            byte[] bArr = new byte[16384];
            int read = randomAccessFile.read(bArr, 0, (int) Math.min(16384, j3));
            while (true) {
                if (read == -1) {
                    break;
                }
                crc32.update(bArr, 0, read);
                j3 -= (long) read;
                if (j3 == 0) {
                    break;
                }
                read = randomAccessFile.read(bArr, 0, (int) Math.min(16384, j3));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            if (value == -1) {
                return value - 1;
            }
            return value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void l(Context context, long j2, long j3, ArrayList arrayList) {
        SharedPreferences.Editor edit = context.getSharedPreferences("multidex.version", 4).edit();
        edit.putLong("timestamp", j2);
        edit.putLong("crc", j3);
        edit.putInt("dex.number", arrayList.size() + 1);
        Iterator it = arrayList.iterator();
        int i2 = 2;
        while (it.hasNext()) {
            C0307c cVar = (C0307c) it.next();
            edit.putLong(a.n(i2, "dex.crc."), cVar.f4597c);
            edit.putLong("dex.time." + i2, cVar.lastModified());
            i2++;
        }
        edit.commit();
    }

    public final void close() {
        this.f4602j.release();
        this.f4601i.close();
        this.g.close();
    }

    public final ArrayList f(Context context, boolean z2) {
        ArrayList arrayList;
        String str;
        ArrayList j2;
        long lastModified;
        StringBuilder sb = new StringBuilder("MultiDexExtractor.load(");
        File file = this.f4598c;
        sb.append(file.getPath());
        sb.append(", ");
        sb.append(z2);
        sb.append(", )");
        Log.i("MultiDex", sb.toString());
        if (this.f4602j.isValid()) {
            if (!z2) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
                long j3 = sharedPreferences.getLong("timestamp", -1);
                long lastModified2 = file.lastModified();
                if (lastModified2 == -1) {
                    lastModified2--;
                }
                if (j3 == lastModified2 && sharedPreferences.getLong("crc", -1) == this.f4599d) {
                    try {
                        arrayList = g(context);
                    } catch (IOException e2) {
                        Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e2);
                        j2 = j();
                        lastModified = file.lastModified();
                        if (lastModified == -1) {
                            lastModified--;
                        }
                    }
                    Log.i("MultiDex", "load found " + arrayList.size() + " secondary dex files");
                    return arrayList;
                }
            }
            if (z2) {
                str = "Forced extraction must be performed.";
            } else {
                str = "Detected that extraction must be performed.";
            }
            Log.i("MultiDex", str);
            j2 = j();
            lastModified = file.lastModified();
            if (lastModified == -1) {
                lastModified--;
            }
            l(context, lastModified, this.f4599d, j2);
            arrayList = j2;
            Log.i("MultiDex", "load found " + arrayList.size() + " secondary dex files");
            return arrayList;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }

    public final ArrayList g(Context context) {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str = this.f4598c.getName() + ".classes";
        SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
        int i2 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i2 - 1);
        int i3 = 2;
        while (i3 <= i2) {
            C0307c cVar = new C0307c(this.f4600f, str + i3 + ".zip");
            if (cVar.isFile()) {
                cVar.f4597c = e(cVar);
                long j2 = sharedPreferences.getLong("dex.crc." + i3, -1);
                long j3 = sharedPreferences.getLong("dex.time." + i3, -1);
                long lastModified = cVar.lastModified();
                if (j3 == lastModified && j2 == cVar.f4597c) {
                    arrayList.add(cVar);
                    i3++;
                } else {
                    throw new IOException("Invalid extracted dex: " + cVar + " (key \"\"), expected modification time: " + j3 + ", modification time: " + lastModified + ", expected crc: " + j2 + ", file crc: " + cVar.f4597c);
                }
            } else {
                throw new IOException("Missing extracted secondary dex file '" + cVar.getPath() + "'");
            }
        }
        return arrayList;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.io.FileFilter, java.lang.Object] */
    public final ArrayList j() {
        Throwable th;
        C0307c cVar;
        String str;
        boolean z2;
        String str2;
        StringBuilder sb = new StringBuilder();
        File file = this.f4598c;
        sb.append(file.getName());
        sb.append(".classes");
        String sb2 = sb.toString();
        ? obj = new Object();
        File file2 = this.f4600f;
        File[] listFiles = file2.listFiles(obj);
        String str3 = "MultiDex";
        if (listFiles == null) {
            Log.w(str3, "Failed to list secondary dex dir content (" + file2.getPath() + ").");
        } else {
            for (File file3 : listFiles) {
                Log.i(str3, "Trying to delete old file " + file3.getPath() + " of size " + file3.length());
                if (!file3.delete()) {
                    Log.w(str3, "Failed to delete old file " + file3.getPath());
                } else {
                    Log.i(str3, "Deleted old file " + file3.getPath());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            int i2 = 2;
            ZipEntry entry = zipFile.getEntry("classes" + 2 + ".dex");
            while (entry != null) {
                cVar = new C0307c(file2, sb2 + i2 + ".zip");
                arrayList.add(cVar);
                Log.i(str3, "Extraction is needed for file " + cVar);
                int i3 = 0;
                boolean z3 = false;
                while (i3 < 3 && !z3) {
                    int i4 = i3 + 1;
                    b(zipFile, entry, cVar, sb2);
                    str = str3;
                    cVar.f4597c = e(cVar);
                    z2 = true;
                    str3 = str;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Extraction ");
                    if (z2) {
                        str2 = "succeeded";
                    } else {
                        str2 = "failed";
                    }
                    sb3.append(str2);
                    sb3.append(" '");
                    sb3.append(cVar.getAbsolutePath());
                    sb3.append("': length ");
                    ZipEntry zipEntry = entry;
                    String str4 = sb2;
                    sb3.append(cVar.length());
                    sb3.append(" - crc: ");
                    sb3.append(cVar.f4597c);
                    Log.i(str3, sb3.toString());
                    if (!z2) {
                        cVar.delete();
                        if (cVar.exists()) {
                            Log.w(str3, "Failed to delete corrupted secondary dex '" + cVar.getPath() + "'");
                        }
                    }
                    sb2 = str4;
                    entry = zipEntry;
                    int i5 = i4;
                    z3 = z2;
                    i3 = i5;
                }
                String str5 = sb2;
                if (z3) {
                    i2++;
                    entry = zipFile.getEntry("classes" + i2 + ".dex");
                    sb2 = str5;
                } else {
                    throw new IOException("Could not create zip file " + cVar.getAbsolutePath() + " for secondary dex (" + i2 + ")");
                }
            }
            try {
                zipFile.close();
            } catch (IOException e2) {
                Log.w(str3, "Failed to close resource", e2);
            }
            return arrayList;
        } catch (IOException e3) {
            str3 = str;
            Log.w(str3, "Failed to read crc from " + cVar.getAbsolutePath(), e3);
            z2 = false;
        } catch (Throwable th2) {
            th = th2;
            th = th;
            zipFile.close();
            throw th;
        }
    }
}
