package com.google.api.client.googleapis.auth.oauth2;

import A.a;
import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.Beta;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessControlException;
import java.util.Locale;

@Beta
class DefaultCredentialProvider extends SystemEnvironmentProvider {
    static final String APP_ENGINE_CREDENTIAL_CLASS = "com.google.api.client.googleapis.extensions.appengine.auth.oauth2.AppIdentityCredential$AppEngineCredentialWrapper";
    static final String CLOUDSDK_CONFIG_DIRECTORY = "gcloud";
    static final String CLOUD_SHELL_ENV_VAR = "DEVSHELL_CLIENT_PORT";
    static final String CREDENTIAL_ENV_VAR = "GOOGLE_APPLICATION_CREDENTIALS";
    static final String HELP_PERMALINK = "https://developers.google.com/accounts/docs/application-default-credentials";
    static final String WELL_KNOWN_CREDENTIALS_FILE = "application_default_credentials.json";
    private GoogleCredential cachedCredential = null;
    private Environment detectedEnvironment = null;

    /* renamed from: com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$Environment[] r0 = com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.Environment.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment = r0
                com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$Environment r1 = com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.Environment.ENVIRONMENT_VARIABLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$Environment r1 = com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.Environment.WELL_KNOWN_FILE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$Environment r1 = com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.Environment.APP_ENGINE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$Environment r1 = com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.Environment.CLOUD_SHELL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$Environment r1 = com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.Environment.COMPUTE_ENGINE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.AnonymousClass1.<clinit>():void");
        }
    }

    public static class ComputeGoogleCredential extends GoogleCredential {
        private static final String TOKEN_SERVER_ENCODED_URL = (OAuth2Utils.getMetadataServerUrl() + "/computeMetadata/v1/instance/service-accounts/default/token");

        public ComputeGoogleCredential(HttpTransport httpTransport, JsonFactory jsonFactory) {
            super(new GoogleCredential.Builder().setTransport(httpTransport).setJsonFactory(jsonFactory).setTokenServerEncodedUrl(TOKEN_SERVER_ENCODED_URL));
        }

        public TokenResponse executeRefreshToken() {
            HttpRequest buildGetRequest = getTransport().createRequestFactory().buildGetRequest(new GenericUrl(getTokenServerEncodedUrl()));
            JsonObjectParser jsonObjectParser = new JsonObjectParser(getJsonFactory());
            buildGetRequest.setParser(jsonObjectParser);
            buildGetRequest.getHeaders().set("Metadata-Flavor", (Object) "Google");
            buildGetRequest.setThrowExceptionOnExecuteError(false);
            HttpResponse execute = buildGetRequest.execute();
            int statusCode = execute.getStatusCode();
            if (statusCode == 200) {
                InputStream content = execute.getContent();
                if (content != null) {
                    return (TokenResponse) jsonObjectParser.parseAndClose(content, execute.getContentCharset(), TokenResponse.class);
                }
                throw new IOException("Empty content from metadata token server request.");
            } else if (statusCode == 404) {
                throw new IOException(a.p("Error code ", statusCode, " trying to get security access token from Compute Engine metadata for the default service account. This may be because the virtual machine instance does not have permission scopes specified."));
            } else {
                String parseAsString = execute.parseAsString();
                throw new IOException("Unexpected Error code " + statusCode + " trying to get security access token from Compute Engine metadata for the default service account: " + parseAsString);
            }
        }
    }

    public enum Environment {
        UNKNOWN,
        ENVIRONMENT_VARIABLE,
        WELL_KNOWN_FILE,
        CLOUD_SHELL,
        APP_ENGINE,
        COMPUTE_ENGINE
    }

    private final Environment detectEnvironment(HttpTransport httpTransport) {
        return runningUsingEnvironmentVariable() ? Environment.ENVIRONMENT_VARIABLE : runningUsingWellKnownFile() ? Environment.WELL_KNOWN_FILE : useGAEStandardAPI() ? Environment.APP_ENGINE : runningOnCloudShell() ? Environment.CLOUD_SHELL : OAuth2Utils.runningOnComputeEngine(httpTransport, this) ? Environment.COMPUTE_ENGINE : Environment.UNKNOWN;
    }

    private final GoogleCredential getAppEngineCredential(HttpTransport httpTransport, JsonFactory jsonFactory) {
        try {
            return (GoogleCredential) forName(APP_ENGINE_CREDENTIAL_CLASS).getConstructor(new Class[]{HttpTransport.class, JsonFactory.class}).newInstance(new Object[]{httpTransport, jsonFactory});
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw ((IOException) OAuth2Utils.exceptionWithCause(new IOException("Application Default Credentials failed to create the Google App Engine service account credentials class com.google.api.client.googleapis.extensions.appengine.auth.oauth2.AppIdentityCredential$AppEngineCredentialWrapper. Check that the component 'google-api-client-appengine' is deployed."), e2));
        }
    }

    private GoogleCredential getCloudShellCredential(JsonFactory jsonFactory) {
        return new CloudShellCredential(Integer.parseInt(getEnv(CLOUD_SHELL_ENV_VAR)), jsonFactory);
    }

    private final GoogleCredential getComputeCredential(HttpTransport httpTransport, JsonFactory jsonFactory) {
        return new ComputeGoogleCredential(httpTransport, jsonFactory);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.google.api.client.googleapis.auth.oauth2.GoogleCredential getCredentialUsingEnvironmentVariable(com.google.api.client.http.HttpTransport r6, com.google.api.client.json.JsonFactory r7) {
        /*
            r5 = this;
            java.lang.String r0 = "Error reading credential file from environment variable GOOGLE_APPLICATION_CREDENTIALS, value '"
            java.lang.String r1 = "GOOGLE_APPLICATION_CREDENTIALS"
            java.lang.String r1 = r5.getEnv(r1)
            r2 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ IOException -> 0x001e }
            r3.<init>(r1)     // Catch:{ IOException -> 0x001e }
            com.google.api.client.googleapis.auth.oauth2.GoogleCredential r6 = com.google.api.client.googleapis.auth.oauth2.GoogleCredential.fromStream(r3, r6, r7)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r3.close()
            return r6
        L_0x0016:
            r6 = move-exception
            r2 = r3
            goto L_0x0043
        L_0x0019:
            r6 = move-exception
            r2 = r3
            goto L_0x001f
        L_0x001c:
            r6 = move-exception
            goto L_0x0043
        L_0x001e:
            r6 = move-exception
        L_0x001f:
            java.io.IOException r7 = new java.io.IOException     // Catch:{ all -> 0x001c }
            java.lang.String r3 = r6.getMessage()     // Catch:{ all -> 0x001c }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r4.<init>(r0)     // Catch:{ all -> 0x001c }
            r4.append(r1)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = "': "
            r4.append(r0)     // Catch:{ all -> 0x001c }
            r4.append(r3)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x001c }
            r7.<init>(r0)     // Catch:{ all -> 0x001c }
            java.lang.Throwable r6 = com.google.api.client.googleapis.auth.oauth2.OAuth2Utils.exceptionWithCause(r7, r6)     // Catch:{ all -> 0x001c }
            java.io.IOException r6 = (java.io.IOException) r6     // Catch:{ all -> 0x001c }
            throw r6     // Catch:{ all -> 0x001c }
        L_0x0043:
            if (r2 == 0) goto L_0x0048
            r2.close()
        L_0x0048:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.getCredentialUsingEnvironmentVariable(com.google.api.client.http.HttpTransport, com.google.api.client.json.JsonFactory):com.google.api.client.googleapis.auth.oauth2.GoogleCredential");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.google.api.client.googleapis.auth.oauth2.GoogleCredential getCredentialUsingWellKnownFile(com.google.api.client.http.HttpTransport r6, com.google.api.client.json.JsonFactory r7) {
        /*
            r5 = this;
            java.io.File r0 = r5.getWellKnownCredentialsFile()
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ IOException -> 0x001a }
            r2.<init>(r0)     // Catch:{ IOException -> 0x001a }
            com.google.api.client.googleapis.auth.oauth2.GoogleCredential r6 = com.google.api.client.googleapis.auth.oauth2.GoogleCredential.fromStream(r2, r6, r7)     // Catch:{ IOException -> 0x0015, all -> 0x0012 }
            r2.close()
            return r6
        L_0x0012:
            r6 = move-exception
            r1 = r2
            goto L_0x0034
        L_0x0015:
            r6 = move-exception
            r1 = r2
            goto L_0x001b
        L_0x0018:
            r6 = move-exception
            goto L_0x0034
        L_0x001a:
            r6 = move-exception
        L_0x001b:
            java.io.IOException r7 = new java.io.IOException     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = "Error reading credential file from location %s: %s"
            java.lang.String r6 = r6.getMessage()     // Catch:{ all -> 0x0018 }
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x0018 }
            r4 = 0
            r3[r4] = r0     // Catch:{ all -> 0x0018 }
            r0 = 1
            r3[r0] = r6     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = java.lang.String.format(r2, r3)     // Catch:{ all -> 0x0018 }
            r7.<init>(r6)     // Catch:{ all -> 0x0018 }
            throw r7     // Catch:{ all -> 0x0018 }
        L_0x0034:
            if (r1 == 0) goto L_0x0039
            r1.close()
        L_0x0039:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider.getCredentialUsingWellKnownFile(com.google.api.client.http.HttpTransport, com.google.api.client.json.JsonFactory):com.google.api.client.googleapis.auth.oauth2.GoogleCredential");
    }

    private final GoogleCredential getDefaultCredentialUnsynchronized(HttpTransport httpTransport, JsonFactory jsonFactory) {
        if (this.detectedEnvironment == null) {
            this.detectedEnvironment = detectEnvironment(httpTransport);
        }
        int i2 = AnonymousClass1.$SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment[this.detectedEnvironment.ordinal()];
        if (i2 == 1) {
            return getCredentialUsingEnvironmentVariable(httpTransport, jsonFactory);
        }
        if (i2 == 2) {
            return getCredentialUsingWellKnownFile(httpTransport, jsonFactory);
        }
        if (i2 == 3) {
            return getAppEngineCredential(httpTransport, jsonFactory);
        }
        if (i2 == 4) {
            return getCloudShellCredential(jsonFactory);
        }
        if (i2 != 5) {
            return null;
        }
        return getComputeCredential(httpTransport, jsonFactory);
    }

    private final File getWellKnownCredentialsFile() {
        return new File(getProperty("os.name", "").toLowerCase(Locale.US).indexOf("windows") >= 0 ? new File(new File(getEnv("APPDATA")), CLOUDSDK_CONFIG_DIRECTORY) : new File(new File(getProperty("user.home", ""), ".config"), CLOUDSDK_CONFIG_DIRECTORY), WELL_KNOWN_CREDENTIALS_FILE);
    }

    private boolean runningOnCloudShell() {
        return getEnv(CLOUD_SHELL_ENV_VAR) != null;
    }

    private boolean runningUsingEnvironmentVariable() {
        String env = getEnv(CREDENTIAL_ENV_VAR);
        if (!(env == null || env.length() == 0)) {
            try {
                File file = new File(env);
                if (file.exists() && !file.isDirectory()) {
                    return true;
                }
                throw new IOException("Error reading credential file from environment variable GOOGLE_APPLICATION_CREDENTIALS, value '" + env + "': File does not exist.");
            } catch (AccessControlException unused) {
            }
        }
        return false;
    }

    private boolean runningUsingWellKnownFile() {
        try {
            return fileExists(getWellKnownCredentialsFile());
        } catch (AccessControlException unused) {
            return false;
        }
    }

    private boolean useGAEStandardAPI() {
        try {
            try {
                Field field = forName("com.google.appengine.api.utils.SystemProperty").getField("environment");
                if (field.getType().getMethod("value", (Class[]) null).invoke(field.get((Object) null), (Object[]) null) != null) {
                    return true;
                }
                return false;
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException | InvocationTargetException e2) {
                throw ((RuntimeException) OAuth2Utils.exceptionWithCause(new RuntimeException(a.r("Unexpcted error trying to determine if runnning on Google App Engine: ", e2.getMessage())), e2));
            }
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public boolean fileExists(File file) {
        return file.exists() && !file.isDirectory();
    }

    public Class<?> forName(String str) {
        return Class.forName(str);
    }

    public final GoogleCredential getDefaultCredential(HttpTransport httpTransport, JsonFactory jsonFactory) {
        synchronized (this) {
            try {
                if (this.cachedCredential == null) {
                    this.cachedCredential = getDefaultCredentialUnsynchronized(httpTransport, jsonFactory);
                }
                GoogleCredential googleCredential = this.cachedCredential;
                if (googleCredential != null) {
                    return googleCredential;
                }
                throw new IOException("The Application Default Credentials are not available. They are available if running on Google App Engine, Google Compute Engine, or Google Cloud Shell. Otherwise, the environment variable GOOGLE_APPLICATION_CREDENTIALS must be defined pointing to a file defining the credentials. See https://developers.google.com/accounts/docs/application-default-credentials for more information.");
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public String getProperty(String str, String str2) {
        return System.getProperty(str, str2);
    }
}
