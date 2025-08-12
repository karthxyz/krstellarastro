package com.guruvashishta.brahmaved;

import C.j;
import C0.m;
import H0.C0000a;
import H0.C0048q;
import H0.D;
import H0.x1;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import androidx.core.view.C0144b0;
import androidx.core.view.M0;
import androidx.core.view.O;
import androidx.core.view.O0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0321j;
import f.C0325n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;

public class UserList extends C0325n implements View.OnClickListener {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f4539i = 0;

    /* renamed from: d  reason: collision with root package name */
    public ExpandableListView f4540d;

    /* renamed from: f  reason: collision with root package name */
    public m f4541f;
    public String g;

    /* JADX WARNING: type inference failed for: r4v0, types: [H0.B1, java.lang.Object] */
    public final ArrayList f(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList W2 = this.f4541f.W();
        if (W2 == null) {
            return null;
        }
        Iterator it = W2.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            ContentValues M02 = this.f4541f.M0(str2);
            ? obj = new Object();
            obj.f361k = -1;
            String asString = M02.getAsString("name");
            obj.f352a = asString;
            if (str == null || asString.toLowerCase().contains(str.toLowerCase())) {
                obj.f356e = M02.getAsInteger("day").intValue();
                obj.f357f = M02.getAsInteger("month").intValue();
                obj.g = M02.getAsInteger("year").intValue();
                obj.f358h = M02.getAsInteger("hour").intValue();
                obj.f359i = M02.getAsInteger("minute").intValue();
                obj.f360j = M02.getAsInteger("second").intValue();
                obj.f355d = M02.getAsString("placeofbirth");
                obj.f354c = M02.getAsString("gender");
                obj.f362l = M02.getAsDouble("longitude").doubleValue();
                obj.f363m = M02.getAsDouble("latitude").doubleValue();
                obj.n = M02.getAsDouble("gmt").doubleValue();
                obj.f364o = M02.getAsDouble("dst").doubleValue();
                if (M02.containsKey("prashna")) {
                    obj.f361k = M02.getAsInteger("prashna").intValue();
                }
                obj.f353b = str2;
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void g(ArrayList arrayList) {
        if (arrayList != null) {
            Collections.sort(arrayList, new D(1));
            this.f4540d.setAdapter(new C0048q(this, arrayList));
            this.f4540d.setGroupIndicator((Drawable) null);
            this.g = null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b0, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b1, code lost:
        throw r13;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[ExcHandler: Exception (unused java.lang.Exception), SYNTHETIC, Splitter:B:33:0x00ab] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c9 A[SYNTHETIC, Splitter:B:46:0x00c9] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00eb A[SYNTHETIC, Splitter:B:53:0x00eb] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x011e A[SYNTHETIC, Splitter:B:59:0x011e] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0118 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onActivityResult(int r13, int r14, android.content.Intent r15) {
        /*
            r12 = this;
            super.onActivityResult(r13, r14, r15)
            r0 = -1
            if (r13 != 0) goto L_0x0015
            if (r14 != r0) goto L_0x0015
            C0.m r13 = r12.f4541f
            android.os.Bundle r14 = r15.getExtras()
            java.lang.String r15 = r12.g
            r13.y(r14, r15)
            goto L_0x0178
        L_0x0015:
            r1 = 5
            if (r13 != r1) goto L_0x0178
            if (r14 != r0) goto L_0x0178
            java.io.File r13 = new java.io.File
            java.lang.String r14 = android.os.Environment.DIRECTORY_DOCUMENTS
            java.io.File r14 = r12.getExternalFilesDir(r14)
            java.lang.String r0 = "Brahmaved"
            r13.<init>(r14, r0)
            java.io.File r14 = new java.io.File
            java.lang.String r0 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)
            java.lang.String r1 = "Brahmaved Horoscopes"
            r14.<init>(r0, r1)
            boolean r0 = r13.exists()
            if (r0 != 0) goto L_0x0048
            boolean r0 = r13.mkdirs()
            if (r0 != 0) goto L_0x0048
            java.lang.String r13 = "DC"
            java.lang.String r14 = "Copy Directory Not Created"
            android.util.Log.d(r13, r14)
            return
        L_0x0048:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            r3 = 0
            if (r0 < r1) goto L_0x0125
            android.net.Uri r14 = r15.getData()
            C0.c r15 = new C0.c
            java.lang.String r0 = android.provider.DocumentsContract.getTreeDocumentId(r14)
            android.net.Uri r14 = android.provider.DocumentsContract.buildDocumentUriUsingTree(r14, r0)
            r15.<init>(r12, r14)
            r15.k()
            C0.c[] r14 = r15.k()
            int r15 = r14.length
            r0 = r2
        L_0x006f:
            if (r0 >= r15) goto L_0x016f
            r1 = r14[r0]
            java.lang.Object r4 = r1.f123d
            r6 = r4
            android.net.Uri r6 = (android.net.Uri) r6
            java.lang.String r4 = "_display_name"
            java.lang.String r11 = "Failed query: "
            java.lang.Object r5 = r1.f122c
            android.content.Context r5 = (android.content.Context) r5
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.lang.String[] r7 = new java.lang.String[]{r4}     // Catch:{ Exception -> 0x00b4, all -> 0x00b2 }
            r10 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r4 = r5.query(r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x00b4, all -> 0x00b2 }
            boolean r5 = r4.moveToFirst()     // Catch:{ Exception -> 0x00a9 }
            if (r5 == 0) goto L_0x00ab
            boolean r5 = r4.isNull(r2)     // Catch:{ Exception -> 0x00a9 }
            if (r5 != 0) goto L_0x00ab
            java.lang.String r5 = r4.getString(r2)     // Catch:{ Exception -> 0x00a9 }
            r4.close()     // Catch:{ RuntimeException -> 0x00a3, Exception -> 0x00cf }
            goto L_0x00cf
        L_0x00a3:
            r13 = move-exception
            throw r13
        L_0x00a5:
            r13 = move-exception
            r3 = r4
            goto L_0x011c
        L_0x00a9:
            r5 = move-exception
            goto L_0x00b6
        L_0x00ab:
            r4.close()     // Catch:{ RuntimeException -> 0x00b0, Exception -> 0x00ae }
        L_0x00ae:
            r5 = r3
            goto L_0x00cf
        L_0x00b0:
            r13 = move-exception
            throw r13
        L_0x00b2:
            r13 = move-exception
            goto L_0x011c
        L_0x00b4:
            r5 = move-exception
            r4 = r3
        L_0x00b6:
            java.lang.String r6 = "DocumentFile"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a5 }
            r7.<init>(r11)     // Catch:{ all -> 0x00a5 }
            r7.append(r5)     // Catch:{ all -> 0x00a5 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x00a5 }
            android.util.Log.w(r6, r5)     // Catch:{ all -> 0x00a5 }
            if (r4 == 0) goto L_0x00ae
            r4.close()     // Catch:{ RuntimeException -> 0x00cd, Exception -> 0x00ae }
            goto L_0x00ae
        L_0x00cd:
            r13 = move-exception
            throw r13
        L_0x00cf:
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "."
            int r5 = r4.lastIndexOf(r5)
            int r5 = r5 + 1
            int r6 = r4.length()
            java.lang.String r5 = r4.substring(r5, r6)
            java.lang.String r6 = "brahmaved"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0118
            android.content.ContentResolver r5 = r12.getContentResolver()     // Catch:{ FileNotFoundException -> 0x0114 }
            java.lang.Object r1 = r1.f123d     // Catch:{ FileNotFoundException -> 0x0114 }
            android.net.Uri r1 = (android.net.Uri) r1     // Catch:{ FileNotFoundException -> 0x0114 }
            java.io.InputStream r1 = r5.openInputStream(r1)     // Catch:{ FileNotFoundException -> 0x0114 }
            C0.m r5 = r12.f4541f     // Catch:{ FileNotFoundException -> 0x0114 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0114 }
            r6.<init>()     // Catch:{ FileNotFoundException -> 0x0114 }
            r6.append(r13)     // Catch:{ FileNotFoundException -> 0x0114 }
            java.lang.String r7 = java.io.File.separator     // Catch:{ FileNotFoundException -> 0x0114 }
            r6.append(r7)     // Catch:{ FileNotFoundException -> 0x0114 }
            r6.append(r4)     // Catch:{ FileNotFoundException -> 0x0114 }
            java.lang.String r4 = r6.toString()     // Catch:{ FileNotFoundException -> 0x0114 }
            r5.getClass()     // Catch:{ FileNotFoundException -> 0x0114 }
            C0.m.h(r3, r4, r1)     // Catch:{ FileNotFoundException -> 0x0114 }
            goto L_0x0118
        L_0x0114:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0118:
            int r0 = r0 + 1
            goto L_0x006f
        L_0x011c:
            if (r3 == 0) goto L_0x0124
            r3.close()     // Catch:{ RuntimeException -> 0x0122, Exception -> 0x0124 }
            goto L_0x0124
        L_0x0122:
            r13 = move-exception
            throw r13
        L_0x0124:
            throw r13
        L_0x0125:
            C0.m r15 = r12.f4541f
            r15.getClass()
            java.util.ArrayList r15 = C0.m.X()
            if (r15 == 0) goto L_0x016f
            int r0 = r15.size()
            if (r0 <= 0) goto L_0x016f
            java.util.Iterator r15 = r15.iterator()
        L_0x013a:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x016f
            java.lang.Object r0 = r15.next()
            java.lang.String r0 = (java.lang.String) r0
            C0.m r1 = r12.f4541f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r14)
            java.lang.String r5 = java.io.File.separator
            java.lang.String r4 = com.google.common.math.a.j(r4, r5, r0)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r13)
            r6.append(r5)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r1.getClass()
            C0.m.h(r4, r0, r3)
            goto L_0x013a
        L_0x016f:
            java.lang.String r13 = "Restored all horoscopes"
            android.widget.Toast r13 = android.widget.Toast.makeText(r12, r13, r2)
            r13.show()
        L_0x0178:
            r12.recreate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.guruvashishta.brahmaved.UserList.onActivityResult(int, int, android.content.Intent):void");
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.backup) {
            C0321j jVar = new C0321j(new ContextThemeWrapper(this, R.style.AppTheme));
            jVar.setMessage((CharSequence) "Backup (copying) all files to \n /Internal storage/Downloads/Brahmaved Horoscopes,\n\nyou can check this location using any file explorer app");
            jVar.setCancelable(false);
            jVar.setPositiveButton((CharSequence) "Yes", (DialogInterface.OnClickListener) new x1(this, 1));
            jVar.setNegativeButton((CharSequence) "No", (DialogInterface.OnClickListener) new x1(this, 0));
            jVar.setTitle((CharSequence) "Save a copy of all horoscopes");
            jVar.show();
        } else if (id == R.id.restore) {
            C0321j jVar2 = new C0321j(new ContextThemeWrapper(this, R.style.AppTheme));
            jVar2.setMessage((CharSequence) "Allow to read all files in /Internal storage/Downloads/Brahmaved Horoscopes when asked and put all horoscopes inside it and click \"Restore\" in app. \n\nRestore all files from \n /Internal storage/Downloads/Brahmaved Horoscopes");
            jVar2.setCancelable(false);
            jVar2.setPositiveButton((CharSequence) "Yes", (DialogInterface.OnClickListener) new x1(this, 3));
            jVar2.setNegativeButton((CharSequence) "No", (DialogInterface.OnClickListener) new x1(this, 2));
            jVar2.setTitle((CharSequence) "Restore all horoscopes");
            jVar2.show();
        } else if (id == R.id.sync) {
            startActivity(new Intent(this, Upload2GoogleDrive.class));
        }
    }

    public final void onCreate(Bundle bundle) {
        O0 o02;
        super.onCreate(bundle);
        setContentView((int) R.layout.userentries);
        C0000a aVar = new C0000a(16);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((LinearLayout) findViewById(R.id.holder), aVar);
        Window window = getWindow();
        j jVar = new j(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            O0 o03 = new O0(window.getInsetsController(), jVar);
            o03.f2908r = window;
            o02 = o03;
        } else if (i2 >= 26) {
            o02 = new M0(window, jVar);
        } else {
            o02 = new M0(window, jVar);
        }
        o02.D(7);
        o02.A(true);
        this.f4541f = new m((Context) this);
        EditText editText = (EditText) findViewById(R.id.searchUser);
        if (this.f4541f.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        this.f4540d = (ExpandableListView) findViewById(R.id.explistView);
        ArrayList f2 = f((String) null);
        this.f4541f.Z();
        g(f2);
        editText.addTextChangedListener(new H0.M0(this, 1));
        Button button = (Button) findViewById(R.id.sync);
        button.setOnClickListener(this);
        findViewById(R.id.backup).setOnClickListener(this);
        findViewById(R.id.restore).setOnClickListener(this);
        if (this.f4541f.m0("GoogleAccountName").equals("nandu.mys@gmail.com") || this.f4541f.m0("GoogleAccountName").equals("enggabhinandan@gmail.com")) {
            button.setVisibility(0);
        }
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_back) {
            onBackPressed();
            return true;
        } else if (menuItem.getItemId() != R.id.screenShot) {
            return true;
        } else {
            new m((Context) this).Q0((LinearLayout) findViewById(R.id.holder), getWindow().getDecorView().getBackground(), this);
            return true;
        }
    }
}
