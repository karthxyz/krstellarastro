package com.google.api.client.http.javanet;

import com.google.api.client.http.LowLevelHttpResponse;
import com.google.common.net.HttpHeaders;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class NetHttpResponse extends LowLevelHttpResponse {
    private final HttpURLConnection connection;
    private final ArrayList<String> headerNames;
    private final ArrayList<String> headerValues;
    private final int responseCode;
    private final String responseMessage;

    public final class SizeValidatingInputStream extends FilterInputStream {
        private long bytesRead = 0;

        public SizeValidatingInputStream(InputStream inputStream) {
            super(inputStream);
        }

        private void throwIfFalseEOF() {
            long contentLength = NetHttpResponse.this.getContentLength();
            if (contentLength != -1) {
                long j2 = this.bytesRead;
                if (j2 != 0 && j2 < contentLength) {
                    throw new IOException("Connection closed prematurely: bytesRead = " + this.bytesRead + ", Content-Length = " + contentLength);
                }
            }
        }

        public int read() {
            int read = this.in.read();
            if (read == -1) {
                throwIfFalseEOF();
            } else {
                this.bytesRead++;
            }
            return read;
        }

        public long skip(long j2) {
            long skip = this.in.skip(j2);
            this.bytesRead += skip;
            return skip;
        }

        public int read(byte[] bArr, int i2, int i3) {
            int read = this.in.read(bArr, i2, i3);
            if (read == -1) {
                throwIfFalseEOF();
            } else {
                this.bytesRead += (long) read;
            }
            return read;
        }
    }

    public NetHttpResponse(HttpURLConnection httpURLConnection) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.headerNames = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.headerValues = arrayList2;
        this.connection = httpURLConnection;
        int responseCode2 = httpURLConnection.getResponseCode();
        this.responseCode = responseCode2 == -1 ? 0 : responseCode2;
        this.responseMessage = httpURLConnection.getResponseMessage();
        for (Map.Entry next : httpURLConnection.getHeaderFields().entrySet()) {
            String str = (String) next.getKey();
            if (str != null) {
                for (String str2 : (List) next.getValue()) {
                    if (str2 != null) {
                        arrayList.add(str);
                        arrayList2.add(str2);
                    }
                }
            }
        }
    }

    public void disconnect() {
        this.connection.disconnect();
    }

    public InputStream getContent() {
        InputStream inputStream;
        try {
            inputStream = this.connection.getInputStream();
        } catch (IOException unused) {
            inputStream = this.connection.getErrorStream();
        }
        if (inputStream == null) {
            return null;
        }
        return new SizeValidatingInputStream(inputStream);
    }

    public String getContentEncoding() {
        return this.connection.getContentEncoding();
    }

    public long getContentLength() {
        String headerField = this.connection.getHeaderField(HttpHeaders.CONTENT_LENGTH);
        if (headerField == null) {
            return -1;
        }
        return Long.parseLong(headerField);
    }

    public String getContentType() {
        return this.connection.getHeaderField(HttpHeaders.CONTENT_TYPE);
    }

    public int getHeaderCount() {
        return this.headerNames.size();
    }

    public String getHeaderName(int i2) {
        return this.headerNames.get(i2);
    }

    public String getHeaderValue(int i2) {
        return this.headerValues.get(i2);
    }

    public String getReasonPhrase() {
        return this.responseMessage;
    }

    public int getStatusCode() {
        return this.responseCode;
    }

    public String getStatusLine() {
        String headerField = this.connection.getHeaderField(0);
        if (headerField == null || !headerField.startsWith("HTTP/1.")) {
            return null;
        }
        return headerField;
    }
}
