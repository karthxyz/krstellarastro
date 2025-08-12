package com.google.api.client.auth.oauth2;

import com.google.api.client.http.HttpResponseException;

public class TokenResponseException extends HttpResponseException {
    private static final long serialVersionUID = 4020689092957439244L;
    private final transient TokenErrorResponse details;

    public TokenResponseException(HttpResponseException.Builder builder, TokenErrorResponse tokenErrorResponse) {
        super(builder);
        this.details = tokenErrorResponse;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.google.api.client.auth.oauth2.TokenErrorResponse} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: com.google.api.client.auth.oauth2.TokenErrorResponse} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: com.google.api.client.auth.oauth2.TokenErrorResponse} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v12, resolved type: java.lang.Object} */
    /* JADX WARNING: type inference failed for: r6v9, types: [com.google.api.client.auth.oauth2.TokenErrorResponse, com.google.api.client.json.GenericJson] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.api.client.auth.oauth2.TokenResponseException from(com.google.api.client.json.JsonFactory r6, com.google.api.client.http.HttpResponse r7) {
        /*
            com.google.api.client.http.HttpResponseException$Builder r0 = new com.google.api.client.http.HttpResponseException$Builder
            int r1 = r7.getStatusCode()
            java.lang.String r2 = r7.getStatusMessage()
            com.google.api.client.http.HttpHeaders r3 = r7.getHeaders()
            r0.<init>(r1, r2, r3)
            com.google.api.client.util.Preconditions.checkNotNull(r6)
            java.lang.String r1 = r7.getContentType()
            r2 = 0
            boolean r3 = r7.isSuccessStatusCode()     // Catch:{ IOException -> 0x004d }
            if (r3 != 0) goto L_0x0050
            if (r1 == 0) goto L_0x0050
            java.io.InputStream r3 = r7.getContent()     // Catch:{ IOException -> 0x004d }
            if (r3 == 0) goto L_0x0050
            java.lang.String r3 = "application/json; charset=UTF-8"
            boolean r1 = com.google.api.client.http.HttpMediaType.equalsIgnoreParameters(r3, r1)     // Catch:{ IOException -> 0x004d }
            if (r1 == 0) goto L_0x0050
            com.google.api.client.json.JsonObjectParser r1 = new com.google.api.client.json.JsonObjectParser     // Catch:{ IOException -> 0x004d }
            r1.<init>((com.google.api.client.json.JsonFactory) r6)     // Catch:{ IOException -> 0x004d }
            java.io.InputStream r6 = r7.getContent()     // Catch:{ IOException -> 0x004d }
            java.nio.charset.Charset r3 = r7.getContentCharset()     // Catch:{ IOException -> 0x004d }
            java.lang.Class<com.google.api.client.auth.oauth2.TokenErrorResponse> r4 = com.google.api.client.auth.oauth2.TokenErrorResponse.class
            java.lang.Object r6 = r1.parseAndClose((java.io.InputStream) r6, (java.nio.charset.Charset) r3, r4)     // Catch:{ IOException -> 0x004d }
            com.google.api.client.auth.oauth2.TokenErrorResponse r6 = (com.google.api.client.auth.oauth2.TokenErrorResponse) r6     // Catch:{ IOException -> 0x004d }
            java.lang.String r1 = r6.toPrettyString()     // Catch:{ IOException -> 0x004b }
            r2 = r6
            r6 = r1
            goto L_0x0054
        L_0x004b:
            r1 = move-exception
            goto L_0x0058
        L_0x004d:
            r1 = move-exception
            r6 = r2
            goto L_0x0058
        L_0x0050:
            java.lang.String r6 = r7.parseAsString()     // Catch:{ IOException -> 0x004d }
        L_0x0054:
            r5 = r2
            r2 = r6
            r6 = r5
            goto L_0x005b
        L_0x0058:
            r1.printStackTrace()
        L_0x005b:
            java.lang.StringBuilder r7 = com.google.api.client.http.HttpResponseException.computeMessageBuffer(r7)
            boolean r1 = com.google.api.client.util.Strings.isNullOrEmpty(r2)
            if (r1 != 0) goto L_0x0070
            java.lang.String r1 = com.google.api.client.util.StringUtils.LINE_SEPARATOR
            r7.append(r1)
            r7.append(r2)
            r0.setContent(r2)
        L_0x0070:
            java.lang.String r7 = r7.toString()
            r0.setMessage(r7)
            com.google.api.client.auth.oauth2.TokenResponseException r7 = new com.google.api.client.auth.oauth2.TokenResponseException
            r7.<init>(r0, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.auth.oauth2.TokenResponseException.from(com.google.api.client.json.JsonFactory, com.google.api.client.http.HttpResponse):com.google.api.client.auth.oauth2.TokenResponseException");
    }

    public final TokenErrorResponse getDetails() {
        return this.details;
    }
}
