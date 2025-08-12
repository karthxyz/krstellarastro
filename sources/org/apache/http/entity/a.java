package org.apache.http.entity;

import com.google.common.net.HttpHeaders;
import org.apache.http.message.b;
import v1.c;
import v1.e;

public abstract class a implements e {
    protected static final int OUTPUT_BUFFER_SIZE = 4096;
    protected boolean chunked;
    protected c contentEncoding;
    protected c contentType;

    @Deprecated
    public void consumeContent() {
    }

    public c getContentEncoding() {
        return this.contentEncoding;
    }

    public c getContentType() {
        return this.contentType;
    }

    public boolean isChunked() {
        return this.chunked;
    }

    public void setChunked(boolean z2) {
        this.chunked = z2;
    }

    public void setContentEncoding(String str) {
        setContentEncoding((c) str != null ? new b(HttpHeaders.CONTENT_ENCODING, str) : null);
    }

    public void setContentType(String str) {
        setContentType((c) str != null ? new b(HttpHeaders.CONTENT_TYPE, str) : null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (this.contentType != null) {
            sb.append("Content-Type: ");
            sb.append(this.contentType.getValue());
            sb.append(',');
        }
        if (this.contentEncoding != null) {
            sb.append("Content-Encoding: ");
            sb.append(this.contentEncoding.getValue());
            sb.append(',');
        }
        long contentLength = getContentLength();
        if (contentLength >= 0) {
            sb.append("Content-Length: ");
            sb.append(contentLength);
            sb.append(',');
        }
        sb.append("Chunked: ");
        sb.append(this.chunked);
        sb.append(']');
        return sb.toString();
    }

    public void setContentEncoding(c cVar) {
        this.contentEncoding = cVar;
    }

    public void setContentType(c cVar) {
        this.contentType = cVar;
    }
}
