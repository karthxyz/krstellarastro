package com.google.api.client.http;

import com.google.api.client.util.StreamingContent;
import java.io.OutputStream;

public interface HttpContent extends StreamingContent {
    long getLength();

    String getType();

    boolean retrySupported();

    void writeTo(OutputStream outputStream);
}
