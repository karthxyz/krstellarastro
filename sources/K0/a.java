package K0;

import M0.c;
import M0.j;
import M0.r;
import O0.b;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedLongs;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class a extends b {

    /* renamed from: a  reason: collision with root package name */
    public static final List f1691a = Collections.singletonList("X-Cloud-Trace-Context");

    static {
        new r(r.f1724a);
    }

    public final void a(j jVar, Object obj, O0.a aVar) {
        Preconditions.checkNotNull(jVar, "spanContext");
        Preconditions.checkNotNull(aVar, "setter");
        Preconditions.checkNotNull(obj, "carrier");
        StringBuilder sb = new StringBuilder();
        jVar.getClass();
        char[] cArr = new char[32];
        c.b(cArr, 0);
        c.b(cArr, 16);
        sb.append(new String(cArr));
        sb.append(JsonPointer.SEPARATOR);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        byte[] bArr = new byte[8];
        byte b3 = (byte) ((int) 0);
        bArr[7] = b3;
        bArr[6] = b3;
        bArr[5] = b3;
        bArr[4] = b3;
        bArr[3] = b3;
        bArr[2] = b3;
        bArr[1] = b3;
        bArr[0] = b3;
        allocate.put(bArr);
        sb.append(UnsignedLongs.toString(allocate.getLong(0)));
        sb.append(";o=");
        sb.append("0");
        aVar.put(obj, "X-Cloud-Trace-Context", sb.toString());
    }
}
