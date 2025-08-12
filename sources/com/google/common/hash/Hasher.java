package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

@CanIgnoreReturnValue
@Beta
public interface Hasher extends PrimitiveSink {
    HashCode hash();

    @Deprecated
    int hashCode();

    Hasher putBoolean(boolean z2);

    Hasher putByte(byte b3);

    Hasher putBytes(ByteBuffer byteBuffer);

    Hasher putBytes(byte[] bArr);

    Hasher putBytes(byte[] bArr, int i2, int i3);

    Hasher putChar(char c3);

    Hasher putDouble(double d2);

    Hasher putFloat(float f2);

    Hasher putInt(int i2);

    Hasher putLong(long j2);

    <T> Hasher putObject(T t2, Funnel<? super T> funnel);

    Hasher putShort(short s2);

    Hasher putString(CharSequence charSequence, Charset charset);

    Hasher putUnencodedChars(CharSequence charSequence);
}
