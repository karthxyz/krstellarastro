package com.google.api.client.testing.http.apache;

import E1.C0493a;
import E1.C0496d;
import G1.C0502b;
import O1.g;
import S1.c;
import T1.d;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import u1.e;
import v1.C0574a;
import v1.k;
import v1.m;
import x1.a;
import x1.i;
import x1.j;
import x1.l;
import x1.n;

@Beta
public class MockHttpClient extends g {
    int responseCode;

    public MockHttpClient() {
        e.c();
        throw null;
    }

    public l createClientRequestDirector(T1.e eVar, C0493a aVar, C0574a aVar2, C0496d dVar, C0502b bVar, d dVar2, i iVar, j jVar, a aVar3, a aVar4, n nVar, c cVar) {
        return new l() {
            @Beta
            public k execute(v1.g gVar, v1.i iVar, T1.c cVar) {
                return new org.apache.http.message.d(m.g, MockHttpClient.this.responseCode);
            }
        };
    }

    public final int getResponseCode() {
        return this.responseCode;
    }

    public MockHttpClient setResponseCode(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        this.responseCode = i2;
        return this;
    }
}
