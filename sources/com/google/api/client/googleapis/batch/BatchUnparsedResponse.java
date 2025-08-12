package com.google.api.client.googleapis.batch;

import com.google.api.client.googleapis.batch.BatchRequest;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpStatusCodes;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.HttpUnsuccessfulResponseHandler;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.testing.http.HttpTesting;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

final class BatchUnparsedResponse {
    private final String boundary;
    private int contentId = 0;
    boolean hasNext = true;
    private final InputStream inputStream;
    private final List<BatchRequest.RequestInfo<?, ?>> requestInfos;
    private final boolean retryAllowed;
    List<BatchRequest.RequestInfo<?, ?>> unsuccessfulRequestInfos = new ArrayList();

    public static class FakeLowLevelHttpRequest extends LowLevelHttpRequest {
        private List<String> headerNames;
        private List<String> headerValues;
        private InputStream partContent;
        private int statusCode;

        public FakeLowLevelHttpRequest(InputStream inputStream, int i2, List<String> list, List<String> list2) {
            this.partContent = inputStream;
            this.statusCode = i2;
            this.headerNames = list;
            this.headerValues = list2;
        }

        public void addHeader(String str, String str2) {
        }

        public LowLevelHttpResponse execute() {
            return new FakeLowLevelHttpResponse(this.partContent, this.statusCode, this.headerNames, this.headerValues);
        }
    }

    public static class FakeLowLevelHttpResponse extends LowLevelHttpResponse {
        private List<String> headerNames = new ArrayList();
        private List<String> headerValues;
        private InputStream partContent;
        private int statusCode;

        public FakeLowLevelHttpResponse(InputStream inputStream, int i2, List<String> list, List<String> list2) {
            new ArrayList();
            this.partContent = inputStream;
            this.statusCode = i2;
            this.headerNames = list;
            this.headerValues = list2;
        }

        public InputStream getContent() {
            return this.partContent;
        }

        public String getContentEncoding() {
            return null;
        }

        public long getContentLength() {
            return 0;
        }

        public String getContentType() {
            return null;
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
            return null;
        }

        public int getStatusCode() {
            return this.statusCode;
        }

        public String getStatusLine() {
            return null;
        }
    }

    public static class FakeResponseHttpTransport extends HttpTransport {
        private List<String> headerNames;
        private List<String> headerValues;
        private InputStream partContent;
        private int statusCode;

        public FakeResponseHttpTransport(int i2, InputStream inputStream, List<String> list, List<String> list2) {
            this.statusCode = i2;
            this.partContent = inputStream;
            this.headerNames = list;
            this.headerValues = list2;
        }

        public LowLevelHttpRequest buildRequest(String str, String str2) {
            return new FakeLowLevelHttpRequest(this.partContent, this.statusCode, this.headerNames, this.headerValues);
        }
    }

    public BatchUnparsedResponse(InputStream inputStream2, String str, List<BatchRequest.RequestInfo<?, ?>> list, boolean z2) {
        this.boundary = str;
        this.requestInfos = list;
        this.retryAllowed = z2;
        this.inputStream = inputStream2;
        checkForFinalBoundary(readLine());
    }

    private void checkForFinalBoundary(String str) {
        if (str.equals(this.boundary + "--")) {
            this.hasNext = false;
            this.inputStream.close();
        }
    }

    private HttpResponse getFakeResponse(int i2, InputStream inputStream2, List<String> list, List<String> list2) {
        HttpRequest buildPostRequest = new FakeResponseHttpTransport(i2, inputStream2, list, list2).createRequestFactory().buildPostRequest(new GenericUrl(HttpTesting.SIMPLE_URL), (HttpContent) null);
        buildPostRequest.setLoggingEnabled(false);
        buildPostRequest.setThrowExceptionOnExecuteError(false);
        return buildPostRequest.execute();
    }

    private <A, T, E> A getParsedDataClass(Class<A> cls, HttpResponse httpResponse, BatchRequest.RequestInfo<T, E> requestInfo) {
        if (cls == Void.class) {
            return null;
        }
        return requestInfo.request.getParser().parseAndClose(httpResponse.getContent(), httpResponse.getContentCharset(), cls);
    }

    private <T, E> void parseAndCallback(BatchRequest.RequestInfo<T, E> requestInfo, int i2, HttpResponse httpResponse) {
        BatchCallback<T, E> batchCallback = requestInfo.callback;
        HttpHeaders headers = httpResponse.getHeaders();
        HttpUnsuccessfulResponseHandler unsuccessfulResponseHandler = requestInfo.request.getUnsuccessfulResponseHandler();
        if (!HttpStatusCodes.isSuccess(i2)) {
            HttpContent content = requestInfo.request.getContent();
            boolean z2 = true;
            boolean z3 = this.retryAllowed && (content == null || content.retrySupported());
            boolean handleResponse = unsuccessfulResponseHandler != null ? unsuccessfulResponseHandler.handleResponse(requestInfo.request, httpResponse, z3) : false;
            if (handleResponse || !requestInfo.request.handleRedirect(httpResponse.getStatusCode(), httpResponse.getHeaders())) {
                z2 = false;
            }
            if (z3 && (handleResponse || z2)) {
                this.unsuccessfulRequestInfos.add(requestInfo);
            } else if (batchCallback != null) {
                batchCallback.onFailure(getParsedDataClass(requestInfo.errorClass, httpResponse, requestInfo), headers);
            }
        } else if (batchCallback != null) {
            batchCallback.onSuccess(getParsedDataClass(requestInfo.dataClass, httpResponse, requestInfo), headers);
        }
    }

    private String readLine() {
        return trimCrlf(readRawLine());
    }

    private String readRawLine() {
        int read = this.inputStream.read();
        if (read == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (read != -1) {
            sb.append((char) read);
            if (read == 10) {
                break;
            }
            read = this.inputStream.read();
        }
        return sb.toString();
    }

    private static InputStream trimCrlf(byte[] bArr) {
        int length = bArr.length;
        if (length > 0 && bArr[length - 1] == 10) {
            length--;
        }
        if (length > 0 && bArr[length - 1] == 13) {
            length--;
        }
        return new ByteArrayInputStream(bArr, 0, length);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00be, code lost:
        if (r2 != 0) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c0, code lost:
        r9 = readLine();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c4, code lost:
        if (r9 == null) goto L_0x00cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ca, code lost:
        if (r9.length() != 0) goto L_0x00cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00cd, code lost:
        checkForFinalBoundary(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00d0, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void parseNextResponse() {
        /*
            r12 = this;
            int r0 = r12.contentId
            r1 = 1
            int r0 = r0 + r1
            r12.contentId = r0
        L_0x0006:
            java.lang.String r0 = r12.readLine()
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x0015
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0015
            goto L_0x0006
        L_0x0015:
            java.lang.String r0 = r12.readLine()
            java.lang.String r3 = " "
            java.lang.String[] r0 = r0.split(r3)
            r0 = r0[r1]
            int r0 = java.lang.Integer.parseInt(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = -1
            r7 = r5
        L_0x0032:
            java.lang.String r9 = r12.readLine()
            if (r9 == 0) goto L_0x0061
            boolean r10 = r9.equals(r2)
            if (r10 != 0) goto L_0x0061
            java.lang.String r10 = ": "
            r11 = 2
            java.lang.String[] r9 = r9.split(r10, r11)
            r10 = 0
            r10 = r9[r10]
            r9 = r9[r1]
            r3.add(r10)
            r4.add(r9)
            java.lang.String r11 = "Content-Length"
            java.lang.String r10 = r10.trim()
            boolean r10 = r11.equalsIgnoreCase(r10)
            if (r10 == 0) goto L_0x0032
            long r7 = java.lang.Long.parseLong(r9)
            goto L_0x0032
        L_0x0061:
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x008f
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream
            r5.<init>()
        L_0x006a:
            java.lang.String r6 = r12.readRawLine()
            if (r6 == 0) goto L_0x0082
            java.lang.String r9 = r12.boundary
            boolean r9 = r6.startsWith(r9)
            if (r9 != 0) goto L_0x0082
            java.lang.String r9 = "ISO-8859-1"
            byte[] r6 = r6.getBytes(r9)
            r5.write(r6)
            goto L_0x006a
        L_0x0082:
            byte[] r5 = r5.toByteArray()
            java.io.InputStream r5 = trimCrlf((byte[]) r5)
            java.lang.String r9 = trimCrlf((java.lang.String) r6)
            goto L_0x009a
        L_0x008f:
            com.google.api.client.googleapis.batch.BatchUnparsedResponse$1 r5 = new com.google.api.client.googleapis.batch.BatchUnparsedResponse$1
            java.io.InputStream r6 = r12.inputStream
            java.io.InputStream r6 = com.google.api.client.util.ByteStreams.limit(r6, r7)
            r5.<init>(r6)
        L_0x009a:
            com.google.api.client.http.HttpResponse r3 = r12.getFakeResponse(r0, r5, r3, r4)
            java.util.List<com.google.api.client.googleapis.batch.BatchRequest$RequestInfo<?, ?>> r4 = r12.requestInfos
            int r6 = r12.contentId
            int r6 = r6 - r1
            java.lang.Object r1 = r4.get(r6)
            com.google.api.client.googleapis.batch.BatchRequest$RequestInfo r1 = (com.google.api.client.googleapis.batch.BatchRequest.RequestInfo) r1
            r12.parseAndCallback(r1, r0, r3)
        L_0x00ac:
            long r0 = r5.skip(r7)
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto L_0x00ac
            int r0 = r5.read()
            r1 = -1
            if (r0 == r1) goto L_0x00be
            goto L_0x00ac
        L_0x00be:
            if (r2 == 0) goto L_0x00c4
        L_0x00c0:
            java.lang.String r9 = r12.readLine()
        L_0x00c4:
            if (r9 == 0) goto L_0x00cd
            int r0 = r9.length()
            if (r0 != 0) goto L_0x00cd
            goto L_0x00c0
        L_0x00cd:
            r12.checkForFinalBoundary(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.batch.BatchUnparsedResponse.parseNextResponse():void");
    }

    private static String trimCrlf(String str) {
        int length;
        if (str.endsWith("\r\n")) {
            length = str.length() - 2;
        } else if (!str.endsWith("\n")) {
            return str;
        } else {
            length = str.length() - 1;
        }
        return str.substring(0, length);
    }
}
