package com.google.api.client.googleapis.json;

import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.Preconditions;

public class GoogleJsonResponseException extends HttpResponseException {
    private static final long serialVersionUID = 409811126989994864L;
    private final transient GoogleJsonError details;

    public GoogleJsonResponseException(HttpResponseException.Builder builder, GoogleJsonError googleJsonError) {
        super(builder);
        this.details = googleJsonError;
    }

    public static HttpResponse execute(JsonFactory jsonFactory, HttpRequest httpRequest) {
        Preconditions.checkNotNull(jsonFactory);
        boolean throwExceptionOnExecuteError = httpRequest.getThrowExceptionOnExecuteError();
        if (throwExceptionOnExecuteError) {
            httpRequest.setThrowExceptionOnExecuteError(false);
        }
        HttpResponse execute = httpRequest.execute();
        httpRequest.setThrowExceptionOnExecuteError(throwExceptionOnExecuteError);
        if (!throwExceptionOnExecuteError || execute.isSuccessStatusCode()) {
            return execute;
        }
        throw from(jsonFactory, execute);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080 A[SYNTHETIC, Splitter:B:34:0x0080] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0092 A[SYNTHETIC, Splitter:B:44:0x0092] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009a A[Catch:{ IOException -> 0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00a5 A[Catch:{ IOException -> 0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ab A[Catch:{ IOException -> 0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.api.client.googleapis.json.GoogleJsonResponseException from(com.google.api.client.json.JsonFactory r5, com.google.api.client.http.HttpResponse r6) {
        /*
            com.google.api.client.http.HttpResponseException$Builder r0 = new com.google.api.client.http.HttpResponseException$Builder
            int r1 = r6.getStatusCode()
            java.lang.String r2 = r6.getStatusMessage()
            com.google.api.client.http.HttpHeaders r3 = r6.getHeaders()
            r0.<init>(r1, r2, r3)
            com.google.api.client.util.Preconditions.checkNotNull(r5)
            r1 = 0
            boolean r2 = r6.isSuccessStatusCode()     // Catch:{ IOException -> 0x00af }
            if (r2 != 0) goto L_0x00b2
            java.lang.String r2 = "application/json; charset=UTF-8"
            java.lang.String r3 = r6.getContentType()     // Catch:{ IOException -> 0x00af }
            boolean r2 = com.google.api.client.http.HttpMediaType.equalsIgnoreParameters(r2, r3)     // Catch:{ IOException -> 0x00af }
            if (r2 == 0) goto L_0x00b2
            java.io.InputStream r2 = r6.getContent()     // Catch:{ IOException -> 0x00af }
            if (r2 == 0) goto L_0x00b2
            java.io.InputStream r2 = r6.getContent()     // Catch:{ IOException -> 0x008a, all -> 0x0086 }
            com.google.api.client.json.JsonParser r5 = r5.createJsonParser((java.io.InputStream) r2)     // Catch:{ IOException -> 0x008a, all -> 0x0086 }
            com.google.api.client.json.JsonToken r2 = r5.getCurrentToken()     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            if (r2 != 0) goto L_0x0047
            com.google.api.client.json.JsonToken r2 = r5.nextToken()     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            goto L_0x0047
        L_0x0040:
            r2 = move-exception
            r3 = r1
            goto L_0x00a3
        L_0x0044:
            r2 = move-exception
            r3 = r1
            goto L_0x008d
        L_0x0047:
            if (r2 == 0) goto L_0x007d
            java.lang.String r2 = "error"
            r5.skipToKey((java.lang.String) r2)     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            com.google.api.client.json.JsonToken r2 = r5.getCurrentToken()     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            com.google.api.client.json.JsonToken r3 = com.google.api.client.json.JsonToken.VALUE_STRING     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            if (r2 != r3) goto L_0x005b
            java.lang.String r2 = r5.getText()     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            goto L_0x007e
        L_0x005b:
            com.google.api.client.json.JsonToken r2 = r5.getCurrentToken()     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            com.google.api.client.json.JsonToken r3 = com.google.api.client.json.JsonToken.START_OBJECT     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            if (r2 != r3) goto L_0x007d
            java.lang.Class<com.google.api.client.googleapis.json.GoogleJsonError> r2 = com.google.api.client.googleapis.json.GoogleJsonError.class
            java.lang.Object r2 = r5.parseAndClose(r2)     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            com.google.api.client.googleapis.json.GoogleJsonError r2 = (com.google.api.client.googleapis.json.GoogleJsonError) r2     // Catch:{ IOException -> 0x0044, all -> 0x0040 }
            java.lang.String r1 = r2.toPrettyString()     // Catch:{ IOException -> 0x0078, all -> 0x0073 }
            r4 = r2
            r2 = r1
            r1 = r4
            goto L_0x007e
        L_0x0073:
            r3 = move-exception
            r4 = r3
            r3 = r2
            r2 = r4
            goto L_0x00a3
        L_0x0078:
            r3 = move-exception
            r4 = r3
            r3 = r2
            r2 = r4
            goto L_0x008d
        L_0x007d:
            r2 = r1
        L_0x007e:
            if (r1 != 0) goto L_0x00ba
            r5.close()     // Catch:{ IOException -> 0x0084 }
            goto L_0x00ba
        L_0x0084:
            r5 = move-exception
            goto L_0x00b7
        L_0x0086:
            r2 = move-exception
            r5 = r1
            r3 = r5
            goto L_0x00a3
        L_0x008a:
            r2 = move-exception
            r5 = r1
            r3 = r5
        L_0x008d:
            r2.printStackTrace()     // Catch:{ all -> 0x00a2 }
            if (r5 != 0) goto L_0x009a
            r6.ignore()     // Catch:{ IOException -> 0x0096 }
            goto L_0x009f
        L_0x0096:
            r5 = move-exception
            r2 = r1
            r1 = r3
            goto L_0x00b7
        L_0x009a:
            if (r3 != 0) goto L_0x009f
            r5.close()     // Catch:{ IOException -> 0x0096 }
        L_0x009f:
            r2 = r1
            r1 = r3
            goto L_0x00ba
        L_0x00a2:
            r2 = move-exception
        L_0x00a3:
            if (r5 == 0) goto L_0x00ab
            if (r3 != 0) goto L_0x00ae
            r5.close()     // Catch:{ IOException -> 0x0096 }
            goto L_0x00ae
        L_0x00ab:
            r6.ignore()     // Catch:{ IOException -> 0x0096 }
        L_0x00ae:
            throw r2     // Catch:{ IOException -> 0x0096 }
        L_0x00af:
            r5 = move-exception
            r2 = r1
            goto L_0x00b7
        L_0x00b2:
            java.lang.String r2 = r6.parseAsString()     // Catch:{ IOException -> 0x00af }
            goto L_0x00ba
        L_0x00b7:
            r5.printStackTrace()
        L_0x00ba:
            java.lang.StringBuilder r5 = com.google.api.client.http.HttpResponseException.computeMessageBuffer(r6)
            boolean r6 = com.google.api.client.util.Strings.isNullOrEmpty(r2)
            if (r6 != 0) goto L_0x00cf
            java.lang.String r6 = com.google.api.client.util.StringUtils.LINE_SEPARATOR
            r5.append(r6)
            r5.append(r2)
            r0.setContent(r2)
        L_0x00cf:
            java.lang.String r5 = r5.toString()
            r0.setMessage(r5)
            com.google.api.client.googleapis.json.GoogleJsonResponseException r5 = new com.google.api.client.googleapis.json.GoogleJsonResponseException
            r5.<init>(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.json.GoogleJsonResponseException.from(com.google.api.client.json.JsonFactory, com.google.api.client.http.HttpResponse):com.google.api.client.googleapis.json.GoogleJsonResponseException");
    }

    public final GoogleJsonError getDetails() {
        return this.details;
    }
}
