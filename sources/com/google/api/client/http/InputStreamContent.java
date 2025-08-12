package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import java.io.InputStream;

public final class InputStreamContent extends AbstractInputStreamContent {
    private final InputStream inputStream;
    private long length = -1;
    private boolean retrySupported;

    public InputStreamContent(String str, InputStream inputStream2) {
        super(str);
        this.inputStream = (InputStream) Preconditions.checkNotNull(inputStream2);
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public long getLength() {
        return this.length;
    }

    public boolean retrySupported() {
        return this.retrySupported;
    }

    public InputStreamContent setLength(long j2) {
        this.length = j2;
        return this;
    }

    public InputStreamContent setRetrySupported(boolean z2) {
        this.retrySupported = z2;
        return this;
    }

    public InputStreamContent setCloseInputStream(boolean z2) {
        return (InputStreamContent) super.setCloseInputStream(z2);
    }

    public InputStreamContent setType(String str) {
        return (InputStreamContent) super.setType(str);
    }
}
