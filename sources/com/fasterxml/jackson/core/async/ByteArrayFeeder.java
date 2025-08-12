package com.fasterxml.jackson.core.async;

public interface ByteArrayFeeder extends NonBlockingInputFeeder {
    void feedInput(byte[] bArr, int i2, int i3);
}
