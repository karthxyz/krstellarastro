package I0;

import A.a;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.nio.BufferOverflowException;
import java.nio.CharBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

public final class d implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    public transient RandomAccessFile f1256c;

    /* renamed from: d  reason: collision with root package name */
    public final transient FileChannel f1257d;

    /* renamed from: f  reason: collision with root package name */
    public final transient MappedByteBuffer f1258f = null;
    public transient CharBuffer g = null;

    /* renamed from: i  reason: collision with root package name */
    public transient Socket f1259i;

    /* renamed from: j  reason: collision with root package name */
    public transient InputStream f1260j;

    /* renamed from: o  reason: collision with root package name */
    public transient BufferedOutputStream f1261o;

    /* renamed from: p  reason: collision with root package name */
    public String f1262p;

    /* renamed from: q  reason: collision with root package name */
    public long f1263q = 0;

    /* renamed from: r  reason: collision with root package name */
    public final String f1264r;

    /* renamed from: s  reason: collision with root package name */
    public final int f1265s;

    /* renamed from: t  reason: collision with root package name */
    public final int f1266t;

    /* renamed from: u  reason: collision with root package name */
    public long f1267u = -1;

    /* renamed from: v  reason: collision with root package name */
    public long f1268v = -1;

    /* renamed from: w  reason: collision with root package name */
    public final byte[] f1269w;

    /* renamed from: x  reason: collision with root package name */
    public final byte[] f1270x;

    /* renamed from: y  reason: collision with root package name */
    public long f1271y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f1272z;

    public d(RandomAccessFile randomAccessFile, Socket socket, InputStream inputStream, BufferedOutputStream bufferedOutputStream, String str, long j2, int i2) {
        this.f1256c = randomAccessFile;
        this.f1259i = socket;
        this.f1260j = inputStream;
        this.f1261o = bufferedOutputStream;
        this.f1262p = str;
        this.f1271y = j2;
        this.f1266t = i2;
        boolean startsWith = str.startsWith("http://");
        this.f1272z = startsWith;
        this.f1269w = new byte[i2];
        this.f1270x = new byte[i2];
        if (!startsWith || randomAccessFile != null) {
            FileChannel channel = randomAccessFile.getChannel();
            this.f1257d = channel;
            this.f1258f = channel.map(FileChannel.MapMode.READ_ONLY, 0, d());
            this.g = CharBuffer.allocate(HttpStatusCodes.STATUS_CODE_OK);
            return;
        }
        this.f1257d = null;
        try {
            URL url = new URL(str);
            this.f1264r = url.getHost();
            int port = url.getPort();
            this.f1265s = port;
            if (port < 0) {
                this.f1265s = 80;
            }
        } catch (MalformedURLException unused) {
            throw new IOException(a.s("Malformed URL '", str, "'"));
        }
    }

    public static int b(String str) {
        try {
            int indexOf = str.indexOf(" ");
            int i2 = indexOf + 1;
            int indexOf2 = str.indexOf(" ", i2);
            if (indexOf >= 0 && indexOf2 >= 0 && indexOf >= 8) {
                if (indexOf + 4 == indexOf2) {
                    return Integer.parseInt(str.substring(i2, indexOf2));
                }
            }
        } catch (NumberFormatException unused) {
        }
        return -1;
    }

    public final String a(InputStream inputStream) {
        StringBuffer stringBuffer = new StringBuffer(this.f1266t);
        int read = inputStream.read();
        if (read != -1) {
            while (true) {
                stringBuffer.append((char) read);
                if (inputStream.available() <= 0) {
                    return stringBuffer.toString();
                }
                read = inputStream.read();
            }
        } else {
            throw new IOException("No bytes available.");
        }
    }

    public final void c() {
        try {
            this.f1262p = "";
            RandomAccessFile randomAccessFile = this.f1256c;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.f1256c = null;
            Socket socket = this.f1259i;
            if (socket != null) {
                socket.close();
            }
            this.f1259i = null;
            this.f1260j = null;
            this.f1261o = null;
        } catch (IOException e2) {
            Socket socket2 = this.f1259i;
            if (socket2 != null) {
                socket2.close();
            }
            this.f1259i = null;
            this.f1260j = null;
            this.f1261o = null;
            throw e2;
        }
    }

    public final long d() {
        FileChannel fileChannel = this.f1257d;
        if (fileChannel != null) {
            return fileChannel.size();
        }
        RandomAccessFile randomAccessFile = this.f1256c;
        if (randomAccessFile != null && this.f1271y < 0) {
            this.f1271y = randomAccessFile.length();
        }
        if (this.f1256c != null || this.f1271y >= 0 || !this.f1272z) {
            return this.f1271y;
        }
        StringBuilder sb = new StringBuilder("HEAD ");
        sb.append(this.f1262p);
        sb.append(" HTTP/1.1\r\nUser-Agent: swisseph-java-2.01.00_01\r\nHost: ");
        sb.append(this.f1264r);
        sb.append(":");
        String i2 = com.google.common.math.a.i(sb, this.f1265s, "\r\n\r\n");
        int i3 = 0;
        while (true) {
            try {
                BufferedOutputStream bufferedOutputStream = this.f1261o;
                for (int i4 = 0; i4 < i2.length(); i4++) {
                    bufferedOutputStream.write((byte) i2.charAt(i4));
                }
                bufferedOutputStream.flush();
                String a3 = a(this.f1260j);
                int b3 = b(a3);
                if (b3 < 0) {
                    i3++;
                    if (i3 < 100) {
                        i();
                    } else {
                        throw new IOException("Failed to read a valid / complete header.");
                    }
                } else {
                    int indexOf = a3.indexOf("Content-Length:");
                    if (b3 != 200 || a3.indexOf("Content-Length:") < 0) {
                        throw new IOException("Can't determine length of (HTTP-)file '" + this.f1262p + "'. HTTP error code: " + b3);
                    }
                    String substring = a3.substring(indexOf + 15);
                    return Long.parseLong(substring.substring(0, substring.indexOf("\n")).trim());
                }
            } catch (IOException e2) {
                i3++;
                if (i3 >= 100) {
                    throw new IOException("(java.net.SocketException) " + e2.getMessage());
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x015f, code lost:
        if ((r1.f1263q + ((long) r14)) != r7) goto L_0x0149;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0023, code lost:
        if (r9 <= r1.f1268v) goto L_0x01b1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte e() {
        /*
            r19 = this;
            r1 = r19
            java.nio.channels.FileChannel r0 = r1.f1257d
            if (r0 == 0) goto L_0x000d
            java.nio.MappedByteBuffer r0 = r1.f1258f
            byte r0 = r0.get()
            return r0
        L_0x000d:
            long r2 = r1.f1267u
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            byte[] r6 = r1.f1269w
            r7 = 1
            if (r0 < 0) goto L_0x0025
            long r9 = r1.f1263q
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x0025
            long r2 = r1.f1268v
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x01b1
        L_0x0025:
            java.io.RandomAccessFile r0 = r1.f1256c
            java.lang.String r3 = " byte(s)."
            java.lang.String r9 = " exceeds file length by "
            java.lang.String r10 = "Filepointer position "
            if (r0 == 0) goto L_0x0079
            long r4 = r1.f1263q
            r0.seek(r4)
            java.io.RandomAccessFile r0 = r1.f1256c
            byte[] r4 = r1.f1270x
            int r0 = r0.read(r4)
            r5 = -1
            if (r0 == r5) goto L_0x0054
            r2 = 0
        L_0x0040:
            if (r2 >= r0) goto L_0x0049
            byte r3 = r4[r2]
            r6[r2] = r3
            int r2 = r2 + 1
            goto L_0x0040
        L_0x0049:
            long r2 = r1.f1263q
            r1.f1267u = r2
            long r4 = (long) r0
            long r2 = r2 + r4
            long r2 = r2 - r7
            r1.f1268v = r2
            goto L_0x01b1
        L_0x0054:
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r10)
            long r4 = r1.f1263q
            r2.append(r4)
            r2.append(r9)
            long r4 = r1.f1263q
            long r9 = r19.d()
            long r4 = r4 - r9
            long r4 = r4 + r7
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0079:
            long r11 = r1.f1263q
            long r13 = r19.d()
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x0213
            boolean r0 = r1.f1272z
            if (r0 != 0) goto L_0x0089
            goto L_0x01b1
        L_0x0089:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r11 = "GET "
            r0.<init>(r11)
            java.lang.String r11 = r1.f1262p
            r0.append(r11)
            java.lang.String r11 = " HTTP/1.1\r\nUser-Agent: swisseph-java-2.01.00_01\r\nHost: "
            r0.append(r11)
            java.lang.String r11 = r1.f1264r
            r0.append(r11)
            java.lang.String r11 = ":"
            r0.append(r11)
            int r11 = r1.f1265s
            r0.append(r11)
            java.lang.String r11 = "\r\nRange: bytes="
            r0.append(r11)
            long r11 = r1.f1263q
            r0.append(r11)
            java.lang.String r11 = "-"
            r0.append(r11)
            long r11 = r19.d()
            long r11 = r11 - r7
            long r13 = r1.f1263q
            int r15 = r1.f1266t
            r16 = r3
            long r2 = (long) r15
            long r13 = r13 + r2
            long r13 = r13 - r7
            long r2 = java.lang.Math.min(r11, r13)
            r0.append(r2)
            java.lang.String r2 = "\r\n\r\n"
            r0.append(r2)
            java.lang.String r3 = r0.toString()
            r11 = 0
        L_0x00d7:
            r12 = 100
            java.io.BufferedOutputStream r0 = r1.f1261o     // Catch:{ IOException -> 0x01ee }
            r13 = 0
        L_0x00dc:
            int r14 = r3.length()     // Catch:{ IOException -> 0x01ee }
            if (r13 >= r14) goto L_0x00ed
            char r14 = r3.charAt(r13)     // Catch:{ IOException -> 0x01ee }
            byte r14 = (byte) r14     // Catch:{ IOException -> 0x01ee }
            r0.write(r14)     // Catch:{ IOException -> 0x01ee }
            int r13 = r13 + 1
            goto L_0x00dc
        L_0x00ed:
            r0.flush()     // Catch:{ IOException -> 0x01ee }
            java.io.InputStream r0 = r1.f1260j     // Catch:{ IOException -> 0x01ee }
            java.lang.String r0 = r1.a(r0)     // Catch:{ IOException -> 0x01ee }
            int r13 = b(r0)
            if (r13 >= 0) goto L_0x012b
            int r11 = r11 + 1
            if (r11 >= r12) goto L_0x0101
            goto L_0x00d7
        L_0x0101:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to read successfully from address\n'"
            r3.<init>(r4)
            java.lang.String r4 = r1.f1262p
            r3.append(r4)
            java.lang.String r4 = "'. The http reply from the server was "
            r3.append(r4)
            int r4 = r0.length()
            r3.append(r4)
            java.lang.String r4 = " bytes long and it's content is:\n\n"
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x012b:
            int r14 = r0.indexOf(r2)
            if (r14 < 0) goto L_0x0138
            int r14 = r14 + 4
            java.lang.String r0 = r0.substring(r14)
            goto L_0x013a
        L_0x0138:
            java.lang.String r0 = ""
        L_0x013a:
            int r14 = r0.length()
            r7 = 200(0xc8, float:2.8E-43)
            if (r13 == r7) goto L_0x014d
            r7 = 206(0xce, float:2.89E-43)
            if (r13 != r7) goto L_0x0147
            goto L_0x014d
        L_0x0147:
            r18 = r13
        L_0x0149:
            r4 = r16
            goto L_0x01c0
        L_0x014d:
            if (r14 > r15) goto L_0x0147
            if (r14 >= r15) goto L_0x0162
            long r7 = r1.f1271y
            int r17 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r17 < 0) goto L_0x0162
            long r4 = r1.f1263q
            r18 = r13
            long r12 = (long) r14
            long r4 = r4 + r12
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x0162
            goto L_0x0149
        L_0x0162:
            if (r14 != 0) goto L_0x0199
            int r11 = r11 + 1
            r4 = 100
            if (r11 >= r4) goto L_0x0170
        L_0x016a:
            r4 = 0
            r7 = 1
            goto L_0x00d7
        L_0x0170:
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r10)
            long r3 = r1.f1263q
            r2.append(r3)
            r2.append(r9)
            long r3 = r1.f1263q
            long r5 = r19.d()
            long r3 = r3 - r5
            r7 = 1
            long r3 = r3 + r7
            r2.append(r3)
            r4 = r16
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0199:
            r7 = 1
            long r2 = r1.f1263q
            r1.f1267u = r2
            long r4 = (long) r14
            long r2 = r2 + r4
            long r2 = r2 - r7
            r1.f1268v = r2
            r2 = 0
        L_0x01a5:
            if (r2 >= r14) goto L_0x01b1
            char r3 = r0.charAt(r2)
            byte r3 = (byte) r3
            r6[r2] = r3
            int r2 = r2 + 1
            goto L_0x01a5
        L_0x01b1:
            long r2 = r1.f1263q
            r4 = 1
            long r7 = r2 + r4
            r1.f1263q = r7
            long r4 = r1.f1267u
            long r2 = r2 - r4
            int r0 = (int) r2
            byte r0 = r6[r0]
            return r0
        L_0x01c0:
            int r11 = r11 + 1
            r5 = 100
            if (r11 >= r5) goto L_0x01c9
        L_0x01c6:
            r16 = r4
            goto L_0x016a
        L_0x01c9:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "HTTP read failed with HTTP response "
            r2.<init>(r3)
            r3 = r18
            r2.append(r3)
            java.lang.String r3 = ". Read "
            r2.append(r3)
            r2.append(r14)
            java.lang.String r3 = " bytes, requested "
            r2.append(r3)
            java.lang.String r3 = " bytes."
            java.lang.String r2 = com.google.common.math.a.i(r2, r15, r3)
            r0.<init>(r2)
            throw r0
        L_0x01ee:
            r0 = move-exception
            r4 = r16
            int r11 = r11 + 1
            r5 = 100
            if (r11 >= r5) goto L_0x01fb
            r19.i()
            goto L_0x01c6
        L_0x01fb:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "(java.net.SocketException) "
            r3.<init>(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x0213:
            r4 = r3
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r10)
            long r5 = r1.f1263q
            r2.append(r5)
            r2.append(r9)
            long r5 = r1.f1263q
            long r7 = r19.d()
            long r5 = r5 - r7
            r7 = 1
            long r5 = r5 + r7
            r2.append(r5)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.d.e():byte");
    }

    public final int f() {
        if (this.f1257d != null) {
            return this.f1258f.getInt();
        }
        return h() + (e() << Ascii.CAN) + (h() << 16) + (h() << 8);
    }

    public final String g() {
        char h2;
        if (this.f1257d != null) {
            this.g.clear();
            while (true) {
                try {
                    char h3 = (char) h();
                    if (h3 != 10) {
                        this.g.put(h3);
                    } else {
                        this.g.put(h3);
                        this.g.flip();
                        return this.g.toString();
                    }
                } catch (BufferOverflowException unused) {
                    PrintStream printStream = System.err;
                    printStream.println("Re-allocating CharBuffer to size of " + (this.g.capacity() * 2) + " characters.");
                    this.g.flip();
                    String charBuffer = this.g.toString();
                    CharBuffer allocate = CharBuffer.allocate(this.g.capacity() * 2);
                    this.g = allocate;
                    allocate.clear();
                    this.g.put(charBuffer);
                }
            }
        } else {
            StringBuffer stringBuffer = new StringBuffer(HttpStatusCodes.STATUS_CODE_OK);
            while (true) {
                try {
                    h2 = (char) h();
                    if (h2 == 10) {
                        break;
                    }
                    stringBuffer.append(h2);
                } catch (EOFException e2) {
                    if (stringBuffer.length() == 0) {
                        throw e2;
                    }
                }
            }
            stringBuffer.append(h2);
            return stringBuffer.toString();
        }
    }

    public final int h() {
        return e() & UnsignedBytes.MAX_VALUE;
    }

    public final void i() {
        System.err.println("reconnecting...");
        this.f1259i.close();
        Socket socket = new Socket(this.f1264r, this.f1265s);
        this.f1259i = socket;
        socket.setSoTimeout(5000);
        this.f1260j = this.f1259i.getInputStream();
        this.f1261o = new BufferedOutputStream(this.f1259i.getOutputStream());
    }
}
