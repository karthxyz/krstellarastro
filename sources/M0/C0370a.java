package m0;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: m0.a  reason: case insensitive filesystem */
public final class C0370a {

    /* renamed from: e  reason: collision with root package name */
    public static final HashMap f5249e = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5250a;

    /* renamed from: b  reason: collision with root package name */
    public final File f5251b;

    /* renamed from: c  reason: collision with root package name */
    public final Lock f5252c;

    /* renamed from: d  reason: collision with root package name */
    public FileChannel f5253d;

    public C0370a(String str, File file, boolean z2) {
        File file2;
        Lock lock;
        this.f5250a = z2;
        if (file != null) {
            file2 = new File(file, str.concat(".lck"));
        } else {
            file2 = null;
        }
        this.f5251b = file2;
        HashMap hashMap = f5249e;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(str, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5252c = lock;
    }

    public final void a(boolean z2) {
        this.f5252c.lock();
        if (z2) {
            File file = this.f5251b;
            if (file != null) {
                try {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileChannel channel = new FileOutputStream(file).getChannel();
                    channel.lock();
                    this.f5253d = channel;
                } catch (IOException e2) {
                    this.f5253d = null;
                    Log.w("SupportSQLiteLock", "Unable to grab file lock.", e2);
                }
            } else {
                throw new IOException("No lock directory was provided.");
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f5253d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f5252c.unlock();
    }
}
