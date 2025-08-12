package com.google.api.client.http;

import A.a;
import M0.d;
import M0.i;
import M0.q;
import com.google.api.client.util.Beta;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import t0.C0402G;

public final class HttpRequest {
    public static final int DEFAULT_NUMBER_OF_RETRIES = 10;
    public static final String USER_AGENT_SUFFIX;
    public static final String VERSION;
    @Beta
    @Deprecated
    private BackOffPolicy backOffPolicy;
    private int connectTimeout = 20000;
    private HttpContent content;
    private int contentLoggingLimit = 16384;
    private boolean curlLoggingEnabled = true;
    private HttpEncoding encoding;
    private HttpExecuteInterceptor executeInterceptor;
    private boolean followRedirects = true;
    private HttpHeaders headers = new HttpHeaders();
    @Beta
    private HttpIOExceptionHandler ioExceptionHandler;
    private boolean loggingEnabled = true;
    private int numRetries = 10;
    private ObjectParser objectParser;
    private int readTimeout = 20000;
    private String requestMethod;
    private HttpHeaders responseHeaders = new HttpHeaders();
    private HttpResponseInterceptor responseInterceptor;
    private boolean responseReturnRawInputStream = false;
    @Beta
    @Deprecated
    private boolean retryOnExecuteIOException = false;
    private Sleeper sleeper = Sleeper.DEFAULT;
    private boolean suppressUserAgentSuffix;
    private boolean throwExceptionOnExecuteError = true;
    private final q tracer = OpenCensusUtils.getTracer();
    private final HttpTransport transport;
    private HttpUnsuccessfulResponseHandler unsuccessfulResponseHandler;
    private GenericUrl url;
    private int writeTimeout = 0;

    static {
        String version = getVersion();
        VERSION = version;
        USER_AGENT_SUFFIX = a.s("Google-HTTP-Java-Client/", version, " (gzip)");
    }

    public HttpRequest(HttpTransport httpTransport, String str) {
        this.transport = httpTransport;
        setRequestMethod(str);
    }

    private static void addSpanAttribute(i iVar, String str, String str2) {
        if (str2 != null) {
            ((d) iVar).getClass();
            C0402G.d(str, "key");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002e, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String getVersion() {
        /*
            java.lang.Class<com.google.api.client.http.HttpRequest> r0 = com.google.api.client.http.HttpRequest.class
            java.lang.Package r1 = r0.getPackage()
            java.lang.String r1 = r1.getImplementationVersion()
            if (r1 != 0) goto L_0x0034
            java.lang.String r2 = "/google-http-client.properties"
            java.io.InputStream r0 = r0.getResourceAsStream(r2)     // Catch:{ IOException -> 0x0034 }
            if (r0 == 0) goto L_0x002f
            java.util.Properties r2 = new java.util.Properties     // Catch:{ all -> 0x0023 }
            r2.<init>()     // Catch:{ all -> 0x0023 }
            r2.load(r0)     // Catch:{ all -> 0x0023 }
            java.lang.String r3 = "google-http-client.version"
            java.lang.String r1 = r2.getProperty(r3)     // Catch:{ all -> 0x0023 }
            goto L_0x002f
        L_0x0023:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0025 }
        L_0x0025:
            r3 = move-exception
            r0.close()     // Catch:{ all -> 0x002a }
            goto L_0x002e
        L_0x002a:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch:{ IOException -> 0x0034 }
        L_0x002e:
            throw r3     // Catch:{ IOException -> 0x0034 }
        L_0x002f:
            if (r0 == 0) goto L_0x0034
            r0.close()     // Catch:{ IOException -> 0x0034 }
        L_0x0034:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.http.HttpRequest.getVersion():java.lang.String");
    }

    /* JADX WARNING: type inference failed for: r8v13, types: [com.google.api.client.http.HttpEncodingStreamingContent, com.google.api.client.util.StreamingContent] */
    /* JADX WARNING: type inference failed for: r15v8, types: [com.google.api.client.util.LoggingStreamingContent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0299 A[Catch:{ all -> 0x02b4, IOException -> 0x02a4, all -> 0x02a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x02eb A[SYNTHETIC, Splitter:B:134:0x02eb] */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x033e  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0340  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x037a A[LOOP:0: B:22:0x0076->B:190:0x037a, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x0346 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0242  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.api.client.http.HttpResponse execute() {
        /*
            r21 = this;
            r1 = r21
            java.lang.String r2 = "options"
            int r0 = r1.numRetries
            r4 = 0
            if (r0 < 0) goto L_0x000b
            r0 = 1
            goto L_0x000c
        L_0x000b:
            r0 = r4
        L_0x000c:
            com.google.api.client.util.Preconditions.checkArgument(r0)
            int r0 = r1.numRetries
            com.google.api.client.http.BackOffPolicy r5 = r1.backOffPolicy
            if (r5 == 0) goto L_0x0018
            r5.reset()
        L_0x0018:
            java.lang.String r5 = r1.requestMethod
            com.google.api.client.util.Preconditions.checkNotNull(r5)
            com.google.api.client.http.GenericUrl r5 = r1.url
            com.google.api.client.util.Preconditions.checkNotNull(r5)
            M0.q r5 = r1.tracer
            java.lang.String r6 = com.google.api.client.http.OpenCensusUtils.SPAN_NAME_HTTP_REQUEST_EXECUTE
            r5.getClass()
            java.util.logging.Logger r5 = J0.d.f1654c
            J0.c r5 = J0.b.f1653a
            J0.h r5 = (J0.h) r5
            r5.getClass()
            java.lang.ThreadLocal r5 = J0.h.f1665b
            java.lang.Object r5 = r5.get()
            J0.d r5 = (J0.d) r5
            J0.d r7 = J0.d.f1655d
            if (r5 != 0) goto L_0x003f
            r5 = r7
        L_0x003f:
            if (r5 != 0) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r7 = r5
        L_0x0043:
            J0.a r5 = P0.a.f1766a
            java.lang.String r5 = "context"
            t0.C0402G.d(r7, r5)
            J0.a r5 = P0.a.f1766a
            r5.getClass()
            C.j r7 = r7.f1656a
            java.lang.Object r7 = r7.f101d
            J0.g r7 = (J0.g) r7
            if (r7 != 0) goto L_0x0059
            r5 = 0
            goto L_0x0061
        L_0x0059:
            int r9 = r5.hashCode()
            java.lang.Object r5 = r7.b(r5, r9, r4)
        L_0x0061:
            if (r5 != 0) goto L_0x0064
            r5 = 0
        L_0x0064:
            M0.i r5 = (M0.i) r5
            if (r5 != 0) goto L_0x006a
            M0.d r5 = M0.d.f1696c
        L_0x006a:
            java.lang.String r5 = "name"
            t0.C0402G.d(r6, r5)
            com.google.api.client.http.OpenCensusUtils.isRecordEvent()
            M0.d r5 = M0.d.f1696c
            r6 = r0
            r0 = 0
        L_0x0076:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "retry #"
            r7.<init>(r9)
            int r9 = r1.numRetries
            int r9 = r9 - r6
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r5.getClass()
            java.lang.String r9 = "description"
            t0.C0402G.d(r7, r9)
            java.lang.String r7 = "attributes"
            java.util.Map r9 = M0.i.f1705b
            t0.C0402G.d(r9, r7)
            if (r0 == 0) goto L_0x009b
            r0.ignore()
        L_0x009b:
            com.google.api.client.http.HttpExecuteInterceptor r0 = r1.executeInterceptor
            if (r0 == 0) goto L_0x00a2
            r0.intercept(r1)
        L_0x00a2:
            com.google.api.client.http.GenericUrl r0 = r1.url
            java.lang.String r0 = r0.build()
            java.lang.String r7 = "http.method"
            java.lang.String r9 = r1.requestMethod
            addSpanAttribute(r5, r7, r9)
            com.google.api.client.http.GenericUrl r7 = r1.url
            java.lang.String r7 = r7.getHost()
            java.lang.String r9 = "http.host"
            addSpanAttribute(r5, r9, r7)
            com.google.api.client.http.GenericUrl r7 = r1.url
            java.lang.String r7 = r7.getRawPath()
            java.lang.String r9 = "http.path"
            addSpanAttribute(r5, r9, r7)
            java.lang.String r7 = "http.url"
            addSpanAttribute(r5, r7, r0)
            com.google.api.client.http.HttpTransport r7 = r1.transport
            java.lang.String r9 = r1.requestMethod
            com.google.api.client.http.LowLevelHttpRequest r7 = r7.buildRequest(r9, r0)
            java.util.logging.Logger r9 = com.google.api.client.http.HttpTransport.LOGGER
            boolean r10 = r1.loggingEnabled
            if (r10 == 0) goto L_0x00e2
            java.util.logging.Level r10 = java.util.logging.Level.CONFIG
            boolean r10 = r9.isLoggable(r10)
            if (r10 == 0) goto L_0x00e2
            r10 = 1
            goto L_0x00e3
        L_0x00e2:
            r10 = r4
        L_0x00e3:
            if (r10 == 0) goto L_0x0122
            java.lang.String r11 = "-------------- REQUEST  --------------"
            java.lang.StringBuilder r11 = s.f.b(r11)
            java.lang.String r12 = com.google.api.client.util.StringUtils.LINE_SEPARATOR
            r11.append(r12)
            java.lang.String r13 = r1.requestMethod
            r11.append(r13)
            r13 = 32
            r11.append(r13)
            r11.append(r0)
            r11.append(r12)
            boolean r12 = r1.curlLoggingEnabled
            if (r12 == 0) goto L_0x0120
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "curl -v --compressed"
            r12.<init>(r13)
            java.lang.String r13 = r1.requestMethod
            java.lang.String r14 = "GET"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L_0x0124
            java.lang.String r13 = " -X "
            r12.append(r13)
            java.lang.String r13 = r1.requestMethod
            r12.append(r13)
            goto L_0x0124
        L_0x0120:
            r12 = 0
            goto L_0x0124
        L_0x0122:
            r11 = 0
            goto L_0x0120
        L_0x0124:
            com.google.api.client.http.HttpHeaders r13 = r1.headers
            java.lang.String r13 = r13.getUserAgent()
            boolean r14 = r1.suppressUserAgentSuffix
            if (r14 != 0) goto L_0x014f
            java.lang.String r14 = "http.user_agent"
            if (r13 != 0) goto L_0x013d
            com.google.api.client.http.HttpHeaders r15 = r1.headers
            java.lang.String r3 = USER_AGENT_SUFFIX
        L_0x0136:
            r15.setUserAgent(r3)
            addSpanAttribute(r5, r14, r3)
            goto L_0x014f
        L_0x013d:
            java.lang.String r3 = " "
            java.lang.StringBuilder r3 = s.f.c(r13, r3)
            java.lang.String r15 = USER_AGENT_SUFFIX
            r3.append(r15)
            java.lang.String r3 = r3.toString()
            com.google.api.client.http.HttpHeaders r15 = r1.headers
            goto L_0x0136
        L_0x014f:
            com.google.api.client.http.HttpHeaders r3 = r1.headers
            com.google.api.client.http.OpenCensusUtils.propagateTracingContext(r5, r3)
            com.google.api.client.http.HttpHeaders r3 = r1.headers
            com.google.api.client.http.HttpHeaders.serializeHeaders(r3, r11, r12, r9, r7)
            boolean r3 = r1.suppressUserAgentSuffix
            if (r3 != 0) goto L_0x0162
            com.google.api.client.http.HttpHeaders r3 = r1.headers
            r3.setUserAgent(r13)
        L_0x0162:
            com.google.api.client.http.HttpContent r3 = r1.content
            if (r3 == 0) goto L_0x016f
            boolean r13 = r3.retrySupported()
            if (r13 == 0) goto L_0x016d
            goto L_0x016f
        L_0x016d:
            r13 = r4
            goto L_0x0170
        L_0x016f:
            r13 = 1
        L_0x0170:
            java.lang.String r4 = "'"
            if (r3 == 0) goto L_0x023a
            com.google.api.client.http.HttpContent r14 = r1.content
            java.lang.String r14 = r14.getType()
            if (r10 == 0) goto L_0x0189
            com.google.api.client.util.LoggingStreamingContent r15 = new com.google.api.client.util.LoggingStreamingContent
            java.util.logging.Level r8 = java.util.logging.Level.CONFIG
            r16 = r2
            int r2 = r1.contentLoggingLimit
            r15.<init>(r3, r9, r8, r2)
            r3 = r15
            goto L_0x018b
        L_0x0189:
            r16 = r2
        L_0x018b:
            com.google.api.client.http.HttpEncoding r2 = r1.encoding
            if (r2 != 0) goto L_0x019b
            com.google.api.client.http.HttpContent r2 = r1.content
            long r17 = r2.getLength()
            r8 = r5
            r15 = r6
            r5 = r17
            r2 = 0
            goto L_0x01b4
        L_0x019b:
            java.lang.String r2 = r2.getName()
            com.google.api.client.http.HttpEncodingStreamingContent r8 = new com.google.api.client.http.HttpEncodingStreamingContent
            com.google.api.client.http.HttpEncoding r15 = r1.encoding
            r8.<init>(r3, r15)
            if (r13 == 0) goto L_0x01ad
            long r17 = com.google.api.client.util.IOUtils.computeLength(r8)
            goto L_0x01af
        L_0x01ad:
            r17 = -1
        L_0x01af:
            r15 = r6
            r3 = r8
            r8 = r5
            r5 = r17
        L_0x01b4:
            r17 = r8
            if (r10 == 0) goto L_0x0224
            java.lang.String r8 = " -H '"
            if (r14 == 0) goto L_0x01e1
            java.lang.String r1 = "Content-Type: "
            java.lang.String r1 = r1.concat(r14)
            r11.append(r1)
            r18 = r15
            java.lang.String r15 = com.google.api.client.util.StringUtils.LINE_SEPARATOR
            r11.append(r15)
            if (r12 == 0) goto L_0x01e3
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r8)
            r15.append(r1)
            r15.append(r4)
            java.lang.String r1 = r15.toString()
            r12.append(r1)
            goto L_0x01e3
        L_0x01e1:
            r18 = r15
        L_0x01e3:
            if (r2 == 0) goto L_0x0207
            java.lang.String r1 = "Content-Encoding: "
            java.lang.String r1 = r1.concat(r2)
            r11.append(r1)
            java.lang.String r15 = com.google.api.client.util.StringUtils.LINE_SEPARATOR
            r11.append(r15)
            if (r12 == 0) goto L_0x0207
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r8)
            r15.append(r1)
            r15.append(r4)
            java.lang.String r1 = r15.toString()
            r12.append(r1)
        L_0x0207:
            r19 = 0
            int r1 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r1 < 0) goto L_0x0226
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r8 = "Content-Length: "
            r1.<init>(r8)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r11.append(r1)
            java.lang.String r1 = com.google.api.client.util.StringUtils.LINE_SEPARATOR
            r11.append(r1)
            goto L_0x0226
        L_0x0224:
            r18 = r15
        L_0x0226:
            if (r12 == 0) goto L_0x022d
            java.lang.String r1 = " -d '@-'"
            r12.append(r1)
        L_0x022d:
            r7.setContentType(r14)
            r7.setContentEncoding(r2)
            r7.setContentLength(r5)
            r7.setStreamingContent(r3)
            goto L_0x0240
        L_0x023a:
            r16 = r2
            r17 = r5
            r18 = r6
        L_0x0240:
            if (r10 == 0) goto L_0x026a
            java.lang.String r1 = r11.toString()
            r9.config(r1)
            if (r12 == 0) goto L_0x026a
            java.lang.String r1 = " -- '"
            r12.append(r1)
            java.lang.String r1 = "'\"'\"'"
            java.lang.String r0 = r0.replaceAll(r4, r1)
            r12.append(r0)
            r12.append(r4)
            if (r3 == 0) goto L_0x0263
            java.lang.String r0 = " << $$$"
            r12.append(r0)
        L_0x0263:
            java.lang.String r0 = r12.toString()
            r9.config(r0)
        L_0x026a:
            if (r13 == 0) goto L_0x0272
            if (r18 <= 0) goto L_0x0272
            r2 = 1
        L_0x026f:
            r1 = r21
            goto L_0x0274
        L_0x0272:
            r2 = 0
            goto L_0x026f
        L_0x0274:
            int r0 = r1.connectTimeout
            int r3 = r1.readTimeout
            r7.setTimeout(r0, r3)
            int r0 = r1.writeTimeout
            r7.setWriteTimeout(r0)
            M0.q r0 = r1.tracer
            r0.getClass()
            M0.e r3 = new M0.e
            r4 = r17
            r3.<init>(r4)
            long r5 = r7.getContentLength()
            com.google.api.client.http.OpenCensusUtils.recordSentMessageEvent(r4, r5)
            com.google.api.client.http.LowLevelHttpResponse r5 = r7.execute()     // Catch:{ IOException -> 0x02a4 }
            if (r5 == 0) goto L_0x02a6
            long r6 = r5.getContentLength()     // Catch:{ IOException -> 0x02a4 }
            com.google.api.client.http.OpenCensusUtils.recordReceivedMessageEvent(r4, r6)     // Catch:{ IOException -> 0x02a4 }
            goto L_0x02a6
        L_0x02a1:
            r0 = move-exception
            goto L_0x0381
        L_0x02a4:
            r0 = move-exception
            goto L_0x02bf
        L_0x02a6:
            com.google.api.client.http.HttpResponse r0 = new com.google.api.client.http.HttpResponse     // Catch:{ all -> 0x02b4 }
            r0.<init>(r1, r5)     // Catch:{ all -> 0x02b4 }
            r3.close()
            r3 = r0
            r6 = r16
            r0 = 0
            r5 = 0
            goto L_0x02e9
        L_0x02b4:
            r0 = move-exception
            java.io.InputStream r5 = r5.getContent()     // Catch:{ IOException -> 0x02a4 }
            if (r5 == 0) goto L_0x02be
            r5.close()     // Catch:{ IOException -> 0x02a4 }
        L_0x02be:
            throw r0     // Catch:{ IOException -> 0x02a4 }
        L_0x02bf:
            boolean r5 = r1.retryOnExecuteIOException     // Catch:{ all -> 0x02a1 }
            if (r5 != 0) goto L_0x02cd
            com.google.api.client.http.HttpIOExceptionHandler r5 = r1.ioExceptionHandler     // Catch:{ all -> 0x02a1 }
            if (r5 == 0) goto L_0x02d1
            boolean r5 = r5.handleIOException(r1, r2)     // Catch:{ all -> 0x02a1 }
            if (r5 == 0) goto L_0x02d1
        L_0x02cd:
            r6 = r16
            r5 = 0
            goto L_0x02dc
        L_0x02d1:
            r5 = 0
            M0.f r2 = com.google.api.client.http.OpenCensusUtils.getEndSpanOptions(r5)     // Catch:{ all -> 0x02a1 }
            r6 = r16
            t0.C0402G.d(r2, r6)     // Catch:{ all -> 0x02a1 }
            throw r0     // Catch:{ all -> 0x02a1 }
        L_0x02dc:
            if (r10 == 0) goto L_0x02e5
            java.util.logging.Level r7 = java.util.logging.Level.WARNING     // Catch:{ all -> 0x02a1 }
            java.lang.String r8 = "exception thrown while executing request"
            r9.log(r7, r8, r0)     // Catch:{ all -> 0x02a1 }
        L_0x02e5:
            r3.close()
            r3 = r5
        L_0x02e9:
            if (r3 == 0) goto L_0x033c
            boolean r7 = r3.isSuccessStatusCode()     // Catch:{ all -> 0x02fa }
            if (r7 != 0) goto L_0x033c
            com.google.api.client.http.HttpUnsuccessfulResponseHandler r7 = r1.unsuccessfulResponseHandler     // Catch:{ all -> 0x02fa }
            if (r7 == 0) goto L_0x02fc
            boolean r7 = r7.handleResponse(r1, r3, r2)     // Catch:{ all -> 0x02fa }
            goto L_0x02fd
        L_0x02fa:
            r0 = move-exception
            goto L_0x0338
        L_0x02fc:
            r7 = 0
        L_0x02fd:
            if (r7 != 0) goto L_0x0331
            int r8 = r3.getStatusCode()     // Catch:{ all -> 0x02fa }
            com.google.api.client.http.HttpHeaders r9 = r3.getHeaders()     // Catch:{ all -> 0x02fa }
            boolean r8 = r1.handleRedirect(r8, r9)     // Catch:{ all -> 0x02fa }
            if (r8 == 0) goto L_0x030f
        L_0x030d:
            r7 = 1
            goto L_0x0331
        L_0x030f:
            if (r2 == 0) goto L_0x0331
            com.google.api.client.http.BackOffPolicy r8 = r1.backOffPolicy     // Catch:{ all -> 0x02fa }
            if (r8 == 0) goto L_0x0331
            int r9 = r3.getStatusCode()     // Catch:{ all -> 0x02fa }
            boolean r8 = r8.isBackOffRequired(r9)     // Catch:{ all -> 0x02fa }
            if (r8 == 0) goto L_0x0331
            com.google.api.client.http.BackOffPolicy r8 = r1.backOffPolicy     // Catch:{ all -> 0x02fa }
            long r8 = r8.getNextBackOffMillis()     // Catch:{ all -> 0x02fa }
            r10 = -1
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 == 0) goto L_0x0331
            com.google.api.client.util.Sleeper r7 = r1.sleeper     // Catch:{ InterruptedException -> 0x030d }
            r7.sleep(r8)     // Catch:{ InterruptedException -> 0x030d }
            goto L_0x030d
        L_0x0331:
            r2 = r2 & r7
            if (r2 == 0) goto L_0x0342
            r3.ignore()     // Catch:{ all -> 0x02fa }
            goto L_0x0342
        L_0x0338:
            r3.disconnect()
            throw r0
        L_0x033c:
            if (r3 != 0) goto L_0x0340
            r7 = 1
            goto L_0x0341
        L_0x0340:
            r7 = 0
        L_0x0341:
            r2 = r2 & r7
        L_0x0342:
            int r7 = r18 + -1
            if (r2 != 0) goto L_0x037a
            if (r3 != 0) goto L_0x034a
            r8 = r5
            goto L_0x0352
        L_0x034a:
            int r2 = r3.getStatusCode()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
        L_0x0352:
            M0.f r2 = com.google.api.client.http.OpenCensusUtils.getEndSpanOptions(r8)
            t0.C0402G.d(r2, r6)
            if (r3 == 0) goto L_0x0379
            com.google.api.client.http.HttpResponseInterceptor r0 = r1.responseInterceptor
            if (r0 == 0) goto L_0x0362
            r0.interceptResponse(r3)
        L_0x0362:
            boolean r0 = r1.throwExceptionOnExecuteError
            if (r0 == 0) goto L_0x0378
            boolean r0 = r3.isSuccessStatusCode()
            if (r0 == 0) goto L_0x036d
            goto L_0x0378
        L_0x036d:
            com.google.api.client.http.HttpResponseException r0 = new com.google.api.client.http.HttpResponseException     // Catch:{ all -> 0x0373 }
            r0.<init>((com.google.api.client.http.HttpResponse) r3)     // Catch:{ all -> 0x0373 }
            throw r0     // Catch:{ all -> 0x0373 }
        L_0x0373:
            r0 = move-exception
            r3.disconnect()
            throw r0
        L_0x0378:
            return r3
        L_0x0379:
            throw r0
        L_0x037a:
            r0 = r3
            r5 = r4
            r2 = r6
            r6 = r7
            r4 = 0
            goto L_0x0076
        L_0x0381:
            r3.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.http.HttpRequest.execute():com.google.api.client.http.HttpResponse");
    }

    @Beta
    public Future<HttpResponse> executeAsync() {
        return executeAsync(Executors.newFixedThreadPool(1, new ThreadFactoryBuilder().setDaemon(true).build()));
    }

    @Beta
    @Deprecated
    public BackOffPolicy getBackOffPolicy() {
        return this.backOffPolicy;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public HttpContent getContent() {
        return this.content;
    }

    public int getContentLoggingLimit() {
        return this.contentLoggingLimit;
    }

    public HttpEncoding getEncoding() {
        return this.encoding;
    }

    public boolean getFollowRedirects() {
        return this.followRedirects;
    }

    public HttpHeaders getHeaders() {
        return this.headers;
    }

    @Beta
    public HttpIOExceptionHandler getIOExceptionHandler() {
        return this.ioExceptionHandler;
    }

    public HttpExecuteInterceptor getInterceptor() {
        return this.executeInterceptor;
    }

    public int getNumberOfRetries() {
        return this.numRetries;
    }

    public final ObjectParser getParser() {
        return this.objectParser;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public String getRequestMethod() {
        return this.requestMethod;
    }

    public HttpHeaders getResponseHeaders() {
        return this.responseHeaders;
    }

    public HttpResponseInterceptor getResponseInterceptor() {
        return this.responseInterceptor;
    }

    public boolean getResponseReturnRawInputStream() {
        return this.responseReturnRawInputStream;
    }

    @Beta
    @Deprecated
    public boolean getRetryOnExecuteIOException() {
        return this.retryOnExecuteIOException;
    }

    public Sleeper getSleeper() {
        return this.sleeper;
    }

    public boolean getSuppressUserAgentSuffix() {
        return this.suppressUserAgentSuffix;
    }

    public boolean getThrowExceptionOnExecuteError() {
        return this.throwExceptionOnExecuteError;
    }

    public HttpTransport getTransport() {
        return this.transport;
    }

    public HttpUnsuccessfulResponseHandler getUnsuccessfulResponseHandler() {
        return this.unsuccessfulResponseHandler;
    }

    public GenericUrl getUrl() {
        return this.url;
    }

    public int getWriteTimeout() {
        return this.writeTimeout;
    }

    public boolean handleRedirect(int i2, HttpHeaders httpHeaders) {
        String location = httpHeaders.getLocation();
        if (!getFollowRedirects() || !HttpStatusCodes.isRedirect(i2) || location == null) {
            return false;
        }
        setUrl(new GenericUrl(this.url.toURL(location)));
        if (i2 == 303) {
            setRequestMethod(HttpMethods.GET);
            setContent((HttpContent) null);
        }
        this.headers.setAuthorization((String) null);
        this.headers.setIfMatch((String) null);
        this.headers.setIfNoneMatch((String) null);
        this.headers.setIfModifiedSince((String) null);
        this.headers.setIfUnmodifiedSince((String) null);
        this.headers.setIfRange((String) null);
        return true;
    }

    public boolean isCurlLoggingEnabled() {
        return this.curlLoggingEnabled;
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled;
    }

    @Beta
    @Deprecated
    public HttpRequest setBackOffPolicy(BackOffPolicy backOffPolicy2) {
        this.backOffPolicy = backOffPolicy2;
        return this;
    }

    public HttpRequest setConnectTimeout(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        this.connectTimeout = i2;
        return this;
    }

    public HttpRequest setContent(HttpContent httpContent) {
        this.content = httpContent;
        return this;
    }

    public HttpRequest setContentLoggingLimit(int i2) {
        Preconditions.checkArgument(i2 >= 0, "The content logging limit must be non-negative.");
        this.contentLoggingLimit = i2;
        return this;
    }

    public HttpRequest setCurlLoggingEnabled(boolean z2) {
        this.curlLoggingEnabled = z2;
        return this;
    }

    public HttpRequest setEncoding(HttpEncoding httpEncoding) {
        this.encoding = httpEncoding;
        return this;
    }

    public HttpRequest setFollowRedirects(boolean z2) {
        this.followRedirects = z2;
        return this;
    }

    public HttpRequest setHeaders(HttpHeaders httpHeaders) {
        this.headers = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    @Beta
    public HttpRequest setIOExceptionHandler(HttpIOExceptionHandler httpIOExceptionHandler) {
        this.ioExceptionHandler = httpIOExceptionHandler;
        return this;
    }

    public HttpRequest setInterceptor(HttpExecuteInterceptor httpExecuteInterceptor) {
        this.executeInterceptor = httpExecuteInterceptor;
        return this;
    }

    public HttpRequest setLoggingEnabled(boolean z2) {
        this.loggingEnabled = z2;
        return this;
    }

    public HttpRequest setNumberOfRetries(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        this.numRetries = i2;
        return this;
    }

    public HttpRequest setParser(ObjectParser objectParser2) {
        this.objectParser = objectParser2;
        return this;
    }

    public HttpRequest setReadTimeout(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        this.readTimeout = i2;
        return this;
    }

    public HttpRequest setRequestMethod(String str) {
        Preconditions.checkArgument(str == null || HttpMediaType.matchesToken(str));
        this.requestMethod = str;
        return this;
    }

    public HttpRequest setResponseHeaders(HttpHeaders httpHeaders) {
        this.responseHeaders = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    public HttpRequest setResponseInterceptor(HttpResponseInterceptor httpResponseInterceptor) {
        this.responseInterceptor = httpResponseInterceptor;
        return this;
    }

    public HttpRequest setResponseReturnRawInputStream(boolean z2) {
        this.responseReturnRawInputStream = z2;
        return this;
    }

    @Beta
    @Deprecated
    public HttpRequest setRetryOnExecuteIOException(boolean z2) {
        this.retryOnExecuteIOException = z2;
        return this;
    }

    public HttpRequest setSleeper(Sleeper sleeper2) {
        this.sleeper = (Sleeper) Preconditions.checkNotNull(sleeper2);
        return this;
    }

    public HttpRequest setSuppressUserAgentSuffix(boolean z2) {
        this.suppressUserAgentSuffix = z2;
        return this;
    }

    public HttpRequest setThrowExceptionOnExecuteError(boolean z2) {
        this.throwExceptionOnExecuteError = z2;
        return this;
    }

    public HttpRequest setUnsuccessfulResponseHandler(HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler) {
        this.unsuccessfulResponseHandler = httpUnsuccessfulResponseHandler;
        return this;
    }

    public HttpRequest setUrl(GenericUrl genericUrl) {
        this.url = (GenericUrl) Preconditions.checkNotNull(genericUrl);
        return this;
    }

    public HttpRequest setWriteTimeout(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        this.writeTimeout = i2;
        return this;
    }

    @Beta
    public Future<HttpResponse> executeAsync(Executor executor) {
        FutureTask futureTask = new FutureTask(new Callable<HttpResponse>() {
            public HttpResponse call() {
                return HttpRequest.this.execute();
            }
        });
        executor.execute(futureTask);
        return futureTask;
    }
}
