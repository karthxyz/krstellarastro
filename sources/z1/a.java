package Z1;

import W1.c;
import Y1.j;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

public final class a implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public InputStream f6255c;

    /* renamed from: d  reason: collision with root package name */
    public OutputStream f6256d;

    /* renamed from: f  reason: collision with root package name */
    public final Socket f6257f;
    public final InetSocketAddress g;

    /* renamed from: i  reason: collision with root package name */
    public final j f6258i;

    /* renamed from: j  reason: collision with root package name */
    public int f6259j;

    /* renamed from: o  reason: collision with root package name */
    public final Socket f6260o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ b f6261p;

    public a(b bVar, Socket socket) {
        this.f6261p = bVar;
        InputStream inputStream = socket.getInputStream();
        OutputStream outputStream = socket.getOutputStream();
        this.f6255c = inputStream;
        this.f6256d = outputStream;
        this.f6257f = socket;
        this.g = (InetSocketAddress) socket.getLocalSocketAddress();
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socket.getRemoteSocketAddress();
        bVar.getClass();
        this.f6258i = new j(bVar, this, bVar.f6273j);
        this.f6259j = socket.getSoTimeout();
        this.f6260o = socket;
    }

    public final void a() {
        this.f6257f.close();
        this.f6255c = null;
        this.f6256d = null;
    }

    public final int b(c cVar) {
        if (this.f6256d == null) {
            return -1;
        }
        W1.a aVar = (W1.a) cVar;
        int s2 = aVar.s();
        if (s2 > 0) {
            aVar.writeTo(this.f6256d);
        }
        aVar.clear();
        return s2;
    }

    public final int c(c cVar, c cVar2) {
        int i2;
        int s2;
        int s3;
        if (cVar == null || (s3 = ((W1.a) cVar).s()) <= 0) {
            i2 = 0;
        } else {
            i2 = b(cVar);
            if (i2 < s3) {
                return i2;
            }
        }
        if (cVar2 != null && (s2 = ((W1.a) cVar2).s()) > 0) {
            int b3 = b(cVar2);
            if (b3 >= 0) {
                i2 += b3;
                if (b3 < s2) {
                }
            } else if (i2 > 0) {
                return i2;
            } else {
                return b3;
            }
        }
        return i2;
    }

    public final boolean d() {
        Socket socket;
        if (this.f6255c == null || (socket = this.f6257f) == null || socket.isClosed() || socket.isInputShutdown() || socket.isOutputShutdown()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r3 = this;
            Z1.b r0 = r3.f6261p     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            Z1.b.g(r0)     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            Z1.b r0 = r3.f6261p     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            java.util.HashSet r0 = r0.f6268H     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            monitor-enter(r0)     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            Z1.b r1 = r3.f6261p     // Catch:{ all -> 0x006b }
            java.util.HashSet r1 = r1.f6268H     // Catch:{ all -> 0x006b }
            r1.add(r3)     // Catch:{ all -> 0x006b }
            monitor-exit(r0)     // Catch:{ all -> 0x006b }
        L_0x0012:
            Z1.b r0 = r3.f6261p     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            boolean r0 = r0.isStarted()     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            if (r0 == 0) goto L_0x0052
            boolean r0 = r3.d()     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            r0 = r0 ^ 1
            if (r0 != 0) goto L_0x0052
            Y1.j r0 = r3.f6258i     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            boolean r0 = r0.f()     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            if (r0 == 0) goto L_0x004c
            Z1.b r0 = r3.f6261p     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            Y1.D r1 = r0.f6273j     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            b2.d r1 = r1.f6089d     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            b2.c r1 = (b2.c) r1     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            int r1 = r1.f6305o     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            if (r1 <= 0) goto L_0x004c
            int r0 = r0.f6280u     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            if (r0 < 0) goto L_0x004c
            int r1 = r3.f6259j     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            if (r1 == r0) goto L_0x004c
            r3.f6259j = r0     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            java.net.Socket r1 = r3.f6260o     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            r1.setSoTimeout(r0)     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            goto L_0x004c
        L_0x0046:
            r0 = move-exception
            goto L_0x006e
        L_0x0048:
            r0 = move-exception
            goto L_0x0095
        L_0x004a:
            r0 = move-exception
            goto L_0x00ba
        L_0x004c:
            Y1.j r0 = r3.f6258i     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            r0.d()     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
            goto L_0x0012
        L_0x0052:
            Z1.b r0 = r3.f6261p
            Y1.j r1 = r3.f6258i
            Z1.b.h(r0, r1)
            Z1.b r0 = r3.f6261p
            java.util.HashSet r0 = r0.f6268H
            monitor-enter(r0)
            Z1.b r1 = r3.f6261p     // Catch:{ all -> 0x0068 }
            java.util.HashSet r1 = r1.f6268H     // Catch:{ all -> 0x0068 }
            r1.remove(r3)     // Catch:{ all -> 0x0068 }
            monitor-exit(r0)     // Catch:{ all -> 0x0068 }
            goto L_0x00db
        L_0x0068:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0068 }
            throw r1
        L_0x006b:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x006b }
            throw r1     // Catch:{ e -> 0x004a, k -> 0x0048, all -> 0x0046 }
        L_0x006e:
            java.lang.String r1 = "handle failed"
            a2.b.h(r1, r0)     // Catch:{ all -> 0x0077 }
            r3.a()     // Catch:{ IOException -> 0x0079 }
            goto L_0x007d
        L_0x0077:
            r0 = move-exception
            goto L_0x00df
        L_0x0079:
            r0 = move-exception
            a2.b.d(r0)     // Catch:{ all -> 0x0077 }
        L_0x007d:
            Z1.b r0 = r3.f6261p
            Y1.j r1 = r3.f6258i
            Z1.b.h(r0, r1)
            Z1.b r0 = r3.f6261p
            java.util.HashSet r0 = r0.f6268H
            monitor-enter(r0)
            Z1.b r1 = r3.f6261p     // Catch:{ all -> 0x0092 }
            java.util.HashSet r1 = r1.f6268H     // Catch:{ all -> 0x0092 }
            r1.remove(r3)     // Catch:{ all -> 0x0092 }
            monitor-exit(r0)     // Catch:{ all -> 0x0092 }
            goto L_0x00db
        L_0x0092:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0092 }
            throw r1
        L_0x0095:
            java.lang.String r1 = "BAD"
            a2.b.a(r0, r1)     // Catch:{ all -> 0x0077 }
            r3.a()     // Catch:{ IOException -> 0x009e }
            goto L_0x00a2
        L_0x009e:
            r0 = move-exception
            a2.b.d(r0)     // Catch:{ all -> 0x0077 }
        L_0x00a2:
            Z1.b r0 = r3.f6261p
            Y1.j r1 = r3.f6258i
            Z1.b.h(r0, r1)
            Z1.b r0 = r3.f6261p
            java.util.HashSet r0 = r0.f6268H
            monitor-enter(r0)
            Z1.b r1 = r3.f6261p     // Catch:{ all -> 0x00b7 }
            java.util.HashSet r1 = r1.f6268H     // Catch:{ all -> 0x00b7 }
            r1.remove(r3)     // Catch:{ all -> 0x00b7 }
            monitor-exit(r0)     // Catch:{ all -> 0x00b7 }
            goto L_0x00db
        L_0x00b7:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00b7 }
            throw r1
        L_0x00ba:
            java.lang.String r1 = "EOF"
            a2.b.a(r0, r1)     // Catch:{ all -> 0x0077 }
            r3.a()     // Catch:{ IOException -> 0x00c3 }
            goto L_0x00c7
        L_0x00c3:
            r0 = move-exception
            a2.b.d(r0)     // Catch:{ all -> 0x0077 }
        L_0x00c7:
            Z1.b r0 = r3.f6261p
            Y1.j r1 = r3.f6258i
            Z1.b.h(r0, r1)
            Z1.b r0 = r3.f6261p
            java.util.HashSet r0 = r0.f6268H
            monitor-enter(r0)
            Z1.b r1 = r3.f6261p     // Catch:{ all -> 0x00dc }
            java.util.HashSet r1 = r1.f6268H     // Catch:{ all -> 0x00dc }
            r1.remove(r3)     // Catch:{ all -> 0x00dc }
            monitor-exit(r0)     // Catch:{ all -> 0x00dc }
        L_0x00db:
            return
        L_0x00dc:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00dc }
            throw r1
        L_0x00df:
            Z1.b r1 = r3.f6261p
            Y1.j r2 = r3.f6258i
            Z1.b.h(r1, r2)
            Z1.b r1 = r3.f6261p
            java.util.HashSet r1 = r1.f6268H
            monitor-enter(r1)
            Z1.b r2 = r3.f6261p     // Catch:{ all -> 0x00f4 }
            java.util.HashSet r2 = r2.f6268H     // Catch:{ all -> 0x00f4 }
            r2.remove(r3)     // Catch:{ all -> 0x00f4 }
            monitor-exit(r1)     // Catch:{ all -> 0x00f4 }
            throw r0
        L_0x00f4:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00f4 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.a.run():void");
    }
}
