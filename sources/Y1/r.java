package Y1;

import C0.m;
import W1.d;
import com.google.api.client.http.HttpMethods;

public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final m f6184a;

    /* renamed from: b  reason: collision with root package name */
    public static final d f6185b;

    static {
        m mVar = new m();
        f6184a = mVar;
        mVar.q(1, HttpMethods.GET);
        mVar.q(2, HttpMethods.POST);
        f6185b = mVar.q(3, HttpMethods.HEAD);
        mVar.q(4, HttpMethods.PUT);
        mVar.q(5, HttpMethods.OPTIONS);
        mVar.q(6, HttpMethods.DELETE);
        mVar.q(7, HttpMethods.TRACE);
        mVar.q(8, HttpMethods.CONNECT);
        mVar.q(9, "MOVE");
    }
}
