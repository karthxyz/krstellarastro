package com.google.common.math;

import f1.g;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import n1.b;

public abstract /* synthetic */ class a {
    public static final boolean a(int i2) {
        if (i2 == 3 || i2 == 4 || i2 == 6) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ long b(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        if (i2 == 5) {
            return 4;
        }
        throw null;
    }

    public static double c(double d2, double d3, double d4) {
        return (Math.sin(d2) * d3) + d4;
    }

    public static double d(double d2, double d3, double d4, double d5) {
        return (d2 * d3) + d4 + d5;
    }

    public static float e(float f2, float f3, float f4, float f5) {
        return ((f2 - f3) * f4) + f5;
    }

    public static String f(String str, int i2, int i3, String str2) {
        return str + i2 + str2 + i3;
    }

    public static String g(String str, String str2) {
        return str + str2;
    }

    public static String h(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String i(StringBuilder sb, int i2, String str) {
        sb.append(i2);
        sb.append(str);
        return sb.toString();
    }

    public static String j(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static /* synthetic */ Iterator k() {
        try {
            return Arrays.asList(new b[]{new b()}).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static /* synthetic */ void l(int i2, String str) {
        if (i2 == 0) {
            NullPointerException nullPointerException = new NullPointerException(g.f(str));
            g.g(nullPointerException, g.class.getName());
            throw nullPointerException;
        }
    }

    public static /* synthetic */ void m(W0.g gVar) {
        if (gVar != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void n(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static Iterator o() {
        try {
            return Arrays.asList(new n1.a[]{new Object()}).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static /* synthetic */ String p(int i2) {
        switch (i2) {
            case 1:
                return "ENQUEUED";
            case 2:
                return "RUNNING";
            case 3:
                return "SUCCEEDED";
            case 4:
                return "FAILED";
            case 5:
                return "BLOCKED";
            case 6:
                return "CANCELLED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String q(int i2) {
        switch (i2) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String r(int i2) {
        if (i2 == 1) {
            return "FIXED";
        }
        if (i2 == 2) {
            return "WRAP_CONTENT";
        }
        if (i2 == 3) {
            return "MATCH_CONSTRAINT";
        }
        if (i2 == 4) {
            return "MATCH_PARENT";
        }
        throw null;
    }

    public static /* synthetic */ String s(int i2) {
        if (i2 == 1) {
            return "SUSPEND";
        }
        if (i2 != 2) {
            return i2 != 3 ? "null" : "DROP_LATEST";
        }
        return "DROP_OLDEST";
    }

    public static /* synthetic */ String t(int i2) {
        switch (i2) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String u(int i2) {
        switch (i2) {
            case 1:
                return "ENQUEUED";
            case 2:
                return "RUNNING";
            case 3:
                return "SUCCEEDED";
            case 4:
                return "FAILED";
            case 5:
                return "BLOCKED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String v(int i2) {
        switch (i2) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "HORIZONTAL_DIMENSION";
            case 3:
                return "VERTICAL_DIMENSION";
            case 4:
                return "LEFT";
            case 5:
                return "RIGHT";
            case 6:
                return "TOP";
            case 7:
                return "BOTTOM";
            case 8:
                return "BASELINE";
            default:
                return "null";
        }
    }
}
