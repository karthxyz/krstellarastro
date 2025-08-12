package com.google.api.client.http;

import M0.d;
import M0.f;
import M0.g;
import M0.i;
import M0.l;
import M0.q;
import M0.s;
import O0.a;
import O0.b;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import t0.C0402G;

@Beta
public class OpenCensusUtils {
    public static final String SPAN_NAME_HTTP_REQUEST_EXECUTE = ("Sent." + HttpRequest.class.getName() + ".execute");
    private static final AtomicLong idGenerator = new AtomicLong();
    private static volatile boolean isRecordEvent = true;
    private static final Logger logger = Logger.getLogger(OpenCensusUtils.class.getName());
    @VisibleForTesting
    static volatile b propagationTextFormat;
    @VisibleForTesting
    static volatile a propagationTextFormatSetter;
    private static final q tracer = q.f1723a;

    /* JADX WARNING: type inference failed for: r0v18, types: [O0.b, java.lang.Object] */
    static {
        s.f1726b.getClass();
        propagationTextFormat = null;
        propagationTextFormatSetter = null;
        try {
            propagationTextFormat = new Object();
            propagationTextFormatSetter = new a() {
                public void put(HttpHeaders httpHeaders, String str, String str2) {
                    httpHeaders.set(str, (Object) str2);
                }
            };
        } catch (Exception e2) {
            logger.log(Level.WARNING, "Cannot initialize default OpenCensus HTTP propagation text format.", e2);
        }
        try {
            N0.a aVar = (N0.a) s.f1726b.f1719a.f101d;
            ImmutableList of = ImmutableList.of(SPAN_NAME_HTTP_REQUEST_EXECUTE);
            aVar.getClass();
            C0402G.d(of, "spanNames");
            synchronized (aVar.f1727e) {
                aVar.f1727e.addAll(of);
            }
        } catch (Exception e3) {
            logger.log(Level.WARNING, "Cannot register default OpenCensus span names for collection.", e3);
        }
    }

    private OpenCensusUtils() {
    }

    public static f getEndSpanOptions(Integer num) {
        l lVar;
        M0.a aVar = f.f1700a;
        Boolean bool = Boolean.FALSE;
        if (num != null) {
            if (!HttpStatusCodes.isSuccess(num.intValue())) {
                int intValue = num.intValue();
                if (intValue == 400) {
                    lVar = l.f1712f;
                } else if (intValue == 401) {
                    lVar = l.f1714i;
                } else if (intValue == 403) {
                    lVar = l.f1713h;
                } else if (intValue == 404) {
                    lVar = l.g;
                } else if (intValue == 412) {
                    lVar = l.f1715j;
                } else if (intValue == 500) {
                    lVar = l.f1716k;
                }
            } else {
                lVar = l.f1710d;
            }
            return new M0.a(bool.booleanValue(), lVar);
        }
        lVar = l.f1711e;
        return new M0.a(bool.booleanValue(), lVar);
    }

    public static q getTracer() {
        return tracer;
    }

    public static boolean isRecordEvent() {
        return isRecordEvent;
    }

    public static void propagateTracingContext(i iVar, HttpHeaders httpHeaders) {
        boolean z2;
        boolean z3 = false;
        if (iVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "span should not be null.");
        if (httpHeaders != null) {
            z3 = true;
        }
        Preconditions.checkArgument(z3, "headers should not be null.");
        if (propagationTextFormat != null && propagationTextFormatSetter != null && !iVar.equals(d.f1696c)) {
            propagationTextFormat.a(iVar.f1706a, httpHeaders, propagationTextFormatSetter);
        }
    }

    @VisibleForTesting
    public static void recordMessageEvent(i iVar, long j2, g gVar) {
        boolean z2;
        if (iVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "span should not be null.");
        idGenerator.getAndIncrement();
        C0402G.d(gVar, "type");
        ((d) iVar).getClass();
    }

    public static void recordReceivedMessageEvent(i iVar, long j2) {
        recordMessageEvent(iVar, j2, g.f1702d);
    }

    public static void recordSentMessageEvent(i iVar, long j2) {
        recordMessageEvent(iVar, j2, g.f1701c);
    }

    public static void setIsRecordEvent(boolean z2) {
        isRecordEvent = z2;
    }

    public static void setPropagationTextFormat(b bVar) {
        propagationTextFormat = bVar;
    }

    public static void setPropagationTextFormatSetter(a aVar) {
        propagationTextFormatSetter = aVar;
    }
}
