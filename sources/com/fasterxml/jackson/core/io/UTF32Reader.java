package com.fasterxml.jackson.core.io;

import com.google.common.math.a;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public class UTF32Reader extends Reader {
    protected static final int LAST_VALID_UNICODE_CHAR = 1114111;
    protected static final char NC = 0;
    protected final boolean _bigEndian;
    protected byte[] _buffer;
    protected int _byteCount;
    protected int _charCount;
    protected final IOContext _context;
    protected InputStream _in;
    protected int _length;
    protected final boolean _managedBuffers;
    protected int _ptr;
    protected char _surrogate = 0;
    protected char[] _tmpBuf;

    public UTF32Reader(IOContext iOContext, InputStream inputStream, byte[] bArr, int i2, int i3, boolean z2) {
        boolean z3 = false;
        this._context = iOContext;
        this._in = inputStream;
        this._buffer = bArr;
        this._ptr = i2;
        this._length = i3;
        this._bigEndian = z2;
        this._managedBuffers = inputStream != null ? true : z3;
    }

    private void freeBuffers() {
        byte[] bArr = this._buffer;
        if (bArr != null) {
            this._buffer = null;
            this._context.releaseReadIOBuffer(bArr);
        }
    }

    private boolean loadMore(int i2) {
        int i3;
        this._byteCount = (this._length - i2) + this._byteCount;
        if (i2 > 0) {
            int i4 = this._ptr;
            if (i4 > 0) {
                byte[] bArr = this._buffer;
                System.arraycopy(bArr, i4, bArr, 0, i2);
                this._ptr = 0;
            }
        } else {
            this._ptr = 0;
            InputStream inputStream = this._in;
            i2 = inputStream == null ? -1 : inputStream.read(this._buffer);
            if (i2 < 1) {
                this._length = 0;
                if (i2 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    return false;
                }
                reportStrangeStream();
            }
        }
        this._length = i2;
        while (true) {
            int i5 = this._length;
            if (i5 >= 4) {
                return true;
            }
            InputStream inputStream2 = this._in;
            if (inputStream2 == null) {
                i3 = -1;
            } else {
                byte[] bArr2 = this._buffer;
                i3 = inputStream2.read(bArr2, i5, bArr2.length - i5);
            }
            if (i3 < 1) {
                if (i3 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    reportUnexpectedEOF(this._length, 4);
                }
                reportStrangeStream();
            }
            this._length += i3;
        }
    }

    private void reportBounds(char[] cArr, int i2, int i3) {
        StringBuilder sb = new StringBuilder("read(buf,");
        sb.append(i2);
        sb.append(",");
        sb.append(i3);
        sb.append("), cbuf[");
        throw new ArrayIndexOutOfBoundsException(a.i(sb, cArr.length, "]"));
    }

    private void reportInvalid(int i2, int i3, String str) {
        StringBuilder sb = new StringBuilder("Invalid UTF-32 character 0x");
        sb.append(Integer.toHexString(i2));
        sb.append(str);
        sb.append(" at char #");
        sb.append(this._charCount + i3);
        sb.append(", byte #");
        sb.append((this._byteCount + this._ptr) - 1);
        sb.append(")");
        throw new CharConversionException(sb.toString());
    }

    private void reportStrangeStream() {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    private void reportUnexpectedEOF(int i2, int i3) {
        int i4 = this._charCount;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i2 + ", needed " + i3 + ", at char #" + i4 + ", byte #" + (this._byteCount + i2) + ")");
    }

    public void close() {
        InputStream inputStream = this._in;
        if (inputStream != null) {
            this._in = null;
            freeBuffers();
            inputStream.close();
        }
    }

    public int read() {
        if (this._tmpBuf == null) {
            this._tmpBuf = new char[1];
        }
        if (read(this._tmpBuf, 0, 1) < 1) {
            return -1;
        }
        return this._tmpBuf[0];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00bf, code lost:
        r4 = r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int read(char[] r12, int r13, int r14) {
        /*
            r11 = this;
            r0 = 0
            r1 = 4
            r2 = 1
            byte[] r3 = r11._buffer
            r4 = -1
            if (r3 != 0) goto L_0x0009
            return r4
        L_0x0009:
            if (r14 >= r2) goto L_0x000c
            return r14
        L_0x000c:
            if (r13 < 0) goto L_0x0013
            int r3 = r13 + r14
            int r5 = r12.length
            if (r3 <= r5) goto L_0x0016
        L_0x0013:
            r11.reportBounds(r12, r13, r14)
        L_0x0016:
            int r14 = r14 + r13
            char r3 = r11._surrogate
            if (r3 == 0) goto L_0x0022
            int r4 = r13 + 1
            r12[r13] = r3
            r11._surrogate = r0
            goto L_0x003b
        L_0x0022:
            int r3 = r11._length
            int r5 = r11._ptr
            int r3 = r3 - r5
            if (r3 >= r1) goto L_0x003a
            boolean r5 = r11.loadMore(r3)
            if (r5 != 0) goto L_0x003a
            if (r3 != 0) goto L_0x0032
            return r4
        L_0x0032:
            int r3 = r11._length
            int r4 = r11._ptr
            int r3 = r3 - r4
            r11.reportUnexpectedEOF(r3, r1)
        L_0x003a:
            r4 = r13
        L_0x003b:
            int r3 = r11._length
            int r3 = r3 - r1
        L_0x003e:
            if (r4 >= r14) goto L_0x00d0
            int r5 = r11._ptr
            boolean r6 = r11._bigEndian
            if (r6 == 0) goto L_0x0063
            byte[] r6 = r11._buffer
            byte r7 = r6[r5]
            int r7 = r7 << 8
            int r8 = r5 + 1
            byte r8 = r6[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r7 = r7 | r8
            int r8 = r5 + 2
            byte r8 = r6[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 8
            int r9 = r5 + 3
            byte r6 = r6[r9]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r6 | r8
            goto L_0x0082
        L_0x0063:
            byte[] r6 = r11._buffer
            byte r7 = r6[r5]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r8 = r5 + 1
            byte r8 = r6[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 8
            r7 = r7 | r8
            int r8 = r5 + 2
            byte r8 = r6[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r9 = r5 + 3
            byte r6 = r6[r9]
            int r6 = r6 << 8
            r6 = r6 | r8
            r10 = r7
            r7 = r6
            r6 = r10
        L_0x0082:
            int r5 = r5 + r1
            r11._ptr = r5
            if (r7 == 0) goto L_0x00c3
            r5 = 65535(0xffff, float:9.1834E-41)
            r5 = r5 & r7
            int r7 = r5 + -1
            r8 = 16
            int r7 = r7 << r8
            r6 = r6 | r7
            if (r5 <= r8) goto L_0x00a9
            int r5 = r4 - r13
            r7 = 1114111(0x10ffff, float:1.561202E-39)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r0] = r7
            java.lang.String r7 = " (above 0x%08x)"
            java.lang.String r7 = java.lang.String.format(r7, r8)
            r11.reportInvalid(r6, r5, r7)
        L_0x00a9:
            int r5 = r4 + 1
            int r7 = r6 >> 10
            r8 = 55296(0xd800, float:7.7486E-41)
            int r7 = r7 + r8
            char r7 = (char) r7
            r12[r4] = r7
            r4 = r6 & 1023(0x3ff, float:1.434E-42)
            r7 = 56320(0xdc00, float:7.8921E-41)
            r4 = r4 | r7
            if (r5 < r14) goto L_0x00c1
            char r12 = (char) r6
            r11._surrogate = r12
        L_0x00bf:
            r4 = r5
            goto L_0x00d0
        L_0x00c1:
            r6 = r4
            r4 = r5
        L_0x00c3:
            int r5 = r4 + 1
            char r6 = (char) r6
            r12[r4] = r6
            int r4 = r11._ptr
            if (r4 <= r3) goto L_0x00cd
            goto L_0x00bf
        L_0x00cd:
            r4 = r5
            goto L_0x003e
        L_0x00d0:
            int r4 = r4 - r13
            int r12 = r11._charCount
            int r12 = r12 + r4
            r11._charCount = r12
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.UTF32Reader.read(char[], int, int):int");
    }
}
