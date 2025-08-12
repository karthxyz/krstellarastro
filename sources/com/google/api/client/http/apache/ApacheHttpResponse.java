package com.google.api.client.http.apache;

import com.google.api.client.http.LowLevelHttpResponse;
import java.io.InputStream;
import org.apache.http.message.h;
import v1.c;
import v1.e;
import v1.k;
import z1.g;

final class ApacheHttpResponse extends LowLevelHttpResponse {
    private final c[] allHeaders;
    private final g request;
    private final k response;

    public ApacheHttpResponse(g gVar, k kVar) {
        this.request = gVar;
        this.response = kVar;
        this.allHeaders = kVar.getAllHeaders();
    }

    public void disconnect() {
        this.request.abort();
    }

    public InputStream getContent() {
        e entity = this.response.getEntity();
        if (entity == null) {
            return null;
        }
        return entity.getContent();
    }

    public String getContentEncoding() {
        c contentEncoding;
        e entity = this.response.getEntity();
        if (entity == null || (contentEncoding = entity.getContentEncoding()) == null) {
            return null;
        }
        return contentEncoding.getValue();
    }

    public long getContentLength() {
        e entity = this.response.getEntity();
        if (entity == null) {
            return -1;
        }
        return entity.getContentLength();
    }

    public String getContentType() {
        c contentType;
        e entity = this.response.getEntity();
        if (entity == null || (contentType = entity.getContentType()) == null) {
            return null;
        }
        return contentType.getValue();
    }

    public int getHeaderCount() {
        return this.allHeaders.length;
    }

    public String getHeaderName(int i2) {
        return this.allHeaders[i2].getName();
    }

    public String getHeaderValue(int i2) {
        return this.allHeaders[i2].getValue();
    }

    public String getReasonPhrase() {
        h b3 = this.response.b();
        if (b3 == null) {
            return null;
        }
        return b3.f6525f;
    }

    public int getStatusCode() {
        h b3 = this.response.b();
        if (b3 == null) {
            return 0;
        }
        return b3.f6524d;
    }

    public String getStatusLine() {
        h b3 = this.response.b();
        if (b3 == null) {
            return null;
        }
        return b3.toString();
    }

    public String getHeaderValue(String str) {
        return this.response.getLastHeader(str).getValue();
    }
}
