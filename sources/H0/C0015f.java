package H0;

import C0.m;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.util.Log;
import com.google.common.math.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: H0.f  reason: case insensitive filesystem */
public final class C0015f extends SQLiteOpenHelper {

    /* renamed from: d  reason: collision with root package name */
    public static SQLiteDatabase f842d;

    /* renamed from: c  reason: collision with root package name */
    public final Context f843c;

    public C0015f(Context context) {
        super(context, "Individual.db", (SQLiteDatabase.CursorFactory) null, 13);
        this.f843c = context;
        try {
            SQLiteDatabase openDatabase = SQLiteDatabase.openDatabase(context.getDatabasePath("Individual.db").getPath(), (SQLiteDatabase.CursorFactory) null, 1);
            if (openDatabase != null) {
                if (openDatabase.getVersion() < 13) {
                    j(openDatabase);
                }
                if (openDatabase.isOpen()) {
                    openDatabase.close();
                }
            }
        } catch (SQLiteCantOpenDatabaseException unused) {
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.d("Brahmaved", "A different exception occurred");
        }
        g();
        if (f842d == null) {
            g();
        }
    }

    public static void a(ContentValues contentValues) {
        f842d.execSQL("INSERT INTO globalplaces(place,latitude,longitude,country,state,district,gmt,dst) VALUES('" + contentValues.getAsString("place") + "', '" + contentValues.getAsFloat("latitude") + "', '" + contentValues.getAsFloat("longitude") + "', '" + contentValues.getAsString("country") + "', '" + contentValues.getAsString("state") + "', '" + contentValues.getAsString("district") + "', '" + contentValues.getAsFloat("gmt") + "', '" + contentValues.getAsFloat("dst") + "');");
    }

    public static Cursor e(String str, String[] strArr, String str2, String str3) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase = f842d;
        if (str3 == null) {
            cursor = sQLiteDatabase.query(str, strArr, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        } else {
            cursor = sQLiteDatabase.query(str, strArr, a.g(str2, " like ?"), new String[]{str3}, (String) null, (String) null, (String) null);
        }
        cursor.moveToFirst();
        return cursor;
    }

    public static Cursor f(String[] strArr, String[] strArr2, String[] strArr3) {
        String str = "";
        for (String h2 : strArr2) {
            str = a.h(str, h2, " ");
        }
        Cursor query = f842d.query("globalplaces", strArr, a.g(str.trim().replace(" ", " like ? AND "), " like ?"), strArr3, (String) null, (String) null, (String) null);
        query.moveToFirst();
        return query;
    }

    public final void b() {
        Context context = this.f843c;
        try {
            File file = new File(context.getApplicationInfo().dataDir + "/databases");
            if (!file.exists()) {
                file.mkdir();
            }
            InputStream open = context.getAssets().open("Individual.db");
            FileOutputStream fileOutputStream = new FileOutputStream(context.getDatabasePath("Individual.db").getPath());
            byte[] bArr = new byte[4096];
            while (true) {
                int read = open.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    open.close();
                    return;
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0022 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r3 = this;
            android.content.Context r0 = r3.f843c
            java.lang.String r1 = "Individual.db"
            java.io.File r0 = r0.getDatabasePath(r1)
            java.lang.String r0 = r0.getPath()
            r1 = 0
            r2 = 16
            android.database.sqlite.SQLiteDatabase r0 = android.database.sqlite.SQLiteDatabase.openDatabase(r0, r1, r2)     // Catch:{ SQLiteCantOpenDatabaseException -> 0x0022, Exception -> 0x0016 }
            f842d = r0     // Catch:{ SQLiteCantOpenDatabaseException -> 0x0022, Exception -> 0x0016 }
            goto L_0x002d
        L_0x0016:
            r0 = move-exception
            r0.printStackTrace()
            java.lang.String r0 = "Brahmaved"
            java.lang.String r1 = "A different exception occurred"
            android.util.Log.d(r0, r1)
            goto L_0x002d
        L_0x0022:
            r3.b()     // Catch:{ Exception -> 0x0026 }
            goto L_0x002a
        L_0x0026:
            r0 = move-exception
            r0.printStackTrace()
        L_0x002a:
            r3.g()
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0015f.g():void");
    }

    public final void j(SQLiteDatabase sQLiteDatabase) {
        String str;
        f842d = sQLiteDatabase;
        Cursor e2 = e("userdata", new String[]{"name", "placeofbirth", "longitude", "latitude", "timezone", "dst", "gender", "date", "month", "year", "hour", "minute", "second"}, (String) null, (String) null);
        String str2 = "preferences";
        Cursor e3 = e(str2, new String[]{"ayanamsa", "lmt", "bhava", "calculation", "drekkana", "chartStyle", "jaimuniKaraka", "aspect", "language", "location", "screen", "mandi", "hora", "customayanamsa", "reserved1", "reserved2", "reserved3", "reserved4", "reserved5"}, (String) null, (String) null);
        sQLiteDatabase.close();
        Context context = this.f843c;
        context.deleteDatabase("Individual.db");
        b();
        g();
        m mVar = new m(context);
        int i2 = 1;
        int i3 = 0;
        if (e2.getCount() > 0) {
            while (true) {
                Bundle bundle = new Bundle();
                bundle.putString("name", e2.getString(i3));
                bundle.putString("placeofbirth", e2.getString(i2));
                str = str2;
                bundle.putDouble("longitude", e2.getDouble(2));
                bundle.putDouble("latitude", e2.getDouble(3));
                bundle.putDouble("timezone", e2.getDouble(4));
                bundle.putDouble("dst", e2.getDouble(5));
                bundle.putString("gender", e2.getString(6));
                bundle.putInt("day", e2.getInt(7));
                bundle.putInt("month", e2.getInt(8));
                bundle.putInt("year", e2.getInt(9));
                bundle.putInt("hour", e2.getInt(10));
                bundle.putInt("minute", e2.getInt(11));
                bundle.putInt("second", e2.getInt(12));
                bundle.putString("events", "");
                mVar.y(bundle, (String) null);
                if (!e2.moveToNext()) {
                    break;
                }
                str2 = str;
                i2 = 1;
                i3 = 0;
            }
        } else {
            str = str2;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("ayanamsa", e3.getString(0));
        contentValues.put("lmt", e3.getString(1));
        contentValues.put("bhava", e3.getString(2));
        contentValues.put("calculation", e3.getString(3));
        contentValues.put("drekkana", e3.getString(4));
        contentValues.put("chartStyle", e3.getString(5));
        contentValues.put("jaimuniKaraka", e3.getString(6));
        contentValues.put("aspect", e3.getString(7));
        contentValues.put("language", e3.getString(8));
        contentValues.put("location", e3.getString(9));
        contentValues.put("screen", e3.getString(10));
        if (e3.getString(11) != null) {
            contentValues.put("mandi", e3.getString(11));
        }
        if (e3.getString(12) != null) {
            contentValues.put("hora", e3.getString(12));
        }
        if (e3.getString(13) != null) {
            contentValues.put("customayanamsa", e3.getString(13));
        }
        if (e3.getString(14) != null) {
            contentValues.put("reserved1", e3.getString(14));
        }
        if (e3.getString(15) != null) {
            contentValues.put("reserved2", e3.getString(15));
        }
        if (e3.getString(16) != null) {
            contentValues.put("reserved3", e3.getString(16));
        }
        if (e3.getString(17) != null) {
            contentValues.put("reserved4", e3.getString(17));
        }
        if (e3.getString(18) != null) {
            contentValues.put("reserved5", e3.getString(18));
        }
        f842d.update(str, contentValues, "id=?", new String[]{"0"});
        f842d.setVersion(13);
        e2.close();
        e3.close();
        f842d.close();
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        b();
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }
}
