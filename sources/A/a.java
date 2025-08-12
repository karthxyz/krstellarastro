package A;

import C0.m;
import M0.l;
import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.drive.zzjr;
import com.google.android.gms.internal.play_billing.zzep;
import java.util.Locale;
import s.f;

public abstract /* synthetic */ class a {
    public static boolean A(EditText editText) {
        return editText.getText().toString().isEmpty();
    }

    public static boolean B(EditText editText, String str) {
        return editText.getText().toString().equals(str);
    }

    public static String[] C(Button button, String str) {
        return button.getText().toString().split(str);
    }

    public static String[] D(TextView textView, String str, Context context, int i2) {
        textView.setText(str);
        return context.getResources().getStringArray(i2);
    }

    public static int E(EditText editText) {
        return Integer.valueOf(editText.getText().toString()).intValue();
    }

    public static /* synthetic */ String F(int i2) {
        switch (i2) {
            case 1:
                return "OK";
            case 2:
                return "CANCELLED";
            case 3:
                return "UNKNOWN";
            case 4:
                return "INVALID_ARGUMENT";
            case 5:
                return "DEADLINE_EXCEEDED";
            case 6:
                return "NOT_FOUND";
            case 7:
                return "ALREADY_EXISTS";
            case 8:
                return "PERMISSION_DENIED";
            case 9:
                return "RESOURCE_EXHAUSTED";
            case 10:
                return "FAILED_PRECONDITION";
            case 11:
                return "ABORTED";
            case 12:
                return "OUT_OF_RANGE";
            case 13:
                return "UNIMPLEMENTED";
            case 14:
                return "INTERNAL";
            case 15:
                return "UNAVAILABLE";
            case 16:
                return "DATA_LOSS";
            case 17:
                return "UNAUTHENTICATED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String G(int i2) {
        switch (i2) {
            case 1:
                return "OK";
            case 2:
                return "CANCELLED";
            case 3:
                return "UNKNOWN";
            case 4:
                return "INVALID_ARGUMENT";
            case 5:
                return "DEADLINE_EXCEEDED";
            case 6:
                return "NOT_FOUND";
            case 7:
                return "ALREADY_EXISTS";
            case 8:
                return "PERMISSION_DENIED";
            case 9:
                return "RESOURCE_EXHAUSTED";
            case 10:
                return "FAILED_PRECONDITION";
            case 11:
                return "ABORTED";
            case 12:
                return "OUT_OF_RANGE";
            case 13:
                return "UNIMPLEMENTED";
            case 14:
                return "INTERNAL";
            case 15:
                return "UNAVAILABLE";
            case 16:
                return "DATA_LOSS";
            case 17:
                return "UNAUTHENTICATED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String H(int i2) {
        if (i2 == 1) {
            return "NONE";
        }
        if (i2 != 2) {
            return i2 != 3 ? "null" : "REMOVING";
        }
        return "ADDING";
    }

    public static /* synthetic */ String I(int i2) {
        if (i2 == 1) {
            return "REMOVED";
        }
        if (i2 == 2) {
            return "VISIBLE";
        }
        if (i2 != 3) {
            return i2 != 4 ? "null" : "INVISIBLE";
        }
        return "GONE";
    }

    public static final void a(int i2, View view) {
        int i3;
        int d2 = f.d(i2);
        if (d2 != 0) {
            if (d2 == 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                }
                i3 = 0;
            } else if (d2 == 2) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                }
                i3 = 8;
            } else if (d2 == 3) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                i3 = 4;
            } else {
                return;
            }
            view.setVisibility(i3);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
            }
            viewGroup.removeView(view);
        }
    }

    public static int b(int i2) {
        if (i2 == 0) {
            return 2;
        }
        if (i2 == 4) {
            return 4;
        }
        if (i2 == 8) {
            return 3;
        }
        throw new IllegalArgumentException(n(i2, "Unknown visibility "));
    }

    public static int c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return b(view.getVisibility());
    }

    public static final l d(int i2) {
        return (l) l.f1709c.get(f.d(i2));
    }

    public static double e(double d2, double d3, double d4, double d5) {
        return ((d2 - d3) * d4) + d5;
    }

    public static double f(ContentValues contentValues, String str, double d2) {
        return contentValues.getAsDouble(str).doubleValue() * d2;
    }

    public static float g(String str, float f2) {
        return Float.valueOf(str).floatValue() + f2;
    }

    public static int h(int i2, int i3, int i4) {
        return zzep.zzC(i2) + i3 + i4;
    }

    public static int i(int i2, int i3, int i4, int i5) {
        return zzjr.zzad(i2) + i3 + i4 + i5;
    }

    public static int j(int i2, int i3, m mVar, int i4) {
        mVar.getClass();
        return m.J0(i2 + i3, i4);
    }

    public static int k(int i2, String str) {
        return String.valueOf(str).length() + i2;
    }

    public static int l(EditText editText) {
        return editText.getText().toString().length();
    }

    public static Double m(double d2, double d3) {
        return Double.valueOf(Math.abs(d2 * d3));
    }

    public static String n(int i2, String str) {
        return str + i2;
    }

    public static String o(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String p(String str, int i2, String str2) {
        return str + i2 + str2;
    }

    public static String q(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String r(String str, String str2) {
        return str + str2;
    }

    public static String s(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder t(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ void u(int i2, String str) {
        if (i2 == 0) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void v(m mVar, double d2, StringBuilder sb, String str) {
        sb.append(mVar.k(d2));
        sb.append(str);
    }

    public static void w(Context context, int i2, TextView textView, int i3) {
        textView.setText(context.getResources().getString(i2));
        textView.setBackgroundColor(i3);
    }

    public static /* synthetic */ void x(Object obj) {
        throw new ClassCastException();
    }

    public static void y(String str, String str2, Bundle bundle) {
        bundle.putInt(str2, Integer.valueOf(str).intValue());
    }

    public static void z(Locale locale, String str, Object[] objArr, StringBuilder sb, String str2) {
        sb.append(String.format(locale, str, objArr));
        sb.append(str2);
    }
}
