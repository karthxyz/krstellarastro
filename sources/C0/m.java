package C0;

import A.a;
import A.i;
import A0.o;
import H0.C0003b;
import H0.C0006c;
import H0.C0015f;
import H0.C0041n1;
import H0.C0071z;
import H0.D;
import H0.E1;
import H0.F1;
import H0.G;
import H0.H;
import H0.J;
import H0.K;
import H0.M;
import H0.M1;
import H0.N1;
import I0.e;
import I0.l;
import I0.r;
import I0.s;
import I0.u;
import I0.w;
import O.h;
import W1.b;
import W1.c;
import W1.d;
import W1.j;
import a0.C0074a;
import a0.C0075b;
import a0.C0076c;
import android.accounts.Account;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ClipDescription;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RemoteViews;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import androidx.emoji2.text.v;
import androidx.fragment.app.C0190i;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.C0227v;
import androidx.lifecycle.N;
import androidx.lifecycle.S;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.work.impl.WorkDatabase;
import c2.n;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.api.client.googleapis.extensions.android.accounts.GoogleAccountManager;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.R;
import f.C0325n;
import f1.g;
import j0.C0351d;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import p.C0380g;
import s.f;
import v.C0446b;
import z.C0488f;
import z.p;
import z.t;
import z.x;
import z.y;
import z.z;

public class m implements h {

    /* renamed from: e  reason: collision with root package name */
    public static m f143e;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f144a;

    /* renamed from: b  reason: collision with root package name */
    public Object f145b;

    /* renamed from: c  reason: collision with root package name */
    public Object f146c;

    /* renamed from: d  reason: collision with root package name */
    public Object f147d;

    public m() {
        this.f144a = 5;
        this.f145b = new HashMap();
        n nVar = new n();
        nVar.f6351f = true;
        this.f146c = nVar;
        this.f147d = new ArrayList();
    }

    public static String A0(int i2, M[] mArr) {
        String str = "";
        for (int i3 = 0; i3 < mArr.length; i3++) {
            if (i2 == mArr[i3].f509b) {
                StringBuilder b3 = f.b(str);
                b3.append(String.valueOf(i3 + 1));
                b3.append(" ");
                str = b3.toString();
            }
        }
        String replace = str.trim().replace(" ", ", ");
        if (replace == "") {
            return replace;
        }
        return a.s("(", replace, ")");
    }

    public static String B0(int i2, M[] mArr) {
        String str = "";
        for (int i3 = 0; i3 < mArr.length; i3++) {
            if (i2 == mArr[i3].f510c) {
                StringBuilder b3 = f.b(str);
                b3.append(String.valueOf(i3 + 1));
                b3.append(" ");
                str = b3.toString();
            }
        }
        String replace = str.trim().replace(" ", ", ");
        if (replace == "") {
            return replace;
        }
        return a.s("(", replace, ")#");
    }

    public static String C0(ArrayList arrayList, String str) {
        Iterator it = arrayList.iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                String[] split = str.split(",");
                int length = split.length;
                while (i2 < length) {
                    try {
                        int parseInt = Integer.parseInt(split[i2].trim());
                        if (parseInt % 2 == 0 && !arrayList.contains(Integer.valueOf(parseInt))) {
                            arrayList.add(Integer.valueOf(parseInt));
                        }
                    } catch (Exception unused) {
                    }
                    i2++;
                }
            } else if (((Integer) it.next()).intValue() % 2 != 0) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((Integer) it2.next()).intValue() % 2 == 0) {
                            break;
                        }
                    } else {
                        String[] split2 = str.split(",");
                        int length2 = split2.length;
                        while (i2 < length2) {
                            try {
                                int parseInt2 = Integer.parseInt(split2[i2].trim());
                                if (parseInt2 % 2 != 0 && !arrayList.contains(Integer.valueOf(parseInt2))) {
                                    arrayList.add(Integer.valueOf(parseInt2));
                                }
                            } catch (Exception unused2) {
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList, new D(3));
        return i(arrayList);
    }

    public static int E(int i2, int[] iArr) {
        int i3 = 0;
        if (iArr.length == i2) {
            int length = iArr.length;
            int i4 = 0;
            while (i3 < length) {
                i4 += iArr[i3];
                i3++;
            }
            return i4;
        }
        int length2 = (i2 - iArr.length) * iArr[0];
        int length3 = iArr.length;
        while (i3 < length3) {
            length2 += iArr[i3];
            i3++;
        }
        return length2;
    }

    public static double F(int i2, int i3, int i4, double d2) {
        return ((((d2 / 24.0d) + ((double) (((i3 - 1) * 30) + i2))) / 365.0d) + ((double) (i4 - 292)) + 0.7150684931506849d) * 0.013955235416666666d;
    }

    public static String G(int i2, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb, "-");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb, "-");
        sb.append(String.format(locale, "%4d", new Object[]{Integer.valueOf(i4)}));
        return sb.toString();
    }

    public static double H0(double d2, double d3) {
        double d4 = d2 / d3;
        double d5 = (d4 - ((double) ((int) d4))) * d3;
        if (d5 < 0.0d) {
            return d5 + d3;
        }
        return d5;
    }

    public static String I(int i2, int i3, int i4) {
        if (i4 == -1) {
            StringBuilder sb = new StringBuilder();
            Locale locale = Locale.US;
            a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb, ":");
            sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}));
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        Locale locale2 = Locale.US;
        a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb2, ":");
        a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb2, ":");
        sb2.append(String.format(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
        return sb2.toString();
    }

    public static double I0(double d2, int i2) {
        double d3 = (double) i2;
        double d4 = d2 / d3;
        double d5 = (d4 - ((double) ((int) d4))) * d3;
        if (d5 < 0.0d) {
            return d5 + d3;
        }
        return d5;
    }

    public static int J0(int i2, int i3) {
        double d2 = (double) i2;
        double d3 = (double) i3;
        double d4 = d2 / d3;
        double d5 = (d4 - ((double) ((int) d4))) * d3;
        if (d5 < 0.0d) {
            d5 += d3;
        }
        return (int) Math.round(d5);
    }

    public static int L(double d2) {
        return new int[]{2, 5, 3, 1, 0, 3, 5, 2, 4, 6, 6, 4}[J0((((int) (d2 / 10.0d)) * 4) + ((int) (d2 / 30.0d)) + 7, 12)];
    }

    public static int M(double d2) {
        int i2 = (int) (d2 / 30.0d);
        return new int[]{2, 5, 3, 1, 0, 3, 5, 2, 4, 6, 6, 4}[J0(J0(J0(i2 + 7, 3) * 8, 12) + i2 + 7 + ((int) (I0(d2, 30) / 3.3333333333333335d)), 12)];
    }

    public static String N(double d2) {
        if (d2 < 0.0d) {
            return "0y";
        }
        double d3 = d2 / 365.2564697265625d;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) d3;
        sb.append(String.valueOf(i2));
        sb.append("y");
        double d4 = (d3 - ((double) i2)) * 12.0d;
        StringBuilder c3 = f.c(sb.toString(), " ");
        int i3 = (int) d4;
        c3.append(String.valueOf(i3));
        c3.append("m");
        StringBuilder c4 = f.c(c3.toString(), " ");
        c4.append(String.valueOf((int) ((d4 - ((double) i3)) * 30.0d)));
        c4.append("d");
        return c4.toString();
    }

    public static String N0(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    stringBuffer.append(readLine + "");
                } else {
                    bufferedReader.close();
                    return new String(Base64.decode(stringBuffer.toString().getBytes(), 0));
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static double[] O0(double[] dArr, int i2) {
        double[] dArr2 = new double[dArr.length];
        for (int i3 = 0; i3 <= dArr.length - 1; i3++) {
            dArr2[J0(i3 - i2, dArr.length)] = dArr[i3];
        }
        return dArr2;
    }

    public static double V0(double d2) {
        return Math.sin(d2 * 0.0174532925199433d);
    }

    public static ArrayList X() {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Brahmaved Horoscopes");
        Log.d("Brahmaved External file directory", file.getAbsolutePath());
        if (!file.exists()) {
            return null;
        }
        file.listFiles();
        file.listFiles();
        File[] listFiles = file.listFiles(new E1(0));
        ArrayList arrayList = new ArrayList();
        for (File name : listFiles) {
            arrayList.add(name.getName());
        }
        return arrayList;
    }

    public static double Y0(double d2) {
        return Math.tan(d2 * 0.0174532925199433d);
    }

    public static ArrayList a0(String str) {
        HashMap hashMap = new HashMap();
        ArrayList o2 = o(str);
        ArrayList arrayList = (ArrayList) o2.clone();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = o2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (arrayList.contains(num)) {
                int i2 = intValue;
                while (intValue != -1) {
                    int J02 = J0(intValue + 6, 12) + 1;
                    int J03 = J0(intValue + 10, 12) + 1;
                    if (arrayList.contains(Integer.valueOf(J03))) {
                        J02 = J03;
                    } else if (!arrayList.contains(Integer.valueOf(J02))) {
                        J02 = -1;
                    }
                    if (hashMap.containsKey(Integer.valueOf(J02))) {
                        return arrayList2;
                    }
                    hashMap.put(Integer.valueOf(intValue), Boolean.TRUE);
                    int i3 = intValue;
                    intValue = J02;
                    i2 = i3;
                }
                int J04 = J0(i2 + 4, 12) + 1;
                int J05 = J0(i2, 12) + 1;
                if (arrayList.contains(Integer.valueOf(J04))) {
                    arrayList.remove(Integer.valueOf(J04));
                }
                if (arrayList.contains(Integer.valueOf(J05))) {
                    arrayList.remove(Integer.valueOf(J05));
                }
                hashMap = new HashMap();
            }
        }
        return arrayList;
    }

    public static int e0(double d2) {
        return (int) ((d2 * 60.0d) / 800.0d);
    }

    public static double g(double d2, double d3, double d4, double d5) {
        double x2 = (x(d2) * d5) + ((-Y0(d3)) * d4);
        double d6 = 1.0E-10d;
        if (Math.abs(x2) < 1.0E-10d) {
            x2 = 0.0d;
        }
        double V02 = V0(d2);
        if (Math.abs(V02) < 1.0E-10d) {
            V02 = 0.0d;
        }
        if (V02 == 0.0d) {
            if (x2 < 0.0d) {
                d6 = -1.0E-10d;
            }
        } else if (x2 != 0.0d) {
            d6 = w(V02 / x2);
        } else if (V02 < 0.0d) {
            d6 = -90.0d;
        } else {
            d6 = 90.0d;
        }
        if (d6 < 0.0d) {
            return d6 + 180.0d;
        }
        return d6;
    }

    public static int g0(double d2) {
        return (int) I0((d2 * 60.0d) / 200.0d, 4);
    }

    public static void h(String str, String str2, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        if (str != null) {
            try {
                inputStream = new FileInputStream(new File(str));
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (str2 != null) {
            fileOutputStream = new FileOutputStream(new File(str2));
        } else {
            fileOutputStream = null;
        }
        byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                fileOutputStream.write(bArr, 0, read);
            } else {
                inputStream.close();
                fileOutputStream.close();
                return;
            }
        }
    }

    public static String i(ArrayList arrayList) {
        if (arrayList.size() == 0) {
            return "";
        }
        String valueOf = String.valueOf(arrayList.get(0));
        for (int i2 = 1; i2 < arrayList.size(); i2++) {
            StringBuilder c3 = f.c(valueOf, ", ");
            c3.append(arrayList.get(i2));
            valueOf = c3.toString();
        }
        return valueOf;
    }

    public static int[] i0(double[] dArr) {
        int[] iArr = new int[dArr.length];
        for (int i2 = 0; i2 < dArr.length; i2++) {
            iArr[i2] = (int) (dArr[i2] / 30.0d);
        }
        return iArr;
    }

    public static String j(double d2) {
        l lVar = new l();
        lVar.j(d2);
        double d3 = lVar.f1315f;
        double d4 = (d3 - ((double) ((int) d3))) * 60.0d;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder();
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) lVar.f1315f)}, sb, ":");
        int i2 = (int) d4;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb, ":");
        sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) ((d4 - ((double) i2)) * 60.0d))}));
        return String.format(locale, sb.toString(), new Object[0]);
    }

    public static String l(double d2) {
        l lVar = new l();
        lVar.j(d2);
        double d3 = lVar.f1315f;
        double d4 = (d3 - ((double) ((int) d3))) * 60.0d;
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(lVar.f1314e)}, sb, "-");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(lVar.f1313d)}, sb, "-");
        sb.append(lVar.f1312c);
        sb.append("  ");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) lVar.f1315f)}, sb, ":");
        int i2 = (int) d4;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb, ":");
        sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) ((d4 - ((double) i2)) * 60.0d))}));
        return sb.toString();
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(",")) {
            if (!str2.isEmpty()) {
                try {
                    int parseInt = Integer.parseInt(str2.trim());
                    if (!arrayList.contains(Integer.valueOf(parseInt))) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new D(4));
        return arrayList;
    }

    public static int r0(String str, TextPaint textPaint) {
        Rect rect = new Rect();
        if (str == null) {
            str = "A";
        }
        textPaint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public static int s0(String str, TextPaint textPaint) {
        Rect rect = new Rect();
        if (str == null) {
            str = "A";
        }
        textPaint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    public static int t0(boolean z2, double d2, double d3) {
        double[] dArr = {8.0d, 2.0d, 2.0d, 4.0d, 2.0d, 4.0d, 8.0d, 4.0d, 8.0d, 2.0d, 8.0d, 2.0d, 2.0d, 2.0d, 8.0d};
        double[] dArr2 = {8.0d, 2.0d, 2.0d, 2.0d, 2.0d, 2.0d, 6.0d, 3.0d, 6.0d, 2.0d, 6.0d, 3.0d, 3.0d, 3.0d, 8.0d};
        double[] dArr3 = {0.0d, 18.0d, 24.0d, 30.0d, 36.0d, 45.0d, 60.0d, 72.0d, 90.0d, 108.0d, 120.0d, 135.0d, 141.0d, 150.0d, 180.0d};
        int i2 = 0;
        if (z2) {
            boolean z3 = false;
            while (i2 < 15) {
                double I02 = I0((d2 + dArr3[i2]) - 8.0d, 360);
                double I03 = I0(d2 + dArr3[i2] + 8.0d, 360);
                if (I03 < I02) {
                    z3 = true;
                }
                int i3 = (d3 > I02 ? 1 : (d3 == I02 ? 0 : -1));
                if (z3) {
                    if ((i3 >= 0 && d3 < 360.0d) || d3 < I03) {
                        return i2;
                    }
                } else if (i3 >= 0 && d3 < I03) {
                    return i2;
                }
                i2++;
            }
            return -1;
        } else if (I0(d2 - d3, 360) < I0(d3 - d2, 360)) {
            boolean z4 = false;
            while (i2 < 15) {
                double I04 = I0((d2 - dArr3[i2]) - dArr[i2], 360);
                double I05 = I0((d2 - dArr3[i2]) + dArr[i2], 360);
                if (I05 < I04) {
                    z4 = true;
                }
                int i4 = (d3 > I04 ? 1 : (d3 == I04 ? 0 : -1));
                if (z4) {
                    if ((i4 >= 0 && d3 < 360.0d) || d3 < I05) {
                        return i2;
                    }
                } else if (i4 >= 0 && d3 < I05) {
                    return i2;
                }
                i2++;
            }
            return -1;
        } else {
            boolean z5 = false;
            while (i2 < 15) {
                double I06 = I0((d2 + dArr3[i2]) - dArr2[i2], 360);
                double I07 = I0(d2 + dArr3[i2] + dArr2[i2], 360);
                if (I07 < I06) {
                    z5 = true;
                }
                int i5 = (d3 > I06 ? 1 : (d3 == I06 ? 0 : -1));
                if (z5) {
                    if ((i5 >= 0 && d3 < 360.0d) || d3 < I07) {
                        return i2;
                    }
                } else if (i5 >= 0 && d3 < I07) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
    }

    public static String u0(double d2) {
        Locale locale = Locale.US;
        int i2 = (int) d2;
        CharSequence[] charSequenceArr = {String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}), "°"};
        double abs = Math.abs((d2 - ((double) i2)) * 60.0d);
        int i3 = (int) abs;
        CharSequence[] charSequenceArr2 = {(String) TextUtils.concat(charSequenceArr), " ", String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}), "'"};
        return (String) TextUtils.concat(new CharSequence[]{(String) TextUtils.concat(charSequenceArr2), " ", String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) ((abs - ((double) i3)) * 60.0d))}), "\""});
    }

    public static double v(double d2) {
        return Math.asin(d2) * 57.2957795130823d;
    }

    public static String v0(double d2) {
        Locale locale = Locale.US;
        int i2 = (int) d2;
        String format = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)});
        double abs = Math.abs((d2 - ((double) i2)) * 60.0d);
        int i3 = (int) abs;
        String format2 = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) ((abs - ((double) i3)) * 60.0d))});
        return (String) TextUtils.concat(new CharSequence[]{(String) TextUtils.concat(new CharSequence[]{format, ":", String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)})}), ":", format2});
    }

    public static double w(double d2) {
        return Math.atan(d2) * 57.2957795130823d;
    }

    public static String w0(double d2) {
        Locale locale = Locale.US;
        CharSequence[] charSequenceArr = {String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(((int) d2) / 30)}), "s"};
        double I02 = I0(d2, 30);
        int i2 = (int) I02;
        CharSequence[] charSequenceArr2 = {(String) TextUtils.concat(charSequenceArr), "  ", String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}), "°"};
        double d3 = (I02 - ((double) i2)) * 60.0d;
        int i3 = (int) d3;
        CharSequence[] charSequenceArr3 = {(String) TextUtils.concat(charSequenceArr2), "  ", String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}), "'"};
        return (String) TextUtils.concat(new CharSequence[]{(String) TextUtils.concat(charSequenceArr3), "  ", String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) ((d3 - ((double) i3)) * 60.0d))}), "\""});
    }

    public static double x(double d2) {
        return Math.cos(d2 * 0.0174532925199433d);
    }

    public static int x0(double d2, int i2) {
        double d3 = d2;
        J j2 = new J(8, 8, 0.04537037d);
        J j3 = new J(8, 5, 0.175d);
        J j4 = new J(8, 0, 0.213888889d);
        J j5 = new J(8, 1, 0.278703704d);
        J j6 = new J(8, 2, 0.324074074d);
        J j7 = j4;
        J j8 = new J(8, 7, 0.440740741d);
        J j9 = new J(8, 4, 0.544444444d);
        J j10 = new J(8, 6, 0.667592593d);
        J j11 = new J(8, 3, 0.777777778d);
        J j12 = j10;
        J j13 = new J(5, 5, 1.148148148d);
        J j14 = j9;
        J j15 = new J(5, 0, 1.259259259d);
        J j16 = j13;
        J j17 = new J(5, 1, 1.444444444d);
        J j18 = new J(5, 2, 1.574074074d);
        J j19 = new J(5, 7, 1.907407407d);
        J j20 = new J(5, 4, 2.203703704d);
        J j21 = new J(5, 3, 2.87037037d);
        J j22 = new J(5, 6, 2.555555556d);
        J j23 = new J(5, 8, 3.0d);
        J j24 = new J(0, 0, 3.033333333d);
        J j25 = new J(0, 1, 3.088888889d);
        J j26 = new J(0, 2, 3.127777778d);
        J j27 = new J(0, 7, 3.227777778d);
        J j28 = new J(0, 4, 3.316666667d);
        J j29 = new J(0, 6, 3.422222222d);
        J j30 = new J(0, 3, 3.516666667d);
        J j31 = new J(0, 8, 3.555555556d);
        J j32 = new J(0, 5, 3.666666667d);
        J j33 = new J(1, 1, 3.759259259d);
        J j34 = new J(1, 2, 3.824074074d);
        J j35 = new J(1, 7, 3.990740741d);
        J j36 = new J(1, 4, 4.138888889d);
        J j37 = new J(1, 6, 4.314814815d);
        J j38 = new J(1, 3, 4.472222222d);
        J j39 = new J(1, 8, 4.537037037d);
        J j40 = new J(1, 5, 4.722222222d);
        J j41 = j5;
        J j42 = new J(1, 0, 4.777777778d);
        J j43 = new J(2, 2, 4.823148148d);
        J j44 = j40;
        J j45 = new J(2, 7, 4.939814815d);
        J j46 = new J(2, 4, 5.043518519d);
        J j47 = new J(2, 6, 5.166666667d);
        J j48 = new J(2, 3, 5.276851852d);
        J j49 = new J(2, 8, 5.322222222d);
        J j50 = new J(2, 5, 5.451851852d);
        J j51 = new J(2, 0, 5.490740741d);
        J j52 = new J(2, 1, 5.555555556d);
        J j53 = new J(7, 7, 5.855555556d);
        J j54 = j52;
        J j55 = new J(7, 4, 6.122222222d);
        J j56 = new J(7, 6, 6.438888889d);
        J j57 = new J(7, 3, 6.722222222d);
        J j58 = new J(7, 8, 6.838888889d);
        J j59 = new J(7, 5, 7.172222222d);
        J j60 = new J(7, 0, 7.272222222d);
        J j61 = new J(7, 1, 7.438888889d);
        J j62 = new J(7, 2, 7.555555556d);
        J j63 = new J(4, 4, 7.792592593d);
        J j64 = j60;
        J j65 = new J(4, 6, 8.074074074d);
        J j66 = new J(4, 3, 8.325925926d);
        J j67 = new J(4, 8, 8.42962963d);
        J j68 = new J(4, 5, 8.725925926d);
        J j69 = new J(4, 0, 8.814814815d);
        J j70 = new J(4, 1, 8.962962963d);
        J j71 = new J(4, 2, 9.066666667d);
        J j72 = new J(4, 7, 9.333333333d);
        J j73 = new J(6, 6, 9.667592593d);
        J j74 = j70;
        J j75 = new J(6, 3, 9.966666667d);
        J j76 = new J(6, 8, 10.08981481d);
        J j77 = new J(6, 5, 10.44166667d);
        J j78 = new J(6, 0, 10.54722222d);
        J j79 = new J(6, 1, 10.72314815d);
        J j80 = new J(6, 2, 10.8462963d);
        J j81 = new J(6, 7, 11.16296296d);
        J j82 = new J(6, 4, 11.44444444d);
        J j83 = new J(3, 3, 11.71203704d);
        J j84 = new J(3, 8, 11.82222222d);
        J j85 = new J(3, 5, 12.13703704d);
        J j86 = new J(3, 0, 12.23148148d);
        J j87 = new J(3, 1, 12.38888889d);
        J j88 = new J(3, 2, 12.49907407d);
        J j89 = new J(3, 7, 12.78240741d);
        J j90 = new J(3, 4, 13.03425926d);
        J j91 = new J(3, 6, 13.33333333d);
        J j92 = new J(5, 5, 13.7037037d);
        J j93 = new J(5, 0, 13.81481481d);
        J j94 = new J(5, 1, 14.0d);
        J j95 = new J(5, 2, 14.12962963d);
        J j96 = new J(5, 7, 14.46296296d);
        J j97 = new J(5, 4, 14.75925926d);
        J j98 = new J(5, 6, 15.11111111d);
        J j99 = new J(5, 3, 15.42592593d);
        J j100 = new J(5, 8, 15.55555556d);
        J j101 = j93;
        J j102 = new J(0, 0, 15.58888889d);
        J j103 = new J(0, 1, 15.64444444d);
        J j104 = new J(0, 2, 15.68333333d);
        J j105 = new J(0, 7, 15.78333333d);
        J j106 = new J(0, 4, 15.87222222d);
        J j107 = new J(0, 6, 15.97777778d);
        J j108 = new J(0, 3, 16.07222222d);
        J j109 = new J(0, 8, 16.11111111d);
        J j110 = new J(0, 5, 16.22222222d);
        J j111 = new J(1, 1, 16.31481481d);
        J j112 = new J(1, 2, 16.37962963d);
        J j113 = new J(1, 7, 16.5462963d);
        J j114 = new J(1, 4, 16.69444444d);
        J j115 = new J(1, 6, 16.87037037d);
        J j116 = new J(1, 3, 17.02777778d);
        J j117 = new J(1, 8, 17.09259259d);
        J j118 = new J(1, 5, 17.27777778d);
        J j119 = j43;
        J j120 = new J(1, 0, 17.33333333d);
        J j121 = new J(2, 2, 17.3787037d);
        J j122 = j118;
        J j123 = new J(2, 7, 17.49537037d);
        J j124 = new J(2, 4, 17.59907407d);
        J j125 = new J(2, 6, 17.72222222d);
        J j126 = new J(2, 3, 17.83240741d);
        J j127 = new J(2, 8, 17.87777778d);
        J j128 = new J(2, 5, 18.00740741d);
        J j129 = new J(2, 0, 18.0462963d);
        J j130 = new J(2, 1, 18.11111111d);
        J j131 = new J(7, 7, 18.41111111d);
        J j132 = j130;
        J j133 = new J(7, 4, 18.67777778d);
        J j134 = new J(7, 6, 18.99444444d);
        J j135 = new J(7, 3, 19.27777778d);
        J j136 = new J(7, 8, 19.39444444d);
        J j137 = new J(7, 5, 19.72777778d);
        J j138 = new J(7, 0, 19.82777778d);
        J j139 = new J(7, 1, 19.99444444d);
        J j140 = new J(7, 2, 20.11111111d);
        J j141 = new J(4, 4, 20.34814815d);
        J j142 = j138;
        J j143 = new J(4, 6, 20.62962963d);
        J j144 = new J(4, 3, 20.88148148d);
        J j145 = new J(4, 8, 20.98518519d);
        J j146 = new J(4, 5, 21.28148148d);
        J j147 = new J(4, 0, 21.37037037d);
        J j148 = new J(4, 1, 21.51851852d);
        J j149 = new J(4, 2, 21.62222222d);
        J j150 = new J(4, 7, 21.88888889d);
        J j151 = new J(6, 6, 22.22314815d);
        J j152 = j148;
        J j153 = new J(6, 3, 22.52222222d);
        J j154 = new J(6, 8, 22.64537037d);
        J j155 = new J(6, 5, 22.99722222d);
        J j156 = new J(6, 0, 23.10277778d);
        J j157 = new J(6, 1, 23.2787037d);
        J j158 = new J(6, 2, 23.40185185d);
        J j159 = new J(6, 7, 23.71851852d);
        J j160 = new J(6, 4, 24.0d);
        J j161 = new J(3, 3, 24.26759259d);
        J j162 = new J(3, 8, 24.37777778d);
        J j163 = new J(3, 5, 24.69259259d);
        J j164 = j156;
        J j165 = new J(3, 0, 24.78703704d);
        J j166 = new J(3, 1, 24.94444444d);
        J j167 = new J(3, 2, 25.05462963d);
        J j168 = new J(3, 7, 25.33796296d);
        J j169 = new J(3, 4, 25.58981481d);
        J j170 = new J(3, 6, 25.88888889d);
        J j171 = new J(8, 8, 25.93425926d);
        J j172 = j166;
        J j173 = new J(8, 5, 26.06388889d);
        J j174 = new J(8, 0, 26.10277778d);
        J j175 = new J(8, 1, 26.16759259d);
        J j176 = new J(8, 2, 26.21296296d);
        J j177 = new J(8, 7, 26.32962963d);
        J j178 = new J(8, 4, 26.43333333d);
        J j179 = new J(8, 6, 26.55648148d);
        J j180 = new J(8, 3, 26.66666667d);
        J j181 = new J(0, 0, 26.7d);
        J j182 = new J(0, 1, 26.75555556d);
        J j183 = new J(0, 2, 26.79444444d);
        J j184 = new J(0, 7, 26.89444444d);
        J j185 = new J(0, 4, 26.98333333d);
        J j186 = new J(0, 6, 27.08888889d);
        J j187 = new J(0, 3, 27.18333333d);
        J j188 = new J(0, 8, 27.22222222d);
        J j189 = new J(0, 5, 27.33333333d);
        J j190 = new J(1, 1, 27.42592593d);
        J j191 = new J(1, 2, 27.49074074d);
        J j192 = new J(1, 7, 27.65740741d);
        J j193 = new J(1, 4, 27.80555556d);
        J j194 = new J(1, 6, 27.98148148d);
        J j195 = new J(1, 3, 28.13888889d);
        J j196 = new J(1, 8, 28.2037037d);
        J j197 = new J(1, 5, 28.38888889d);
        J j198 = new J(1, 0, 28.44444444d);
        J j199 = new J(2, 2, 28.48981481d);
        J j200 = j190;
        J j201 = new J(2, 7, 28.60648148d);
        J j202 = new J(2, 4, 28.71018519d);
        J j203 = new J(2, 6, 28.83333333d);
        J j204 = new J(2, 3, 28.94351852d);
        J j205 = new J(2, 8, 28.98888889d);
        J j206 = new J(2, 5, 29.11851852d);
        J j207 = new J(2, 0, 29.15740741d);
        J j208 = new J(2, 1, 29.22222222d);
        J j209 = j208;
        J[] jArr = {j2, j3, j7, j41, j6, j8, j14, j12, j11, j16, j15, j17, j18, j19, j20, j22, j21, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j44, j42, j119, j45, j46, j47, j48, j49, j50, j51, j54, j53, j55, j56, j57, j58, j59, j64, j61, j62, j63, j65, j66, j67, j68, j69, j74, j71, j72, j73, j75, j76, j77, j78, j79, j80, j81, j82, j83, j84, j85, j86, j87, j88, j89, j90, j91, j92, j101, j94, j95, j96, j97, j98, j99, j100, j102, j103, j104, j105, j106, j107, j108, j109, j110, j111, j112, j113, j114, j115, j116, j117, j122, j120, j121, j123, j124, j125, j126, j127, j128, j129, j132, j131, j133, j134, j135, j136, j137, j142, j139, j140, j141, j143, j144, j145, j146, j147, j152, j149, j150, j151, j153, j154, j155, j164, j157, j158, j159, j160, j161, j162, j163, j165, j172, j167, j168, j169, j170, j171, j173, j174, j175, j176, j177, j178, j179, j180, j181, j182, j183, j184, j185, j186, j187, j188, j189, j200, j191, j192, j193, j194, j195, j196, j197, j198, j199, j201, j202, j203, j204, j205, j206, j207, j209, new J(7, 7, 29.52222222d), new J(7, 4, 29.78888889d), new J(7, 6, 30.0d)};
        J j210 = new J(7, 6, 0.105555556d);
        J j211 = new J(7, 3, 0.388888889d);
        J j212 = new J(7, 8, 0.505555556d);
        J j213 = new J(7, 5, 0.838888889d);
        J j214 = new J(7, 0, 0.938888889d);
        J j215 = new J(7, 1, 1.105555556d);
        J j216 = new J(7, 2, 1.222222222d);
        J j217 = new J(4, 4, 1.459259259d);
        J[] jArr2 = jArr;
        J j218 = new J(4, 6, 1.740740741d);
        J j219 = j217;
        J j220 = new J(4, 3, 1.992592593d);
        J j221 = new J(4, 8, 2.096296296d);
        J j222 = new J(4, 5, 2.392592593d);
        J j223 = new J(4, 0, 2.481481481d);
        J j224 = new J(4, 1, 2.62962963d);
        J j225 = new J(4, 2, 2.733333333d);
        J j226 = j213;
        J j227 = new J(4, 7, 3.0d);
        J j228 = j225;
        J j229 = new J(6, 6, 3.334259259d);
        J j230 = new J(6, 3, 3.633333333d);
        J j231 = new J(6, 8, 3.756481481d);
        J j232 = new J(6, 5, 4.108333333d);
        J j233 = new J(6, 0, 4.213888889d);
        J j234 = new J(6, 1, 4.389814815d);
        J j235 = j227;
        J j236 = new J(6, 2, 4.512962963d);
        J[] jArr3 = jArr2;
        J j237 = new J(6, 7, 4.82962963d);
        J j238 = new J(6, 4, 5.111111111d);
        J j239 = new J(3, 3, 5.378703704d);
        J j240 = new J(3, 8, 5.488888889d);
        J j241 = new J(3, 5, 5.803703704d);
        J j242 = j236;
        J j243 = new J(3, 0, 5.898148148d);
        J j244 = j234;
        J j245 = new J(3, 1, 6.055555556d);
        J j246 = j241;
        J j247 = new J(3, 2, 6.165740741d);
        J j248 = new J(3, 7, 6.449074074d);
        J j249 = new J(3, 4, 6.700925926d);
        J j250 = new J(3, 6, 7.0d);
        J j251 = new J(8, 8, 7.04537037d);
        J j252 = j245;
        J j253 = new J(8, 5, 7.175d);
        J j254 = new J(8, 0, 7.213888889d);
        J j255 = j251;
        J j256 = new J(8, 1, 7.278703704d);
        J j257 = new J(8, 2, 7.324074074d);
        J j258 = new J(8, 7, 7.440740741d);
        J j259 = new J(8, 4, 7.544444444d);
        J j260 = new J(8, 6, 7.667592593d);
        J j261 = new J(8, 3, 7.777777778d);
        J j262 = new J(5, 5, 8.148148148d);
        J j263 = new J(5, 0, 8.259259259d);
        J j264 = new J(5, 1, 8.444444444d);
        J j265 = new J(5, 2, 8.574074074d);
        J j266 = new J(5, 7, 8.907407407d);
        J j267 = new J(5, 4, 9.203703704d);
        J j268 = new J(5, 6, 9.555555556d);
        J j269 = new J(5, 3, 9.87037037d);
        J j270 = new J(5, 8, 10.0d);
        J j271 = j254;
        J j272 = new J(1, 1, 10.09259259d);
        J j273 = new J(1, 2, 10.15740741d);
        J j274 = new J(1, 7, 10.32407407d);
        J j275 = new J(1, 4, 10.47222222d);
        J j276 = new J(1, 6, 10.64814815d);
        J j277 = new J(1, 3, 10.80555556d);
        J j278 = new J(1, 8, 10.87037037d);
        J j279 = new J(1, 5, 11.05555556d);
        J j280 = new J(1, 0, 11.11111111d);
        J j281 = new J(2, 2, 11.15648148d);
        J j282 = j270;
        J j283 = new J(2, 7, 11.27314815d);
        J j284 = new J(2, 4, 11.37685185d);
        J j285 = new J(2, 6, 11.5d);
        J j286 = new J(2, 3, 11.61018519d);
        J j287 = new J(2, 8, 11.65555556d);
        J j288 = j281;
        J j289 = new J(2, 5, 11.78518519d);
        J j290 = new J(2, 1, 11.88888889d);
        J j291 = new J(7, 7, 12.18888889d);
        J j292 = new J(7, 4, 12.45555556d);
        J j293 = new J(7, 6, 12.77222222d);
        J j294 = new J(7, 3, 13.05555556d);
        J j295 = new J(7, 8, 13.17222222d);
        J j296 = new J(7, 5, 13.50555556d);
        J j297 = new J(7, 0, 13.60555556d);
        J j298 = new J(2, 0, 11.82407407d);
        J j299 = new J(7, 1, 13.77222222d);
        J j300 = j297;
        J j301 = new J(7, 2, 13.88888889d);
        J j302 = new J(4, 4, 14.12592593d);
        J j303 = j299;
        J j304 = new J(4, 6, 14.40740741d);
        J j305 = new J(4, 3, 14.65925926d);
        J j306 = new J(4, 8, 14.76296296d);
        J j307 = new J(4, 5, 15.05925926d);
        J j308 = new J(4, 0, 15.14814815d);
        J j309 = new J(4, 1, 15.2962963d);
        J j310 = j302;
        J j311 = new J(4, 2, 15.4d);
        J j312 = new J(4, 7, 15.66666667d);
        J j313 = new J(6, 6, 16.00092593d);
        J j314 = j309;
        J j315 = new J(6, 3, 16.3d);
        J j316 = new J(6, 8, 16.42314815d);
        J j317 = new J(6, 5, 16.775d);
        J j318 = new J(6, 0, 16.88055556d);
        J j319 = j313;
        J j320 = new J(6, 1, 17.05648148d);
        J j321 = new J(6, 2, 17.17962963d);
        J j322 = new J(6, 7, 17.4962963d);
        J j323 = new J(6, 4, 17.77777778d);
        J j324 = new J(3, 3, 18.04537037d);
        J j325 = new J(3, 8, 18.15555556d);
        J j326 = new J(3, 5, 18.47037037d);
        J j327 = j318;
        J j328 = new J(3, 0, 18.56481481d);
        J j329 = new J(3, 1, 18.72222222d);
        J j330 = j326;
        J j331 = new J(3, 2, 18.83240741d);
        J j332 = new J(3, 7, 19.11574074d);
        J j333 = new J(3, 4, 19.36759259d);
        J j334 = new J(3, 6, 19.66666667d);
        J j335 = new J(8, 8, 19.71203704d);
        J j336 = j329;
        J j337 = new J(8, 5, 19.84166667d);
        J j338 = new J(8, 0, 19.88055556d);
        J j339 = j335;
        J j340 = new J(8, 1, 19.94537037d);
        J j341 = new J(8, 2, 19.99074074d);
        J j342 = new J(8, 7, 20.10740741d);
        J j343 = new J(8, 4, 20.21111111d);
        J j344 = new J(8, 6, 20.33425926d);
        J j345 = new J(8, 3, 20.44444444d);
        J j346 = new J(5, 5, 20.81481481d);
        J j347 = new J(5, 0, 20.92592593d);
        J j348 = new J(5, 1, 21.11111111d);
        J j349 = new J(5, 2, 21.24074074d);
        J j350 = new J(5, 7, 21.57407407d);
        J j351 = new J(5, 4, 21.87037037d);
        J j352 = new J(5, 6, 22.22222222d);
        J j353 = new J(5, 3, 22.53703704d);
        J j354 = new J(5, 8, 22.66666667d);
        J j355 = j338;
        J j356 = new J(0, 0, 22.7d);
        J j357 = new J(0, 1, 22.75555556d);
        J j358 = j354;
        J j359 = new J(0, 2, 22.79444444d);
        J j360 = new J(0, 7, 22.89444444d);
        J j361 = new J(0, 4, 22.98333333d);
        J j362 = new J(0, 6, 23.08888889d);
        J j363 = new J(0, 3, 23.18333333d);
        J j364 = new J(0, 8, 23.22222222d);
        J j365 = new J(0, 5, 23.33333333d);
        J j366 = new J(2, 2, 23.3787037d);
        J j367 = new J(2, 7, 23.49537037d);
        J j368 = new J(2, 4, 23.59907407d);
        J j369 = new J(2, 6, 23.72222222d);
        J j370 = new J(2, 3, 23.83240741d);
        J j371 = new J(2, 8, 23.87777778d);
        J j372 = j214;
        J j373 = new J(2, 5, 24.00740741d);
        J j374 = new J(2, 1, 24.11111111d);
        J j375 = new J(2, 0, 24.0462963d);
        J j376 = j374;
        J j377 = new J(7, 4, 24.67777778d);
        J j378 = new J(7, 6, 24.99444444d);
        J j379 = new J(7, 3, 25.27777778d);
        J j380 = new J(7, 8, 25.39444444d);
        J j381 = new J(7, 5, 25.72777778d);
        J j382 = new J(7, 0, 25.82777778d);
        J j383 = j381;
        J j384 = new J(7, 7, 24.41111111d);
        J j385 = new J(7, 2, 26.11111111d);
        J j386 = new J(4, 4, 26.34814815d);
        J j387 = new J(7, 1, 25.99444444d);
        J j388 = new J(4, 6, 26.62962963d);
        J j389 = new J(4, 3, 26.88148148d);
        J j390 = j382;
        J j391 = new J(4, 5, 27.28148148d);
        J j392 = new J(4, 0, 27.37037037d);
        J j393 = j387;
        J j394 = new J(4, 1, 27.51851852d);
        J j395 = j385;
        J j396 = new J(4, 2, 27.62222222d);
        J j397 = new J(4, 8, 26.98518519d);
        J j398 = new J(4, 7, 27.88888889d);
        J j399 = new J(6, 6, 28.22314815d);
        J j400 = new J(6, 3, 28.52222222d);
        J j401 = new J(6, 8, 28.64537037d);
        J j402 = new J(6, 5, 28.99722222d);
        J j403 = j396;
        J j404 = j402;
        J[] jArr4 = {j210, j211, j212, j226, j372, j215, j216, j219, j218, j220, j221, j222, j223, j224, j228, j235, j229, j230, j231, j232, j233, j244, j242, j237, j238, j239, j240, j246, j243, j252, j247, j248, j249, j250, j255, j253, j271, j256, j257, j258, j259, j260, j261, j262, j263, j264, j265, j266, j267, j268, j269, j282, j272, j273, j274, j275, j276, j277, j278, j279, j280, j288, j283, j284, j285, j286, j287, j289, j298, j290, j291, j292, j293, j294, j295, j296, j300, j303, j301, j310, j304, j305, j306, j307, j308, j314, j311, j312, j319, j315, j316, j317, j327, j320, j321, j322, j323, j324, j325, j330, j328, j336, j331, j332, j333, j334, j339, j337, j355, j340, j341, j342, j343, j344, j345, j346, j347, j348, j349, j350, j351, j352, j353, j358, j356, j357, j359, j360, j361, j362, j363, j364, j365, j366, j367, j368, j369, j370, j371, j373, j375, j376, j384, j377, j378, j379, j380, j383, j390, j393, j395, j386, j388, j389, j397, j391, j392, j394, j403, j398, j399, j400, j401, j404, new J(6, 0, 29.10277778d), new J(6, 1, 29.2787037d), new J(6, 2, 29.40185185d), new J(6, 7, 29.71851852d), new J(6, 4, 30.0d)};
        J j405 = new J(3, 3, 0.267592593d);
        J j406 = new J(3, 8, 0.377777778d);
        J j407 = new J(3, 5, 0.692592593d);
        J j408 = new J(3, 0, 0.787037037d);
        J j409 = new J(3, 1, 0.944444444d);
        J j410 = new J(3, 2, 1.05462963d);
        J j411 = new J(3, 7, 1.337962963d);
        J j412 = new J(3, 4, 1.589814815d);
        J j413 = new J(3, 6, 1.888888889d);
        J[] jArr5 = jArr4;
        J j414 = new J(8, 8, 1.934259259d);
        J j415 = new J(8, 5, 2.063888889d);
        J j416 = j414;
        J j417 = new J(8, 0, 2.102777778d);
        J[] jArr6 = jArr5;
        J j418 = j415;
        J j419 = new J(8, 1, 2.167592593d);
        J j420 = new J(8, 7, 2.32962963d);
        J j421 = new J(8, 4, 2.433333333d);
        J j422 = new J(8, 6, 2.556481481d);
        J j423 = new J(8, 3, 2.666666667d);
        J j424 = new J(5, 5, 3.037037037d);
        J j425 = new J(5, 0, 3.148148148d);
        J j426 = new J(5, 1, 3.333333333d);
        J j427 = new J(5, 2, 3.462962963d);
        J j428 = new J(5, 7, 3.796296296d);
        J j429 = new J(5, 4, 4.092592593d);
        J j430 = new J(5, 6, 4.444444444d);
        J j431 = new J(5, 3, 4.759259259d);
        J j432 = new J(5, 8, 4.888888889d);
        J j433 = new J(8, 2, 2.212962963d);
        J j434 = j423;
        J j435 = j432;
        J j436 = new J(0, 1, 4.977777778d);
        J j437 = new J(0, 2, 5.016666667d);
        J j438 = new J(0, 7, 5.116666667d);
        J j439 = new J(0, 4, 5.205555556d);
        J j440 = new J(0, 6, 5.311111111d);
        J j441 = new J(0, 3, 5.405555556d);
        J j442 = new J(0, 8, 5.444444444d);
        J j443 = new J(0, 5, 5.555555556d);
        J j444 = new J(1, 1, 5.648148148d);
        J j445 = j437;
        J j446 = new J(1, 2, 5.712962963d);
        J j447 = new J(1, 7, 5.87962963d);
        J j448 = new J(1, 4, 6.027777778d);
        J j449 = new J(1, 6, 6.203703704d);
        J j450 = new J(1, 3, 6.361111111d);
        J j451 = new J(1, 8, 6.425925926d);
        J j452 = new J(0, 0, 4.922222222d);
        J j453 = new J(1, 5, 6.611111111d);
        J j454 = new J(1, 0, 6.666666667d);
        J j455 = new J(7, 7, 6.966666667d);
        J j456 = new J(7, 4, 7.233333333d);
        J j457 = new J(7, 6, 7.55d);
        J j458 = new J(7, 3, 7.833333333d);
        J j459 = j444;
        J j460 = new J(7, 8, 7.95d);
        J j461 = new J(7, 5, 8.283333333d);
        J j462 = j455;
        J j463 = new J(7, 1, 8.55d);
        J j464 = new J(7, 0, 8.383333333d);
        J j465 = j460;
        J j466 = new J(7, 2, 8.666666667d);
        J j467 = new J(4, 4, 8.903703704d);
        J j468 = new J(4, 6, 9.185185185d);
        J j469 = new J(4, 3, 9.437037037d);
        J j470 = new J(4, 8, 9.540740741d);
        J j471 = new J(4, 5, 9.837037037d);
        J j472 = j463;
        J j473 = new J(4, 0, 9.925925926d);
        J j474 = j471;
        J j475 = j466;
        J j476 = new J(4, 2, 10.17777778d);
        J j477 = new J(4, 7, 10.44444444d);
        J j478 = new J(6, 6, 10.7787037d);
        J j479 = new J(4, 1, 10.07407407d);
        J j480 = j473;
        J j481 = new J(6, 3, 11.07777778d);
        J j482 = new J(6, 5, 11.55277778d);
        J j483 = new J(6, 0, 11.65833333d);
        J j484 = new J(6, 1, 11.83425926d);
        J j485 = j479;
        J j486 = new J(6, 2, 11.95740741d);
        J j487 = new J(6, 7, 12.27407407d);
        J j488 = new J(6, 4, 12.55555556d);
        J j489 = new J(3, 3, 12.82314815d);
        J j490 = new J(6, 8, 11.20092593d);
        J j491 = new J(3, 8, 12.93333333d);
        J j492 = new J(3, 5, 13.24814815d);
        J j493 = new J(3, 0, 13.34259259d);
        J j494 = new J(3, 1, 13.5d);
        J j495 = j489;
        J j496 = new J(3, 2, 13.61018519d);
        J j497 = new J(3, 7, 13.89351852d);
        J j498 = new J(3, 4, 14.14537037d);
        J j499 = new J(3, 6, 14.44444444d);
        J j500 = new J(8, 8, 14.48981481d);
        J j501 = new J(8, 5, 14.61944444d);
        J j502 = j486;
        J j503 = new J(8, 1, 14.72314815d);
        J j504 = new J(8, 2, 14.76851852d);
        J j505 = j500;
        J j506 = new J(8, 7, 14.88518519d);
        J j507 = new J(8, 4, 14.98888889d);
        J j508 = new J(8, 6, 15.11203704d);
        J j509 = new J(8, 3, 15.22222222d);
        J j510 = new J(5, 5, 15.59259259d);
        J j511 = new J(5, 0, 15.7037037d);
        J j512 = j509;
        J j513 = new J(5, 1, 15.88888889d);
        J j514 = j511;
        J j515 = new J(5, 2, 16.01851852d);
        J j516 = new J(5, 7, 16.35185185d);
        J j517 = new J(5, 4, 16.64814815d);
        J j518 = new J(5, 6, 17.0d);
        J j519 = new J(5, 3, 17.31481481d);
        J j520 = new J(5, 8, 17.44444444d);
        J j521 = j513;
        J j522 = new J(0, 1, 17.53333333d);
        J j523 = new J(0, 2, 17.57222222d);
        J j524 = new J(0, 7, 17.67222222d);
        J j525 = new J(0, 4, 17.76111111d);
        J j526 = new J(0, 6, 17.86666667d);
        J j527 = new J(0, 3, 17.96111111d);
        J j528 = new J(0, 8, 18.0d);
        J j529 = new J(0, 5, 18.11111111d);
        J j530 = new J(1, 1, 18.2037037d);
        J j531 = j523;
        J j532 = new J(1, 2, 18.26851852d);
        J j533 = new J(1, 7, 18.43518519d);
        J j534 = new J(1, 4, 18.58333333d);
        J j535 = new J(1, 6, 18.75925926d);
        J j536 = new J(1, 3, 18.91666667d);
        J j537 = new J(1, 8, 18.98148148d);
        J j538 = new J(0, 0, 17.47777778d);
        J j539 = new J(1, 5, 19.16666667d);
        J j540 = new J(1, 0, 19.22222222d);
        J j541 = new J(2, 2, 19.26759259d);
        J j542 = j537;
        J j543 = new J(2, 7, 19.38425926d);
        J j544 = new J(2, 4, 19.48796296d);
        J j545 = new J(2, 6, 19.61111111d);
        J j546 = new J(2, 3, 19.7212963d);
        J j547 = new J(2, 8, 19.76666667d);
        J j548 = new J(2, 5, 19.8962963d);
        J j549 = new J(2, 0, 19.93518519d);
        J j550 = j548;
        J j551 = new J(2, 1, 20.0d);
        J j552 = j547;
        J j553 = new J(4, 4, 20.23703704d);
        J j554 = j551;
        J j555 = new J(4, 6, 20.51851852d);
        J j556 = new J(4, 3, 20.77037037d);
        J j557 = j549;
        J j558 = new J(4, 5, 21.17037037d);
        J j559 = new J(4, 0, 21.25925926d);
        J j560 = j553;
        J j561 = new J(4, 1, 21.40740741d);
        J j562 = new J(4, 8, 20.87407407d);
        J j563 = new J(4, 2, 21.77777778d);
        J j564 = new J(6, 6, 22.11203704d);
        J j565 = new J(6, 3, 22.41111111d);
        J j566 = new J(6, 8, 22.53425926d);
        J j567 = new J(6, 5, 22.88611111d);
        J j568 = new J(6, 0, 22.99166667d);
        J j569 = j562;
        J j570 = new J(6, 1, 23.16759259d);
        J j571 = new J(4, 7, 21.51111111d);
        J j572 = new J(6, 7, 23.29074074d);
        J j573 = new J(6, 2, 23.60740741d);
        J j574 = new J(6, 4, 23.88888889d);
        J j575 = new J(3, 3, 24.15648148d);
        J j576 = new J(3, 8, 24.26666667d);
        J j577 = new J(3, 5, 24.58148148d);
        J j578 = new J(3, 0, 24.67592593d);
        J j579 = j570;
        J j580 = new J(3, 1, 24.83333333d);
        J j581 = new J(3, 2, 25.22685185d);
        J j582 = new J(3, 4, 25.4787037d);
        J j583 = new J(3, 7, 24.94351852d);
        J j584 = new J(3, 6, 25.77777778d);
        J j585 = new J(8, 5, 25.95277778d);
        J j586 = j568;
        J j587 = new J(8, 0, 25.99166667d);
        J j588 = j583;
        J j589 = j588;
        J j590 = new J(8, 7, 26.10185185d);
        J j591 = new J(8, 2, 26.21851852d);
        J j592 = new J(8, 4, 26.32222222d);
        J j593 = new J(8, 6, 26.44537037d);
        J j594 = new J(8, 3, 26.55555556d);
        J j595 = new J(5, 5, 26.92592593d);
        J j596 = new J(5, 0, 27.03703704d);
        J j597 = j595;
        J j598 = new J(5, 1, 27.22222222d);
        J j599 = j596;
        J j600 = new J(5, 7, 27.35185185d);
        J j601 = new J(5, 2, 27.68518519d);
        J j602 = new J(5, 4, 27.98148148d);
        J j603 = new J(5, 6, 28.33333333d);
        J j604 = new J(5, 3, 28.64814815d);
        J j605 = new J(5, 8, 28.77777778d);
        J j606 = j598;
        J j607 = new J(0, 1, 28.86666667d);
        J j608 = new J(0, 7, 28.90555556d);
        J j609 = j608;
        J[] jArr7 = {j405, j406, j407, j408, j409, j410, j411, j412, j413, j416, j418, j417, j419, j433, j420, j421, j422, j434, j424, j425, j426, j427, j428, j429, j430, j431, j435, j452, j436, j445, j438, j439, j440, j441, j442, j443, j459, j446, j447, j448, j449, j450, j451, j453, j454, j462, j456, j457, j458, j465, j461, j464, j472, j475, j467, j468, j469, j470, j474, j480, j485, j476, j477, j478, j481, j490, j482, j483, j484, j502, j487, j488, j495, j491, j492, j493, j494, j496, j497, j498, j499, j505, j501, new J(8, 0, 14.65833333d), j503, j504, j506, j507, j508, j512, j510, j514, j521, j515, j516, j517, j518, j519, j520, j538, j522, j531, j524, j525, j526, j527, j528, j529, j530, j532, j533, j534, j535, j536, j542, j539, j540, j541, j543, j544, j545, j546, j552, j550, j557, j554, j560, j555, j556, j569, j558, j559, j561, j571, j563, j564, j565, j566, j567, j586, j579, j572, j573, j574, j575, j576, j577, j578, j580, j589, j581, j582, j584, new J(8, 8, 25.82314815d), j585, j587, new J(8, 1, 26.05648148d), j590, j591, j592, j593, j594, j597, j599, j606, j600, j601, j602, j603, j604, j605, new J(0, 0, 28.81111111d), j607, j609, new J(0, 2, 29.00555556d), new J(0, 4, 29.09444444d), new J(0, 6, 29.2d), new J(0, 3, 29.29444444d), new J(0, 8, 29.33333333d), new J(0, 5, 29.44444444d), new J(1, 1, 29.53703704d), new J(1, 7, 29.60185185d), new J(1, 2, 29.76851852d), new J(1, 4, 29.91666667d), new J(1, 6, 30.0d)};
        J j610 = new J(1, 6, 0.092592593d);
        J j611 = new J(1, 3, 0.25d);
        J j612 = new J(1, 8, 0.314814815d);
        J j613 = new J(1, 5, 0.5d);
        J j614 = new J(1, 0, 0.555555556d);
        J j615 = new J(2, 2, 0.600925926d);
        J j616 = new J(2, 7, 0.717592593d);
        J j617 = new J(2, 4, 0.821296296d);
        J j618 = j613;
        J j619 = new J(2, 6, 0.944444444d);
        J j620 = new J(2, 3, 1.05462963d);
        J[] jArr8 = jArr7;
        J j621 = new J(2, 8, 1.1d);
        J j622 = new J(2, 5, 1.22962963d);
        J j623 = new J(2, 0, 1.268518519d);
        J j624 = j620;
        J j625 = new J(2, 1, 1.333333333d);
        J j626 = j623;
        J j627 = new J(7, 7, 1.633333333d);
        J j628 = j625;
        J j629 = new J(7, 4, 1.9d);
        J j630 = new J(7, 6, 2.216666667d);
        J j631 = new J(7, 3, 2.5d);
        J j632 = new J(7, 8, 2.616666667d);
        J j633 = new J(7, 5, 2.95d);
        J j634 = new J(7, 0, 3.05d);
        J j635 = j627;
        J j636 = new J(7, 1, 3.216666667d);
        J j637 = new J(7, 2, 3.333333333d);
        J j638 = new J(6, 6, 3.667592593d);
        J j639 = j634;
        J j640 = new J(6, 3, 3.966666667d);
        J j641 = new J(6, 8, 4.089814815d);
        J j642 = new J(6, 5, 4.441666667d);
        J j643 = new J(6, 0, 4.547222222d);
        J j644 = new J(6, 1, 4.723148148d);
        J j645 = j638;
        J j646 = new J(6, 2, 4.846296296d);
        J j647 = new J(6, 7, 5.162962963d);
        J j648 = new J(6, 4, 5.444444444d);
        J j649 = new J(3, 3, 5.712037037d);
        J j650 = new J(3, 8, 5.822222222d);
        J j651 = new J(3, 5, 6.137037037d);
        J j652 = new J(3, 0, 6.231481481d);
        J j653 = new J(3, 1, 6.388888889d);
        J j654 = new J(3, 2, 6.499074074d);
        J j655 = j644;
        J j656 = new J(3, 7, 6.782407407d);
        J j657 = new J(3, 4, 7.034259259d);
        J j658 = new J(3, 6, 7.333333333d);
        J j659 = new J(8, 8, 7.378703704d);
        J j660 = j654;
        J j661 = new J(8, 5, 7.508333333d);
        J j662 = new J(8, 1, 7.612037037d);
        J j663 = new J(8, 0, 7.547222222d);
        J j664 = j662;
        J j665 = new J(8, 7, 7.774074074d);
        J j666 = new J(8, 4, 7.877777778d);
        J j667 = new J(8, 6, 8.000925926d);
        J j668 = new J(8, 3, 8.111111111d);
        J j669 = new J(5, 5, 8.481481481d);
        J j670 = new J(5, 0, 8.592592593d);
        J j671 = new J(5, 1, 8.777777778d);
        J j672 = new J(5, 2, 8.907407407d);
        J j673 = new J(5, 7, 9.240740741d);
        J j674 = new J(5, 4, 9.537037037d);
        J j675 = new J(5, 6, 9.888888889d);
        J j676 = new J(5, 3, 10.2037037d);
        J j677 = new J(5, 8, 10.33333333d);
        J j678 = new J(8, 2, 7.657407407d);
        J j679 = j668;
        J j680 = j677;
        J j681 = new J(0, 1, 10.42222222d);
        J j682 = new J(0, 2, 10.46111111d);
        J j683 = new J(0, 7, 10.56111111d);
        J j684 = new J(0, 4, 10.65d);
        J j685 = new J(0, 6, 10.75555556d);
        J j686 = new J(0, 3, 10.85d);
        J j687 = new J(0, 8, 10.88888889d);
        J j688 = new J(0, 5, 11.0d);
        J j689 = new J(1, 1, 11.09259259d);
        J j690 = j682;
        J j691 = new J(1, 2, 11.15740741d);
        J j692 = new J(1, 7, 11.32407407d);
        J j693 = new J(1, 4, 11.47222222d);
        J j694 = new J(1, 6, 11.64814815d);
        J j695 = new J(1, 3, 11.80555556d);
        J j696 = new J(1, 8, 11.87037037d);
        J j697 = new J(0, 0, 10.36666667d);
        J j698 = new J(1, 5, 12.05555556d);
        J j699 = new J(1, 0, 12.11111111d);
        J j700 = new J(2, 2, 12.15648148d);
        J j701 = j696;
        J j702 = new J(2, 7, 12.27314815d);
        J j703 = new J(2, 4, 12.37685185d);
        J j704 = new J(2, 6, 12.5d);
        J j705 = new J(2, 3, 12.61018519d);
        J j706 = new J(2, 8, 12.65555556d);
        J j707 = new J(2, 5, 12.78518519d);
        J j708 = new J(2, 0, 12.82407407d);
        J j709 = j707;
        J j710 = new J(2, 1, 12.88888889d);
        J j711 = new J(7, 7, 13.18888889d);
        J j712 = new J(7, 4, 13.45555556d);
        J j713 = new J(7, 6, 13.77222222d);
        J j714 = j708;
        J j715 = new J(7, 3, 14.05555556d);
        J j716 = new J(7, 5, 14.50555556d);
        J j717 = new J(7, 0, 14.60555556d);
        J j718 = new J(7, 1, 14.77222222d);
        J j719 = j717;
        J j720 = new J(7, 2, 14.88888889d);
        J j721 = j718;
        J j722 = new J(4, 4, 15.12592593d);
        J j723 = new J(7, 8, 14.17222222d);
        J j724 = new J(4, 6, 15.40740741d);
        J j725 = new J(4, 3, 15.65925926d);
        J j726 = new J(4, 8, 15.76296296d);
        J j727 = new J(4, 5, 16.05925926d);
        J j728 = new J(4, 0, 16.14814815d);
        J j729 = new J(4, 1, 16.2962963d);
        J j730 = new J(4, 2, 16.4d);
        J j731 = j728;
        J j732 = new J(4, 7, 16.66666667d);
        J j733 = new J(3, 3, 16.93425926d);
        J j734 = new J(3, 8, 17.04444444d);
        J j735 = new J(3, 5, 17.35925926d);
        J j736 = new J(3, 0, 17.4537037d);
        J j737 = j730;
        J j738 = new J(3, 1, 17.61111111d);
        J j739 = new J(3, 2, 17.7212963d);
        J j740 = new J(3, 7, 18.00462963d);
        J j741 = new J(3, 4, 18.25648148d);
        J j742 = new J(3, 6, 18.55555556d);
        J j743 = new J(8, 8, 18.60092593d);
        J j744 = new J(8, 5, 18.73055556d);
        J j745 = new J(8, 0, 18.76944444d);
        J j746 = j736;
        J j747 = new J(8, 1, 18.83425926d);
        J j748 = new J(8, 2, 18.87962963d);
        J j749 = new J(8, 7, 18.9962963d);
        J j750 = new J(8, 4, 19.1d);
        J j751 = new J(8, 6, 19.22314815d);
        J j752 = new J(8, 3, 19.33333333d);
        J j753 = new J(5, 5, 19.7037037d);
        J j754 = new J(5, 0, 19.81481481d);
        J j755 = new J(5, 1, 20.0d);
        J j756 = j753;
        J j757 = new J(5, 2, 20.12962963d);
        J j758 = new J(5, 7, 20.46296296d);
        J j759 = new J(5, 4, 20.75925926d);
        J j760 = new J(5, 6, 21.11111111d);
        J j761 = new J(5, 3, 21.42592593d);
        J j762 = new J(5, 8, 21.55555556d);
        J j763 = j755;
        J j764 = new J(0, 1, 21.64444444d);
        J j765 = new J(0, 2, 21.68333333d);
        J j766 = new J(0, 7, 21.78333333d);
        J j767 = new J(0, 4, 21.87222222d);
        J j768 = new J(0, 6, 21.97777778d);
        J j769 = new J(0, 3, 22.07222222d);
        J j770 = new J(0, 8, 22.11111111d);
        J j771 = new J(0, 5, 22.22222222d);
        J j772 = new J(1, 1, 22.31481481d);
        J j773 = j765;
        J j774 = new J(1, 2, 22.37962963d);
        J j775 = new J(1, 7, 22.5462963d);
        J j776 = new J(1, 4, 22.69444444d);
        J j777 = new J(1, 6, 22.87037037d);
        J j778 = new J(1, 3, 23.02777778d);
        J j779 = new J(1, 8, 23.09259259d);
        J j780 = new J(0, 0, 21.58888889d);
        J j781 = new J(1, 5, 23.27777778d);
        J j782 = new J(1, 0, 23.33333333d);
        J j783 = new J(2, 2, 23.3787037d);
        J j784 = j779;
        J j785 = new J(2, 7, 23.49537037d);
        J j786 = new J(2, 4, 23.59907407d);
        J j787 = new J(2, 6, 23.72222222d);
        J j788 = new J(2, 3, 23.83240741d);
        J j789 = new J(2, 8, 23.87777778d);
        J j790 = new J(2, 5, 24.00740741d);
        J j791 = new J(2, 0, 24.0462963d);
        J j792 = j790;
        J j793 = new J(2, 1, 24.11111111d);
        J j794 = new J(7, 7, 24.41111111d);
        J j795 = new J(7, 4, 24.67777778d);
        J j796 = new J(7, 6, 24.99444444d);
        J j797 = j791;
        J j798 = new J(7, 3, 25.27777778d);
        J j799 = new J(7, 5, 25.72777778d);
        J j800 = new J(7, 0, 25.82777778d);
        J j801 = new J(7, 1, 25.99444444d);
        J j802 = j800;
        J j803 = new J(7, 2, 26.11111111d);
        J j804 = j801;
        J j805 = new J(4, 4, 26.34814815d);
        J j806 = new J(7, 8, 25.39444444d);
        J j807 = new J(4, 6, 26.62962963d);
        J j808 = new J(4, 3, 26.88148148d);
        J j809 = new J(4, 8, 26.98518519d);
        J j810 = new J(4, 5, 27.28148148d);
        J j811 = new J(4, 0, 27.37037037d);
        J j812 = new J(4, 1, 27.51851852d);
        J j813 = new J(4, 2, 27.62222222d);
        J j814 = j811;
        J j815 = new J(4, 7, 27.88888889d);
        J j816 = new J(6, 6, 28.22314815d);
        J j817 = new J(6, 3, 28.52222222d);
        J j818 = new J(6, 8, 28.64537037d);
        J j819 = j812;
        J j820 = j819;
        J j821 = new J(6, 5, 28.99722222d);
        J j822 = new J(6, 0, 29.10277778d);
        J j823 = j822;
        J[] jArr9 = {j610, j611, j612, j618, j614, j615, j616, j617, j619, j624, j621, j622, j626, j628, j635, j629, j630, j631, j632, j633, j639, j636, j637, j645, j640, j641, j642, j643, j655, j646, j647, j648, j649, j650, j651, j652, j653, j660, j656, j657, j658, j659, j661, j663, j664, j678, j665, j666, j667, j679, j669, j670, j671, j672, j673, j674, j675, j676, j680, j697, j681, j690, j683, j684, j685, j686, j687, j688, j689, j691, j692, j693, j694, j695, j701, j698, j699, j700, j702, j703, j704, j705, j706, j709, j714, j710, j711, j712, j713, j715, j723, j716, j719, j721, j720, j722, j724, j725, j726, j727, j731, j729, j737, j732, j733, j734, j735, j746, j738, j739, j740, j741, j742, j743, j744, j745, j747, j748, j749, j750, j751, j752, j756, j754, j763, j757, j758, j759, j760, j761, j762, j780, j764, j773, j766, j767, j768, j769, j770, j771, j772, j774, j775, j776, j777, j778, j784, j781, j782, j783, j785, j786, j787, j788, j789, j792, j797, j793, j794, j795, j796, j798, j806, j799, j802, j804, j803, j805, j807, j808, j809, j810, j814, j819, j813, j815, j816, j817, j818, j821, j823, new J(6, 1, 29.2787037d), new J(6, 2, 29.40185185d), new J(6, 7, 29.71851852d), new J(6, 4, 30.0d)};
        double d4 = d2;
        double I02 = I0(d4, 30);
        int i3 = (int) (d4 / 30.0d);
        if (i3 == 0 || i3 == 4 || i3 == 8) {
            if (i2 == 0) {
                J[] jArr10 = jArr3;
                return jArr10[K.a(I02, jArr10)].f484b;
            }
            J[] jArr11 = jArr3;
            return jArr11[K.a(I02, jArr11)].f485c;
        } else if (i3 == 1 || i3 == 5 || i3 == 9) {
            if (i2 == 0) {
                J[] jArr12 = jArr6;
                return jArr12[K.a(I02, jArr12)].f484b;
            }
            J[] jArr13 = jArr6;
            return jArr13[K.a(I02, jArr13)].f485c;
        } else if (i3 == 2 || i3 == 6 || i3 == 10) {
            if (i2 == 0) {
                J[] jArr14 = jArr8;
                return jArr14[K.a(I02, jArr14)].f484b;
            }
            J[] jArr15 = jArr8;
            return jArr15[K.a(I02, jArr15)].f485c;
        } else if (i2 == 0) {
            return jArr9[K.a(I02, jArr9)].f484b;
        } else {
            return jArr9[K.a(I02, jArr9)].f485c;
        }
    }

    public static boolean z(Editable editable, KeyEvent keyEvent, boolean z2) {
        v[] vVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!(selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd || (vVarArr = (v[]) editable.getSpans(selectionStart, selectionEnd, v.class)) == null || vVarArr.length <= 0)) {
            int length = vVarArr.length;
            int i2 = 0;
            while (i2 < length) {
                v vVar = vVarArr[i2];
                int spanStart = editable.getSpanStart(vVar);
                int spanEnd = editable.getSpanEnd(vVar);
                if ((!z2 || spanStart != selectionStart) && ((z2 || spanEnd != selectionStart) && (selectionStart <= spanStart || selectionStart >= spanEnd))) {
                    i2++;
                } else {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static String z0(int i2, M[] mArr) {
        String str = "";
        for (int i3 = 0; i3 < mArr.length; i3++) {
            if (i2 == mArr[i3].f508a) {
                StringBuilder b3 = f.b(str);
                b3.append(String.valueOf(i3 + 1));
                b3.append(" ");
                str = b3.toString();
            }
        }
        String replace = str.trim().replace(" ", ", ");
        if (replace == "") {
            return replace;
        }
        return a.s("(", replace, ")=");
    }

    public void A(String str, boolean z2) {
        Context context = (Context) this.f146c;
        File file = new File(context.getFilesDir(), "BrahmaVed");
        File file2 = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "BrahmaVed");
        StringBuilder sb = new StringBuilder();
        sb.append(file2);
        String str2 = File.separator;
        File file3 = new File(com.google.common.math.a.j(sb, str2, str));
        File file4 = new File(file + str2 + str);
        file3.delete();
        if (file4.exists()) {
            file4.delete();
        }
        if (z2) {
            String m02 = m0("GoogleAccountName");
            if (!m02.isEmpty()) {
                H h2 = new H(context, m02);
                GoogleAccountManager googleAccountManager = new GoogleAccountManager(context);
                h2.f440d = str;
                Account accountByName = googleAccountManager.getAccountByName(m02);
                new G(h2, 3).execute(new Account[]{accountByName});
            }
        }
    }

    public double B(int i2, int i3, int i4, double d2) {
        int i5 = i4;
        int i6 = i4;
        l lVar = new l(i6, 4, 15, 0.0d);
        l lVar2 = new l(i6, i3, i2, d2);
        double b02 = (((lVar2.f1310a - lVar.f1310a) / ((double) b0("daysInYear"))) + ((double) i5)) - 1900.0d;
        if (lVar.f1310a > lVar2.f1310a) {
            int i7 = i5 - 1;
            b02 = (((lVar2.f1310a - new l(i7, 4, 15, 0.0d).f1310a) / ((double) b0("daysInYear"))) + ((double) i7)) - 1900.0d;
        }
        return ((((b02 * b02) * 1.11E-4d) + (50.2388475d * b02)) / 3600.0d) + 22.375d;
    }

    public double C(int i2, int i3, int i4, double d2) {
        double b02 = (new l(i4, i3, i2, d2).f1310a - new l(1900, 1, 1, 0.0d).f1310a) / ((double) b0("daysInYear"));
        return ((((b02 * b02) * 1.11E-4d) + (50.2388475d * b02)) / 3600.0d) + 22.366666666666667d;
    }

    public double D(int i2, int i3, int i4, double d2) {
        double d3;
        int i5 = i4;
        int i6 = i4;
        l lVar = new l(i6, 4, 15, 0.0d);
        l lVar2 = new l(i6, i3, i2, d2);
        double d4 = lVar.f1310a;
        double d5 = lVar2.f1310a;
        if (d4 > d5) {
            int i7 = i5 - 1;
            d3 = (((lVar2.f1310a - new l(i7, 4, 15, 0.0d).f1310a) / ((double) b0("daysInYear"))) + ((double) i7)) - 291.0d;
        } else {
            d3 = (((d5 - d4) / ((double) b0("daysInYear"))) + ((double) i5)) - 291.0d;
        }
        return (d3 * 50.2388475d) / 3600.0d;
    }

    public c D0(c cVar) {
        d dVar = (d) ((HashMap) this.f145b).get(cVar);
        if (dVar != null) {
            return dVar;
        }
        if (cVar instanceof b) {
            return cVar;
        }
        return new j(cVar);
    }

    public d E0(String str) {
        d J2 = J(str);
        if (J2 == null) {
            return new d(str, -1);
        }
        return J2;
    }

    public void F0(e eVar) {
        double d2 = eVar.f1274b;
        double d3 = eVar.f1275c;
        ((s) this.f145b).getClass();
        double h2 = s.h(d2, d3);
        int i2 = (h2 > 0.0d ? 1 : (h2 == 0.0d ? 0 : -1));
        double[] dArr = eVar.f1273a;
        if (i2 < 0) {
            double g = s.g(eVar.f1274b + 180.0d);
            eVar.f1274b = g;
            dArr[1] = g;
            h2 = s.h(g, eVar.f1275c);
        }
        double d4 = (180.0d - h2) / 3.0d;
        dArr[2] = s.g(eVar.f1274b + d4);
        dArr[3] = s.g((d4 * 2.0d) + eVar.f1274b);
        double d5 = h2 / 3.0d;
        dArr[11] = s.g(eVar.f1275c + d5);
        dArr[12] = s.g((d5 * 2.0d) + eVar.f1275c);
    }

    public boolean G0(int i2, androidx.constraintlayout.widget.f fVar, u.d dVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int[] iArr = dVar.f5587p0;
        int i3 = iArr[0];
        C0446b bVar = (C0446b) this.f146c;
        bVar.f5780a = i3;
        bVar.f5781b = iArr[1];
        bVar.f5782c = dVar.q();
        bVar.f5783d = dVar.k();
        bVar.f5787i = false;
        bVar.f5788j = i2;
        if (bVar.f5780a == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bVar.f5781b == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || dVar.f5554W <= 0.0f) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z3 || dVar.f5554W <= 0.0f) {
            z5 = false;
        } else {
            z5 = true;
        }
        int[] iArr2 = dVar.f5591t;
        if (z4 && iArr2[0] == 4) {
            bVar.f5780a = 1;
        }
        if (z5 && iArr2[1] == 4) {
            bVar.f5781b = 1;
        }
        fVar.b(dVar, bVar);
        dVar.O(bVar.f5784e);
        dVar.L(bVar.f5785f);
        dVar.f5538E = bVar.f5786h;
        dVar.I(bVar.g);
        bVar.f5788j = 0;
        return bVar.f5787i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v0, resolved type: H0.M[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: H0.M[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: H0.M[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: H0.M[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v12, resolved type: H0.M[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v22, resolved type: H0.M} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v26, resolved type: H0.M} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: H0.M[]} */
    /* JADX WARNING: type inference failed for: r5v20, types: [H0.M, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v3, types: [H0.M, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String[] H(A0.o r19, A0.o r20, int r21, int r22, int r23, int r24) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r24
            r5 = 9
            java.lang.String[] r6 = new java.lang.String[r5]
            r7 = 0
            java.lang.String r8 = ""
            r6[r7] = r8
            r9 = 1
            r6[r9] = r8
            r10 = 2
            r6[r10] = r8
            r10 = 3
            r6[r10] = r8
            r10 = 4
            r6[r10] = r8
            r10 = 5
            r6[r10] = r8
            r10 = 6
            r6[r10] = r8
            r10 = 7
            r6[r10] = r8
            r10 = 8
            r6[r10] = r8
            double[] r10 = r19.d()
            double[] r10 = O0(r10, r4)
            boolean[] r11 = new boolean[r5]
            r11 = {0, 0, 0, 0, 0, 0, 0, 0, 0} // fill-array
            r0.f147d = r11
            r11 = 12
            H0.M[] r12 = new H0.M[r11]
            r13 = r7
        L_0x0040:
            if (r13 >= r11) goto L_0x006f
            H0.M r14 = new H0.M
            r14.<init>()
            r12[r13] = r14
            r15 = r6
            r5 = r10[r13]
            int r5 = r0.f0(r5)
            r14.f508a = r5
            r5 = r12[r13]
            r14 = r12
            r11 = r10[r13]
            int r11 = x0(r11, r7)
            r5.f509b = r11
            r5 = r14[r13]
            r11 = r10[r13]
            int r11 = x0(r11, r9)
            r5.f510c = r11
            int r13 = r13 + r9
            r12 = r14
            r6 = r15
            r5 = 9
            r11 = 12
            goto L_0x0040
        L_0x006f:
            r15 = r6
            r14 = r12
            H0.M[] r10 = new H0.M[r5]
            r11 = r7
        L_0x0074:
            if (r11 >= r5) goto L_0x00cf
            H0.M r5 = new H0.M
            r5.<init>()
            r10[r11] = r5
            if (r11 != r9) goto L_0x0092
            r12 = -1
            if (r3 == r12) goto L_0x0092
            r5.f508a = r3
            r12 = r22
            r5.f509b = r12
            r13 = r23
            r5.f510c = r13
            r16 = r8
            r6 = r9
            r17 = r10
            goto L_0x00c6
        L_0x0092:
            r12 = r22
            r13 = r23
            java.lang.Object r6 = r2.f27e
            H0.N1 r6 = (H0.N1) r6
            double[] r6 = r6.f538c
            r16 = r8
            r7 = r6[r11]
            int r6 = r0.f0(r7)
            r5.f508a = r6
            r5 = r10[r11]
            java.lang.Object r6 = r2.f27e
            H0.N1 r6 = (H0.N1) r6
            double[] r7 = r6.f538c
            r17 = r10
            r9 = r7[r11]
            r7 = 0
            int r9 = x0(r9, r7)
            r5.f509b = r9
            r5 = r17[r11]
            double[] r6 = r6.f538c
            r9 = r6[r11]
            r6 = 1
            int r8 = x0(r9, r6)
            r5.f510c = r8
        L_0x00c6:
            int r11 = r11 + r6
            r9 = r6
            r8 = r16
            r10 = r17
            r5 = 9
            goto L_0x0074
        L_0x00cf:
            r16 = r8
            r17 = r10
            java.lang.String r3 = "CSSLord"
            boolean r5 = r0.Q(r3)
            java.lang.String r9 = "CStarLord"
            java.lang.String r10 = ")$"
            java.lang.String r11 = "("
            if (r5 != 0) goto L_0x0132
            boolean r5 = r0.Q(r9)
            if (r5 != 0) goto L_0x0132
            r5 = r7
            r3 = 9
        L_0x00ea:
            if (r5 >= r3) goto L_0x023b
            r12 = r14
            java.lang.String r3 = A0(r5, r12)
            r15[r5] = r3
            r13 = r16
            if (r3 != r13) goto L_0x0129
            java.lang.Object r3 = r0.f147d
            boolean[] r3 = (boolean[]) r3
            r8 = 1
            r3[r5] = r8
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            java.lang.Object r6 = r2.f27e
            H0.N1 r6 = (H0.N1) r6
            double[] r6 = r6.f538c
            r7 = r6[r5]
            int r6 = r1.i(r7)
            int r6 = r6 - r4
            r7 = 12
            int r8 = J0(r6, r7)
            r7 = 1
            int r8 = r8 + r7
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r3.append(r8)
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            r15[r5] = r3
            goto L_0x012a
        L_0x0129:
            r7 = 1
        L_0x012a:
            int r5 = r5 + r7
            r14 = r12
            r16 = r13
            r3 = 9
            r7 = 0
            goto L_0x00ea
        L_0x0132:
            r12 = r14
            r13 = r16
            boolean r5 = r0.Q(r3)
            if (r5 == 0) goto L_0x018d
            boolean r5 = r0.Q(r9)
            if (r5 != 0) goto L_0x018d
            r3 = 9
            r5 = 0
        L_0x0144:
            if (r5 >= r3) goto L_0x023b
            java.lang.String r3 = A0(r5, r12)
            r15[r5] = r3
            if (r3 != r13) goto L_0x0188
            java.lang.String r3 = B0(r5, r12)
            r15[r5] = r3
            if (r3 != r13) goto L_0x0188
            java.lang.Object r3 = r0.f147d
            boolean[] r3 = (boolean[]) r3
            r7 = 1
            r3[r5] = r7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            java.lang.Object r8 = r2.f27e
            H0.N1 r8 = (H0.N1) r8
            double[] r8 = r8.f538c
            r6 = r8[r5]
            int r6 = r1.i(r6)
            int r6 = r6 - r4
            r7 = 12
            int r8 = J0(r6, r7)
            r7 = 1
            int r8 = r8 + r7
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r3.append(r8)
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            r15[r5] = r3
            goto L_0x0189
        L_0x0188:
            r7 = 1
        L_0x0189:
            int r5 = r5 + r7
            r3 = 9
            goto L_0x0144
        L_0x018d:
            boolean r3 = r0.Q(r3)
            if (r3 != 0) goto L_0x01e5
            boolean r3 = r0.Q(r9)
            if (r3 == 0) goto L_0x01e5
            r3 = 9
            r5 = 0
        L_0x019c:
            if (r5 >= r3) goto L_0x023b
            java.lang.String r3 = A0(r5, r12)
            r15[r5] = r3
            if (r3 != r13) goto L_0x01e0
            java.lang.String r3 = z0(r5, r12)
            r15[r5] = r3
            if (r3 != r13) goto L_0x01e0
            java.lang.Object r3 = r0.f147d
            boolean[] r3 = (boolean[]) r3
            r7 = 1
            r3[r5] = r7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            java.lang.Object r8 = r2.f27e
            H0.N1 r8 = (H0.N1) r8
            double[] r8 = r8.f538c
            r6 = r8[r5]
            int r6 = r1.i(r6)
            int r6 = r6 - r4
            r7 = 12
            int r8 = J0(r6, r7)
            r7 = 1
            int r8 = r8 + r7
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r3.append(r8)
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            r15[r5] = r3
            goto L_0x01e1
        L_0x01e0:
            r7 = 1
        L_0x01e1:
            int r5 = r5 + r7
            r3 = 9
            goto L_0x019c
        L_0x01e5:
            r3 = 9
            r5 = 0
        L_0x01e8:
            if (r5 >= r3) goto L_0x023b
            java.lang.String r3 = A0(r5, r12)
            r15[r5] = r3
            if (r3 != r13) goto L_0x0234
            java.lang.String r3 = B0(r5, r12)
            r15[r5] = r3
            if (r3 != r13) goto L_0x0234
            java.lang.String r3 = z0(r5, r12)
            r15[r5] = r3
            if (r3 != r13) goto L_0x0234
            java.lang.Object r3 = r0.f147d
            boolean[] r3 = (boolean[]) r3
            r7 = 1
            r3[r5] = r7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            java.lang.Object r8 = r2.f27e
            H0.N1 r8 = (H0.N1) r8
            double[] r8 = r8.f538c
            r6 = r8[r5]
            int r6 = r1.i(r6)
            int r6 = r6 - r4
            r7 = 12
            int r6 = J0(r6, r7)
            r8 = 1
            int r6 = r6 + r8
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r3.append(r6)
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            r15[r5] = r3
            goto L_0x0237
        L_0x0234:
            r7 = 12
            r8 = 1
        L_0x0237:
            int r5 = r5 + r8
            r3 = 9
            goto L_0x01e8
        L_0x023b:
            r1 = 9
            r2 = 0
        L_0x023e:
            if (r2 >= r1) goto L_0x0268
            r3 = 0
        L_0x0241:
            if (r3 >= r1) goto L_0x0254
            r1 = r17[r3]
            int r4 = r1.f508a
            if (r4 == r2) goto L_0x024d
            int r1 = r1.f509b
            if (r1 != r2) goto L_0x024f
        L_0x024d:
            r1 = 1
            goto L_0x0264
        L_0x024f:
            r1 = 1
            int r3 = r3 + r1
            r1 = 9
            goto L_0x0241
        L_0x0254:
            r1 = 1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = r15[r2]
            java.lang.String r5 = "+"
            java.lang.String r3 = com.google.common.math.a.j(r3, r4, r5)
            r15[r2] = r3
        L_0x0264:
            int r2 = r2 + r1
            r1 = 9
            goto L_0x023e
        L_0x0268:
            r7 = 0
        L_0x0269:
            if (r7 >= r1) goto L_0x028a
            r2 = r17[r7]
            int r3 = r2.f508a
            if (r3 == r7) goto L_0x0278
            int r2 = r2.f509b
            if (r2 != r7) goto L_0x0276
            goto L_0x0278
        L_0x0276:
            r2 = 1
            goto L_0x0288
        L_0x0278:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = r15[r7]
            java.lang.String r4 = "^"
            java.lang.String r2 = com.google.common.math.a.j(r2, r3, r4)
            r15[r7] = r2
            goto L_0x0276
        L_0x0288:
            int r7 = r7 + r2
            goto L_0x0269
        L_0x028a:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.m.H(A0.o, A0.o, int, int, int, int):java.lang.String[]");
    }

    public d J(String str) {
        return (d) ((n) this.f146c).a(str);
    }

    public U K(String str, Class cls) {
        U u2;
        S s2;
        g.e(str, "key");
        Y y2 = (Y) this.f145b;
        y2.getClass();
        LinkedHashMap linkedHashMap = y2.f3455a;
        U u3 = (U) linkedHashMap.get(str);
        boolean isInstance = cls.isInstance(u3);
        X x2 = (X) this.f146c;
        if (isInstance) {
            if (x2 instanceof S) {
                s2 = (S) x2;
            } else {
                s2 = null;
            }
            if (s2 != null) {
                g.b(u3);
                C0221o oVar = s2.g;
                if (oVar != null) {
                    C0351d dVar = s2.f3441i;
                    g.b(dVar);
                    N.a(u3, dVar, oVar);
                }
            }
            g.c(u3, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return u3;
        }
        C0076c cVar = new C0076c((C0075b) this.f147d);
        cVar.f1878a.put(V.f3452d, str);
        try {
            u2 = x2.n(cls, cVar);
        } catch (AbstractMethodError unused) {
            u2 = x2.a(cls);
        }
        g.e(u2, "viewModel");
        U u4 = (U) linkedHashMap.put(str, u2);
        if (u4 != null) {
            u4.b();
        }
        return u2;
    }

    public void K0(C0219m mVar) {
        C0190i iVar = (C0190i) this.f147d;
        if (iVar != null) {
            iVar.run();
        }
        C0190i iVar2 = new C0190i((C0227v) this.f145b, mVar);
        this.f147d = iVar2;
        ((Handler) this.f146c).postAtFrontOfQueue(iVar2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object L0(java.lang.CharSequence r17, int r18, int r19, int r20, boolean r21, androidx.emoji2.text.n r22) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r22
            androidx.emoji2.text.o r5 = new androidx.emoji2.text.o
            java.lang.Object r6 = r0.f146c
            C0.i r6 = (C0.i) r6
            java.lang.Object r6 = r6.f139f
            androidx.emoji2.text.r r6 = (androidx.emoji2.text.r) r6
            r7 = 0
            r8 = 0
            r5.<init>(r6, r7, r8)
            int r6 = java.lang.Character.codePointAt(r17, r18)
            r9 = 1
            r10 = r6
            r11 = r7
            r12 = r9
            r6 = r18
            r7 = r6
        L_0x0024:
            r13 = 2
            if (r6 >= r2) goto L_0x00c1
            if (r11 >= r3) goto L_0x00c1
            if (r12 == 0) goto L_0x00c1
            androidx.emoji2.text.r r14 = r5.f3110c
            android.util.SparseArray r14 = r14.f3126a
            if (r14 != 0) goto L_0x0033
            r14 = r8
            goto L_0x0039
        L_0x0033:
            java.lang.Object r14 = r14.get(r10)
            androidx.emoji2.text.r r14 = (androidx.emoji2.text.r) r14
        L_0x0039:
            int r15 = r5.f3108a
            r8 = 3
            if (r15 == r13) goto L_0x004d
            if (r14 != 0) goto L_0x0045
            r5.a()
        L_0x0043:
            r14 = r9
            goto L_0x007e
        L_0x0045:
            r5.f3108a = r13
            r5.f3110c = r14
            r5.f3113f = r9
        L_0x004b:
            r14 = r13
            goto L_0x007e
        L_0x004d:
            if (r14 == 0) goto L_0x0057
            r5.f3110c = r14
            int r14 = r5.f3113f
            int r14 = r14 + r9
            r5.f3113f = r14
            goto L_0x004b
        L_0x0057:
            r14 = 65038(0xfe0e, float:9.1138E-41)
            if (r10 != r14) goto L_0x0060
        L_0x005c:
            r5.a()
            goto L_0x0043
        L_0x0060:
            r14 = 65039(0xfe0f, float:9.1139E-41)
            if (r10 != r14) goto L_0x0066
            goto L_0x004b
        L_0x0066:
            androidx.emoji2.text.r r14 = r5.f3110c
            androidx.emoji2.text.u r15 = r14.f3127b
            if (r15 == 0) goto L_0x005c
            int r15 = r5.f3113f
            if (r15 != r9) goto L_0x0078
            boolean r14 = r5.b()
            if (r14 == 0) goto L_0x005c
            androidx.emoji2.text.r r14 = r5.f3110c
        L_0x0078:
            r5.f3111d = r14
            r5.a()
            r14 = r8
        L_0x007e:
            r5.f3112e = r10
            if (r14 == r9) goto L_0x00ad
            if (r14 == r13) goto L_0x009f
            if (r14 == r8) goto L_0x0087
            goto L_0x00be
        L_0x0087:
            if (r21 != 0) goto L_0x0093
            androidx.emoji2.text.r r8 = r5.f3111d
            androidx.emoji2.text.u r8 = r8.f3127b
            boolean r8 = r0.y0(r1, r7, r6, r8)
            if (r8 != 0) goto L_0x009d
        L_0x0093:
            androidx.emoji2.text.r r8 = r5.f3111d
            androidx.emoji2.text.u r8 = r8.f3127b
            boolean r12 = r4.b(r1, r7, r6, r8)
            int r11 = r11 + 1
        L_0x009d:
            r7 = r6
            goto L_0x00be
        L_0x009f:
            int r8 = java.lang.Character.charCount(r10)
            int r8 = r8 + r6
            if (r8 >= r2) goto L_0x00ab
            int r6 = java.lang.Character.codePointAt(r1, r8)
            r10 = r6
        L_0x00ab:
            r6 = r8
            goto L_0x00be
        L_0x00ad:
            int r6 = java.lang.Character.codePointAt(r1, r7)
            int r6 = java.lang.Character.charCount(r6)
            int r6 = r6 + r7
            if (r6 >= r2) goto L_0x009d
            int r7 = java.lang.Character.codePointAt(r1, r6)
            r10 = r7
            goto L_0x009d
        L_0x00be:
            r8 = 0
            goto L_0x0024
        L_0x00c1:
            int r2 = r5.f3108a
            if (r2 != r13) goto L_0x00ec
            androidx.emoji2.text.r r2 = r5.f3110c
            androidx.emoji2.text.u r2 = r2.f3127b
            if (r2 == 0) goto L_0x00ec
            int r2 = r5.f3113f
            if (r2 > r9) goto L_0x00d5
            boolean r2 = r5.b()
            if (r2 == 0) goto L_0x00ec
        L_0x00d5:
            if (r11 >= r3) goto L_0x00ec
            if (r12 == 0) goto L_0x00ec
            if (r21 != 0) goto L_0x00e5
            androidx.emoji2.text.r r2 = r5.f3110c
            androidx.emoji2.text.u r2 = r2.f3127b
            boolean r2 = r0.y0(r1, r7, r6, r2)
            if (r2 != 0) goto L_0x00ec
        L_0x00e5:
            androidx.emoji2.text.r r2 = r5.f3110c
            androidx.emoji2.text.u r2 = r2.f3127b
            r4.b(r1, r7, r6, r2)
        L_0x00ec:
            java.lang.Object r1 = r22.getResult()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.m.L0(java.lang.CharSequence, int, int, int, boolean, androidx.emoji2.text.n):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.io.File} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v13, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v14, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v15, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v16, resolved type: java.io.ObjectInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: java.io.ObjectInputStream} */
    /* JADX WARNING: type inference failed for: r5v25, types: [java.io.FileInputStream] */
    /* JADX WARNING: type inference failed for: r5v26, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r5v28 */
    /* JADX WARNING: type inference failed for: r5v30 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x011b */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.content.ContentValues M0(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f146c
            android.content.Context r0 = (android.content.Context) r0
            java.io.File r1 = new java.io.File
            java.lang.String r2 = android.os.Environment.DIRECTORY_DOCUMENTS
            java.io.File r0 = r0.getExternalFilesDir(r2)
            java.lang.String r2 = "BrahmaVed"
            r1.<init>(r0, r2)
            boolean r0 = r1.exists()
            r3 = 0
            if (r0 != 0) goto L_0x001e
            java.lang.String r12 = "Directory Not Created"
        L_0x001a:
            android.util.Log.d(r2, r12)
            return r3
        L_0x001e:
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r5 = "Name"
            java.lang.String r6 = "name"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthDay"
            java.lang.String r6 = "day"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthMonth"
            java.lang.String r6 = "month"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthYear"
            java.lang.String r6 = "year"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthHour"
            java.lang.String r6 = "hour"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthMinute"
            java.lang.String r6 = "minute"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthSecond"
            java.lang.String r6 = "second"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthPlace"
            java.lang.String r6 = "placeofbirth"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthPlaceLongitude"
            java.lang.String r6 = "longitude"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthPlaceLatitude"
            java.lang.String r6 = "latitude"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthPlaceGMT"
            java.lang.String r6 = "gmt"
            r4.put(r5, r6)
            java.lang.String r5 = "BirthPlaceDST"
            java.lang.String r6 = "dst"
            r4.put(r5, r6)
            java.lang.String r5 = "RPPlace"
            java.lang.String r6 = "rpplaceofbirth"
            r4.put(r5, r6)
            java.lang.String r5 = "RPPlaceLongitude"
            java.lang.String r6 = "rplongitude"
            r4.put(r5, r6)
            java.lang.String r5 = "RPPlaceLatitude"
            java.lang.String r6 = "rplatitude"
            r4.put(r5, r6)
            java.lang.String r5 = "RPPlaceGMT"
            java.lang.String r6 = "rpgmt"
            r4.put(r5, r6)
            java.lang.String r5 = "RPPlaceDST"
            java.lang.String r6 = "rpdst"
            r4.put(r5, r6)
            java.lang.String r5 = "Gender"
            java.lang.String r6 = "gender"
            r4.put(r5, r6)
            java.lang.String r5 = "Events"
            java.lang.String r6 = "events"
            r4.put(r5, r6)
            java.lang.String r5 = "Notes"
            java.lang.String r6 = "notes"
            r4.put(r5, r6)
            java.lang.String r5 = "Prashna"
            java.lang.String r6 = "prashna"
            r4.put(r5, r6)
            java.lang.String r5 = "BTR"
            r4.put(r5, r5)
            java.lang.String r5 = "RP"
            r4.put(r5, r5)
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r6.<init>()     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r6.append(r1)     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            java.lang.String r1 = java.io.File.separator     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r6.append(r1)     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r6.append(r12)     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            java.lang.String r12 = r6.toString()     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r5.<init>(r12)     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            java.io.ObjectInputStream r12 = new java.io.ObjectInputStream     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r12.<init>(r5)     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            java.lang.String r1 = ""
            r6 = r1
        L_0x00e6:
            java.lang.Object r7 = r12.readObject()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            java.lang.String r8 = "::"
            java.lang.String[] r7 = r7.split(r8)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            r8 = 0
            r8 = r7[r8]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            java.lang.String r6 = r8.trim()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            r8 = 1
            r9 = r7[r8]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            java.lang.String r10 = "null"
            boolean r9 = r9.equals(r10)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            if (r9 == 0) goto L_0x010b
            r7[r8] = r1     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            goto L_0x010b
        L_0x0107:
            r12 = move-exception
            goto L_0x012c
        L_0x0109:
            r12 = move-exception
            goto L_0x0139
        L_0x010b:
            java.lang.Object r9 = r4.get(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            r7 = r7[r8]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            java.lang.String r7 = r7.trim()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            r0.put(r9, r7)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0122, EOFException -> 0x011b }
            goto L_0x00e6
        L_0x011b:
            r5.close()     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r12.close()     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            goto L_0x013c
        L_0x0122:
            java.lang.Object r7 = r4.get(r6)     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            r0.put(r7, r1)     // Catch:{ ClassNotFoundException -> 0x0109, FileNotFoundException -> 0x0135, IOException -> 0x0107 }
            goto L_0x00e6
        L_0x012c:
            java.lang.String r1 = "IOException occured while reading the file"
        L_0x012e:
            android.util.Log.d(r2, r1)
            r12.printStackTrace()
            goto L_0x013c
        L_0x0135:
            java.lang.String r12 = "File not found to read"
            goto L_0x001a
        L_0x0139:
            java.lang.String r1 = "ClassNotFoundException hit while trying to read"
            goto L_0x012e
        L_0x013c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.m.M0(java.lang.String):android.content.ContentValues");
    }

    public int[] O(int i2, int[] iArr) {
        C0003b bVar = (C0003b) this.f145b;
        Objects.requireNonNull(bVar);
        int[] iArr2 = new int[9];
        for (int i3 = 0; i3 < 9; i3++) {
            int[][] iArr3 = bVar.f740z;
            if (i3 == i2) {
                iArr2[i3] = iArr3[i2][i3];
            } else {
                double J02 = (double) J0(iArr[i3] - iArr[i2], 12);
                if ((J02 <= 3.0d || J02 >= 9.0d) && iArr[i2] != iArr[i3]) {
                    iArr2[i3] = iArr3[i2][i3] + bVar.f737w;
                } else {
                    iArr2[i3] = iArr3[i2][i3] + bVar.f738x;
                }
            }
        }
        return iArr2;
    }

    public double P(String str) {
        ContentValues M02 = M0(str);
        if (M02.containsKey("BTR")) {
            return M02.getAsDouble("BTR").doubleValue();
        }
        return 0.0d;
    }

    public File P0(Bitmap bitmap) {
        try {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "BrahmaVed");
            if (!file.exists() && !file.mkdirs()) {
                Log.d("DC:UserList:saveImages", "Could not create Directory");
            }
            Calendar instance = Calendar.getInstance();
            File file2 = new File(file, "ScreenShot_" + instance.get(5) + "_" + (instance.get(2) + 1) + "_" + instance.get(1) + "_" + instance.get(11) + instance.get(12) + "_" + instance.get(13) + ".jpeg");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file2;
        } catch (OutOfMemoryError unused) {
            Toast.makeText((Context) this.f146c, "Not sufficient Memory available, hence cannot continue", 1).show();
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean Q(String str) {
        HashMap hashMap = new HashMap();
        Boolean bool = Boolean.FALSE;
        hashMap.put("screenON", bool);
        Boolean bool2 = Boolean.TRUE;
        hashMap.put("GAMES", bool2);
        hashMap.put("SIDEREAL", bool);
        hashMap.put("NODES", bool);
        hashMap.put("YOGI", bool2);
        hashMap.put("MOON_PROGRESSION", bool);
        hashMap.put("LAGNA_PROGRESSION", bool);
        hashMap.put("CSSLord", bool2);
        hashMap.put("CStarLord", bool2);
        hashMap.put("SrcPlanet", bool);
        hashMap.put("MOON_PRG_CUS", bool2);
        hashMap.put("PlanetPosExtLinks", bool2);
        hashMap.put("IS_VARAHAMIHIRA_ASHTAKAVARGA", bool);
        hashMap.put("planetsTruePosition", bool);
        hashMap.put("ThithLordBySanjaRath", bool2);
        hashMap.put("PARASHARA_SHADBALA", bool);
        hashMap.put("VIMSHOPAKA_PLANET_REL_SPECIFIC_TO_DIV", bool2);
        hashMap.put("YOGI_AVAYOGI_DIV_SPECIFIC", bool);
        hashMap.put("JAIMINI_ARUDA_EXCEPTION", bool2);
        hashMap.put("AMSHA_ADHIKANAAM", bool);
        hashMap.put("MESHA_IS_KSHATRIYA", bool);
        hashMap.put("24_HRS_HORA", bool2);
        hashMap.put("SUN_Aruda", bool);
        hashMap.put("MOON_Aruda", bool);
        if (str.equals("APP")) {
            String m02 = m0("encoded");
            if (m02 == null || m02.isEmpty()) {
                return false;
            }
            return p(m02);
        }
        Objects.requireNonNull((C0003b) this.f145b);
        SharedPreferences sharedPreferences = ((Context) this.f146c).getSharedPreferences("astrology.guruvashishta.JaigurusJyothitam", 0);
        if (sharedPreferences == null || !sharedPreferences.getBoolean("Preferences".concat(str), ((Boolean) hashMap.get(str)).booleanValue())) {
            return false;
        }
        return true;
    }

    public void Q0(LinearLayout linearLayout, Drawable drawable, C0325n nVar) {
        String str;
        Context context = (Context) this.f146c;
        if (i.checkSelfPermission(nVar, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            C0488f.a(nVar, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
        }
        int height = linearLayout.getHeight();
        int width = linearLayout.getWidth();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(width, Ints.MAX_POWER_OF_TWO), 0);
        if (height > linearLayout.getMeasuredHeight()) {
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(width, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(height, Ints.MAX_POWER_OF_TWO));
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            linearLayout.layout(0, 0, linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight());
            drawable.setBounds(0, 0, linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight());
            Canvas canvas = new Canvas(createBitmap);
            drawable.draw(canvas);
            linearLayout.draw(canvas);
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, new ByteArrayOutputStream());
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/jpeg");
            File P02 = P0(createBitmap);
            if (P02 != null) {
                intent.addFlags(3);
                intent.putExtra("android.intent.extra.STREAM", FileProvider.d(context, P02));
                context.startActivity(Intent.createChooser(intent, "Sharing Options:"));
                return;
            }
            Toast.makeText(context, "Could not create screen shot", 1).show();
        } catch (OutOfMemoryError unused) {
            str = "Not sufficient Memory available, hence cannot continue";
            Toast.makeText(context, str, 1).show();
        } catch (Exception e2) {
            str = "Could not create screen shot " + e2.toString();
            Toast.makeText(context, str, 1).show();
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, H0.c] */
    public C0006c R() {
        ? obj = new Object();
        obj.g = Q("screenON");
        obj.f769h = Q("SIDEREAL");
        obj.f770i = Q("NODES");
        obj.f772k = Q("IS_VARAHAMIHIRA_ASHTAKAVARGA");
        obj.f771j = Q("planetsTruePosition");
        obj.f773l = Q("ThithLordBySanjaRath");
        obj.f774m = Q("PARASHARA_SHADBALA");
        obj.n = Q("VIMSHOPAKA_PLANET_REL_SPECIFIC_TO_DIV");
        obj.f775o = Q("YOGI_AVAYOGI_DIV_SPECIFIC");
        obj.f776p = Q("JAIMINI_ARUDA_EXCEPTION");
        obj.f777q = Q("AMSHA_ADHIKANAAM");
        obj.f781u = Q("24_HRS_HORA");
        obj.f782v = Q("YOGI");
        obj.f784x = Q("MOON_PROGRESSION");
        obj.f783w = Q("LAGNA_PROGRESSION");
        obj.f786z = Q("CSSLord");
        obj.f785y = Q("CStarLord");
        obj.f757A = Q("SrcPlanet");
        obj.f759C = Q("MOON_PRG_CUS");
        obj.f758B = Q("PlanetPosExtLinks");
        obj.f778r = Q("MESHA_IS_KSHATRIYA");
        obj.f779s = Q("SUN_Aruda");
        obj.f780t = Q("MOON_Aruda");
        obj.f763a = d0("paddati");
        obj.f764b = d0("ayanamsa");
        obj.f768f = d0("ayanaChoice");
        obj.f765c = d0("SUNRISE");
        obj.f767e = d0("LANGUAGE");
        obj.f766d = d0("CHART_STYLE");
        obj.f760D = b0("customAyanaValue");
        obj.f761E = b0("daysInYear");
        obj.F = m0("DefaultPlace");
        obj.f762G = m0("placeExtra");
        return obj;
    }

    public void R0(LinearLayout linearLayout, Drawable drawable, C0325n nVar) {
        String str;
        Context context = (Context) this.f146c;
        if (i.checkSelfPermission(nVar, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            C0488f.a(nVar, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
        }
        int height = linearLayout.getHeight();
        int width = linearLayout.getWidth();
        linearLayout.measure(0, 0);
        if (linearLayout.getMeasuredHeight() > height) {
            height = linearLayout.getMeasuredHeight();
        }
        if (linearLayout.getMeasuredWidth() > width) {
            width = linearLayout.getMeasuredWidth();
        }
        try {
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(width, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(height, Ints.MAX_POWER_OF_TWO));
            Bitmap createBitmap = Bitmap.createBitmap(linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            linearLayout.layout(0, 0, linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight());
            drawable.setBounds(0, 0, linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight());
            Canvas canvas = new Canvas(createBitmap);
            drawable.draw(canvas);
            linearLayout.draw(canvas);
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, new ByteArrayOutputStream());
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/jpeg");
            File P02 = P0(createBitmap);
            if (P02 != null) {
                intent.addFlags(3);
                intent.putExtra("android.intent.extra.STREAM", FileProvider.d(context, P02));
                context.startActivity(Intent.createChooser(intent, "Sharing Options:"));
                return;
            }
            Toast.makeText(context, "Could not create screen shot", 1).show();
        } catch (OutOfMemoryError unused) {
            str = "Not sufficient Memory available, hence cannot continue";
            Toast.makeText(context, str, 1).show();
        } catch (Exception e2) {
            str = "Could not create screen shot " + e2.toString();
            Toast.makeText(context, str, 1).show();
        }
    }

    public ContentValues S() {
        Cursor cursor;
        ContentValues contentValues = new ContentValues();
        String m02 = m0("DefaultPlace");
        String m03 = m0("placeExtra");
        if (m03.isEmpty()) {
            cursor = C0015f.e("globalplaces", new String[]{"place", "longitude", "latitude", "gmt", "dst"}, "place", m02);
        } else {
            String[] split = m03.split(",");
            for (int i2 = 0; i2 < split.length; i2++) {
                split[i2] = split[i2].trim() + "%";
            }
            if (split.length == 4) {
                cursor = C0015f.f(new String[]{"place", "longitude", "latitude", "gmt", "dst"}, new String[]{"place", "district", "state", "country"}, split);
            } else {
                cursor = C0015f.f(new String[]{"place", "longitude", "latitude", "gmt", "dst"}, new String[]{"place", "state", "country"}, split);
            }
        }
        contentValues.put("place", cursor.getString(0));
        contentValues.put("longitude", Double.valueOf(cursor.getDouble(1)));
        contentValues.put("latitude", Double.valueOf(cursor.getDouble(2)));
        contentValues.put("gmt", Double.valueOf(cursor.getDouble(3)));
        contentValues.put("dst", Double.valueOf(cursor.getDouble(4)));
        cursor.close();
        return contentValues;
    }

    public void S0(View view, Drawable drawable, C0325n nVar) {
        String str;
        Context context = (Context) this.f146c;
        try {
            if (i.checkSelfPermission(nVar, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                C0488f.a(nVar, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
            }
            int height = view.getHeight();
            int width = view.getWidth();
            view.measure(0, 0);
            if (height > view.getMeasuredHeight()) {
                view.measure(0, View.MeasureSpec.makeMeasureSpec(height, Ints.MAX_POWER_OF_TWO));
            }
            if (width > view.getMeasuredWidth()) {
                view.measure(View.MeasureSpec.makeMeasureSpec(width, Ints.MAX_POWER_OF_TWO), view.getMeasuredHeight());
            }
            Bitmap createBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            drawable.setBounds(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            Canvas canvas = new Canvas(createBitmap);
            drawable.draw(canvas);
            view.draw(canvas);
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, new ByteArrayOutputStream());
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/jpeg");
            File P02 = P0(createBitmap);
            if (P02 != null) {
                intent.addFlags(3);
                intent.putExtra("android.intent.extra.STREAM", FileProvider.d(context, P02));
                context.startActivity(intent);
                return;
            }
            Toast.makeText(context, "Could not create screen shot", 1).show();
        } catch (OutOfMemoryError unused) {
            str = "Not sufficient Memory available, hence cannot continue";
            Toast.makeText(context, str, 1).show();
        } catch (Exception e2) {
            str = "Could not create screen shot: " + e2.toString();
            Toast.makeText(context, str, 1).show();
        }
    }

    public double T(double d2) {
        return Math.abs(((double) ((C0003b) this.f145b).f709A[(int) (d2 / 30.0d)]) - I0(d2, 30));
    }

    public void T0(boolean z2) {
        Objects.requireNonNull((C0003b) this.f145b);
        SharedPreferences.Editor edit = ((Context) this.f146c).getSharedPreferences("astrology.guruvashishta.JaigurusJyothitam", 0).edit();
        edit.putBoolean("PreferencesSIDEREAL", z2);
        edit.apply();
    }

    public double U(double d2) {
        return Math.abs(((double) ((C0003b) this.f145b).f710B[(int) (d2 / 30.0d)]) - I0(d2, 30));
    }

    public void U0(String str, String str2) {
        Objects.requireNonNull((C0003b) this.f145b);
        SharedPreferences.Editor edit = ((Context) this.f146c).getSharedPreferences("astrology.guruvashishta.JaigurusJyothitam", 0).edit();
        edit.putString("Preferences".concat(str), str2);
        edit.apply();
    }

    public void V(ByteArrayOutputStream byteArrayOutputStream, String str) {
        String str2;
        Context context = (Context) this.f146c;
        File file = new File(context.getFilesDir(), "BrahmaVed");
        File file2 = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "BrahmaVed");
        if (!file2.exists() && !file2.mkdirs()) {
            str2 = "Directory Not Created";
        } else if (file.exists() || file.mkdirs()) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(file2);
                String str3 = File.separator;
                sb.append(str3);
                sb.append(str);
                FileOutputStream fileOutputStream = new FileOutputStream(sb.toString(), false);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file + str3 + str, false);
                byteArrayOutputStream.writeTo(fileOutputStream);
                byteArrayOutputStream.writeTo(fileOutputStream2);
                Log.d("BrahmaVed", "File saving is complete");
                fileOutputStream.close();
                fileOutputStream2.close();
                return;
            } catch (IOException e2) {
                Log.d("BrahmaVed", "Exception Occured while saving file locally" + e2);
                return;
            }
        } else {
            str2 = "Copy Directory Not Created";
        }
        Log.d("BrahmaVed", str2);
    }

    public ArrayList W() {
        Context context = (Context) this.f146c;
        File file = new File(context.getFilesDir(), "BrahmaVed");
        File file2 = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "BrahmaVed");
        if (!file2.exists()) {
            return null;
        }
        file2.listFiles();
        if (file.exists()) {
            File[] listFiles = file2.listFiles(new E1(1));
            file.listFiles();
            File[] listFiles2 = file.listFiles(new E1(2));
            if (!(listFiles2 == null || listFiles.length == listFiles2.length)) {
                try {
                    for (File file3 : listFiles2) {
                        File file4 = new File(file2 + File.separator + file3.getName());
                        if (!file4.exists()) {
                            FileInputStream fileInputStream = new FileInputStream(file3);
                            FileOutputStream fileOutputStream = new FileOutputStream(file4);
                            byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
                            while (true) {
                                int read = fileInputStream.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                        }
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        file2.listFiles();
        File[] listFiles3 = file2.listFiles(new E1(3));
        ArrayList arrayList = new ArrayList();
        for (File name : listFiles3) {
            arrayList.add(name.getName());
        }
        return arrayList;
    }

    public void W0(u.e eVar, int i2, int i3, int i4) {
        eVar.getClass();
        int i5 = eVar.f5561b0;
        int i6 = eVar.f5563c0;
        eVar.f5561b0 = 0;
        eVar.f5563c0 = 0;
        eVar.O(i3);
        eVar.L(i4);
        if (i5 < 0) {
            eVar.f5561b0 = 0;
        } else {
            eVar.f5561b0 = i5;
        }
        if (i6 < 0) {
            eVar.f5563c0 = 0;
        } else {
            eVar.f5563c0 = i6;
        }
        u.e eVar2 = (u.e) this.f147d;
        eVar2.f5612t0 = i2;
        eVar2.U();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: double[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v67, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v71, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v74, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v77, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v86, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v26, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v29, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v179, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v184, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v199, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v204, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v60, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v70, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v19, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v290, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v301, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v17, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v316, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v317, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v83, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v361, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v370, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v379, resolved type: double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v388, resolved type: double} */
    /* JADX WARNING: type inference failed for: r12v0, types: [java.lang.Object, I0.e] */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0bcc, code lost:
        r26 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x0c9d, code lost:
        r22 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x0ca1, code lost:
        r15 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x0cab, code lost:
        if (r14 == 'G') goto L_0x0cf3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0caf, code lost:
        if (r14 == 'Y') goto L_0x0cf3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x0cb1, code lost:
        r13[4] = I0.s.g(r13[10] + 180.0d);
        r13[5] = I0.s.g(r13[11] + 180.0d);
        r13[6] = I0.s.g(r13[12] + 180.0d);
        r13[7] = I0.s.g(r13[1] + 180.0d);
        r13[8] = I0.s.g(r13[r12] + 180.0d);
        r13[r50] = I0.s.g(r13[3] + 180.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x0cf3, code lost:
        r13 = (r32 > 0.0d ? 1 : (r32 == 0.0d ? 0 : -1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:0x0cfa, code lost:
        if (r13 < 0) goto L_0x0d00;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x0cfc, code lost:
        r3 = 90.0d - r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x0d00, code lost:
        r3 = r34 - r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x0d02, code lost:
        r40 = r22 - 90.0d;
        r11.f1276d = f(r40, r3, r20, r18);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x0d18, code lost:
        if (java.lang.Math.abs(r32) > r9) goto L_0x0d30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x0d24, code lost:
        if (I0.s.h(r11.f1276d, r11.f1275c) <= 0.0d) goto L_0x0d30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x0d26, code lost:
        r11.f1276d = I0.s.g(r11.f1276d + 180.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x0d30, code lost:
        r9 = r22 + 90.0d;
        r2 = I0.s.g(r9);
        r4 = r2 - 90.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x0d43, code lost:
        if (java.lang.Math.abs(r4) <= 1.0E-10d) goto L_0x0d7b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x0d52, code lost:
        if (java.lang.Math.abs(r2 - 270.0d) <= 1.0E-10d) goto L_0x0d7b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x0d54, code lost:
        r0 = w(Y0(r2) / r18);
        r11.f1277e = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x0d67, code lost:
        if (r2 <= 90.0d) goto L_0x0d8f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0d70, code lost:
        if (r2 > 270.0d) goto L_0x0d8f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x0d72, code lost:
        r0 = I0.s.g(r0 + 180.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0d78, code lost:
        r11.f1277e = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x0d81, code lost:
        if (java.lang.Math.abs(r4) > 1.0E-10d) goto L_0x0d89;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x0d83, code lost:
        r0 = 90.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:0x0d89, code lost:
        r0 = 270.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x0d8f, code lost:
        r11.f1277e = I0.s.g(r11.f1277e);
        r11.f1278f = I0.s.g(f(r40, r32, r20, r18) + 180.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x0dad, code lost:
        if (r13 < 0) goto L_0x0dc4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x0daf, code lost:
        r3 = 90.0d - r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x0db6, code lost:
        r11.g = f(r9, r3, r20, r18);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0dc4, code lost:
        r3 = r34 - r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x0dc7, code lost:
        r11.f1279h = f(r40, r32, r20, r18);
        r93[0] = 0.0d;
        r0 = 1;
        r8 = r42;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x0ddd, code lost:
        if (r0 > r8) goto L_0x0de8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0ddf, code lost:
        r93[r0] = r11.f1273a[r0];
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x0de8, code lost:
        r94[0] = r11.f1274b;
        r94[1] = r11.f1275c;
        r94[r12] = r16;
        r94[3] = r11.f1276d;
        r94[4] = r11.f1277e;
        r94[5] = r11.f1278f;
        r94[6] = r11.g;
        r94[7] = r11.f1279h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0e0a, code lost:
        if (r15 >= 10) goto L_0x0e11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x0e0c, code lost:
        r94[r15] = 0.0d;
        r15 = r15 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0e11, code lost:
        return r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x014c, code lost:
        r22 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0384, code lost:
        r34 = -90.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0389, code lost:
        r50 = 9;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int X0(double r86, double r88, double r90, int r92, double[] r93, double[] r94) {
        /*
            r85 = this;
            r9 = r85
            r10 = r90
            I0.e r12 = new I0.e
            r12.<init>()
            r0 = 37
            double[] r13 = new double[r0]
            r12.f1273a = r13
            r0 = r92
            char r14 = (char) r0
            char r0 = java.lang.Character.toUpperCase(r14)
            r15 = 12
            r7 = 71
            if (r0 != r7) goto L_0x001f
            r5 = 36
            goto L_0x0020
        L_0x001f:
            r5 = r15
        L_0x0020:
            java.lang.Object r0 = r9.f145b
            I0.s r0 = (I0.s) r0
            r0.getClass()
            double r16 = I0.s.g(r86)
            r6 = 3
            double[] r3 = new double[r6]
            double r18 = x(r90)
            double r20 = V0(r90)
            double r22 = Y0(r90)
            double r0 = java.lang.Math.abs(r88)
            r9 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r0 = r0 - r9
            double r0 = java.lang.Math.abs(r0)
            r24 = 4457293557087583675(0x3ddb7cdfd9d7bdbb, double:1.0E-10)
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            r26 = 4636033603912852611(0x40567fffffffe483, double:89.9999999999)
            r28 = -4587338432941923197(0xc0567fffffffe483, double:-89.9999999999)
            r30 = 0
            if (r0 >= 0) goto L_0x0067
            int r0 = (r88 > r30 ? 1 : (r88 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0064
            r32 = r28
            goto L_0x0069
        L_0x0064:
            r32 = r26
            goto L_0x0069
        L_0x0067:
            r32 = r88
        L_0x0069:
            double r1 = Y0(r32)
            double r34 = r16 - r9
            double r36 = java.lang.Math.abs(r34)
            int r0 = (r36 > r24 ? 1 : (r36 == r24 ? 0 : -1))
            r9 = 4643457506423603200(0x4070e00000000000, double:270.0)
            r36 = 4640537203540230144(0x4066800000000000, double:180.0)
            if (r0 <= 0) goto L_0x00b2
            double r38 = r16 - r9
            double r38 = java.lang.Math.abs(r38)
            int r0 = (r38 > r24 ? 1 : (r38 == r24 ? 0 : -1))
            if (r0 <= 0) goto L_0x00b2
            double r38 = Y0(r16)
            double r38 = r38 / r18
            double r6 = w(r38)
            r12.f1275c = r6
            r38 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r0 = (r16 > r38 ? 1 : (r16 == r38 ? 0 : -1))
            if (r0 <= 0) goto L_0x00ac
            int r0 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
            if (r0 > 0) goto L_0x00ac
            double r6 = r6 + r36
            double r6 = I0.s.g(r6)
            r12.f1275c = r6
        L_0x00ac:
            r6 = 4636033603912859648(0x4056800000000000, double:90.0)
            goto L_0x00c4
        L_0x00b2:
            double r6 = java.lang.Math.abs(r34)
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            r6 = 4636033603912859648(0x4056800000000000, double:90.0)
            if (r0 > 0) goto L_0x00c2
            r12.f1275c = r6
            goto L_0x00c4
        L_0x00c2:
            r12.f1275c = r9
        L_0x00c4:
            double r8 = r12.f1275c
            double r8 = I0.s.g(r8)
            r12.f1275c = r8
            double r8 = r16 + r6
            r0 = r85
            r40 = r1
            r1 = r8
            r9 = r3
            r3 = r32
            r10 = r5
            r42 = r6
            r11 = 3
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r12.f1274b = r0
            r38 = 1
            r13[r38] = r0
            double r0 = r12.f1275c
            r7 = 10
            r13[r7] = r0
            char r14 = java.lang.Character.toUpperCase(r14)
            r8 = 2
            r5 = 6
            r39 = 0
            r6 = 9
            r0 = -1
            r45 = 4639481672377565184(0x4062c00000000000, double:150.0)
            r47 = 4638144666238189568(0x405e000000000000, double:120.0)
            r49 = 4633641066610819072(0x404e000000000000, double:60.0)
            r3 = -4587338432941916160(0xc056800000000000, double:-90.0)
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r51 = 4611686018427387904(0x4000000000000000, double:2.0)
            r53 = 4629137466983448576(0x403e000000000000, double:30.0)
            r55 = 11
            r56 = 4613937818241073152(0x4008000000000000, double:3.0)
            switch(r14) {
                case 65: goto L_0x0c65;
                case 66: goto L_0x0bd0;
                case 67: goto L_0x0a44;
                case 68: goto L_0x0114;
                case 69: goto L_0x0c65;
                case 70: goto L_0x0114;
                case 71: goto L_0x0833;
                case 72: goto L_0x0a44;
                case 73: goto L_0x0114;
                case 74: goto L_0x0114;
                case 75: goto L_0x079d;
                case 76: goto L_0x0114;
                case 77: goto L_0x0751;
                case 78: goto L_0x0114;
                case 79: goto L_0x0742;
                case 80: goto L_0x0114;
                case 81: goto L_0x0114;
                case 82: goto L_0x06b4;
                case 83: goto L_0x0114;
                case 84: goto L_0x0626;
                case 85: goto L_0x0574;
                case 86: goto L_0x0537;
                case 87: goto L_0x04fe;
                case 88: goto L_0x0467;
                case 89: goto L_0x03fc;
                default: goto L_0x0114;
            }
        L_0x0114:
            r1 = 80
            if (r14 == r1) goto L_0x012b
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "swe_houses: make Placidus, unknown key "
            r2.<init>(r9)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
        L_0x012b:
            double r1 = java.lang.Math.abs(r32)
            r58 = r12
            r11 = r42
            r42 = r10
            r9 = r90
            double r26 = r11 - r9
            int r1 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1))
            if (r1 < 0) goto L_0x0150
            r1 = r85
            r2 = r58
            r1.F0(r2)
            r26 = r0
            r11 = r2
            r34 = r3
            r50 = r6
            r12 = r8
        L_0x014c:
            r22 = r16
            goto L_0x0ca1
        L_0x0150:
            r1 = r85
            r2 = r58
            double r26 = Y0(r32)
            double r26 = r26 * r22
            double r26 = v(r26)
            double r28 = r26 / r56
            double r28 = V0(r28)
            double r28 = r28 / r22
            double r28 = w(r28)
            double r26 = r26 * r51
            double r26 = r26 / r56
            double r26 = V0(r26)
            double r26 = r26 / r22
            double r22 = w(r26)
            double r53 = r16 + r53
            double r26 = I0.s.g(r53)
            r0 = r85
            r11 = r2
            r1 = r26
            r3 = r28
            r12 = r5
            r5 = r20
            r12 = r8
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x01ab
            r13[r55] = r26
            r61 = r40
            goto L_0x0219
        L_0x01ab:
            r7 = r40
            double r2 = r7 * r0
            double r2 = v(r2)
            double r2 = r2 / r56
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r26
            r5 = r20
            r59 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r55] = r0
            r7 = r38
        L_0x01d0:
            if (r7 > r12) goto L_0x01ec
            r0 = r13[r55]
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x01ef
            r13[r55] = r26
        L_0x01ec:
            r61 = r59
            goto L_0x0219
        L_0x01ef:
            r5 = r59
            double r2 = r5 * r0
            double r2 = v(r2)
            double r2 = r2 / r56
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r26
            r61 = r5
            r5 = r20
            r34 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r55] = r0
            int r7 = r34 + 1
            r59 = r61
            goto L_0x01d0
        L_0x0219:
            double r49 = r16 + r49
            double r26 = I0.s.g(r49)
            r0 = r85
            r1 = r26
            r3 = r22
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            r34 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            if (r2 >= 0) goto L_0x024b
            r13[r15] = r26
            r65 = r61
            goto L_0x02b9
        L_0x024b:
            r7 = r61
            double r2 = r7 * r0
            double r2 = v(r2)
            double r2 = r2 / r34
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r26
            r5 = r20
            r63 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r15] = r0
            r7 = r38
        L_0x0270:
            if (r7 > r12) goto L_0x028c
            r0 = r13[r15]
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x028f
            r13[r15] = r26
        L_0x028c:
            r65 = r63
            goto L_0x02b9
        L_0x028f:
            r5 = r63
            double r2 = r5 * r0
            double r2 = v(r2)
            double r2 = r2 / r34
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r26
            r65 = r5
            r5 = r20
            r40 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r15] = r0
            int r7 = r40 + 1
            r63 = r65
            goto L_0x0270
        L_0x02b9:
            double r47 = r16 + r47
            double r26 = I0.s.g(r47)
            r0 = r85
            r1 = r26
            r3 = r22
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x02e9
            r13[r12] = r26
            r69 = r65
            goto L_0x0357
        L_0x02e9:
            r7 = r65
            double r2 = r7 * r0
            double r2 = v(r2)
            double r2 = r2 / r34
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r26
            r5 = r20
            r67 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r12] = r0
            r7 = r38
        L_0x030e:
            if (r7 > r12) goto L_0x032a
            r0 = r13[r12]
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x032d
            r13[r12] = r26
        L_0x032a:
            r69 = r67
            goto L_0x0357
        L_0x032d:
            r5 = r67
            double r2 = r5 * r0
            double r2 = v(r2)
            double r2 = r2 / r34
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r26
            r69 = r5
            r5 = r20
            r22 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r12] = r0
            int r7 = r22 + 1
            r67 = r69
            goto L_0x030e
        L_0x0357:
            double r45 = r16 + r45
            double r22 = I0.s.g(r45)
            r0 = r85
            r1 = r22
            r3 = r28
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x038d
            r2 = 3
            r13[r2] = r22
        L_0x0384:
            r34 = -4587338432941916160(0xc056800000000000, double:-90.0)
        L_0x0389:
            r50 = 9
            goto L_0x0c9d
        L_0x038d:
            r7 = r69
            double r2 = r7 * r0
            double r2 = v(r2)
            double r2 = r2 / r56
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r22
            r5 = r20
            r71 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 3
            r13[r2] = r0
            r7 = r38
        L_0x03b3:
            if (r7 > r12) goto L_0x0384
            r0 = r13[r2]
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r3 = java.lang.Math.abs(r0)
            int r3 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r3 >= 0) goto L_0x03d0
            r13[r2] = r22
            goto L_0x0384
        L_0x03d0:
            r5 = r71
            double r2 = r5 * r0
            double r2 = v(r2)
            double r2 = r2 / r56
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r22
            r73 = r5
            r5 = r20
            r26 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 3
            r13[r2] = r0
            int r7 = r26 + 1
            r71 = r73
            r2 = 3
            goto L_0x03b3
        L_0x03fc:
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r8 = r38
        L_0x0404:
            if (r8 > r15) goto L_0x041d
            r0 = 4580687790476533050(0x3f91df46a2529d3a, double:0.0174532925199433)
            double r2 = r32 * r0
            double r4 = r9 * r0
            double r6 = r16 * r0
            r0 = r85
            r1 = r8
            double r0 = r0.s(r1, r2, r4, r6)
            r13[r8] = r0
            int r8 = r8 + 1
            goto L_0x0404
        L_0x041d:
            r0 = r13[r38]
            r11.f1274b = r0
            r7 = 10
            r0 = r13[r7]
            r11.f1275c = r0
            double r0 = java.lang.Math.abs(r32)
            r2 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r4 = r2 - r9
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0384
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0384
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            double r0 = r11.f1275c
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1275c = r0
            r0 = r38
        L_0x0458:
            if (r0 > r15) goto L_0x0384
            r1 = r13[r0]
            double r1 = r1 + r36
            double r1 = I0.s.g(r1)
            r13[r0] = r1
            int r0 = r0 + 1
            goto L_0x0458
        L_0x0467:
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r1 = r16
            r0 = r38
        L_0x0471:
            if (r0 > r15) goto L_0x04e6
            int r3 = r0 + 10
            if (r3 <= r15) goto L_0x0479
            int r3 = r0 + -2
        L_0x0479:
            double r1 = r1 + r53
            double r1 = I0.s.g(r1)
            r4 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r22 = r1 - r4
            double r4 = java.lang.Math.abs(r22)
            int r4 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r4 <= 0) goto L_0x04c4
            r4 = 4643457506423603200(0x4070e00000000000, double:270.0)
            double r26 = r1 - r4
            double r4 = java.lang.Math.abs(r26)
            int r4 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r4 <= 0) goto L_0x04c4
            double r4 = Y0(r1)
            double r4 = r4 / r18
            double r4 = w(r4)
            r13[r3] = r4
            r22 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r6 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r6 <= 0) goto L_0x04db
            r22 = 4643457506423603200(0x4070e00000000000, double:270.0)
            int r6 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r6 > 0) goto L_0x04db
            double r4 = r4 + r36
            double r4 = I0.s.g(r4)
            r13[r3] = r4
            goto L_0x04db
        L_0x04c4:
            double r4 = java.lang.Math.abs(r22)
            int r4 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r4 > 0) goto L_0x04d4
            r4 = 4636033603912859648(0x4056800000000000, double:90.0)
            r13[r3] = r4
            goto L_0x04db
        L_0x04d4:
            r4 = 4643457506423603200(0x4070e00000000000, double:270.0)
            r13[r3] = r4
        L_0x04db:
            r4 = r13[r3]
            double r4 = I0.s.g(r4)
            r13[r3] = r4
            int r0 = r0 + 1
            goto L_0x0471
        L_0x04e6:
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0384
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            goto L_0x0384
        L_0x04fe:
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x051c
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            r13[r38] = r0
        L_0x051c:
            double r0 = r11.f1274b
            double r2 = r0 % r53
            double r0 = r0 - r2
            r13[r38] = r0
            r8 = r12
        L_0x0524:
            if (r8 > r15) goto L_0x0384
            r0 = r13[r38]
            int r2 = r8 + -1
            int r2 = r2 * 30
            double r2 = (double) r2
            double r0 = r0 + r2
            double r0 = I0.s.g(r0)
            r13[r8] = r0
            int r8 = r8 + 1
            goto L_0x0524
        L_0x0537:
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0555
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            r13[r38] = r0
        L_0x0555:
            double r0 = r11.f1274b
            r2 = 4624633867356078080(0x402e000000000000, double:15.0)
            double r0 = r0 - r2
            double r0 = I0.s.g(r0)
            r13[r38] = r0
            r8 = r12
        L_0x0561:
            if (r8 > r15) goto L_0x0384
            r0 = r13[r38]
            int r2 = r8 + -1
            int r2 = r2 * 30
            double r2 = (double) r2
            double r0 = r0 + r2
            double r0 = I0.s.g(r0)
            r13[r8] = r0
            int r8 = r8 + 1
            goto L_0x0561
        L_0x0574:
            r0 = r9
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            double r3 = r11.f1274b
            double r5 = r11.f1275c
            double r3 = I0.s.h(r3, r5)
            int r3 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            if (r3 >= 0) goto L_0x0591
            double r3 = r11.f1274b
            double r3 = r3 + r36
            double r3 = I0.s.g(r3)
            r11.f1274b = r3
        L_0x0591:
            double r3 = r11.f1274b
            r0[r39] = r3
            r0[r38] = r30
            r0[r12] = r1
            double r1 = -r9
            I0.s.f(r0, r1, r0)
            r1 = r0[r39]
            double r1 = r1 - r34
            r0[r39] = r1
            r1 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r3 = r1 - r32
            double r1 = -r3
            I0.s.f(r0, r1, r0)
            r1 = r0[r39]
            double r5 = r1 - r1
            r0[r39] = r5
            r5 = -4587338432941916160(0xc056800000000000, double:-90.0)
            I0.s.f(r0, r5, r0)
            r5 = r39
        L_0x05be:
            r8 = 6
            if (r5 >= r8) goto L_0x0384
            double r7 = (double) r5
            double r7 = r7 * r53
            r0[r39] = r7
            r0[r38] = r30
            r6 = 4636033603912859648(0x4056800000000000, double:90.0)
            I0.s.f(r0, r6, r0)
            r6 = r0[r39]
            double r6 = r6 + r1
            r0[r39] = r6
            I0.s.f(r0, r3, r0)
            r6 = r0[r39]
            double r6 = r6 + r34
            double r6 = I0.s.g(r6)
            r0[r39] = r6
            int r8 = r5 + 1
            double r6 = Y0(r6)
            double r22 = x(r90)
            double r6 = r6 / r22
            double r6 = w(r6)
            r13[r8] = r6
            r22 = r0[r39]
            r26 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r28 = (r22 > r26 ? 1 : (r22 == r26 ? 0 : -1))
            if (r28 <= 0) goto L_0x0610
            r26 = 4643457506423603200(0x4070e00000000000, double:270.0)
            int r22 = (r22 > r26 ? 1 : (r22 == r26 ? 0 : -1))
            if (r22 > 0) goto L_0x0610
            double r6 = r6 + r36
            double r6 = I0.s.g(r6)
            r13[r8] = r6
        L_0x0610:
            r6 = r13[r8]
            double r6 = I0.s.g(r6)
            r13[r8] = r6
            int r5 = r5 + 7
            double r6 = r6 + r36
            double r6 = I0.s.g(r6)
            r13[r5] = r6
            r5 = r8
            r7 = 10
            goto L_0x05be
        L_0x0626:
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r7 = r40
            double r1 = r7 / r56
            double r22 = w(r1)
            double r1 = r7 * r51
            double r1 = r1 / r56
            double r26 = w(r1)
            double r1 = r16 + r53
            r0 = r85
            r3 = r22
            r34 = -4587338432941916160(0xc056800000000000, double:-90.0)
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r55] = r0
            double r1 = r16 + r49
            r0 = r85
            r3 = r26
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r15] = r0
            double r1 = r16 + r47
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r12] = r0
            double r1 = r16 + r45
            r0 = r85
            r3 = r22
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 3
            r13[r2] = r0
            double r0 = java.lang.Math.abs(r32)
            r2 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r4 = r2 - r9
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0389
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0389
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            double r0 = r11.f1275c
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1275c = r0
            r0 = r38
        L_0x06a5:
            if (r0 > r15) goto L_0x0389
            r1 = r13[r0]
            double r1 = r1 + r36
            double r1 = I0.s.g(r1)
            r13[r0] = r1
            int r0 = r0 + 1
            goto L_0x06a5
        L_0x06b4:
            r34 = r3
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r7 = r40
            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r1 = r7 * r0
            double r22 = w(r1)
            double r0 = x(r53)
            double r0 = r0 * r7
            double r26 = w(r0)
            double r1 = r16 + r53
            r0 = r85
            r3 = r22
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r55] = r0
            double r1 = r16 + r49
            r0 = r85
            r3 = r26
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r15] = r0
            double r1 = r16 + r47
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r12] = r0
            double r1 = r16 + r45
            r0 = r85
            r3 = r22
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 3
            r13[r2] = r0
            double r0 = java.lang.Math.abs(r32)
            r2 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r4 = r2 - r9
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0389
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0389
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            double r0 = r11.f1275c
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1275c = r0
            r0 = r38
        L_0x0733:
            if (r0 > r15) goto L_0x0389
            r1 = r13[r0]
            double r1 = r1 + r36
            double r1 = I0.s.g(r1)
            r13[r0] = r1
            int r0 = r0 + 1
            goto L_0x0733
        L_0x0742:
            r5 = r85
            r34 = r3
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r5.F0(r11)
            goto L_0x0389
        L_0x0751:
            r5 = r85
            r34 = r3
            r42 = r10
            r0 = r11
            r11 = r12
            r9 = r90
            r12 = r8
            double[] r1 = new double[r0]
            r2 = r16
            r0 = r38
        L_0x0762:
            if (r0 > r15) goto L_0x0785
            int r4 = r0 + 10
            if (r4 <= r15) goto L_0x076a
            int r4 = r0 + -2
        L_0x076a:
            double r2 = r2 + r53
            double r2 = I0.s.g(r2)
            r1[r39] = r2
            r1[r38] = r30
            java.lang.Object r6 = r5.f145b
            I0.s r6 = (I0.s) r6
            r6.getClass()
            I0.s.f(r1, r9, r1)
            r6 = r1[r39]
            r13[r4] = r6
            int r0 = r0 + 1
            goto L_0x0762
        L_0x0785:
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0389
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            goto L_0x0389
        L_0x079d:
            r5 = r85
            r34 = r3
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r7 = r40
            double r3 = java.lang.Math.abs(r32)
            r22 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r26 = r22 - r9
            int r3 = (r3 > r26 ? 1 : (r3 == r26 ? 0 : -1))
            if (r3 < 0) goto L_0x07c3
            r5.F0(r11)
            r26 = r0
            r22 = r16
            r50 = 9
            goto L_0x0ca1
        L_0x07c3:
            double r3 = r11.f1275c
            double r3 = V0(r3)
            double r3 = r3 * r20
            double r22 = x(r32)
            double r3 = r3 / r22
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x07d6
            r3 = r1
        L_0x07d6:
            r22 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r0 >= 0) goto L_0x07de
            r3 = r22
        L_0x07de:
            double r22 = r3 * r3
            double r1 = r1 - r22
            double r0 = java.lang.Math.sqrt(r1)
            double r1 = r7 / r0
            double r0 = w(r1)
            double r0 = V0(r0)
            double r0 = r0 * r3
            double r0 = v(r0)
            double r22 = r0 / r56
            double r53 = r16 + r53
            double r51 = r51 * r22
            double r1 = r53 - r51
            r0 = r85
            r3 = r32
            r7 = r5
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r55] = r0
            double r49 = r16 + r49
            double r1 = r49 - r22
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r15] = r0
            double r47 = r16 + r47
            double r1 = r47 + r22
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r12] = r0
            double r45 = r16 + r45
            double r1 = r45 + r51
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 3
            r13[r2] = r0
            goto L_0x0389
        L_0x0833:
            r34 = r3
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r7 = r40
            r1 = r38
            r5 = 36
        L_0x0841:
            if (r1 > r5) goto L_0x0848
            r13[r1] = r30
            int r1 = r1 + 1
            goto L_0x0841
        L_0x0848:
            double r1 = java.lang.Math.abs(r32)
            r3 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r26 = r3 - r9
            int r1 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1))
            r6 = r85
            if (r1 < 0) goto L_0x085f
            r6.F0(r11)
            r26 = r0
            goto L_0x0861
        L_0x085f:
            r26 = r39
        L_0x0861:
            double r0 = Y0(r32)
            double r0 = r0 * r22
            double r27 = v(r0)
            r3 = r12
        L_0x086c:
            r40 = 4621256167635550208(0x4022000000000000, double:9.0)
            r4 = 9
            if (r3 > r4) goto L_0x094a
            int r0 = 10 - r3
            double r1 = (double) r0
            double r44 = r27 * r1
            double r44 = r44 / r40
            double r44 = V0(r44)
            double r44 = r44 / r22
            double r44 = w(r44)
            r15 = 10
            int r0 = r0 * r15
            double r4 = (double) r0
            double r4 = r4 + r16
            double r46 = I0.s.g(r4)
            r0 = r85
            r48 = r1
            r1 = r46
            r51 = r3
            r50 = 9
            r3 = r44
            r15 = 36
            r5 = r20
            r75 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x08c1
            r13[r51] = r46
            r79 = r75
            goto L_0x0933
        L_0x08c1:
            r7 = r75
            double r2 = r7 * r0
            double r2 = v(r2)
            double r2 = r2 * r48
            double r2 = r2 / r40
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r46
            r5 = r20
            r77 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r51] = r0
            r7 = r38
        L_0x08e8:
            if (r7 > r12) goto L_0x0904
            r0 = r13[r51]
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x0907
            r13[r51] = r46
        L_0x0904:
            r79 = r77
            goto L_0x0933
        L_0x0907:
            r5 = r77
            double r2 = r5 * r0
            double r2 = v(r2)
            double r2 = r2 * r48
            double r2 = r2 / r40
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r46
            r79 = r5
            r5 = r20
            r29 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r51] = r0
            int r7 = r29 + 1
            r77 = r79
            goto L_0x08e8
        L_0x0933:
            int r3 = r51 + 18
            r0 = r13[r51]
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r13[r3] = r0
            int r3 = r51 + 1
            r6 = r85
            r5 = r15
            r7 = r79
            r15 = 12
            goto L_0x086c
        L_0x094a:
            r50 = r4
            r15 = r5
            r79 = r7
            r0 = 29
            r7 = r0
        L_0x0952:
            if (r7 > r15) goto L_0x0a22
            int r0 = r7 + -28
            double r5 = (double) r0
            double r1 = r27 * r5
            double r1 = r1 / r40
            double r1 = V0(r1)
            double r1 = r1 / r22
            double r3 = w(r1)
            int r0 = r0 * 90
            int r0 = r0 / 9
            int r0 = 180 - r0
            double r0 = (double) r0
            double r0 = r0 + r16
            double r44 = I0.s.g(r0)
            r0 = r85
            r1 = r44
            r46 = r5
            r5 = r20
            r29 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x099e
            r13[r29] = r44
            r83 = r79
            goto L_0x0a10
        L_0x099e:
            r7 = r79
            double r2 = r7 * r0
            double r2 = v(r2)
            double r2 = r2 * r46
            double r2 = r2 / r40
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r44
            r5 = r20
            r81 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r29] = r0
            r7 = r38
        L_0x09c5:
            if (r7 > r12) goto L_0x09e1
            r0 = r13[r29]
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            double r0 = Y0(r0)
            double r2 = java.lang.Math.abs(r0)
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 >= 0) goto L_0x09e4
            r13[r29] = r44
        L_0x09e1:
            r83 = r81
            goto L_0x0a10
        L_0x09e4:
            r5 = r81
            double r2 = r5 * r0
            double r2 = v(r2)
            double r2 = r2 * r46
            double r2 = r2 / r40
            double r2 = V0(r2)
            double r2 = r2 / r0
            double r3 = w(r2)
            r0 = r85
            r1 = r44
            r83 = r5
            r5 = r20
            r48 = r7
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r29] = r0
            int r7 = r48 + 1
            r81 = r83
            goto L_0x09c5
        L_0x0a10:
            int r7 = r29 + -18
            r0 = r13[r29]
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r13[r7] = r0
            int r7 = r29 + 1
            r79 = r83
            goto L_0x0952
        L_0x0a22:
            double r0 = r11.f1274b
            r13[r38] = r0
            double r2 = r11.f1275c
            r4 = 10
            r13[r4] = r2
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r2 = 19
            r13[r2] = r0
            double r0 = r11.f1275c
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r2 = 28
            r13[r2] = r0
            goto L_0x014c
        L_0x0a44:
            r34 = r3
            r50 = r6
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            r15 = 72
            if (r14 != r15) goto L_0x0a81
            int r0 = (r32 > r30 ? 1 : (r32 == r30 ? 0 : -1))
            r3 = 4636033603912859648(0x4056800000000000, double:90.0)
            if (r0 <= 0) goto L_0x0a5e
            double r5 = r3 - r32
            goto L_0x0a60
        L_0x0a5e:
            double r5 = r34 - r32
        L_0x0a60:
            double r7 = java.lang.Math.abs(r5)
            double r7 = r7 - r3
            double r3 = java.lang.Math.abs(r7)
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 >= 0) goto L_0x0a74
            int r0 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0a76
            r26 = r28
            goto L_0x0a76
        L_0x0a74:
            r26 = r5
        L_0x0a76:
            double r3 = r16 + r36
            double r3 = I0.s.g(r3)
            r22 = r3
            r32 = r26
            goto L_0x0a83
        L_0x0a81:
            r22 = r16
        L_0x0a83:
            double r3 = V0(r32)
            double r3 = r3 / r51
            double r26 = v(r3)
            double r3 = java.lang.Math.sqrt(r56)
            double r3 = r3 / r51
            double r5 = V0(r32)
            double r5 = r5 * r3
            double r28 = v(r5)
            double r3 = x(r32)
            double r5 = java.lang.Math.abs(r3)
            int r0 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            if (r0 != 0) goto L_0x0acc
            int r0 = (r32 > r30 ? 1 : (r32 == r30 ? 0 : -1))
            if (r0 <= 0) goto L_0x0abc
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            r40 = 4636033603912859648(0x4056800000000000, double:90.0)
            r44 = 4636033603912859648(0x4056800000000000, double:90.0)
            goto L_0x0ae8
        L_0x0abc:
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            r40 = 4643457506423603200(0x4070e00000000000, double:270.0)
            r44 = 4643457506423603200(0x4070e00000000000, double:270.0)
            goto L_0x0ae8
        L_0x0acc:
            double r5 = java.lang.Math.sqrt(r56)
            double r5 = r5 / r3
            double r5 = w(r5)
            double r7 = java.lang.Math.sqrt(r56)
            double r1 = r1 / r7
            double r1 = r1 / r3
            double r0 = w(r1)
            r44 = r0
            r40 = r5
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
        L_0x0ae8:
            double r46 = r22 + r0
            double r1 = r46 - r40
            r0 = r85
            r3 = r26
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r55] = r0
            double r1 = r46 - r44
            r0 = r85
            r3 = r28
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 12
            r13[r2] = r0
            if (r14 != r15) goto L_0x0b1a
            r0 = r85
            r1 = r46
            r3 = r32
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r38] = r0
        L_0x0b1a:
            double r1 = r46 + r44
            r0 = r85
            r3 = r28
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r12] = r0
            double r1 = r46 + r40
            r0 = r85
            r3 = r26
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 3
            r13[r2] = r0
            double r0 = java.lang.Math.abs(r32)
            r2 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r4 = r2 - r9
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0b79
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0b79
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            double r0 = r11.f1275c
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1275c = r0
            r1 = r38
        L_0x0b68:
            r0 = 12
            if (r1 > r0) goto L_0x0b79
            r2 = r13[r1]
            double r2 = r2 + r36
            double r2 = I0.s.g(r2)
            r13[r1] = r2
            int r1 = r1 + 1
            goto L_0x0b68
        L_0x0b79:
            if (r14 != r15) goto L_0x0bcc
            r1 = r38
        L_0x0b7d:
            r0 = 3
            if (r1 > r0) goto L_0x0b8d
            r2 = r13[r1]
            double r2 = r2 + r36
            double r2 = I0.s.g(r2)
            r13[r1] = r2
            int r1 = r1 + 1
            goto L_0x0b7d
        L_0x0b8d:
            r1 = r55
        L_0x0b8f:
            r0 = 12
            if (r1 > r0) goto L_0x0ba0
            r2 = r13[r1]
            double r2 = r2 + r36
            double r2 = I0.s.g(r2)
            r13[r1] = r2
            int r1 = r1 + 1
            goto L_0x0b8f
        L_0x0ba0:
            int r0 = (r32 > r30 ? 1 : (r32 == r30 ? 0 : -1))
            if (r0 <= 0) goto L_0x0bac
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r2 = r0 - r32
            goto L_0x0bae
        L_0x0bac:
            double r2 = r34 - r32
        L_0x0bae:
            double r22 = r22 + r36
            double r22 = I0.s.g(r22)
            double r0 = r11.f1274b
            double r4 = r11.f1275c
            double r0 = I0.s.h(r0, r4)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0bca
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
        L_0x0bca:
            r32 = r2
        L_0x0bcc:
            r26 = r39
            goto L_0x0ca1
        L_0x0bd0:
            r34 = r3
            r50 = r6
            r42 = r10
            r11 = r12
            r83 = r40
            r9 = r90
            r12 = r8
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0bf9
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            r13[r38] = r0
            double r2 = r11.f1275c
            I0.s.h(r0, r2)
        L_0x0bf9:
            double r0 = r11.f1274b
            double r0 = V0(r0)
            double r0 = r0 * r20
            double r0 = v(r0)
            r2 = r83
            double r2 = -r2
            double r0 = Y0(r0)
            double r0 = r0 * r2
            double r0 = java.lang.Math.acos(r0)
            r2 = 4633260481411531253(0x404ca5dc1a63c1f5, double:57.2957795130823)
            double r0 = r0 * r2
            double r2 = r36 - r0
            double r22 = r0 / r56
            double r26 = r2 / r56
            double r0 = r16 + r22
            double r1 = I0.s.g(r0)
            r3 = 0
            r0 = r85
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r55] = r0
            double r22 = r22 * r51
            double r22 = r22 + r16
            double r1 = I0.s.g(r22)
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 12
            r13[r2] = r0
            double r22 = r16 + r36
            double r51 = r51 * r26
            double r0 = r22 - r51
            double r1 = I0.s.g(r0)
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r13[r12] = r0
            double r22 = r22 - r26
            double r1 = I0.s.g(r22)
            r0 = r85
            double r0 = r0.f(r1, r3, r5, r7)
            r2 = 3
            r13[r2] = r0
            goto L_0x0c9d
        L_0x0c65:
            r34 = r3
            r50 = r6
            r42 = r10
            r11 = r12
            r9 = r90
            r12 = r8
            double r0 = r11.f1274b
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 >= 0) goto L_0x0c87
            double r0 = r11.f1274b
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1274b = r0
            r13[r38] = r0
        L_0x0c87:
            r8 = r12
        L_0x0c88:
            r0 = 12
            if (r8 > r0) goto L_0x0c9d
            r0 = r13[r38]
            int r2 = r8 + -1
            int r2 = r2 * 30
            double r2 = (double) r2
            double r0 = r0 + r2
            double r0 = I0.s.g(r0)
            r13[r8] = r0
            int r8 = r8 + 1
            goto L_0x0c88
        L_0x0c9d:
            r22 = r16
            goto L_0x0bcc
        L_0x0ca1:
            r15 = 8
            r27 = 5
            r28 = 4
            r29 = 7
            r0 = 71
            if (r14 == r0) goto L_0x0cf3
            r0 = 89
            if (r14 == r0) goto L_0x0cf3
            r0 = 10
            r1 = r13[r0]
            double r1 = r1 + r36
            double r0 = I0.s.g(r1)
            r13[r28] = r0
            r0 = r13[r55]
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r13[r27] = r0
            r0 = 12
            r0 = r13[r0]
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r2 = 6
            r13[r2] = r0
            r0 = r13[r38]
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r13[r29] = r0
            r0 = r13[r12]
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r13[r15] = r0
            r0 = 3
            r1 = r13[r0]
            double r1 = r1 + r36
            double r0 = I0.s.g(r1)
            r13[r50] = r0
        L_0x0cf3:
            int r13 = (r32 > r30 ? 1 : (r32 == r30 ? 0 : -1))
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            if (r13 < 0) goto L_0x0d00
            double r2 = r0 - r32
            r3 = r2
            goto L_0x0d02
        L_0x0d00:
            double r3 = r34 - r32
        L_0x0d02:
            double r40 = r22 - r0
            r0 = r85
            r1 = r40
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r11.f1276d = r0
            double r0 = java.lang.Math.abs(r32)
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 > 0) goto L_0x0d30
            double r0 = r11.f1276d
            double r2 = r11.f1275c
            double r0 = I0.s.h(r0, r2)
            int r0 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r0 <= 0) goto L_0x0d30
            double r0 = r11.f1276d
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1276d = r0
        L_0x0d30:
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r9 = r22 + r0
            double r2 = I0.s.g(r9)
            double r4 = r2 - r0
            double r0 = java.lang.Math.abs(r4)
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 <= 0) goto L_0x0d7b
            r0 = 4643457506423603200(0x4070e00000000000, double:270.0)
            double r6 = r2 - r0
            double r0 = java.lang.Math.abs(r6)
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 <= 0) goto L_0x0d7b
            double r0 = Y0(r2)
            double r0 = r0 / r18
            double r0 = w(r0)
            r11.f1277e = r0
            r4 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0d8f
            r4 = 4643457506423603200(0x4070e00000000000, double:270.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x0d8f
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
        L_0x0d78:
            r11.f1277e = r0
            goto L_0x0d8f
        L_0x0d7b:
            double r0 = java.lang.Math.abs(r4)
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 > 0) goto L_0x0d89
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            goto L_0x0d78
        L_0x0d89:
            r0 = 4643457506423603200(0x4070e00000000000, double:270.0)
            goto L_0x0d78
        L_0x0d8f:
            double r0 = r11.f1277e
            double r0 = I0.s.g(r0)
            r11.f1277e = r0
            r0 = r85
            r1 = r40
            r3 = r32
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            double r0 = r0 + r36
            double r0 = I0.s.g(r0)
            r11.f1278f = r0
            if (r13 < 0) goto L_0x0dc4
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r3 = r0 - r32
        L_0x0db6:
            r0 = r85
            r1 = r9
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r11.g = r0
            goto L_0x0dc7
        L_0x0dc4:
            double r3 = r34 - r32
            goto L_0x0db6
        L_0x0dc7:
            r0 = r85
            r1 = r40
            r3 = r32
            r5 = r20
            r7 = r18
            double r0 = r0.f(r1, r3, r5, r7)
            r11.f1279h = r0
            r93[r39] = r30
            r0 = r38
            r8 = r42
        L_0x0ddd:
            if (r0 > r8) goto L_0x0de8
            double[] r1 = r11.f1273a
            r2 = r1[r0]
            r93[r0] = r2
            int r0 = r0 + 1
            goto L_0x0ddd
        L_0x0de8:
            double r0 = r11.f1274b
            r94[r39] = r0
            double r0 = r11.f1275c
            r94[r38] = r0
            r94[r12] = r16
            double r0 = r11.f1276d
            r2 = 3
            r94[r2] = r0
            double r0 = r11.f1277e
            r94[r28] = r0
            double r0 = r11.f1278f
            r94[r27] = r0
            double r0 = r11.g
            r2 = 6
            r94[r2] = r0
            double r0 = r11.f1279h
            r94[r29] = r0
            r0 = 10
        L_0x0e0a:
            if (r15 >= r0) goto L_0x0e11
            r94[r15] = r30
            int r15 = r15 + 1
            goto L_0x0e0a
        L_0x0e11:
            return r26
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.m.X0(double, double, double, int, double[], double[]):int");
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Object, H0.F1] */
    public ArrayList Y(String str) {
        File file = new File(((Context) this.f146c).getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "BrahmaVed");
        File[] listFiles = file.listFiles();
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            listFiles = file.listFiles(new E1(str));
        }
        if (listFiles != null) {
            Arrays.sort(listFiles, new D(2));
            for (File file2 : listFiles) {
                ? obj = new Object();
                obj.f422a = file2.getName();
                obj.f423b = file2.lastModified();
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public ArrayList Z() {
        long j2;
        Iterator it = Y((String) null).iterator();
        while (true) {
            if (!it.hasNext()) {
                j2 = -1;
                break;
            }
            F1 f12 = (F1) it.next();
            if (f12.f422a.equals("template")) {
                j2 = f12.f423b;
                break;
            }
        }
        if (j2 == -1) {
            return W();
        }
        ArrayList Y2 = Y(".brahmaved");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = Y2.iterator();
        while (it2.hasNext()) {
            F1 f13 = (F1) it2.next();
            if (f13.f423b >= j2) {
                arrayList.add(f13.f422a);
            }
        }
        return arrayList;
    }

    public double Z0(double d2, int i2, boolean z2, double d3, double d4, double d5) {
        int i3;
        double d6 = d3;
        l lVar = new l();
        lVar.j(d6);
        r q02 = q0(lVar);
        int d02 = d0("EPHEMERIS");
        int i4 = 131072 | d02;
        if (Q("SIDEREAL")) {
            i3 = d02 | 196608;
        } else {
            i3 = i4;
        }
        return q02.j(new u(q02, i2, d4, d5, i3, d2), d6, z2);
    }

    public ClipDescription a() {
        return (ClipDescription) this.f146c;
    }

    public double a1(double d2, double d3, int i2, boolean z2) {
        int i3;
        int i4;
        l lVar = new l();
        lVar.j(d3);
        r q02 = q0(lVar);
        int d02 = d0("EPHEMERIS");
        int i5 = 131072 | d02;
        if (Q("SIDEREAL")) {
            i3 = d02 | 196608;
        } else {
            i3 = i5;
        }
        int i6 = ((C0003b) this.f145b).f733s[i2];
        if (i2 == 7) {
            i4 = 10;
        } else {
            i4 = i6;
        }
        return q02.j(new I0.v(q02, i4, i3, d2), d3, z2);
    }

    public Object b() {
        return null;
    }

    public float b0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("customAyanaValue", Float.valueOf(0.0f));
        hashMap.put("daysInYear", Float.valueOf(365.2462f));
        Objects.requireNonNull((C0003b) this.f145b);
        SharedPreferences sharedPreferences = ((Context) this.f146c).getSharedPreferences("astrology.guruvashishta.JaigurusJyothitam", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getFloat("Preferences".concat(str), ((Float) hashMap.get(str)).floatValue());
        }
        Log.d("JJ", "Utilities: getFloatPreferences: preferences was null");
        return -1.0f;
    }

    public double b1(boolean z2, double d2, double d3) {
        int i2;
        int i3;
        int i4;
        double d4 = d3;
        int[] iArr = ((C0003b) this.f145b).f733s;
        int i5 = iArr[1];
        int i6 = iArr[0];
        if (i5 == 7) {
            i2 = 10;
        } else {
            i2 = i5;
        }
        if (i6 == 7) {
            i3 = 10;
        } else {
            i3 = i6;
        }
        int d02 = d0("EPHEMERIS");
        int i7 = 131072 | d02;
        if (Q("SIDEREAL")) {
            i4 = d02 | 196608;
        } else {
            i4 = i7;
        }
        l lVar = new l();
        lVar.j(d4);
        r q02 = q0(lVar);
        boolean z3 = z2;
        return q02.j(new w(q02, i2, i3, i4, d2), d4, z2);
    }

    public Uri c() {
        return (Uri) this.f145b;
    }

    public o c0(double d2, int i2, K k2, o oVar, double d3) {
        int i3 = i2;
        l lVar = new l();
        lVar.j(d3);
        double d4 = lVar.f1315f;
        int i4 = (int) d4;
        double d5 = (d4 - ((double) i4)) * 60.0d;
        int i5 = (int) d5;
        M1 m12 = (M1) oVar.f26d;
        int i6 = m12.f513a;
        int i7 = m12.f514b;
        int i8 = m12.f515c;
        double d6 = m12.f518f;
        double d7 = m12.g;
        double d8 = m12.f519h;
        double d9 = m12.f520i;
        o oVar2 = new o((Context) this.f146c, i6, i7, i8, i4, i5, (int) ((d5 - ((double) i5)) * 60.0d), d6, d7, d8, d9);
        oVar2.b();
        double d10 = oVar2.d()[0];
        while (true) {
            double d11 = d10 - d2;
            if (d11 > 0.01d || d11 <= 0.0d) {
                int i9 = i2;
                K k3 = k2;
            } else {
                int i10 = i2;
                if (i10 == 249 || d10 < k2.f491a[i10]) {
                    return oVar2;
                }
            }
            N1 n12 = (N1) oVar2.f27e;
            l lVar2 = n12.f542h;
            double d12 = lVar2.f1315f;
            int i11 = (int) d12;
            double d13 = (d12 - ((double) i11)) * 60.0d;
            int i12 = (int) d13;
            int i13 = (int) ((d13 - ((double) i12)) * 60.0d);
            double d14 = lVar2.f1310a;
            M1 m13 = (M1) oVar.f26d;
            double d15 = d12;
            double d16 = d14;
            M1 m14 = m13;
            int i14 = i11;
            Z0(d2, 80, true, d16, m13.f518f, m13.g);
            double d17 = m14.f519h;
            l lVar3 = n12.f542h;
            int i15 = lVar3.f1314e;
            int i16 = lVar3.f1313d;
            int i17 = lVar3.f1312c;
            o oVar3 = new o((Context) this.f146c, i15, i16, i17, i14, i12, i13, m14.f518f, m14.g, d17, m14.f520i);
            ((M1) oVar3.f26d).f516d = 80;
            oVar3.b();
            double d18 = oVar3.d()[0];
            double d19 = d15;
            while (true) {
                double d20 = d18 - d2;
                if (d20 <= 0.01d) {
                    if (d20 > 0.0d) {
                        break;
                    }
                }
                double d21 = d2 - d18;
                if (I0(d21, 360) > 180.0d) {
                    d19 -= (I0(d20, 360) * 4.0d) / 60.0d;
                } else {
                    d19 = ((I0(d21, 360) * 4.0d) / 60.0d) + d19;
                }
                ((N1) oVar3.f27e).f542h.i(d19);
                d18 = oVar3.d()[0];
            }
            oVar2 = oVar3;
            d10 = d18;
        }
        return oVar2;
    }

    public void c1(u.e eVar) {
        ArrayList arrayList = (ArrayList) this.f145b;
        arrayList.clear();
        int size = eVar.f5609q0.size();
        for (int i2 = 0; i2 < size; i2++) {
            u.d dVar = (u.d) eVar.f5609q0.get(i2);
            int[] iArr = dVar.f5587p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(dVar);
            }
        }
        eVar.f5611s0.f5792b = true;
    }

    public int d0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("paddati", 79);
        hashMap.put("ayanamsa", 300);
        hashMap.put("EPHEMERIS", 2);
        hashMap.put("ayanaChoice", 0);
        hashMap.put("SUNRISE", 1);
        hashMap.put("LANGUAGE", 0);
        hashMap.put("CHART_STYLE", 0);
        Objects.requireNonNull((C0003b) this.f145b);
        SharedPreferences sharedPreferences = ((Context) this.f146c).getSharedPreferences("astrology.guruvashishta.JaigurusJyothitam", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("Preferences".concat(str), ((Integer) hashMap.get(str)).intValue());
        }
        Log.d("JJ", "Utilities: getIntPreferences: preferences was null");
        return -1;
    }

    public void d1() {
        A("template", false);
        Bundle bundle = new Bundle();
        bundle.putString("name", "");
        bundle.putString("placeofbirth", "");
        bundle.putDouble("longitude", 0.0d);
        bundle.putDouble("latitude", 0.0d);
        bundle.putDouble("timezone", 0.0d);
        bundle.putDouble("dst", 0.0d);
        bundle.putString("gender", "");
        bundle.putInt("day", 0);
        bundle.putInt("month", 0);
        bundle.putInt("year", 0);
        bundle.putInt("hour", 0);
        bundle.putInt("minute", 0);
        bundle.putInt("second", 0);
        bundle.putDouble("BTR", 0.0d);
        bundle.putDouble("RP", 0.0d);
        bundle.putString("events", "");
        bundle.putString("notes", "");
        y(bundle, "template");
    }

    public Uri e() {
        return (Uri) this.f147d;
    }

    public double e1(double d2, double d3) {
        int i2;
        int i3;
        double d4 = d3;
        int[] iArr = ((C0003b) this.f145b).f733s;
        int i4 = iArr[1];
        int i5 = iArr[0];
        if (i4 == 7) {
            i2 = 10;
        } else {
            i2 = i4;
        }
        if (i5 == 7) {
            i3 = 10;
        } else {
            i3 = i5;
        }
        int d02 = d0("EPHEMERIS") | 2228224;
        l lVar = new l();
        lVar.j(d4);
        r q02 = q0(lVar);
        return q02.j(new w(q02, i2, i3, d02, d2), d4, false);
    }

    public double f(double d2, double d3, double d4, double d5) {
        double d6;
        double d7 = d3;
        ((s) this.f145b).getClass();
        double g = s.g(d2);
        double d8 = 90.0d;
        int i2 = (int) ((g / 90.0d) + 1.0d);
        double d9 = 180.0d;
        if (i2 == 1) {
            d6 = g(g, d3, d4, d5);
        } else if (i2 == 2) {
            d6 = 180.0d - g(180.0d - g, -d7, d4, d5);
        } else if (i2 == 3) {
            d6 = g(g - 180.0d, -d7, d4, d5) + 180.0d;
        } else {
            d6 = 360.0d - g(360.0d - g, d3, d4, d5);
        }
        double g2 = s.g(d6);
        if (Math.abs(g2 - 90.0d) >= 1.0E-10d) {
            d8 = g2;
        }
        if (Math.abs(d8 - 180.0d) >= 1.0E-10d) {
            d9 = d8;
        }
        if (Math.abs(d9 - 270.0d) < 1.0E-10d) {
            d9 = 270.0d;
        }
        if (Math.abs(d9 - 360.0d) < 1.0E-10d) {
            return 0.0d;
        }
        return d9;
    }

    public int f0(double d2) {
        return ((C0003b) this.f145b).f713E[J0((int) ((d2 * 60.0d) / 800.0d), 9)];
    }

    public int h0(c cVar) {
        if (cVar instanceof d) {
            return ((d) cVar).f6069u;
        }
        c D02 = D0(cVar);
        if (D02 == null || !(D02 instanceof d)) {
            return -1;
        }
        return ((d) D02).f6069u;
    }

    public ContentValues j0(String str) {
        ContentValues M02 = M0(str);
        if (!M02.containsKey("RP") || M02.getAsDouble("RP").doubleValue() == 0.0d) {
            return null;
        }
        return M02;
    }

    public String k(double d2) {
        String[] strArr = new String[12];
        for (int i2 = 0; i2 < 12; i2++) {
            strArr[i2] = ((Context) this.f146c).getResources().getStringArray(R.array.month)[i2];
        }
        l lVar = new l();
        lVar.j(d2);
        double d3 = lVar.f1315f;
        double d4 = (d3 - ((double) ((int) d3))) * 60.0d;
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(lVar.f1314e)}, sb, "-");
        sb.append(strArr[lVar.f1313d - 1]);
        sb.append("-");
        sb.append(lVar.f1312c);
        sb.append("  ");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) lVar.f1315f)}, sb, ":");
        int i3 = (int) d4;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb, ":");
        sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf((int) ((d4 - ((double) i3)) * 60.0d))}));
        return sb.toString();
    }

    public int k0() {
        Point point = new Point();
        ((C0325n) ((Context) this.f146c)).getWindowManager().getDefaultDisplay().getSize(point);
        return point.x;
    }

    public String l0(int i2, double d2, double d3, double d4) {
        double d5;
        double d6;
        int i3 = i2;
        double d7 = d2 - 13.33332d;
        double I02 = I0(d7, 360);
        int i4 = 7;
        if (i3 == 7) {
            d5 = d2;
            i4 = i3;
            d6 = I0(d7, 360);
        } else if (i3 == 8) {
            double I03 = I0(d7, 360);
            d5 = I0(d2 - 180.0d, 360);
            d6 = I0(I03 - 180.0d, 360);
        } else {
            i4 = i3;
            d5 = I02;
            d6 = d2;
        }
        double d8 = d4 / 24.0d;
        double d9 = d3 + d8 + (((double) 1) / 3600.0d);
        int i5 = i4;
        double a12 = a1(d6, d9, i5, false) - d8;
        double a13 = a1(d5, d9, i5, false) - d8;
        if (a12 > a13) {
            return k(a13);
        }
        return k(a12);
    }

    public Certificate m() {
        return CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(Base64.decode(N0(((Context) this.f146c).getAssets().open("brahmaved")).replace("\n", "").split("\\.")[0].getBytes(StandardCharsets.UTF_8), 0)));
    }

    public String m0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("DefaultPlace", "Bengaluru");
        hashMap.put("placeExtra", "");
        hashMap.put("DivyaChakshu_APPSLicense", "");
        hashMap.put("uuid", "");
        hashMap.put("expirydate", "");
        hashMap.put("emailID", "");
        hashMap.put("GoogleAccountName", "");
        hashMap.put("astrologer", "");
        hashMap.put("astrologer1", "");
        hashMap.put("astrologer2", "");
        Objects.requireNonNull((C0003b) this.f145b);
        SharedPreferences sharedPreferences = ((Context) this.f146c).getSharedPreferences("astrology.guruvashishta.JaigurusJyothitam", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("Preferences".concat(str), (String) hashMap.get(str));
        }
        Log.d("JJ", "Utilities: getFloatPreferences: preferences was null");
        return null;
    }

    public PrivateKey n() {
        return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(N0(((Context) this.f146c).getAssets().open("brahmaved")).replace("\n", "").split("\\.")[1].getBytes(StandardCharsets.UTF_8), 0)));
    }

    public int n0(double d2, int i2) {
        double I02 = I0((d2 * 60.0d) / 800.0d, 9);
        int i3 = (int) I02;
        int i4 = ((C0003b) this.f145b).f713E[i3];
        if (i2 == 0) {
            return i4;
        }
        return o0(i2 - 1, i4, (I02 - ((double) i3)) * 120.0d);
    }

    public int o0(int i2, int i3, double d2) {
        int i4 = i3;
        int[] iArr = {2, 3, 4, 8, 6, 1, 7, 5, 0};
        C0003b bVar = (C0003b) this.f145b;
        int i5 = bVar.F[i4];
        if (i2 == 0 && ((double) i5) > d2) {
            return i4;
        }
        double d3 = (double) i5;
        if (d3 > d2) {
            return o0(i2 - 1, i4, (d2 * 120.0d) / d3);
        }
        int i6 = 1;
        while (i6 < 9) {
            int J02 = J0(iArr[i4] + i6, 9);
            int[] iArr2 = bVar.f713E;
            int i7 = bVar.F[iArr2[J02]];
            int i8 = i5 + i7;
            if (d2 < ((double) i8)) {
                int i9 = iArr2[J0(iArr[i4] + i6, 9)];
                if (i2 != 0) {
                    return o0(i2 - 1, i9, ((d2 - ((double) i5)) * 120.0d) / ((double) i7));
                }
                return i9;
            }
            i6++;
            i5 = i8;
        }
        return -1;
    }

    public boolean p(String str) {
        try {
            byte[] decode = Base64.decode(str.getBytes(), 0);
            l lVar = new l();
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load((KeyStore.LoadStoreParameter) null);
            Cipher instance2 = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            instance2.init(2, ((KeyStore.PrivateKeyEntry) instance.getEntry("BrahmaVed", (KeyStore.ProtectionParameter) null)).getPrivateKey());
            String str2 = new String(instance2.doFinal(decode));
            U0("expirydate", str2.split("--")[0]);
            U0("encoded", str);
            if ((lVar.f1310a + 1.0d) - ((double) Integer.valueOf(str2.split("--")[0]).intValue()) > 0.0d) {
                return false;
            }
            return str2.split("--")[1].equals(m0("uuid"));
        } catch (IOException | IllegalArgumentException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableEntryException | CertificateException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public String p0(int i2, double d2, double d3, double d4) {
        int i3 = i2;
        double[] dArr = {0.0d, 0.777777778d, 3.0d, 3.666666667d, 4.777777778d, 5.555555556d, 7.555555556d, 9.333333333d, 11.44444445d, 13.33333335d, 15.55555556d, 16.22222225d, 17.33333335d, 18.11111115d, 20.11111115d, 21.88888889d, 24.0d, 25.88888889d, 26.66666667d, 27.33333335d, 28.44444445d, 29.22222225d, 30.0d, 31.22222225d, 33.0d, 35.11111115d, 37.00000001d, 37.77777778d, 40.0d, 41.11111115d, 41.88888889d, 43.88888889d, 45.66666667d, 47.77777778d, 49.66666667d, 50.44444445d, 52.66666667d, 53.33333335d, 54.11111115d, 56.11111115d, 57.88888889d, 60.0d, 61.88888889d, 62.66666667d, 64.88888889d, 65.55555556d, 66.66666667d, 68.66666667d, 70.44444445d, 72.55555556d, 74.44444445d, 75.22222225d, 77.44444445d, 78.11111115d, 79.22222225d, 80.0d, 81.77777778d, 83.88888889d, 85.77777778d, 86.55555556d, 88.7778d, 89.44444445d, 90.0d, 90.55555556d, 91.33333335d, 93.33333335d, 95.44444445d, 97.33333335d, 98.11111115d, 100.3333335d, 101.0d, 102.1111115d, 102.8888889d, 104.8888889d, 106.6666667d, 108.5558335d, 109.3333335d, 111.5555556d, 112.2222225d, 113.3333335d, 114.1111115d, 116.1111115d, 117.8888889d, 120.0d, 120.7777778d, 123.0d, 123.6666667d, 124.7777778d, 125.5555556d, 127.5555556d, 129.3333335d, 131.4444445d, 133.3333335d, 135.5555556d, 136.2222225d, 137.3333335d, 138.1111115d, 140.1111115d, 141.8888889d, 144.0d, 145.8888889d, 146.6666667d, 147.3333335d, 148.4444445d, 149.2222225d, 150.0d, 151.2222225d, 153.0d, 155.1111115d, 157.0d, 157.7777778d, 160.0d, 161.1111115d, 161.8888889d, 163.8888889d, 165.6666667d, 167.7777778d, 169.6666667d, 170.4444445d, 172.6666667d, 173.3333335d, 174.1111115d, 176.1111115d, 177.8888889d, 180.0d, 181.8888889d, 182.6666667d, 184.8888889d, 185.5555556d, 186.6666667d, 188.6666667d, 190.4444445d, 192.5555556d, 194.4444445d, 195.2222225d, 197.4444445d, 198.1111115d, 199.2222225d, 200.0d, 201.7777778d, 203.8888889d, 205.7777778d, 206.5555556d, 208.7777778d, 209.4444445d, 210.0d, 210.5555556d, 211.3333335d, 213.3333335d, 215.4444445d, 217.3333335d, 218.1111115d, 220.3333335d, 221.0d, 222.1111115d, 222.8888889d, 224.8888889d, 226.6666667d, 228.5555556d, 229.3333335d, 231.5555556d, 232.2222225d, 233.3333335d, 234.1111115d, 236.1111115d, 237.8888889d, 240.0d, 240.7777778d, 243.0d, 243.6666667d, 244.7777778d, 245.8888889d, 247.5555556d, 249.3333335d, 251.4444445d, 253.3333335d, 255.5555556d, 256.2222225d, 257.3333335d, 258.1111115d, 260.1111115d, 261.8888889d, 264.0d, 265.8888889d, 266.6666667d, 267.3333335d, 268.4444445d, 269.2222225d, 270.0d, 271.2222225d, 273.0d, 275.1111115d, 277.0d, 277.7777778d, 280.0d, 281.1111115d, 281.8888889d, 283.8888889d, 285.6666667d, 287.7777778d, 289.6666667d, 290.7777778d, 292.6666667d, 293.3333335d, 294.1111115d, 296.1111115d, 297.8888889d, 300.0d, 301.8888889d, 302.6666667d, 304.8888889d, 305.5555556d, 306.6722225d, 308.6666667d, 310.4444445d, 312.5555556d, 314.4444445d, 315.2222225d, 317.4444445d, 318.1111115d, 319.2222225d, 320.0d, 321.7777778d, 323.8888889d, 325.7777778d, 326.5555556d, 328.7777778d, 329.4444445d, 330.0d, 330.5555556d, 331.3333335d, 333.3333335d, 335.4444445d, 337.3333335d, 338.1111115d, 340.3333335d, 341.0d, 342.1111115d, 342.8888889d, 344.8888889d, 346.6666667d, 348.5555556d, 349.3333335d, 351.5555556d, 352.2222225d, 353.3333335d, 354.1111115d, 356.1111115d, 357.8888889d};
        int i4 = 0;
        while (true) {
            if (i4 >= dArr.length) {
                i4 = dArr.length - 1;
                break;
            } else if (d2 < dArr[i4]) {
                break;
            } else {
                i4++;
            }
        }
        double d5 = dArr[i4];
        double d6 = dArr[J0(i4 - 1, dArr.length)];
        double d7 = d4 / 24.0d;
        double d8 = d3 + d7;
        if (i3 == 7 || i3 == 8) {
            if (i3 == 8) {
                d6 = I0(d6 + 180.0d, 360);
                i3 = 7;
            }
            double d9 = (((double) 1) / 3600.0d) + d8;
            int i5 = i3;
            double a12 = a1(d6 - 1.5000000000000001E-4d, d9, i5, false) - d7;
            double a13 = a1(d5, d9, i5, false) - d7;
            if (a12 > a13) {
                return k(a13);
            }
            return k(a12);
        }
        double d10 = (((double) 1) / 3600.0d) + d8;
        int i6 = i2;
        double a14 = a1(d5 + 1.5000000000000001E-4d, d10, i6, false) - d7;
        double a15 = a1(d6 - 1.5000000000000001E-4d, d10, i6, false) - d7;
        if (a14 > a15) {
            return k(a15);
        }
        return k(a14);
    }

    public d q(int i2, String str) {
        d dVar = new d(str, i2);
        ((HashMap) this.f145b).put(dVar, dVar);
        ((n) this.f146c).c(str, dVar);
        while (true) {
            ArrayList arrayList = (ArrayList) this.f147d;
            if (i2 - arrayList.size() > 0) {
                arrayList.add((Object) null);
            } else {
                arrayList.add(i2, dVar);
                return dVar;
            }
        }
    }

    public r q0(l lVar) {
        double F;
        double d2;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(((Context) this.f146c).getApplicationContext().getFilesDir());
        r rVar = new r(com.google.common.math.a.j(sb, File.separator, "/ephe"));
        C0006c R2 = R();
        T0(true);
        int i3 = R2.f764b;
        if (i3 == 300 || i3 == 304) {
            F = F(lVar.f1314e, lVar.f1313d, lVar.f1312c, lVar.f1315f);
        } else if (i3 == 301) {
            T0(false);
            F = C(lVar.f1314e, lVar.f1313d, lVar.f1312c, lVar.f1315f);
        } else if (i3 == 302) {
            T0(false);
            F = B(lVar.f1314e, lVar.f1313d, lVar.f1312c, lVar.f1315f);
        } else if (i3 == 303) {
            T0(false);
            F = D(lVar.f1314e, lVar.f1313d, lVar.f1312c, lVar.f1315f);
        } else if (i3 == 255) {
            T0(false);
            d2 = lVar.f1310a;
            F = 0.0d;
            i2 = 255;
            rVar.v(i2, d2, F);
            return rVar;
        } else if (R2.f760D != 0.0f) {
            rVar.v(i3, 0.0d, 0.0d);
            double r2 = rVar.r(lVar.f1310a);
            d2 = lVar.f1310a;
            F = ((double) R2.f760D) + r2;
            i2 = 511;
            rVar.v(i2, d2, F);
            return rVar;
        } else {
            T0(true);
            rVar.v(R2.f764b, 0.0d, 0.0d);
            return rVar;
        }
        d2 = lVar.f1310a;
        i2 = 255;
        rVar.v(i2, d2, F);
        return rVar;
    }

    public View r(View view, C0041n1 n1Var) {
        View view2 = view;
        C0041n1 n1Var2 = n1Var;
        C0003b bVar = (C0003b) this.f145b;
        Context context = (Context) this.f146c;
        C0071z zVar = new C0071z(context);
        boolean[] zArr = n1Var2.f1004s;
        if (zArr != null) {
            boolean[] zArr2 = new boolean[zArr.length];
            zVar.f1208c.f1176l = zArr2;
            System.arraycopy(zArr, 0, zArr2, 0, zArr.length);
        }
        zVar.b(n1Var2.f988a, n1Var2.f989b, n1Var2.f1002q, n1Var2.f1000o);
        C0071z zVar2 = zVar;
        zVar2.c(n1Var2.f1006u, n1Var2.f1007v, n1Var2.f990c, n1Var2.f991d, n1Var2.f995i, n1Var2.f997k, n1Var2.n);
        try {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            zVar.draw(new Canvas(Bitmap.createBitmap(10, 10, config)));
            LinearLayout linearLayout = (LinearLayout) view2.findViewById(n1Var2.f1010y);
            linearLayout.removeAllViews();
            int E2 = E(n1Var2.f1000o[0].length, n1Var2.f988a) + bVar.f729o + bVar.f731q;
            int E3 = E(n1Var2.f1000o.length, n1Var2.f989b) + bVar.f729o + bVar.f731q;
            String[][] strArr = n1Var2.f1001p;
            if (strArr != null) {
                E3 = E(strArr.length, n1Var2.f994h) + bVar.f729o + bVar.f731q;
            }
            linearLayout.addView(zVar, E2, E3);
            if (n1Var2.f1001p != null) {
                C0071z zVar3 = new C0071z(context);
                boolean[] zArr3 = n1Var2.f1005t;
                if (zArr3 != null) {
                    boolean[] zArr4 = new boolean[zArr3.length];
                    zVar3.f1208c.f1176l = zArr4;
                    System.arraycopy(zArr3, 0, zArr4, 0, zArr3.length);
                }
                zVar3.b(n1Var2.g, n1Var2.f994h, n1Var2.f1003r, n1Var2.f1001p);
                zVar3.c(n1Var2.f1008w, n1Var2.f1009x, n1Var2.f992e, n1Var2.f993f, n1Var2.f996j, n1Var2.f998l, n1Var2.f999m);
                zVar3.draw(new Canvas(Bitmap.createBitmap(10, 10, config)));
                LinearLayout linearLayout2 = (LinearLayout) view2.findViewById(n1Var2.f1011z);
                linearLayout2.removeAllViews();
                linearLayout2.addView(zVar3, E(n1Var2.f1001p[0].length, n1Var2.g) + bVar.f729o + bVar.f731q, E3);
            }
            return view2;
        } catch (OutOfMemoryError unused) {
            Toast.makeText(context, "Phone is running low on memory and so could not create table", 1).show();
            return view2;
        }
    }

    public double s(int i2, double d2, double d3, double d4) {
        boolean z2;
        int i3;
        double d5;
        int i4 = i2;
        double atan = Math.atan((Math.cos(d4) * (Math.tan(d3) * Math.tan(d2))) / ((Math.sin(d4) * (Math.tan(d3) * Math.tan(d2))) + 1.0d));
        double atan2 = Math.atan(Math.sin(atan) / Math.tan(d2));
        if (i4 < 8) {
            z2 = true;
            i3 = i4 - 1;
        } else {
            i3 = i4 - 13;
            z2 = false;
        }
        double d6 = atan + d4 + 1.5707963267948966d;
        double d7 = (double) i3;
        if (z2) {
            d5 = (((1.5707963267948966d - atan) * d7) / 3.0d) + d6;
        } else {
            d5 = (((atan + 1.5707963267948966d) * d7) / 3.0d) + d6;
        }
        ((s) this.f145b).getClass();
        double j2 = s.j(d5);
        return s.g(Math.atan2(Math.sin(j2) + (Math.sin(d4) * Math.tan(d2) * Math.tan(atan2)), (Math.sin(d4 - j2) * Math.tan(d2) * Math.sin(d3)) + ((Math.cos(j2) + (Math.cos(d4) * Math.tan(d2) * Math.tan(atan2))) * Math.cos(d3))) * 57.2957795130823d);
    }

    public void t() {
        String str;
        Locale locale;
        Configuration configuration;
        Context context = (Context) this.f146c;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (d0("LANGUAGE") == 0) {
            if (Build.VERSION.SDK_INT < 33) {
                locale = new Locale("en");
                Locale.setDefault(locale);
                configuration = new Configuration();
            } else {
                str = "en-IN";
                f.s.j(G.j.b(str));
                return;
            }
        } else if (d0("LANGUAGE") == 1) {
            if (Build.VERSION.SDK_INT < 33) {
                locale = new Locale("kn");
                Locale.setDefault(locale);
                configuration = context.getResources().getConfiguration();
            } else {
                str = "kn-IN";
                f.s.j(G.j.b(str));
                return;
            }
        } else if (d0("LANGUAGE") != 2) {
            return;
        } else {
            if (Build.VERSION.SDK_INT < 33) {
                locale = new Locale("ta");
                Locale.setDefault(locale);
                configuration = new Configuration();
                configuration.setLocale(locale);
            } else {
                str = "ta-IN";
                f.s.j(G.j.b(str));
                return;
            }
        }
        configuration.locale = locale;
        context.getResources().updateConfiguration(configuration, displayMetrics);
    }

    public String toString() {
        switch (this.f144a) {
            case 5:
                StringBuffer stringBuffer = new StringBuffer("CACHE[bufferMap=");
                stringBuffer.append((HashMap) this.f145b);
                stringBuffer.append(",stringMap=");
                stringBuffer.append((n) this.f146c);
                stringBuffer.append(",index=");
                stringBuffer.append((ArrayList) this.f147d);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String u(java.lang.String[] r9, int r10, int r11, int r12) {
        /*
            r8 = this;
            r0 = r9[r10]
            r1 = r9[r11]
            r9 = r9[r12]
            java.lang.String r2 = "PlanetPosExtLinks"
            boolean r2 = r8.Q(r2)
            java.lang.String r3 = ""
            if (r2 != 0) goto L_0x002d
            java.lang.Object r2 = r8.f147d
            boolean[] r2 = (boolean[]) r2
            boolean r10 = r2[r10]
            if (r10 == 0) goto L_0x0020
            boolean r4 = r2[r11]
            if (r4 == 0) goto L_0x0020
            boolean r4 = r2[r12]
            if (r4 != 0) goto L_0x002d
        L_0x0020:
            if (r10 == 0) goto L_0x0023
            r0 = r3
        L_0x0023:
            boolean r10 = r2[r11]
            if (r10 == 0) goto L_0x0028
            r1 = r3
        L_0x0028:
            boolean r10 = r2[r12]
            if (r10 == 0) goto L_0x002d
            r9 = r3
        L_0x002d:
            java.lang.String r10 = ".*?\\(([\\d, ]+)\\).*"
            java.util.regex.Pattern r10 = java.util.regex.Pattern.compile(r10)
            java.lang.String r11 = r0.trim()
            java.util.regex.Matcher r11 = r10.matcher(r11)
            java.lang.String r12 = r1.trim()
            java.util.regex.Matcher r12 = r10.matcher(r12)
            java.lang.String r9 = r9.trim()
            java.util.regex.Matcher r9 = r10.matcher(r9)
            r11.matches()
            r12.matches()
            r9.matches()
            r10 = 1
            java.lang.String r11 = r11.group(r10)     // Catch:{ Exception -> 0x005a }
            goto L_0x005b
        L_0x005a:
            r11 = r3
        L_0x005b:
            java.lang.String r12 = r12.group(r10)     // Catch:{ Exception -> 0x0060 }
            goto L_0x0061
        L_0x0060:
            r12 = r3
        L_0x0061:
            java.lang.String r3 = r9.group(r10)     // Catch:{ Exception -> 0x0065 }
        L_0x0065:
            java.lang.String r9 = ", "
            java.lang.String r0 = com.google.common.math.a.h(r12, r9, r3)
            java.lang.String r1 = "SrcPlanet"
            boolean r2 = r8.Q(r1)
            if (r2 == 0) goto L_0x008b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            r0.append(r9)
            r0.append(r12)
            r0.append(r9)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
        L_0x008b:
            java.util.ArrayList r0 = a0(r0)
            int r2 = r0.size()
            if (r2 != 0) goto L_0x01f8
            java.util.ArrayList r0 = a0(r12)
            java.util.ArrayList r2 = a0(r3)
            java.util.ArrayList r4 = a0(r11)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r0.size()
            if (r6 == 0) goto L_0x0100
            int r6 = r2.size()
            if (r6 == 0) goto L_0x0100
            int r6 = r4.size()
            if (r6 == 0) goto L_0x0100
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = i(r0)
            r5.append(r6)
            r5.append(r9)
            java.lang.String r6 = i(r2)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            boolean r6 = r8.Q(r1)
            if (r6 == 0) goto L_0x00fc
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r4 = i(r4)
            r5.append(r4)
            r5.append(r9)
            java.lang.String r4 = i(r0)
            r5.append(r4)
            r5.append(r9)
            java.lang.String r4 = i(r2)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
        L_0x00fc:
            java.util.ArrayList r5 = a0(r5)
        L_0x0100:
            int r4 = r5.size()
            if (r4 == 0) goto L_0x0112
            int r0 = r0.size()
            if (r0 == 0) goto L_0x0112
            int r0 = r2.size()
            if (r0 != 0) goto L_0x01f7
        L_0x0112:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r12)
            r0.append(r9)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.util.ArrayList r0 = o(r0)
            boolean r1 = r8.Q(r1)
            if (r1 == 0) goto L_0x014a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            r0.append(r9)
            r0.append(r12)
            r0.append(r9)
            r0.append(r3)
            java.lang.String r9 = r0.toString()
            java.util.ArrayList r0 = o(r9)
        L_0x014a:
            java.lang.Object r9 = r0.clone()
            r5 = r9
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r9 = r0.size()
            r12 = 12
            if (r9 != r12) goto L_0x0192
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = 2
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.add(r10)
            r10 = 4
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.add(r10)
            r10 = 6
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.add(r10)
            r10 = 8
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.add(r10)
            r10 = 10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.add(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            r9.add(r10)
            r0 = r9
            goto L_0x01f8
        L_0x0192:
            java.util.Iterator r9 = r0.iterator()
        L_0x0196:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x01f7
            java.lang.Object r0 = r9.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            boolean r0 = r5.contains(r0)
            if (r0 != 0) goto L_0x01ad
            goto L_0x0196
        L_0x01ad:
            r0 = r1
        L_0x01ae:
            r2 = -1
            if (r1 == r2) goto L_0x01c8
            int r0 = r1 + 10
            int r0 = J0(r0, r12)
            int r0 = r0 + r10
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r3 = r5.contains(r3)
            if (r3 == 0) goto L_0x01c3
            goto L_0x01c4
        L_0x01c3:
            r0 = r2
        L_0x01c4:
            r7 = r1
            r1 = r0
            r0 = r7
            goto L_0x01ae
        L_0x01c8:
            int r1 = r0 + 4
            int r1 = J0(r1, r12)
            int r1 = r1 + r10
            int r0 = J0(r0, r12)
            int r0 = r0 + r10
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            boolean r2 = r5.contains(r2)
            if (r2 == 0) goto L_0x01e5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.remove(r1)
        L_0x01e5:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L_0x0196
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.remove(r0)
            goto L_0x0196
        L_0x01f7:
            r0 = r5
        L_0x01f8:
            java.lang.String r9 = C0(r0, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.m.u(java.lang.String[], int, int, int):java.lang.String");
    }

    public String y(Bundle bundle, String str) {
        String str2;
        String str3;
        String str4;
        Bundle bundle2 = bundle;
        String str5 = str;
        String str6 = "notes";
        String str7 = "Prashna::";
        String str8 = "Notes::";
        String str9 = "events";
        String str10 = "Events::";
        String str11 = "gender";
        String str12 = "Gender::";
        String str13 = "BTR";
        String str14 = "BTR::";
        String str15 = "RP";
        String str16 = "RP::";
        String str17 = "RPPlaceDST::";
        String str18 = "rptimezone";
        String str19 = "RPPlaceGMT::";
        String str20 = "rplatitude";
        String str21 = "RPPlaceLatitude::";
        String str22 = "rplongitude";
        String str23 = "RPPlaceLongitude::";
        String str24 = "dst";
        String str25 = "BirthPlaceDST::";
        String str26 = "timezone";
        String str27 = "BirthPlaceGMT::";
        String str28 = "latitude";
        String str29 = "BirthPlaceLatitude::";
        String str30 = "longitude";
        File file = new File(((Context) this.f146c).getFilesDir(), "BrahmaVed");
        String str31 = "BirthPlaceLongitude::";
        File file2 = new File(((Context) this.f146c).getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "BrahmaVed");
        if (!file2.exists() && !file2.mkdirs()) {
            str4 = "Directory Not Created";
        } else if (file.exists() || file.mkdirs()) {
            if (bundle2.containsKey("prashna")) {
                str2 = String.valueOf(bundle2.getInt("prashna"));
            } else {
                str2 = "-1";
            }
            String valueOf = String.valueOf(bundle2.getInt("day"));
            String str32 = "BrahmaVed";
            String valueOf2 = String.valueOf(bundle2.getInt("month"));
            String str33 = str2;
            String valueOf3 = String.valueOf(bundle2.getInt("year"));
            String str34 = "placeofbirth";
            String valueOf4 = String.valueOf(bundle2.getInt("hour"));
            String str35 = "BirthPlace::";
            String valueOf5 = String.valueOf(bundle2.getInt("minute"));
            String str36 = "BirthSecond::";
            String valueOf6 = String.valueOf(bundle2.getInt("second"));
            String str37 = "BirthMinute::";
            String str38 = "BirthHour::";
            if (str5 == null || str5.equals("")) {
                StringBuilder sb = new StringBuilder();
                sb.append(bundle2.getString("name"));
                sb.append("_");
                sb.append(valueOf);
                sb.append(valueOf2);
                sb.append(valueOf3);
                sb.append(valueOf4);
                sb.append(valueOf5);
                str5 = com.google.common.math.a.j(sb, valueOf6, ".brahmaved");
            }
            try {
                String str39 = valueOf6;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(file2);
                String str40 = File.separator;
                sb2.append(str40);
                sb2.append(str5);
                String str41 = valueOf5;
                FileOutputStream fileOutputStream = new FileOutputStream(sb2.toString(), false);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file + str40 + str5, false);
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(fileOutputStream2);
                StringBuilder sb3 = new StringBuilder("Name::");
                str3 = str5;
                try {
                    sb3.append(bundle2.getString("name"));
                    objectOutputStream.writeObject(sb3.toString());
                    objectOutputStream.writeObject("BirthDay::" + valueOf);
                    objectOutputStream.writeObject("BirthMonth::" + valueOf2);
                    objectOutputStream.writeObject("BirthYear::" + valueOf3);
                    String str42 = str38;
                    objectOutputStream.writeObject(str42 + valueOf4);
                    FileOutputStream fileOutputStream3 = fileOutputStream2;
                    String str43 = str37;
                    StringBuilder sb4 = new StringBuilder(str43);
                    FileOutputStream fileOutputStream4 = fileOutputStream;
                    String str44 = str41;
                    sb4.append(str44);
                    objectOutputStream.writeObject(sb4.toString());
                    String str45 = str44;
                    String str46 = str36;
                    StringBuilder sb5 = new StringBuilder(str46);
                    String str47 = str46;
                    String str48 = str39;
                    sb5.append(str48);
                    objectOutputStream.writeObject(sb5.toString());
                    String str49 = str48;
                    String str50 = str35;
                    StringBuilder sb6 = new StringBuilder(str50);
                    String str51 = str50;
                    String str52 = str34;
                    String str53 = str43;
                    sb6.append(bundle2.getString(str52));
                    objectOutputStream.writeObject(sb6.toString());
                    String str54 = str31;
                    StringBuilder sb7 = new StringBuilder(str54);
                    String str55 = str54;
                    String str56 = valueOf4;
                    String str57 = str30;
                    sb7.append(bundle2.getDouble(str57));
                    objectOutputStream.writeObject(sb7.toString());
                    String str58 = str29;
                    StringBuilder sb8 = new StringBuilder(str58);
                    String str59 = str42;
                    String str60 = str28;
                    String str61 = valueOf2;
                    sb8.append(bundle2.getDouble(str60));
                    objectOutputStream.writeObject(sb8.toString());
                    String str62 = str27;
                    StringBuilder sb9 = new StringBuilder(str62);
                    String str63 = str60;
                    String str64 = str26;
                    String str65 = str58;
                    sb9.append(bundle2.getDouble(str64));
                    objectOutputStream.writeObject(sb9.toString());
                    String str66 = str25;
                    StringBuilder sb10 = new StringBuilder(str66);
                    String str67 = str66;
                    String str68 = str24;
                    String str69 = str64;
                    sb10.append(bundle2.getDouble(str68));
                    objectOutputStream.writeObject(sb10.toString());
                    String str70 = str23;
                    StringBuilder sb11 = new StringBuilder(str70);
                    String str71 = str70;
                    String str72 = str22;
                    String str73 = str62;
                    sb11.append(bundle2.getDouble(str72));
                    objectOutputStream.writeObject(sb11.toString());
                    String str74 = str21;
                    StringBuilder sb12 = new StringBuilder(str74);
                    String str75 = str57;
                    String str76 = str20;
                    String str77 = valueOf;
                    sb12.append(bundle2.getDouble(str76));
                    objectOutputStream.writeObject(sb12.toString());
                    String str78 = str19;
                    StringBuilder sb13 = new StringBuilder(str78);
                    String str79 = str76;
                    String str80 = str18;
                    String str81 = str74;
                    sb13.append(bundle2.getDouble(str80));
                    objectOutputStream.writeObject(sb13.toString());
                    String str82 = str17;
                    StringBuilder sb14 = new StringBuilder(str82);
                    String str83 = str82;
                    sb14.append(bundle2.getDouble(str68));
                    objectOutputStream.writeObject(sb14.toString());
                    String str84 = str16;
                    StringBuilder sb15 = new StringBuilder(str84);
                    String str85 = str80;
                    String str86 = str15;
                    String str87 = str78;
                    sb15.append(bundle2.getDouble(str86));
                    objectOutputStream.writeObject(sb15.toString());
                    String str88 = str14;
                    StringBuilder sb16 = new StringBuilder(str88);
                    String str89 = str86;
                    String str90 = str13;
                    String str91 = str84;
                    sb16.append(bundle2.getDouble(str90));
                    objectOutputStream.writeObject(sb16.toString());
                    String str92 = str12;
                    StringBuilder sb17 = new StringBuilder(str92);
                    String str93 = str92;
                    String str94 = str11;
                    sb17.append(bundle2.getString(str94));
                    objectOutputStream.writeObject(sb17.toString());
                    String str95 = str10;
                    StringBuilder sb18 = new StringBuilder(str95);
                    String str96 = str95;
                    String str97 = str94;
                    String str98 = str9;
                    sb18.append(bundle2.getString(str98));
                    objectOutputStream.writeObject(sb18.toString());
                    String str99 = str8;
                    StringBuilder sb19 = new StringBuilder(str99);
                    String str100 = str98;
                    String str101 = str99;
                    String str102 = str6;
                    sb19.append(bundle2.getString(str102));
                    objectOutputStream.writeObject(sb19.toString());
                    String str103 = str7;
                    StringBuilder sb20 = new StringBuilder(str103);
                    String str104 = str103;
                    String str105 = str33;
                    sb20.append(str105);
                    objectOutputStream.writeObject(sb20.toString());
                    objectOutputStream2.writeObject("Name::" + bundle2.getString("name"));
                    objectOutputStream2.writeObject("BirthDay::" + str77);
                    objectOutputStream2.writeObject("BirthMonth::" + str61);
                    objectOutputStream2.writeObject("BirthYear::" + valueOf3);
                    objectOutputStream2.writeObject(str59 + str56);
                    objectOutputStream2.writeObject(str53 + str45);
                    objectOutputStream2.writeObject(str47 + str49);
                    objectOutputStream2.writeObject(str51 + bundle2.getString(str52));
                    objectOutputStream2.writeObject(str55 + bundle2.getDouble(str75));
                    objectOutputStream2.writeObject(str65 + bundle2.getDouble(str63));
                    objectOutputStream2.writeObject(str73 + bundle2.getDouble(str69));
                    objectOutputStream2.writeObject(str67 + bundle2.getDouble(str68));
                    objectOutputStream2.writeObject(str71 + bundle2.getDouble(str72));
                    objectOutputStream2.writeObject(str81 + bundle2.getDouble(str79));
                    objectOutputStream2.writeObject(str87 + bundle2.getDouble(str85));
                    objectOutputStream2.writeObject(str83 + bundle2.getDouble("rpdst"));
                    objectOutputStream2.writeObject(str88 + bundle2.getDouble(str90));
                    objectOutputStream2.writeObject(str91 + bundle2.getDouble(str89));
                    objectOutputStream2.writeObject(str93 + bundle2.getString(str97));
                    objectOutputStream2.writeObject(str96 + bundle2.getString(str100));
                    objectOutputStream2.writeObject(str101 + bundle2.getString(str102));
                    objectOutputStream2.writeObject(str104 + str105);
                    objectOutputStream.close();
                    fileOutputStream4.close();
                    objectOutputStream2.close();
                    fileOutputStream3.close();
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                str3 = str5;
                Log.d(str32, "Failed to save the file");
                e.printStackTrace();
                return str3;
            }
            return str3;
        } else {
            str4 = "Copy Directory Not Created";
        }
        Log.d("BrahmaVed", str4);
        return null;
    }

    public boolean y0(CharSequence charSequence, int i2, int i3, androidx.emoji2.text.u uVar) {
        int i4;
        if ((uVar.f3135c & 3) == 0) {
            androidx.emoji2.text.g gVar = (androidx.emoji2.text.g) this.f147d;
            U.a c3 = uVar.c();
            int a3 = c3.a(8);
            if (a3 != 0) {
                ((ByteBuffer) c3.f1780d).getShort(a3 + c3.f1777a);
            }
            androidx.emoji2.text.d dVar = (androidx.emoji2.text.d) gVar;
            dVar.getClass();
            ThreadLocal threadLocal = androidx.emoji2.text.d.f3090b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            TextPaint textPaint = dVar.f3091a;
            String sb2 = sb.toString();
            int i5 = C.h.f97a;
            boolean a4 = C.g.a(textPaint, sb2);
            int i6 = uVar.f3135c & 4;
            if (a4) {
                i4 = i6 | 2;
            } else {
                i4 = i6 | 1;
            }
            uVar.f3135c = i4;
        }
        if ((uVar.f3135c & 3) == 2) {
            return true;
        }
        return false;
    }

    public /* synthetic */ m(int i2) {
        this.f144a = i2;
    }

    public m(C.j jVar) {
        this.f144a = 7;
        this.f144a = 7;
        this.f145b = jVar;
        this.f146c = Choreographer.getInstance();
        this.f147d = new androidx.dynamicanimation.animation.a(this);
    }

    public m(i iVar, T1.g gVar, androidx.emoji2.text.d dVar, Set set) {
        this.f144a = 8;
        this.f145b = gVar;
        this.f146c = iVar;
        this.f147d = dVar;
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int[] iArr = (int[]) it.next();
                String str = new String(iArr, 0, iArr.length);
                L0(str, 0, str.length(), 1, true, new J0.a(str, 1));
            }
        }
    }

    public m(Context context) {
        this.f144a = 2;
        this.f146c = context;
        C0003b bVar = new C0003b(context);
        this.f145b = bVar;
        if (!Q("NODES")) {
            bVar.f733s[7] = 10;
        }
    }

    public m(Context context, LocationManager locationManager) {
        this.f144a = 12;
        this.f147d = new Object();
        this.f145b = context;
        this.f146c = locationManager;
    }

    public m(C0225t tVar) {
        this.f144a = 9;
        g.e(tVar, "provider");
        this.f145b = new C0227v(tVar);
        this.f146c = new Handler();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public m(Y y2, X x2) {
        this(y2, x2, (C0075b) C0074a.f1877b);
        this.f144a = 10;
        g.e(y2, "store");
    }

    public m(Y y2, X x2, C0075b bVar) {
        this.f144a = 10;
        g.e(y2, "store");
        g.e(bVar, "defaultCreationExtras");
        this.f145b = y2;
        this.f146c = x2;
        this.f147d = bVar;
    }

    public m(androidx.viewpager2.adapter.d dVar, Fragment fragment, FrameLayout frameLayout) {
        this.f144a = 11;
        this.f147d = dVar;
        this.f145b = fragment;
        this.f146c = frameLayout;
    }

    public m(WorkDatabase workDatabase) {
        this.f144a = 0;
        this.f145b = workDatabase;
        new b(workDatabase, 4);
        this.f146c = new h(workDatabase, 2);
        this.f147d = new h(workDatabase, 3);
    }

    public /* synthetic */ m(Object obj, int i2, Object obj2, Object obj3) {
        this.f144a = i2;
        this.f145b = obj;
        this.f146c = obj2;
        this.f147d = obj3;
    }

    public m(u.e eVar) {
        this.f144a = 14;
        this.f145b = new ArrayList();
        this.f146c = new Object();
        this.f147d = eVar;
    }

    public m(z.r rVar) {
        Bundle bundle;
        int i2;
        ArrayList arrayList;
        Bundle bundle2;
        int i3;
        z.r rVar2 = rVar;
        this.f144a = 15;
        new ArrayList();
        this.f147d = new Bundle();
        this.f146c = rVar2;
        this.f145b = Build.VERSION.SDK_INT >= 26 ? z.w.a(rVar2.f5966a, rVar2.n) : new Notification.Builder(rVar2.f5966a);
        Notification notification = rVar2.f5979p;
        int i4 = 0;
        ((Notification.Builder) this.f145b).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, (RemoteViews) null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(rVar2.f5970e).setContentText(rVar2.f5971f).setContentInfo((CharSequence) null).setContentIntent(rVar2.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent((PendingIntent) null, (notification.flags & UserVerificationMethods.USER_VERIFY_PATTERN) == 0 ? false : true).setNumber(0).setProgress(0, 0, false);
        z.u.b((Notification.Builder) this.f145b, (Icon) null);
        ((Notification.Builder) this.f145b).setSubText((CharSequence) null).setUsesChronometer(false).setPriority(rVar2.f5972h);
        Iterator it = rVar2.f5967b.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (pVar.f5961b == null && (i3 = pVar.f5964e) != 0) {
                pVar.f5961b = IconCompat.b(i3);
            }
            IconCompat iconCompat = pVar.f5961b;
            Notification.Action.Builder a3 = z.u.a(iconCompat != null ? D.c.c(iconCompat, (Context) null) : null, pVar.f5965f, pVar.g);
            Bundle bundle3 = pVar.f5960a;
            if (bundle3 == null) {
                bundle2 = new Bundle();
            }
            boolean z2 = pVar.f5962c;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z2);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24) {
                z.v.a(a3, z2);
            }
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i5 >= 28) {
                x.b(a3, 0);
            }
            if (i5 >= 29) {
                y.c(a3, false);
            }
            if (i5 >= 31) {
                z.a(a3, false);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", pVar.f5963d);
            z.s.b(a3, bundle2);
            z.s.a((Notification.Builder) this.f145b, z.s.d(a3));
        }
        Bundle bundle4 = rVar2.f5976l;
        if (bundle4 != null) {
            ((Bundle) this.f147d).putAll(bundle4);
        }
        int i6 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f145b).setShowWhen(rVar2.f5973i);
        z.s.i((Notification.Builder) this.f145b, rVar2.f5975k);
        z.s.g((Notification.Builder) this.f145b, (String) null);
        z.s.j((Notification.Builder) this.f145b, (String) null);
        z.s.h((Notification.Builder) this.f145b, false);
        t.b((Notification.Builder) this.f145b, (String) null);
        t.c((Notification.Builder) this.f145b, rVar2.f5977m);
        t.f((Notification.Builder) this.f145b, 0);
        t.d((Notification.Builder) this.f145b, (Notification) null);
        t.e((Notification.Builder) this.f145b, notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList2 = rVar2.f5980q;
        ArrayList arrayList3 = rVar2.f5968c;
        if (i6 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    com.google.common.math.a.n(it2.next());
                    throw null;
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C0380g gVar = new C0380g(arrayList2.size() + arrayList.size());
                    gVar.addAll(arrayList);
                    gVar.addAll(arrayList2);
                    arrayList2 = new ArrayList<>(gVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            for (String a4 : arrayList2) {
                t.a((Notification.Builder) this.f145b, a4);
            }
        }
        ArrayList arrayList4 = rVar2.f5969d;
        if (arrayList4.size() > 0) {
            if (rVar2.f5976l == null) {
                rVar2.f5976l = new Bundle();
            }
            Bundle bundle5 = rVar2.f5976l.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i7 = 0;
            while (i7 < arrayList4.size()) {
                String num = Integer.toString(i7);
                p pVar2 = (p) arrayList4.get(i7);
                Bundle bundle8 = new Bundle();
                if (pVar2.f5961b == null && (i2 = pVar2.f5964e) != 0) {
                    pVar2.f5961b = IconCompat.b(i2);
                }
                IconCompat iconCompat2 = pVar2.f5961b;
                bundle8.putInt("icon", iconCompat2 != null ? iconCompat2.c() : i4);
                bundle8.putCharSequence("title", pVar2.f5965f);
                bundle8.putParcelable("actionIntent", pVar2.g);
                Bundle bundle9 = pVar2.f5960a;
                if (bundle9 == null) {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", pVar2.f5962c);
                bundle8.putBundle("extras", bundle);
                bundle8.putParcelableArray("remoteInputs", (Parcelable[]) null);
                bundle8.putBoolean("showsUserInterface", pVar2.f5963d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i7++;
                i4 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (rVar2.f5976l == null) {
                rVar2.f5976l = new Bundle();
            }
            rVar2.f5976l.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f147d).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            ((Notification.Builder) this.f145b).setExtras(rVar2.f5976l);
            z.v.e((Notification.Builder) this.f145b, (CharSequence[]) null);
        }
        if (i8 >= 26) {
            z.w.b((Notification.Builder) this.f145b, 0);
            z.w.e((Notification.Builder) this.f145b, (CharSequence) null);
            z.w.f((Notification.Builder) this.f145b, (String) null);
            z.w.g((Notification.Builder) this.f145b, 0);
            z.w.d((Notification.Builder) this.f145b, 0);
            if (!TextUtils.isEmpty(rVar2.n)) {
                ((Notification.Builder) this.f145b).setSound((Uri) null).setDefaults(0).setLights(0, 0, 0).setVibrate((long[]) null);
            }
        }
        if (i8 >= 28) {
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                com.google.common.math.a.n(it3.next());
                throw null;
            }
        }
        if (i8 >= 29) {
            y.a((Notification.Builder) this.f145b, rVar2.f5978o);
            y.b((Notification.Builder) this.f145b, (Notification.BubbleMetadata) null);
        }
    }

    public void d() {
    }
}
