package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.E;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.LifecycleActivity;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import com.google.android.gms.common.api.internal.zada;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.signin.SignInOptions;
import com.google.android.gms.signin.zad;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import p.C0384k;

@Deprecated
public abstract class GoogleApiClient {
    @KeepForSdk
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final int SIGN_IN_MODE_OPTIONAL = 2;
    public static final int SIGN_IN_MODE_REQUIRED = 1;
    /* access modifiers changed from: private */
    @GuardedBy("allClients")
    public static final Set zaa = Collections.newSetFromMap(new WeakHashMap());

    @Deprecated
    public static final class Builder {
        private Account zaa;
        private final Set zab;
        private final Set zac;
        private int zad;
        private View zae;
        private String zaf;
        private String zag;
        private final Map zah;
        private final Context zai;
        private final Map zaj;
        private LifecycleActivity zak;
        private int zal;
        private OnConnectionFailedListener zam;
        private Looper zan;
        private GoogleApiAvailability zao;
        private Api.AbstractClientBuilder zap;
        private final ArrayList zaq;
        private final ArrayList zar;

        /* JADX WARNING: type inference failed for: r0v2, types: [java.util.Map, p.k] */
        /* JADX WARNING: type inference failed for: r0v3, types: [java.util.Map, p.k] */
        public Builder(Context context) {
            this.zab = new HashSet();
            this.zac = new HashSet();
            this.zah = new C0384k();
            this.zaj = new C0384k();
            this.zal = -1;
            this.zao = GoogleApiAvailability.getInstance();
            this.zap = zad.zac;
            this.zaq = new ArrayList();
            this.zar = new ArrayList();
            this.zai = context;
            this.zan = context.getMainLooper();
            this.zaf = context.getPackageName();
            this.zag = context.getClass().getName();
        }

        private final void zab(Api api, Api.ApiOptions apiOptions, Scope... scopeArr) {
            HashSet hashSet = new HashSet(((Api.BaseClientBuilder) Preconditions.checkNotNull(api.zac(), "Base client builder must not be null")).getImpliedScopes(apiOptions));
            for (Scope add : scopeArr) {
                hashSet.add(add);
            }
            this.zah.put(api, new zab(hashSet));
        }

        @CanIgnoreReturnValue
        public Builder addApi(Api<? extends Api.ApiOptions.NotRequiredOptions> api) {
            Preconditions.checkNotNull(api, "Api must not be null");
            this.zaj.put(api, (Object) null);
            List<Scope> impliedScopes = ((Api.BaseClientBuilder) Preconditions.checkNotNull(api.zac(), "Base client builder must not be null")).getImpliedScopes(null);
            this.zac.addAll(impliedScopes);
            this.zab.addAll(impliedScopes);
            return this;
        }

        @CanIgnoreReturnValue
        public <O extends Api.ApiOptions.HasOptions> Builder addApiIfAvailable(Api<O> api, O o2, Scope... scopeArr) {
            Preconditions.checkNotNull(api, "Api must not be null");
            Preconditions.checkNotNull(o2, "Null options are not permitted for this Api");
            this.zaj.put(api, o2);
            zab(api, o2, scopeArr);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addConnectionCallbacks(ConnectionCallbacks connectionCallbacks) {
            Preconditions.checkNotNull(connectionCallbacks, "Listener must not be null");
            this.zaq.add(connectionCallbacks);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener) {
            Preconditions.checkNotNull(onConnectionFailedListener, "Listener must not be null");
            this.zar.add(onConnectionFailedListener);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addScope(Scope scope) {
            Preconditions.checkNotNull(scope, "Scope must not be null");
            this.zab.add(scope);
            return this;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: com.google.android.gms.common.api.Api} */
        /* JADX WARNING: type inference failed for: r12v0, types: [java.util.Map, p.k] */
        /* JADX WARNING: type inference failed for: r15v0, types: [java.util.Map, p.f, p.k] */
        /* JADX WARNING: Multi-variable type inference failed */
        @com.google.errorprone.annotations.ResultIgnorabilityUnspecified
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.google.android.gms.common.api.GoogleApiClient build() {
            /*
                r22 = this;
                r1 = r22
                r0 = 0
                java.util.Map r2 = r1.zaj
                boolean r2 = r2.isEmpty()
                r3 = 1
                r2 = r2 ^ r3
                java.lang.String r4 = "must call addApi() to add at least one API"
                com.google.android.gms.common.internal.Preconditions.checkArgument(r2, r4)
                com.google.android.gms.common.internal.ClientSettings r2 = r22.zaa()
                java.util.Map r4 = r2.zad()
                p.f r12 = new p.f
                r12.<init>()
                p.f r15 = new p.f
                r15.<init>()
                java.util.ArrayList r14 = new java.util.ArrayList
                r14.<init>()
                java.util.Map r5 = r1.zaj
                java.util.Set r5 = r5.keySet()
                java.util.Iterator r13 = r5.iterator()
                r5 = 0
                r17 = r0
                r16 = r5
            L_0x0036:
                boolean r5 = r13.hasNext()
                if (r5 == 0) goto L_0x00b3
                java.lang.Object r5 = r13.next()
                r11 = r5
                com.google.android.gms.common.api.Api r11 = (com.google.android.gms.common.api.Api) r11
                java.util.Map r5 = r1.zaj
                java.lang.Object r18 = r5.get(r11)
                java.lang.Object r5 = r4.get(r11)
                if (r5 == 0) goto L_0x0051
                r5 = r3
                goto L_0x0052
            L_0x0051:
                r5 = r0
            L_0x0052:
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
                r12.put(r11, r6)
                com.google.android.gms.common.api.internal.zat r10 = new com.google.android.gms.common.api.internal.zat
                r10.<init>(r11, r5)
                r14.add(r10)
                com.google.android.gms.common.api.Api$AbstractClientBuilder r5 = r11.zaa()
                java.lang.Object r5 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
                r19 = r5
                com.google.android.gms.common.api.Api$AbstractClientBuilder r19 = (com.google.android.gms.common.api.Api.AbstractClientBuilder) r19
                android.content.Context r6 = r1.zai
                android.os.Looper r7 = r1.zan
                r5 = r19
                r8 = r2
                r9 = r18
                r20 = r10
                r21 = r11
                r11 = r20
                com.google.android.gms.common.api.Api$Client r5 = r5.buildClient((android.content.Context) r6, (android.os.Looper) r7, (com.google.android.gms.common.internal.ClientSettings) r8, r9, (com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks) r10, (com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener) r11)
                com.google.android.gms.common.api.Api$AnyClientKey r6 = r21.zab()
                r15.put(r6, r5)
                int r6 = r19.getPriority()
                if (r6 != r3) goto L_0x0094
                if (r18 == 0) goto L_0x0092
                r17 = r3
                goto L_0x0094
            L_0x0092:
                r17 = r0
            L_0x0094:
                boolean r5 = r5.providesSignIn()
                if (r5 == 0) goto L_0x0036
                if (r16 != 0) goto L_0x009f
                r16 = r21
                goto L_0x0036
            L_0x009f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = r21.zad()
                java.lang.String r3 = r16.zad()
                java.lang.String r4 = " cannot be used with "
                java.lang.String r2 = com.google.common.math.a.h(r2, r4, r3)
                r0.<init>(r2)
                throw r0
            L_0x00b3:
                if (r16 == 0) goto L_0x00f3
                if (r17 != 0) goto L_0x00e1
                android.accounts.Account r4 = r1.zaa
                if (r4 != 0) goto L_0x00bd
                r4 = r3
                goto L_0x00be
            L_0x00bd:
                r4 = r0
            L_0x00be:
                java.lang.String r5 = r16.zad()
                java.lang.Object[] r6 = new java.lang.Object[r3]
                r6[r0] = r5
                java.lang.String r5 = "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead"
                com.google.android.gms.common.internal.Preconditions.checkState(r4, r5, r6)
                java.util.Set r4 = r1.zab
                java.util.Set r5 = r1.zac
                boolean r4 = r4.equals(r5)
                java.lang.String r5 = r16.zad()
                java.lang.Object[] r6 = new java.lang.Object[r3]
                r6[r0] = r5
                java.lang.String r0 = "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead."
                com.google.android.gms.common.internal.Preconditions.checkState(r4, r0, r6)
                goto L_0x00f3
            L_0x00e1:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = r16.zad()
                java.lang.String r3 = "With using "
                java.lang.String r4 = ", GamesOptions can only be specified within GoogleSignInOptions.Builder"
                java.lang.String r2 = A.a.s(r3, r2, r4)
                r0.<init>(r2)
                throw r0
            L_0x00f3:
                java.util.Collection r0 = r15.values()
                int r17 = com.google.android.gms.common.api.internal.zabe.zad(r0, r3)
                android.content.Context r6 = r1.zai
                com.google.android.gms.common.api.internal.zabe r0 = new com.google.android.gms.common.api.internal.zabe
                java.util.concurrent.locks.ReentrantLock r7 = new java.util.concurrent.locks.ReentrantLock
                r7.<init>()
                android.os.Looper r8 = r1.zan
                com.google.android.gms.common.GoogleApiAvailability r10 = r1.zao
                com.google.android.gms.common.api.Api$AbstractClientBuilder r11 = r1.zap
                java.util.ArrayList r13 = r1.zaq
                java.util.ArrayList r3 = r1.zar
                int r4 = r1.zal
                r5 = r0
                r9 = r2
                r2 = r14
                r14 = r3
                r16 = r4
                r18 = r2
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                java.util.Set r2 = com.google.android.gms.common.api.GoogleApiClient.zaa
                monitor-enter(r2)
                java.util.Set r3 = com.google.android.gms.common.api.GoogleApiClient.zaa     // Catch:{ all -> 0x013a }
                r3.add(r0)     // Catch:{ all -> 0x013a }
                monitor-exit(r2)     // Catch:{ all -> 0x013a }
                int r2 = r1.zal
                if (r2 < 0) goto L_0x0139
                com.google.android.gms.common.api.internal.LifecycleActivity r2 = r1.zak
                com.google.android.gms.common.api.internal.zak r2 = com.google.android.gms.common.api.internal.zak.zaa(r2)
                int r3 = r1.zal
                com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener r4 = r1.zam
                r2.zad(r3, r0, r4)
            L_0x0139:
                return r0
            L_0x013a:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x013a }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.GoogleApiClient.Builder.build():com.google.android.gms.common.api.GoogleApiClient");
        }

        @CanIgnoreReturnValue
        public Builder enableAutoManage(E e2, int i2, OnConnectionFailedListener onConnectionFailedListener) {
            LifecycleActivity lifecycleActivity = new LifecycleActivity((Activity) e2);
            Preconditions.checkArgument(i2 >= 0, "clientId must be non-negative");
            this.zal = i2;
            this.zam = onConnectionFailedListener;
            this.zak = lifecycleActivity;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setAccountName(String str) {
            this.zaa = str == null ? null : new Account(str, "com.google");
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setGravityForPopups(int i2) {
            this.zad = i2;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHandler(Handler handler) {
            Preconditions.checkNotNull(handler, "Handler must not be null");
            this.zan = handler.getLooper();
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setViewForPopups(View view) {
            Preconditions.checkNotNull(view, "View must not be null");
            this.zae = view;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder useDefaultAccount() {
            setAccountName("<<default account>>");
            return this;
        }

        public final ClientSettings zaa() {
            SignInOptions signInOptions = SignInOptions.zaa;
            Map map = this.zaj;
            Api api = zad.zag;
            if (map.containsKey(api)) {
                signInOptions = (SignInOptions) this.zaj.get(api);
            }
            return new ClientSettings(this.zaa, this.zab, this.zah, this.zad, this.zae, this.zaf, this.zag, signInOptions, false);
        }

        @CanIgnoreReturnValue
        public <O extends Api.ApiOptions.HasOptions> Builder addApi(Api<O> api, O o2) {
            Preconditions.checkNotNull(api, "Api must not be null");
            Preconditions.checkNotNull(o2, "Null options are not permitted for this Api");
            this.zaj.put(api, o2);
            List<Scope> impliedScopes = ((Api.BaseClientBuilder) Preconditions.checkNotNull(api.zac(), "Base client builder must not be null")).getImpliedScopes(o2);
            this.zac.addAll(impliedScopes);
            this.zab.addAll(impliedScopes);
            return this;
        }

        @CanIgnoreReturnValue
        public <T extends Api.ApiOptions.NotRequiredOptions> Builder addApiIfAvailable(Api<? extends Api.ApiOptions.NotRequiredOptions> api, Scope... scopeArr) {
            Preconditions.checkNotNull(api, "Api must not be null");
            this.zaj.put(api, (Object) null);
            zab(api, (Api.ApiOptions) null, scopeArr);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder enableAutoManage(E e2, OnConnectionFailedListener onConnectionFailedListener) {
            enableAutoManage(e2, 0, onConnectionFailedListener);
            return this;
        }

        public Builder(Context context, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
            this(context);
            Preconditions.checkNotNull(connectionCallbacks, "Must provide a connected listener");
            this.zaq.add(connectionCallbacks);
            Preconditions.checkNotNull(onConnectionFailedListener, "Must provide a connection failed listener");
            this.zar.add(onConnectionFailedListener);
        }
    }

    @Deprecated
    public interface ConnectionCallbacks extends com.google.android.gms.common.api.internal.ConnectionCallbacks {
        public static final int CAUSE_NETWORK_LOST = 2;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;
    }

    @Deprecated
    public interface OnConnectionFailedListener extends com.google.android.gms.common.api.internal.OnConnectionFailedListener {
    }

    public static void dumpAll(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Set<GoogleApiClient> set = zaa;
        synchronized (set) {
            try {
                String str2 = str + "  ";
                int i2 = 0;
                for (GoogleApiClient dump : set) {
                    printWriter.append(str).append("GoogleApiClient#").println(i2);
                    dump.dump(str2, fileDescriptor, printWriter, strArr);
                    i2++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @KeepForSdk
    public static Set<GoogleApiClient> getAllClients() {
        Set<GoogleApiClient> set = zaa;
        synchronized (set) {
        }
        return set;
    }

    @ResultIgnorabilityUnspecified
    public abstract ConnectionResult blockingConnect();

    @ResultIgnorabilityUnspecified
    public abstract ConnectionResult blockingConnect(long j2, TimeUnit timeUnit);

    public abstract PendingResult<Status> clearDefaultAccountAndReconnect();

    public abstract void connect();

    public void connect(int i2) {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();

    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T t2) {
        throw new UnsupportedOperationException();
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T t2) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public <C extends Api.Client> C getClient(Api.AnyClientKey<C> anyClientKey) {
        throw new UnsupportedOperationException();
    }

    public abstract ConnectionResult getConnectionResult(Api<?> api);

    @KeepForSdk
    public Context getContext() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public Looper getLooper() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public boolean hasApi(Api<?> api) {
        throw new UnsupportedOperationException();
    }

    public abstract boolean hasConnectedApi(Api<?> api);

    public abstract boolean isConnected();

    public abstract boolean isConnecting();

    public abstract boolean isConnectionCallbacksRegistered(ConnectionCallbacks connectionCallbacks);

    public abstract boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener onConnectionFailedListener);

    @KeepForSdk
    public boolean maybeSignIn(SignInConnectionListener signInConnectionListener) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public void maybeSignOut() {
        throw new UnsupportedOperationException();
    }

    public abstract void reconnect();

    public abstract void registerConnectionCallbacks(ConnectionCallbacks connectionCallbacks);

    public abstract void registerConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener);

    @KeepForSdk
    public <L> ListenerHolder<L> registerListener(L l2) {
        throw new UnsupportedOperationException();
    }

    public abstract void stopAutoManage(E e2);

    public abstract void unregisterConnectionCallbacks(ConnectionCallbacks connectionCallbacks);

    public abstract void unregisterConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener);

    public void zao(zada zada) {
        throw new UnsupportedOperationException();
    }

    public void zap(zada zada) {
        throw new UnsupportedOperationException();
    }
}
