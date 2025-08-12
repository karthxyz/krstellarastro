package com.google.api.client.util;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingInputStream extends FilterInputStream {
    private final LoggingByteArrayOutputStream logStream;

    public LoggingInputStream(InputStream inputStream, Logger logger, Level level, int i2) {
        super(inputStream);
        this.logStream = new LoggingByteArrayOutputStream(logger, level, i2);
    }

    public void close() {
        this.logStream.close();
        super.close();
    }

    public final LoggingByteArrayOutputStream getLogStream() {
        return this.logStream;
    }

    public int read() {
        int read = super.read();
        this.logStream.write(read);
        return read;
    }

    public int read(byte[] bArr, int i2, int i3) {
        int read = super.read(bArr, i2, i3);
        if (read > 0) {
            this.logStream.write(bArr, i2, read);
        }
        return read;
    }
}
