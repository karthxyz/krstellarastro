package O1;

import java.io.Serializable;
import java.util.TreeSet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import x1.f;

public final class c implements f, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final TreeSet f6039c = new TreeSet(new Object());

    /* renamed from: d  reason: collision with root package name */
    public final transient ReentrantReadWriteLock f6040d = new ReentrantReadWriteLock();

    public final String toString() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f6040d;
        reentrantReadWriteLock.readLock().lock();
        try {
            return this.f6039c.toString();
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }
}
