package com.fasterxml.jackson.core.io;

import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

public final class UTF8Writer extends Writer {
    static final int SURR1_FIRST = 55296;
    static final int SURR1_LAST = 56319;
    static final int SURR2_FIRST = 56320;
    static final int SURR2_LAST = 57343;
    private final IOContext _context;
    private OutputStream _out;
    private byte[] _outBuffer;
    private final int _outBufferEnd;
    private int _outPtr = 0;
    private int _surrogate;

    public UTF8Writer(IOContext iOContext, OutputStream outputStream) {
        this._context = iOContext;
        this._out = outputStream;
        byte[] allocWriteEncodingBuffer = iOContext.allocWriteEncodingBuffer();
        this._outBuffer = allocWriteEncodingBuffer;
        this._outBufferEnd = allocWriteEncodingBuffer.length - 4;
    }

    public static void illegalSurrogate(int i2) {
        throw new IOException(illegalSurrogateDesc(i2));
    }

    public static String illegalSurrogateDesc(int i2) {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        if (i2 > 1114111) {
            sb = new StringBuilder("Illegal character point (0x");
            sb.append(Integer.toHexString(i2));
            str = ") to output; max is 0x10FFFF as per RFC 4627";
        } else if (i2 >= 55296) {
            sb2 = i2 <= 56319 ? new StringBuilder("Unmatched first part of surrogate pair (0x") : new StringBuilder("Unmatched second part of surrogate pair (0x");
            sb2.append(Integer.toHexString(i2));
            sb2.append(")");
            return sb2.toString();
        } else {
            sb = new StringBuilder("Illegal character point (0x");
            sb.append(Integer.toHexString(i2));
            str = ") to output";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public Writer append(char c3) {
        write((int) c3);
        return this;
    }

    public void close() {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i2 = this._outPtr;
            if (i2 > 0) {
                outputStream.write(this._outBuffer, 0, i2);
                this._outPtr = 0;
            }
            OutputStream outputStream2 = this._out;
            this._out = null;
            byte[] bArr = this._outBuffer;
            if (bArr != null) {
                this._outBuffer = null;
                this._context.releaseWriteEncodingBuffer(bArr);
            }
            outputStream2.close();
            int i3 = this._surrogate;
            this._surrogate = 0;
            if (i3 > 0) {
                illegalSurrogate(i3);
            }
        }
    }

    public int convertSurrogate(int i2) {
        int i3 = this._surrogate;
        this._surrogate = 0;
        if (i2 < 56320 || i2 > 57343) {
            throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i3) + ", second 0x" + Integer.toHexString(i2) + "; illegal combination");
        }
        return (i2 - 56320) + ((i3 - 55296) << 10) + ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH;
    }

    public void flush() {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i2 = this._outPtr;
            if (i2 > 0) {
                outputStream.write(this._outBuffer, 0, i2);
                this._outPtr = 0;
            }
            this._out.flush();
        }
    }

    public void write(int i2) {
        int i3;
        if (this._surrogate > 0) {
            i2 = convertSurrogate(i2);
        } else if (i2 >= 55296 && i2 <= 57343) {
            if (i2 > 56319) {
                illegalSurrogate(i2);
            }
            this._surrogate = i2;
            return;
        }
        int i4 = this._outPtr;
        if (i4 >= this._outBufferEnd) {
            this._out.write(this._outBuffer, 0, i4);
            this._outPtr = 0;
        }
        if (i2 < 128) {
            byte[] bArr = this._outBuffer;
            int i5 = this._outPtr;
            this._outPtr = i5 + 1;
            bArr[i5] = (byte) i2;
            return;
        }
        int i6 = this._outPtr;
        if (i2 < 2048) {
            byte[] bArr2 = this._outBuffer;
            int i7 = i6 + 1;
            bArr2[i6] = (byte) ((i2 >> 6) | 192);
            i3 = i6 + 2;
            bArr2[i7] = (byte) ((i2 & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
        } else if (i2 <= 65535) {
            byte[] bArr3 = this._outBuffer;
            bArr3[i6] = (byte) ((i2 >> 12) | 224);
            int i8 = i6 + 2;
            bArr3[i6 + 1] = (byte) (((i2 >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
            i3 = i6 + 3;
            bArr3[i8] = (byte) ((i2 & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            if (i2 > 1114111) {
                illegalSurrogate(i2);
            }
            byte[] bArr4 = this._outBuffer;
            bArr4[i6] = (byte) ((i2 >> 18) | 240);
            bArr4[i6 + 1] = (byte) (((i2 >> 12) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
            int i9 = i6 + 3;
            bArr4[i6 + 2] = (byte) (((i2 >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
            i3 = i6 + 4;
            bArr4[i9] = (byte) ((i2 & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        this._outPtr = i3;
    }

    public void write(String str) {
        write(str, 0, str.length());
    }

    public void write(String str, int i2, int i3) {
        if (i3 >= 2) {
            if (this._surrogate > 0) {
                i3--;
                write(convertSurrogate(str.charAt(i2)));
                i2++;
            }
            int i4 = this._outPtr;
            byte[] bArr = this._outBuffer;
            int i5 = this._outBufferEnd;
            int i6 = i3 + r10;
            while (r10 < i6) {
                if (i4 >= i5) {
                    this._out.write(bArr, 0, i4);
                    i4 = 0;
                }
                int i7 = r10 + 1;
                char charAt = str.charAt(r10);
                if (charAt < 128) {
                    int i8 = i4 + 1;
                    bArr[i4] = (byte) charAt;
                    int i9 = i6 - i7;
                    int i10 = i5 - i8;
                    if (i9 > i10) {
                        i9 = i10;
                    }
                    int i11 = i9 + i7;
                    while (true) {
                        r10 = i7;
                        i4 = i8;
                        if (r10 >= i11) {
                            continue;
                            break;
                        }
                        i7 = r10 + 1;
                        charAt = str.charAt(r10);
                        if (charAt >= 128) {
                            break;
                        }
                        i8 = i4 + 1;
                        bArr[i4] = (byte) charAt;
                    }
                }
                if (charAt < 2048) {
                    int i12 = i4 + 1;
                    bArr[i4] = (byte) ((charAt >> 6) | 192);
                    i4 += 2;
                    bArr[i12] = (byte) ((charAt & '?') | 128);
                } else if (charAt < 55296 || charAt > 57343) {
                    bArr[i4] = (byte) ((charAt >> 12) | 224);
                    int i13 = i4 + 2;
                    bArr[i4 + 1] = (byte) (((charAt >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    i4 += 3;
                    bArr[i13] = (byte) ((charAt & '?') | 128);
                } else {
                    if (charAt > 56319) {
                        this._outPtr = i4;
                        illegalSurrogate(charAt);
                    }
                    this._surrogate = charAt;
                    if (i7 >= i6) {
                        break;
                    }
                    r10 = i7 + 1;
                    int convertSurrogate = convertSurrogate(str.charAt(i7));
                    if (convertSurrogate > 1114111) {
                        this._outPtr = i4;
                        illegalSurrogate(convertSurrogate);
                    }
                    bArr[i4] = (byte) ((convertSurrogate >> 18) | 240);
                    bArr[i4 + 1] = (byte) (((convertSurrogate >> 12) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    int i14 = i4 + 3;
                    bArr[i4 + 2] = (byte) (((convertSurrogate >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    i4 += 4;
                    bArr[i14] = (byte) ((convertSurrogate & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                }
                r10 = i7;
            }
            this._outPtr = i4;
        } else if (i3 == 1) {
            write((int) str.charAt(i2));
        }
    }

    public void write(char[] cArr) {
        write(cArr, 0, cArr.length);
    }

    public void write(char[] cArr, int i2, int i3) {
        if (i3 >= 2) {
            if (this._surrogate > 0) {
                i3--;
                write(convertSurrogate(cArr[i2]));
                i2++;
            }
            int i4 = this._outPtr;
            byte[] bArr = this._outBuffer;
            int i5 = this._outBufferEnd;
            int i6 = i3 + r10;
            while (r10 < i6) {
                if (i4 >= i5) {
                    this._out.write(bArr, 0, i4);
                    i4 = 0;
                }
                int i7 = r10 + 1;
                char c3 = cArr[r10];
                if (c3 < 128) {
                    int i8 = i4 + 1;
                    bArr[i4] = (byte) c3;
                    int i9 = i6 - i7;
                    int i10 = i5 - i8;
                    if (i9 > i10) {
                        i9 = i10;
                    }
                    int i11 = i9 + i7;
                    while (true) {
                        r10 = i7;
                        i4 = i8;
                        if (r10 >= i11) {
                            continue;
                            break;
                        }
                        i7 = r10 + 1;
                        c3 = cArr[r10];
                        if (c3 >= 128) {
                            break;
                        }
                        i8 = i4 + 1;
                        bArr[i4] = (byte) c3;
                    }
                }
                if (c3 < 2048) {
                    int i12 = i4 + 1;
                    bArr[i4] = (byte) ((c3 >> 6) | 192);
                    i4 += 2;
                    bArr[i12] = (byte) ((c3 & '?') | 128);
                } else if (c3 < 55296 || c3 > 57343) {
                    bArr[i4] = (byte) ((c3 >> 12) | 224);
                    int i13 = i4 + 2;
                    bArr[i4 + 1] = (byte) (((c3 >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    i4 += 3;
                    bArr[i13] = (byte) ((c3 & '?') | 128);
                } else {
                    if (c3 > 56319) {
                        this._outPtr = i4;
                        illegalSurrogate(c3);
                    }
                    this._surrogate = c3;
                    if (i7 >= i6) {
                        break;
                    }
                    r10 = i7 + 1;
                    int convertSurrogate = convertSurrogate(cArr[i7]);
                    if (convertSurrogate > 1114111) {
                        this._outPtr = i4;
                        illegalSurrogate(convertSurrogate);
                    }
                    bArr[i4] = (byte) ((convertSurrogate >> 18) | 240);
                    bArr[i4 + 1] = (byte) (((convertSurrogate >> 12) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    int i14 = i4 + 3;
                    bArr[i4 + 2] = (byte) (((convertSurrogate >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    i4 += 4;
                    bArr[i14] = (byte) ((convertSurrogate & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                }
                r10 = i7;
            }
            this._outPtr = i4;
        } else if (i3 == 1) {
            write((int) cArr[i2]);
        }
    }
}
