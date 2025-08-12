package z1;

import com.google.api.client.http.HttpMethods;

public final class d extends g {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6757c;

    public /* synthetic */ d(int i2) {
        this.f6757c = i2;
    }

    public final String getMethod() {
        switch (this.f6757c) {
            case 0:
                return HttpMethods.DELETE;
            case 1:
                return HttpMethods.GET;
            case 2:
                return HttpMethods.HEAD;
            case 3:
                return HttpMethods.OPTIONS;
            default:
                return HttpMethods.TRACE;
        }
    }
}
