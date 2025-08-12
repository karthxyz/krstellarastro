package com.google.api.client.http.apache;

import S1.a;
import S1.c;
import android.support.v4.media.session.b;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.util.Preconditions;
import x1.h;
import z1.e;
import z1.g;

final class ApacheHttpRequest extends LowLevelHttpRequest {
    private final h httpClient;
    private final g request;

    public ApacheHttpRequest(h hVar, g gVar) {
        this.httpClient = hVar;
        this.request = gVar;
    }

    public void addHeader(String str, String str2) {
        this.request.addHeader(str, str2);
    }

    public LowLevelHttpResponse execute() {
        if (getStreamingContent() != null) {
            g gVar = this.request;
            Preconditions.checkArgument(gVar instanceof e, "Apache HTTP client does not support %s requests with content.", ((org.apache.http.message.g) gVar.getRequestLine()).f6521d);
            ContentEntity contentEntity = new ContentEntity(getContentLength(), getStreamingContent());
            contentEntity.setContentEncoding(getContentEncoding());
            contentEntity.setContentType(getContentType());
            ((e) this.request).setEntity(contentEntity);
        }
        g gVar2 = this.request;
        return new ApacheHttpResponse(gVar2, this.httpClient.execute(gVar2));
    }

    public void setTimeout(int i2, int i3) {
        c params = this.request.getParams();
        b.v(params, "HTTP parameters");
        a aVar = (a) params;
        aVar.b(Long.valueOf((long) i2), "http.conn-manager.timeout");
        aVar.b(Integer.valueOf(i2), "http.connection.timeout");
        aVar.b(Integer.valueOf(i3), "http.socket.timeout");
    }
}
