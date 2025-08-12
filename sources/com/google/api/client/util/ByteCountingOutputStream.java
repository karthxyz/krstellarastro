package com.google.api.client.util;

import java.io.OutputStream;

final class ByteCountingOutputStream extends OutputStream {
    long count;

    public void write(int i2) {
        this.count++;
    }

    public void write(byte[] bArr, int i2, int i3) {
        this.count += (long) i3;
    }
}
