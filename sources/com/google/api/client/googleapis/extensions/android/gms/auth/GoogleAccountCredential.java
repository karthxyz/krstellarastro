package com.google.api.client.googleapis.extensions.android.gms.auth;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.auth.GooglePlayServicesAvailabilityException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.AccountPicker;
import com.google.api.client.googleapis.extensions.android.accounts.GoogleAccountManager;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpUnsuccessfulResponseHandler;
import com.google.api.client.util.BackOff;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Joiner;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import java.util.ArrayList;
import java.util.Collection;

@Beta
public class GoogleAccountCredential implements HttpRequestInitializer {
    private final GoogleAccountManager accountManager;
    private String accountName;
    private BackOff backOff;
    final Context context;
    final String scope;
    private Account selectedAccount;
    private Sleeper sleeper = Sleeper.DEFAULT;

    @Beta
    public class RequestHandler implements HttpExecuteInterceptor, HttpUnsuccessfulResponseHandler {
        boolean received401;
        String token;

        public RequestHandler() {
        }

        public boolean handleResponse(HttpRequest httpRequest, HttpResponse httpResponse, boolean z2) {
            try {
                if (httpResponse.getStatusCode() != 401 || this.received401) {
                    return false;
                }
                this.received401 = true;
                GoogleAuthUtil.clearToken(GoogleAccountCredential.this.context, this.token);
                return true;
            } catch (GoogleAuthException e2) {
                throw new GoogleAuthIOException(e2);
            }
        }

        public void intercept(HttpRequest httpRequest) {
            try {
                this.token = GoogleAccountCredential.this.getToken();
                HttpHeaders headers = httpRequest.getHeaders();
                headers.setAuthorization("Bearer " + this.token);
            } catch (GooglePlayServicesAvailabilityException e2) {
                throw new GooglePlayServicesAvailabilityIOException(e2);
            } catch (UserRecoverableAuthException e3) {
                throw new UserRecoverableAuthIOException(e3);
            } catch (GoogleAuthException e4) {
                throw new GoogleAuthIOException(e4);
            }
        }
    }

    public GoogleAccountCredential(Context context2, String str) {
        this.accountManager = new GoogleAccountManager(context2);
        this.context = context2;
        this.scope = str;
    }

    public static GoogleAccountCredential usingAudience(Context context2, String str) {
        Preconditions.checkArgument(str.length() != 0);
        return new GoogleAccountCredential(context2, "audience:".concat(str));
    }

    public static GoogleAccountCredential usingOAuth2(Context context2, Collection<String> collection) {
        Preconditions.checkArgument(collection != null && collection.iterator().hasNext());
        return new GoogleAccountCredential(context2, "oauth2: " + Joiner.on(' ').join(collection));
    }

    public final Account[] getAllAccounts() {
        return this.accountManager.getAccounts();
    }

    public BackOff getBackOff() {
        return this.backOff;
    }

    public final Context getContext() {
        return this.context;
    }

    public final GoogleAccountManager getGoogleAccountManager() {
        return this.accountManager;
    }

    public final String getScope() {
        return this.scope;
    }

    public final Account getSelectedAccount() {
        return this.selectedAccount;
    }

    public final String getSelectedAccountName() {
        return this.accountName;
    }

    public final Sleeper getSleeper() {
        return this.sleeper;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:3|4|5) */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r1 = r3.backOff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (r1 == null) goto L_0x0020;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0007 */
    /* JADX WARNING: Removed duplicated region for block: B:3:0x0007 A[LOOP:0: B:3:0x0007->B:14:0x0007, LOOP_START, SYNTHETIC, Splitter:B:3:0x0007] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getToken() {
        /*
            r3 = this;
            com.google.api.client.util.BackOff r0 = r3.backOff
            if (r0 == 0) goto L_0x0007
            r0.reset()
        L_0x0007:
            android.content.Context r0 = r3.context     // Catch:{ IOException -> 0x0012 }
            java.lang.String r1 = r3.accountName     // Catch:{ IOException -> 0x0012 }
            java.lang.String r2 = r3.scope     // Catch:{ IOException -> 0x0012 }
            java.lang.String r0 = com.google.android.gms.auth.GoogleAuthUtil.getToken((android.content.Context) r0, (java.lang.String) r1, (java.lang.String) r2)     // Catch:{ IOException -> 0x0012 }
            return r0
        L_0x0012:
            r0 = move-exception
            com.google.api.client.util.BackOff r1 = r3.backOff     // Catch:{ InterruptedException -> 0x0007 }
            if (r1 == 0) goto L_0x0020
            com.google.api.client.util.Sleeper r2 = r3.sleeper     // Catch:{ InterruptedException -> 0x0007 }
            boolean r1 = com.google.api.client.util.BackOffUtils.next(r2, r1)     // Catch:{ InterruptedException -> 0x0007 }
            if (r1 == 0) goto L_0x0020
            goto L_0x0007
        L_0x0020:
            throw r0     // Catch:{ InterruptedException -> 0x0007 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential.getToken():java.lang.String");
    }

    public void initialize(HttpRequest httpRequest) {
        RequestHandler requestHandler = new RequestHandler();
        httpRequest.setInterceptor(requestHandler);
        httpRequest.setUnsuccessfulResponseHandler(requestHandler);
    }

    public final Intent newChooseAccountIntent() {
        return AccountPicker.newChooseAccountIntent(this.selectedAccount, (ArrayList<Account>) null, new String[]{"com.google"}, true, (String) null, (String) null, (String[]) null, (Bundle) null);
    }

    public GoogleAccountCredential setBackOff(BackOff backOff2) {
        this.backOff = backOff2;
        return this;
    }

    public final GoogleAccountCredential setSelectedAccount(Account account) {
        this.selectedAccount = account;
        this.accountName = account == null ? null : account.name;
        return this;
    }

    public final GoogleAccountCredential setSelectedAccountName(String str) {
        Account accountByName = this.accountManager.getAccountByName(str);
        this.selectedAccount = accountByName;
        if (accountByName == null) {
            str = null;
        }
        this.accountName = str;
        return this;
    }

    public final GoogleAccountCredential setSleeper(Sleeper sleeper2) {
        this.sleeper = (Sleeper) Preconditions.checkNotNull(sleeper2);
        return this;
    }
}
