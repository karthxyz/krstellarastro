package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.base.Ascii;
import com.google.common.math.a;
import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.util.Arrays;

public final class Base64Variant implements Serializable {
    public static final int BASE64_VALUE_INVALID = -1;
    public static final int BASE64_VALUE_PADDING = -2;
    private static final int INT_SPACE = 32;
    static final char PADDING_CHAR_NONE = '\u0000';
    private static final long serialVersionUID = 1;
    private final transient int[] _asciiToBase64;
    private final transient byte[] _base64ToAsciiB;
    private final transient char[] _base64ToAsciiC;
    private final transient int _maxLineLength;
    final String _name;
    private final transient char _paddingChar;
    private final transient boolean _usesPadding;

    public Base64Variant(Base64Variant base64Variant, String str, int i2) {
        this(base64Variant, str, base64Variant._usesPadding, base64Variant._paddingChar, i2);
    }

    public void _reportBase64EOF() {
        throw new IllegalArgumentException(missingPaddingMessage());
    }

    public void _reportInvalidBase64(char c3, int i2, String str) {
        String str2;
        StringBuilder sb;
        if (c3 <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c3) + ") as character #" + (i2 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (usesPaddingChar(c3)) {
            str2 = "Unexpected padding character ('" + getPaddingChar() + "') as character #" + (i2 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else {
            if (!Character.isDefined(c3) || Character.isISOControl(c3)) {
                sb = new StringBuilder("Illegal character (code 0x");
            } else {
                sb = new StringBuilder("Illegal character '");
                sb.append(c3);
                sb.append("' (code 0x");
            }
            sb.append(Integer.toHexString(c3));
            sb.append(") in base64 content");
            str2 = sb.toString();
        }
        if (str != null) {
            str2 = a.h(str2, ": ", str);
        }
        throw new IllegalArgumentException(str2);
    }

    public void decode(String str, ByteArrayBuilder byteArrayBuilder) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt > ' ') {
                int decodeBase64Char = decodeBase64Char(charAt);
                if (decodeBase64Char < 0) {
                    _reportInvalidBase64(charAt, 0, (String) null);
                }
                if (i3 >= length) {
                    _reportBase64EOF();
                }
                int i4 = i2 + 2;
                char charAt2 = str.charAt(i3);
                int decodeBase64Char2 = decodeBase64Char(charAt2);
                if (decodeBase64Char2 < 0) {
                    _reportInvalidBase64(charAt2, 1, (String) null);
                }
                int i5 = (decodeBase64Char << 6) | decodeBase64Char2;
                if (i4 >= length) {
                    if (!usesPadding()) {
                        byteArrayBuilder.append(i5 >> 4);
                        return;
                    }
                    _reportBase64EOF();
                }
                int i6 = i2 + 3;
                char charAt3 = str.charAt(i4);
                int decodeBase64Char3 = decodeBase64Char(charAt3);
                if (decodeBase64Char3 < 0) {
                    if (decodeBase64Char3 != -2) {
                        _reportInvalidBase64(charAt3, 2, (String) null);
                    }
                    if (i6 >= length) {
                        _reportBase64EOF();
                    }
                    i2 += 4;
                    char charAt4 = str.charAt(i6);
                    if (!usesPaddingChar(charAt4)) {
                        _reportInvalidBase64(charAt4, 3, "expected padding character '" + getPaddingChar() + "'");
                    }
                    byteArrayBuilder.append(i5 >> 4);
                } else {
                    int i7 = (i5 << 6) | decodeBase64Char3;
                    if (i6 >= length) {
                        if (!usesPadding()) {
                            byteArrayBuilder.appendTwoBytes(i7 >> 2);
                            return;
                        }
                        _reportBase64EOF();
                    }
                    i2 += 4;
                    char charAt5 = str.charAt(i6);
                    int decodeBase64Char4 = decodeBase64Char(charAt5);
                    if (decodeBase64Char4 < 0) {
                        if (decodeBase64Char4 != -2) {
                            _reportInvalidBase64(charAt5, 3, (String) null);
                        }
                        byteArrayBuilder.appendTwoBytes(i7 >> 2);
                    } else {
                        byteArrayBuilder.appendThreeBytes((i7 << 6) | decodeBase64Char4);
                    }
                }
            } else {
                i2 = i3;
            }
        }
    }

    public int decodeBase64Byte(byte b3) {
        if (b3 < 0) {
            return -1;
        }
        return this._asciiToBase64[b3];
    }

    public int decodeBase64Char(char c3) {
        if (c3 <= 127) {
            return this._asciiToBase64[c3];
        }
        return -1;
    }

    public String encode(byte[] bArr) {
        return encode(bArr, false);
    }

    public byte encodeBase64BitsAsByte(int i2) {
        return this._base64ToAsciiB[i2];
    }

    public char encodeBase64BitsAsChar(int i2) {
        return this._base64ToAsciiC[i2];
    }

    public int encodeBase64Chunk(int i2, byte[] bArr, int i3) {
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i3] = bArr2[(i2 >> 18) & 63];
        bArr[i3 + 1] = bArr2[(i2 >> 12) & 63];
        int i4 = i3 + 3;
        bArr[i3 + 2] = bArr2[(i2 >> 6) & 63];
        int i5 = i3 + 4;
        bArr[i4] = bArr2[i2 & 63];
        return i5;
    }

    public int encodeBase64Partial(int i2, int i3, byte[] bArr, int i4) {
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i4] = bArr2[(i2 >> 18) & 63];
        int i5 = i4 + 2;
        bArr[i4 + 1] = bArr2[(i2 >> 12) & 63];
        if (this._usesPadding) {
            byte b3 = (byte) this._paddingChar;
            int i6 = i4 + 3;
            bArr[i5] = i3 == 2 ? bArr2[(i2 >> 6) & 63] : b3;
            int i7 = i4 + 4;
            bArr[i6] = b3;
            return i7;
        } else if (i3 != 2) {
            return i5;
        } else {
            bArr[i5] = bArr2[(i2 >> 6) & 63];
            return i4 + 3;
        }
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int getMaxLineLength() {
        return this._maxLineLength;
    }

    public String getName() {
        return this._name;
    }

    public byte getPaddingByte() {
        return (byte) this._paddingChar;
    }

    public char getPaddingChar() {
        return this._paddingChar;
    }

    public int hashCode() {
        return this._name.hashCode();
    }

    public String missingPaddingMessage() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end", new Object[]{getName(), Character.valueOf(getPaddingChar())});
    }

    public Object readResolve() {
        return Base64Variants.valueOf(this._name);
    }

    public String toString() {
        return this._name;
    }

    public boolean usesPadding() {
        return this._usesPadding;
    }

    public boolean usesPaddingChar(char c3) {
        return c3 == this._paddingChar;
    }

    public Base64Variant(Base64Variant base64Variant, String str, boolean z2, char c3, int i2) {
        int[] iArr = new int[UserVerificationMethods.USER_VERIFY_PATTERN];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        byte[] bArr = new byte[64];
        this._base64ToAsciiB = bArr;
        this._name = str;
        byte[] bArr2 = base64Variant._base64ToAsciiB;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = base64Variant._base64ToAsciiC;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = base64Variant._asciiToBase64;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this._usesPadding = z2;
        this._paddingChar = c3;
        this._maxLineLength = i2;
    }

    public byte[] decode(String str) {
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder();
        decode(str, byteArrayBuilder);
        return byteArrayBuilder.toByteArray();
    }

    public int decodeBase64Char(int i2) {
        if (i2 <= 127) {
            return this._asciiToBase64[i2];
        }
        return -1;
    }

    public String encode(byte[] bArr, boolean z2) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z2) {
            sb.append('\"');
        }
        int maxLineLength = getMaxLineLength() >> 2;
        int i2 = length - 3;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = i3 + 2;
            byte b3 = bArr[i3 + 1] & UnsignedBytes.MAX_VALUE;
            i3 += 3;
            encodeBase64Chunk(sb, ((b3 | (bArr[i3] << 8)) << 8) | (bArr[i4] & UnsignedBytes.MAX_VALUE));
            maxLineLength--;
            if (maxLineLength <= 0) {
                sb.append('\\');
                sb.append('n');
                maxLineLength = getMaxLineLength() >> 2;
            }
        }
        int i5 = length - i3;
        if (i5 > 0) {
            int i6 = i3 + 1;
            int i7 = bArr[i3] << Ascii.DLE;
            if (i5 == 2) {
                i7 |= (bArr[i6] & UnsignedBytes.MAX_VALUE) << 8;
            }
            encodeBase64Partial(sb, i7, i5);
        }
        if (z2) {
            sb.append('\"');
        }
        return sb.toString();
    }

    public int encodeBase64Chunk(int i2, char[] cArr, int i3) {
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i3] = cArr2[(i2 >> 18) & 63];
        cArr[i3 + 1] = cArr2[(i2 >> 12) & 63];
        int i4 = i3 + 3;
        cArr[i3 + 2] = cArr2[(i2 >> 6) & 63];
        int i5 = i3 + 4;
        cArr[i4] = cArr2[i2 & 63];
        return i5;
    }

    public int encodeBase64Partial(int i2, int i3, char[] cArr, int i4) {
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i4] = cArr2[(i2 >> 18) & 63];
        int i5 = i4 + 2;
        cArr[i4 + 1] = cArr2[(i2 >> 12) & 63];
        if (this._usesPadding) {
            int i6 = i4 + 3;
            cArr[i5] = i3 == 2 ? cArr2[(i2 >> 6) & 63] : this._paddingChar;
            int i7 = i4 + 4;
            cArr[i6] = this._paddingChar;
            return i7;
        } else if (i3 != 2) {
            return i5;
        } else {
            cArr[i5] = cArr2[(i2 >> 6) & 63];
            return i4 + 3;
        }
    }

    public boolean usesPaddingChar(int i2) {
        return i2 == this._paddingChar;
    }

    public Base64Variant(String str, String str2, boolean z2, char c3, int i2) {
        int[] iArr = new int[UserVerificationMethods.USER_VERIFY_PATTERN];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        this._base64ToAsciiB = new byte[64];
        this._name = str;
        this._usesPadding = z2;
        this._paddingChar = c3;
        this._maxLineLength = i2;
        int length = str2.length();
        if (length == 64) {
            str2.getChars(0, length, cArr, 0);
            Arrays.fill(iArr, -1);
            for (int i3 = 0; i3 < length; i3++) {
                char c4 = this._base64ToAsciiC[i3];
                this._base64ToAsciiB[i3] = (byte) c4;
                this._asciiToBase64[c4] = i3;
            }
            if (z2) {
                this._asciiToBase64[c3] = -2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException(A.a.p("Base64Alphabet length must be exactly 64 (was ", length, ")"));
    }

    public void encodeBase64Chunk(StringBuilder sb, int i2) {
        sb.append(this._base64ToAsciiC[(i2 >> 18) & 63]);
        sb.append(this._base64ToAsciiC[(i2 >> 12) & 63]);
        sb.append(this._base64ToAsciiC[(i2 >> 6) & 63]);
        sb.append(this._base64ToAsciiC[i2 & 63]);
    }

    public void encodeBase64Partial(StringBuilder sb, int i2, int i3) {
        char c3;
        sb.append(this._base64ToAsciiC[(i2 >> 18) & 63]);
        sb.append(this._base64ToAsciiC[(i2 >> 12) & 63]);
        if (this._usesPadding) {
            sb.append(i3 == 2 ? this._base64ToAsciiC[(i2 >> 6) & 63] : this._paddingChar);
            c3 = this._paddingChar;
        } else if (i3 == 2) {
            c3 = this._base64ToAsciiC[(i2 >> 6) & 63];
        } else {
            return;
        }
        sb.append(c3);
    }
}
