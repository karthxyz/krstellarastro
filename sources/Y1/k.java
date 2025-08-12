package Y1;

import com.google.api.client.http.HttpStatusCodes;
import java.io.IOException;

public final class k extends IOException {

    /* renamed from: c  reason: collision with root package name */
    public int f6146c;

    /* renamed from: d  reason: collision with root package name */
    public String f6147d;

    public k() {
        this.f6146c = HttpStatusCodes.STATUS_CODE_BAD_REQUEST;
        this.f6147d = null;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("HttpException(");
        stringBuffer.append(this.f6146c);
        stringBuffer.append(",");
        stringBuffer.append(this.f6147d);
        stringBuffer.append(",");
        stringBuffer.append(getCause());
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public k(int i2, String str) {
        this.f6146c = i2;
        this.f6147d = str;
    }
}
