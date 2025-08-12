package com.google.api.client.testing.http;

import com.google.api.client.http.HttpContent;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import java.io.OutputStream;

@Beta
public class MockHttpContent implements HttpContent {
    private byte[] content = new byte[0];
    private long length = -1;
    private String type;

    public final byte[] getContent() {
        return this.content;
    }

    public long getLength() {
        return this.length;
    }

    public String getType() {
        return this.type;
    }

    public boolean retrySupported() {
        return true;
    }

    public MockHttpContent setContent(byte[] bArr) {
        this.content = (byte[]) Preconditions.checkNotNull(bArr);
        return this;
    }

    public MockHttpContent setLength(long j2) {
        Preconditions.checkArgument(j2 >= -1);
        this.length = j2;
        return this;
    }

    public MockHttpContent setType(String str) {
        this.type = str;
        return this;
    }

    public void writeTo(OutputStream outputStream) {
        outputStream.write(this.content);
        outputStream.flush();
    }
}
