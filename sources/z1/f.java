package z1;

import com.google.api.client.http.HttpMethods;

public final class f extends e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6758c;

    public /* synthetic */ f(int i2) {
        this.f6758c = i2;
    }

    public final String getMethod() {
        switch (this.f6758c) {
            case 0:
                return HttpMethods.POST;
            default:
                return HttpMethods.PUT;
        }
    }
}
