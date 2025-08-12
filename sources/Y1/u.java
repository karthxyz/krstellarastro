package Y1;

import C0.m;
import W1.c;

public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    public static final m f6208a;

    /* renamed from: b  reason: collision with root package name */
    public static final c[] f6209b = new c[600];

    /* JADX WARNING: Removed duplicated region for block: B:11:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x01d4 A[SYNTHETIC] */
    static {
        /*
            C0.m r0 = new C0.m
            r0.<init>()
            f6208a = r0
            java.lang.String r1 = "Continue"
            r2 = 100
            r0.q(r2, r1)
            java.lang.String r1 = "Switching Protocols"
            r2 = 101(0x65, float:1.42E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Processing"
            r2 = 102(0x66, float:1.43E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "OK"
            r2 = 200(0xc8, float:2.8E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Created"
            r2 = 201(0xc9, float:2.82E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Accepted"
            r2 = 202(0xca, float:2.83E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Non Authoritative Information"
            r2 = 203(0xcb, float:2.84E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "No Content"
            r2 = 204(0xcc, float:2.86E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Reset Content"
            r2 = 205(0xcd, float:2.87E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Partial Content"
            r2 = 206(0xce, float:2.89E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Multi Status"
            r2 = 207(0xcf, float:2.9E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Multiple Choices"
            r2 = 300(0x12c, float:4.2E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Moved Permanently"
            r2 = 301(0x12d, float:4.22E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Moved Temporarily"
            r2 = 302(0x12e, float:4.23E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Found"
            r0.q(r2, r1)
            java.lang.String r1 = "See Other"
            r2 = 303(0x12f, float:4.25E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Not Modified"
            r2 = 304(0x130, float:4.26E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Use Proxy"
            r2 = 305(0x131, float:4.27E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Bad Request"
            r2 = 400(0x190, float:5.6E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Unauthorized"
            r2 = 401(0x191, float:5.62E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Payment Required"
            r2 = 402(0x192, float:5.63E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Forbidden"
            r2 = 403(0x193, float:5.65E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Not Found"
            r2 = 404(0x194, float:5.66E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Method Not Allowed"
            r2 = 405(0x195, float:5.68E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Not Acceptable"
            r2 = 406(0x196, float:5.69E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Proxy Authentication Required"
            r2 = 407(0x197, float:5.7E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Request Timeout"
            r2 = 408(0x198, float:5.72E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Conflict"
            r2 = 409(0x199, float:5.73E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Gone"
            r2 = 410(0x19a, float:5.75E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Length Required"
            r2 = 411(0x19b, float:5.76E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Precondition Failed"
            r2 = 412(0x19c, float:5.77E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Request Entity Too Large"
            r2 = 413(0x19d, float:5.79E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Request URI Too Large"
            r2 = 414(0x19e, float:5.8E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Unsupported Media Type"
            r2 = 415(0x19f, float:5.82E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Requested Range Not Satisfiable"
            r2 = 416(0x1a0, float:5.83E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Expectation Failed"
            r2 = 417(0x1a1, float:5.84E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Unprocessable Entity"
            r2 = 422(0x1a6, float:5.91E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Locked"
            r2 = 423(0x1a7, float:5.93E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Failed Dependency"
            r2 = 424(0x1a8, float:5.94E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Internal Server Error"
            r2 = 500(0x1f4, float:7.0E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Not Implemented"
            r2 = 501(0x1f5, float:7.02E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Bad Gateway"
            r2 = 502(0x1f6, float:7.03E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Service Unavailable"
            r2 = 503(0x1f7, float:7.05E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Gateway Timeout"
            r2 = 504(0x1f8, float:7.06E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "HTTP Version Not Supported"
            r2 = 505(0x1f9, float:7.08E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Insufficient Storage"
            r2 = 507(0x1fb, float:7.1E-43)
            r0.q(r2, r1)
            java.lang.String r1 = "Unknown"
            r2 = 999(0x3e7, float:1.4E-42)
            r0.q(r2, r1)
            r0 = 600(0x258, float:8.41E-43)
            W1.c[] r0 = new W1.c[r0]
            f6209b = r0
            W1.d r0 = Y1.x.f6224b
            int r0 = r0.s()
            r1 = 0
            r2 = r1
        L_0x015c:
            W1.c[] r3 = f6209b
            int r4 = r3.length
            if (r2 >= r4) goto L_0x01d7
            C0.m r4 = f6208a
            if (r2 < 0) goto L_0x0177
            java.lang.Object r4 = r4.f147d
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            int r5 = r4.size()
            if (r2 < r5) goto L_0x0170
            goto L_0x017a
        L_0x0170:
            java.lang.Object r4 = r4.get(r2)
            W1.d r4 = (W1.d) r4
            goto L_0x017b
        L_0x0177:
            r4.getClass()
        L_0x017a:
            r4 = 0
        L_0x017b:
            if (r4 != 0) goto L_0x017e
            goto L_0x01d4
        L_0x017e:
            int r5 = r0 + 5
            int r6 = r4.s()
            int r6 = r6 + r5
            int r6 = r6 + 2
            byte[] r7 = new byte[r6]
            W1.d r8 = Y1.x.f6224b
            r8.o(r1, r1, r7, r0)
            r8 = 32
            r7[r0] = r8
            int r9 = r0 + 1
            int r10 = r2 / 100
            int r10 = r10 + 48
            byte r10 = (byte) r10
            r7[r9] = r10
            int r9 = r0 + 2
            int r10 = r2 % 100
            r11 = 10
            int r10 = r10 / r11
            int r10 = r10 + 48
            byte r10 = (byte) r10
            r7[r9] = r10
            int r9 = r0 + 3
            int r10 = r2 % 10
            int r10 = r10 + 48
            byte r10 = (byte) r10
            r7[r9] = r10
            int r9 = r0 + 4
            r7[r9] = r8
            int r8 = r4.s()
            r4.o(r1, r5, r7, r8)
            int r8 = r4.s()
            int r8 = r8 + r5
            r5 = 13
            r7[r8] = r5
            int r5 = r0 + 6
            int r4 = r4.s()
            int r4 = r4 + r5
            r7[r4] = r11
            W1.h r4 = new W1.h
            r4.<init>(r7, r6, r1)
            r3[r2] = r4
        L_0x01d4:
            int r2 = r2 + 1
            goto L_0x015c
        L_0x01d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.u.<clinit>():void");
    }
}
