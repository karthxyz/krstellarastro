package com.google.api.client.http.javanet;

import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.util.StreamingContent;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

final class NetHttpRequest extends LowLevelHttpRequest {
    private static final OutputWriter DEFAULT_CONNECTION_WRITER = new DefaultOutputWriter();
    private final HttpURLConnection connection;
    private int writeTimeout = 0;

    public static class DefaultOutputWriter implements OutputWriter {
        public void write(OutputStream outputStream, StreamingContent streamingContent) {
            streamingContent.writeTo(outputStream);
        }
    }

    public interface OutputWriter {
        void write(OutputStream outputStream, StreamingContent streamingContent);
    }

    public NetHttpRequest(HttpURLConnection httpURLConnection) {
        this.connection = httpURLConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
    }

    private boolean hasResponse(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode() > 0;
        } catch (IOException unused) {
            return false;
        }
    }

    private void writeContentToOutputStream(final OutputWriter outputWriter, final OutputStream outputStream) {
        if (this.writeTimeout == 0) {
            outputWriter.write(outputStream, getStreamingContent());
            return;
        }
        final StreamingContent streamingContent = getStreamingContent();
        AnonymousClass1 r12 = new Callable<Boolean>() {
            public Boolean call() {
                outputWriter.write(outputStream, streamingContent);
                return Boolean.TRUE;
            }
        };
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future submit = newSingleThreadExecutor.submit(new FutureTask(r12), (Object) null);
        newSingleThreadExecutor.shutdown();
        try {
            submit.get((long) this.writeTimeout, TimeUnit.MILLISECONDS);
            if (!newSingleThreadExecutor.isTerminated()) {
                newSingleThreadExecutor.shutdown();
            }
        } catch (InterruptedException e2) {
            throw new IOException("Socket write interrupted", e2);
        } catch (ExecutionException e3) {
            throw new IOException("Exception in socket write", e3);
        } catch (TimeoutException e4) {
            throw new IOException("Socket write timed out", e4);
        }
    }

    public void addHeader(String str, String str2) {
        this.connection.addRequestProperty(str, str2);
    }

    public LowLevelHttpResponse execute() {
        return execute(DEFAULT_CONNECTION_WRITER);
    }

    public void setTimeout(int i2, int i3) {
        this.connection.setReadTimeout(i3);
        this.connection.setConnectTimeout(i2);
    }

    public void setWriteTimeout(int i2) {
        this.writeTimeout = i2;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:0|(8:2|(1:4)|5|(1:7)|8|(1:10)|11|(6:19|(1:24)(1:23)|25|26|27|28)(2:(1:16)(1:17)|18))|42|43|44) */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0091, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0092, code lost:
        r2.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0095, code lost:
        throw r9;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:42:0x0088 */
    @com.google.common.annotations.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.api.client.http.LowLevelHttpResponse execute(com.google.api.client.http.javanet.NetHttpRequest.OutputWriter r9) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            java.net.HttpURLConnection r2 = r8.connection
            com.google.api.client.util.StreamingContent r3 = r8.getStreamingContent()
            if (r3 == 0) goto L_0x0088
            java.lang.String r3 = r8.getContentType()
            if (r3 == 0) goto L_0x0015
            java.lang.String r4 = "Content-Type"
            r8.addHeader(r4, r3)
        L_0x0015:
            java.lang.String r3 = r8.getContentEncoding()
            if (r3 == 0) goto L_0x0020
            java.lang.String r4 = "Content-Encoding"
            r8.addHeader(r4, r3)
        L_0x0020:
            long r3 = r8.getContentLength()
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0033
            java.lang.String r6 = "Content-Length"
            java.lang.String r7 = java.lang.Long.toString(r3)
            r2.setRequestProperty(r6, r7)
        L_0x0033:
            java.lang.String r6 = r2.getRequestMethod()
            java.lang.String r7 = "POST"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x0057
            java.lang.String r7 = "PUT"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L_0x0048
            goto L_0x0057
        L_0x0048:
            if (r5 != 0) goto L_0x004c
            r9 = r0
            goto L_0x004d
        L_0x004c:
            r9 = r1
        L_0x004d:
            java.lang.String r3 = "%s with non-zero content length is not supported"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r6
            com.google.api.client.util.Preconditions.checkArgument(r9, r3, r0)
            goto L_0x0088
        L_0x0057:
            r2.setDoOutput(r0)
            if (r5 < 0) goto L_0x0068
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L_0x0068
            int r0 = (int) r3
            r2.setFixedLengthStreamingMode(r0)
            goto L_0x006b
        L_0x0068:
            r2.setChunkedStreamingMode(r1)
        L_0x006b:
            java.io.OutputStream r0 = r2.getOutputStream()
            r8.writeContentToOutputStream(r9, r0)     // Catch:{ IOException -> 0x0078 }
            r0.close()
            goto L_0x0088
        L_0x0076:
            r9 = move-exception
            goto L_0x0084
        L_0x0078:
            r9 = move-exception
            boolean r1 = r8.hasResponse(r2)     // Catch:{ all -> 0x0076 }
            if (r1 == 0) goto L_0x0083
            r0.close()     // Catch:{ IOException -> 0x0088 }
            goto L_0x0088
        L_0x0083:
            throw r9     // Catch:{ all -> 0x0076 }
        L_0x0084:
            r0.close()     // Catch:{ IOException -> 0x0087 }
        L_0x0087:
            throw r9
        L_0x0088:
            r2.connect()     // Catch:{ all -> 0x0091 }
            com.google.api.client.http.javanet.NetHttpResponse r9 = new com.google.api.client.http.javanet.NetHttpResponse     // Catch:{ all -> 0x0091 }
            r9.<init>(r2)     // Catch:{ all -> 0x0091 }
            return r9
        L_0x0091:
            r9 = move-exception
            r2.disconnect()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.http.javanet.NetHttpRequest.execute(com.google.api.client.http.javanet.NetHttpRequest$OutputWriter):com.google.api.client.http.LowLevelHttpResponse");
    }
}
