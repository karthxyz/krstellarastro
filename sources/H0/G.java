package H0;

import C0.m;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.util.Log;
import com.google.android.gms.drive.DriveFolder;
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential;
import com.google.api.client.http.FileContent;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.guruvashishta.brahmaved.R;
import java.io.IOException;
import java.util.Collections;

public final class G extends AsyncTask {

    /* renamed from: a  reason: collision with root package name */
    public int f424a = 0;

    /* renamed from: b  reason: collision with root package name */
    public String f425b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f426c = "";

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f427d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ H f428e;

    public G(H h2, int i2) {
        this.f428e = h2;
        this.f427d = i2;
    }

    public final String a() {
        File file = new File();
        file.setName(".BrahmavedAppData");
        file.setMimeType(DriveFolder.MIME_TYPE);
        try {
            return ((File) b().files().create(file).setFields("id").execute()).getId();
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.d("BrahmaVed", "Creation of folder failed");
            return "";
        }
    }

    public final Drive b() {
        H h2 = this.f428e;
        Log.d("BrahmaVed", "mCredential = ".concat(String.valueOf((GoogleAccountCredential) h2.f441e)));
        return new Drive.Builder(new NetHttpTransport(), new GsonFactory(), (GoogleAccountCredential) h2.f441e).setApplicationName(((Context) h2.f438b).getResources().getString(R.string.app_name)).build();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x011e A[EDGE_INSN: B:32:0x011e->B:26:0x011e ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0100 A[EDGE_INSN: B:35:0x0100->B:20:0x0100 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String c(java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            r7 = this;
            java.lang.String r0 = "BrahmaVed"
            java.lang.String r1 = "'"
            java.lang.String r2 = "mimeType=\"application/vnd.google-apps.folder\" and '"
            com.google.api.services.drive.Drive r3 = r7.b()
            r4 = 0
            java.lang.String r5 = "' in parents and trashed = false"
            if (r10 == 0) goto L_0x0030
            if (r9 == 0) goto L_0x0030
            com.google.api.services.drive.Drive$Files r10 = r3.files()     // Catch:{ IOException -> 0x002d }
            com.google.api.services.drive.Drive$Files$List r10 = r10.list()     // Catch:{ IOException -> 0x002d }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x002d }
            r1.<init>(r2)     // Catch:{ IOException -> 0x002d }
            r1.append(r9)     // Catch:{ IOException -> 0x002d }
            r1.append(r5)     // Catch:{ IOException -> 0x002d }
            java.lang.String r9 = r1.toString()     // Catch:{ IOException -> 0x002d }
        L_0x0028:
            com.google.api.services.drive.Drive$Files$List r9 = r10.setQ(r9)     // Catch:{ IOException -> 0x002d }
            goto L_0x005e
        L_0x002d:
            r8 = move-exception
            goto L_0x0135
        L_0x0030:
            if (r10 == 0) goto L_0x0046
            com.google.api.services.drive.Drive$Files r9 = r3.files()     // Catch:{ IOException -> 0x002d }
            com.google.api.services.drive.Drive$Files$List r9 = r9.list()     // Catch:{ IOException -> 0x002d }
            java.lang.String r10 = "mimeType=\"application/vnd.google-apps.folder\" and trashed = false"
            com.google.api.services.drive.Drive$Files$List r9 = r9.setQ(r10)     // Catch:{ IOException -> 0x002d }
            java.lang.String r10 = "drive"
            r9.setSpaces(r10)     // Catch:{ IOException -> 0x002d }
            goto L_0x005e
        L_0x0046:
            com.google.api.services.drive.Drive$Files r10 = r3.files()     // Catch:{ IOException -> 0x002d }
            com.google.api.services.drive.Drive$Files$List r10 = r10.list()     // Catch:{ IOException -> 0x002d }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x002d }
            r2.<init>(r1)     // Catch:{ IOException -> 0x002d }
            r2.append(r9)     // Catch:{ IOException -> 0x002d }
            r2.append(r5)     // Catch:{ IOException -> 0x002d }
            java.lang.String r9 = r2.toString()     // Catch:{ IOException -> 0x002d }
            goto L_0x0028
        L_0x005e:
            java.lang.String r10 = ""
        L_0x0060:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x011f }
            r1.<init>()     // Catch:{ IOException -> 0x011f }
            java.lang.String r2 = "Request: "
            r1.append(r2)     // Catch:{ IOException -> 0x011f }
            java.lang.String r2 = r9.toString()     // Catch:{ IOException -> 0x011f }
            r1.append(r2)     // Catch:{ IOException -> 0x011f }
            java.lang.String r1 = r1.toString()     // Catch:{ IOException -> 0x011f }
            android.util.Log.d(r0, r1)     // Catch:{ IOException -> 0x011f }
            H0.H r1 = r7.f428e     // Catch:{ IOException -> 0x011f }
            java.lang.Object r2 = r1.f441e     // Catch:{ IOException -> 0x011f }
            com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential r2 = (com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential) r2     // Catch:{ IOException -> 0x011f }
            java.lang.Object r1 = r1.f439c     // Catch:{ IOException -> 0x011f }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ IOException -> 0x011f }
            r2.setSelectedAccountName(r1)     // Catch:{ IOException -> 0x011f }
            java.lang.Object r1 = r9.execute()     // Catch:{ IOException -> 0x011f }
            com.google.api.services.drive.model.FileList r1 = (com.google.api.services.drive.model.FileList) r1     // Catch:{ IOException -> 0x011f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x011f }
            r2.<init>()     // Catch:{ IOException -> 0x011f }
            java.lang.String r3 = "Files: "
            r2.append(r3)     // Catch:{ IOException -> 0x011f }
            java.util.List r3 = r1.getFiles()     // Catch:{ IOException -> 0x011f }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ IOException -> 0x011f }
            r2.append(r3)     // Catch:{ IOException -> 0x011f }
            java.lang.String r2 = r2.toString()     // Catch:{ IOException -> 0x011f }
            android.util.Log.d(r0, r2)     // Catch:{ IOException -> 0x011f }
            java.util.List r2 = r1.getFiles()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.String r3 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "For each files"
            java.lang.String r3 = r5.concat(r3)
            android.util.Log.d(r0, r3)
            java.util.Iterator r2 = r2.iterator()
        L_0x00be:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0100
            java.lang.Object r3 = r2.next()
            com.google.api.services.drive.model.File r3 = (com.google.api.services.drive.model.File) r3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "files: "
            r5.<init>(r6)
            java.lang.String r6 = r3.getId()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.append(r6)
            java.lang.String r6 = ","
            r5.append(r6)
            java.lang.String r6 = r3.getName()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r0, r5)
            java.lang.String r5 = r3.getName()
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L_0x00be
            java.lang.String r10 = r3.getId()
            r3.getName()
        L_0x0100:
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L_0x0107
            goto L_0x011e
        L_0x0107:
            java.lang.String r1 = r1.getNextPageToken()
            r9.setPageToken(r1)
            java.lang.String r1 = r9.getPageToken()
            if (r1 == 0) goto L_0x011e
            java.lang.String r1 = r9.getPageToken()
            int r1 = r1.length()
            if (r1 >= 0) goto L_0x0060
        L_0x011e:
            return r10
        L_0x011f:
            r8 = move-exception
            r8.printStackTrace()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Exception while getting files list: "
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            android.util.Log.d(r0, r8)
            return r4
        L_0x0135:
            r8.printStackTrace()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.G.c(java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    public final void d(String str, String str2) {
        StringBuilder sb;
        String str3;
        Drive b3 = b();
        this.f426c = "uploaded";
        Log.d("BrahmaVed", "FUNCTION uploadDF()");
        File file = new File();
        file.setName(str);
        file.setParents(Collections.singletonList(str2));
        String c3 = c(str, str2, false);
        StringBuilder sb2 = new StringBuilder();
        H h2 = this.f428e;
        sb2.append(new java.io.File(((Context) ((m) h2.f437a).f146c).getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "BrahmaVed").getAbsolutePath());
        sb2.append("/");
        sb2.append(str);
        FileContent fileContent = new FileContent("text/plain", new java.io.File(sb2.toString()));
        if (c3 == null) {
            str3 = "File existence check Exception occured and so cannot continue ";
        } else {
            if (!c3.isEmpty()) {
                try {
                    ((GoogleAccountCredential) h2.f441e).setSelectedAccountName((String) h2.f439c);
                    b3.files().delete(c3).execute();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    str3 = "File Removal for Update Exception: " + e2;
                }
            }
            ((GoogleAccountCredential) h2.f441e).setSelectedAccountName((String) h2.f439c);
            File file2 = (File) b3.files().create(file, fileContent).setFields("id").execute();
            sb = new StringBuilder("File Created, File ID: ");
            sb.append(file2.getId());
            Log.d("BrahmaVed", sb.toString());
        }
        Log.d("BrahmaVed", str3);
        try {
            ((GoogleAccountCredential) h2.f441e).setSelectedAccountName((String) h2.f439c);
            File file22 = (File) b3.files().create(file, fileContent).setFields("id").execute();
            sb = new StringBuilder("File Created, File ID: ");
            sb.append(file22.getId());
        } catch (IOException e3) {
            e3.printStackTrace();
            sb = new StringBuilder("File Upload Exception: ");
            sb.append(e3);
        }
        Log.d("BrahmaVed", sb.toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0074 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object doInBackground(java.lang.Object[] r12) {
        /*
            r11 = this;
            r0 = 1
            r1 = 0
            android.accounts.Account[] r12 = (android.accounts.Account[]) r12
            r2 = r12[r1]
            java.lang.String r3 = "oauth2:https://www.googleapis.com/auth/drive.file"
            java.lang.String r4 = "BrahmaVed"
            H0.H r5 = r11.f428e
            if (r2 == 0) goto L_0x004d
            java.lang.Object r6 = r5.f438b     // Catch:{ UserRecoverableAuthException -> 0x001a, GoogleAuthException -> 0x0018, IOException -> 0x0016 }
            android.content.Context r6 = (android.content.Context) r6     // Catch:{ UserRecoverableAuthException -> 0x001a, GoogleAuthException -> 0x0018, IOException -> 0x0016 }
            com.google.android.gms.auth.GoogleAuthUtil.getToken((android.content.Context) r6, (android.accounts.Account) r2, (java.lang.String) r3)     // Catch:{ UserRecoverableAuthException -> 0x001a, GoogleAuthException -> 0x0018, IOException -> 0x0016 }
            goto L_0x004d
        L_0x0016:
            r2 = move-exception
            goto L_0x001c
        L_0x0018:
            r2 = move-exception
            goto L_0x001c
        L_0x001a:
            r6 = move-exception
            goto L_0x0020
        L_0x001c:
            r2.printStackTrace()
            goto L_0x004d
        L_0x0020:
            java.lang.String r7 = "Request for the permission"
            android.util.Log.d(r4, r7)
            android.content.Intent r7 = r6.getIntent()
            r8 = 268435456(0x10000000, float:2.5243549E-29)
            r7.setFlags(r8)
            java.lang.Object r8 = r5.f438b
            android.content.Context r8 = (android.content.Context) r8
            r8.startActivity(r7)
            r6.printStackTrace()
            java.lang.Object r6 = r5.f438b     // Catch:{ IOException -> 0x0042, GoogleAuthException -> 0x0040 }
            android.content.Context r6 = (android.content.Context) r6     // Catch:{ IOException -> 0x0042, GoogleAuthException -> 0x0040 }
            com.google.android.gms.auth.GoogleAuthUtil.getToken((android.content.Context) r6, (android.accounts.Account) r2, (java.lang.String) r3)     // Catch:{ IOException -> 0x0042, GoogleAuthException -> 0x0040 }
            goto L_0x004d
        L_0x0040:
            r2 = move-exception
            goto L_0x0044
        L_0x0042:
            r2 = move-exception
            goto L_0x004a
        L_0x0044:
            java.lang.String r3 = "ReGoogleAuthException"
        L_0x0046:
            android.util.Log.d(r4, r3)
            goto L_0x001c
        L_0x004a:
            java.lang.String r3 = "ReIOException"
            goto L_0x0046
        L_0x004d:
            r12 = r12[r1]
            java.lang.String r12 = r12.name
            r11.f425b = r12
            java.lang.String r12 = "Getting folder ID"
            android.util.Log.d(r4, r12)
            java.lang.String r12 = ".BrahmavedAppData"
            r2 = 0
            java.lang.String r12 = r11.c(r12, r2, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "Folder ID = "
            r3.<init>(r6)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r4, r3)
            int r3 = r11.f427d
            if (r3 != 0) goto L_0x00bc
            if (r12 == 0) goto L_0x007c
            boolean r2 = r12.isEmpty()
            if (r2 == 0) goto L_0x0080
        L_0x007c:
            java.lang.String r12 = r11.a()
        L_0x0080:
            java.lang.Object r2 = r5.f437a
            C0.m r2 = (C0.m) r2
            java.util.ArrayList r2 = r2.W()
            r11.f424a = r1
            if (r2 == 0) goto L_0x00b3
            int r3 = r2.size()
            r11.f424a = r3
            java.util.Iterator r2 = r2.iterator()
            r3 = r1
        L_0x0097:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00b3
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            r11.d(r4, r12)
            int r3 = r3 + r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r6 = new java.lang.Integer[r0]
            r6[r1] = r4
            r11.publishProgress(r6)
            goto L_0x0097
        L_0x00b3:
            java.lang.Object r12 = r5.f437a
            C0.m r12 = (C0.m) r12
            r12.d1()
            goto L_0x0261
        L_0x00bc:
            r6 = 6
            if (r3 != r6) goto L_0x00f2
            java.lang.Object r2 = r5.f437a
            C0.m r2 = (C0.m) r2
            java.util.ArrayList r2 = r2.Z()
            r11.f424a = r1
            if (r2 == 0) goto L_0x00b3
            int r3 = r2.size()
            r11.f424a = r3
            java.util.Iterator r2 = r2.iterator()
            r3 = r1
        L_0x00d6:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00b3
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            r11.d(r4, r12)
            int r3 = r3 + r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r6 = new java.lang.Integer[r0]
            r6[r1] = r4
            r11.publishProgress(r6)
            goto L_0x00d6
        L_0x00f2:
            r6 = 2
            if (r3 != r6) goto L_0x010a
            if (r12 == 0) goto L_0x00fd
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L_0x0101
        L_0x00fd:
            java.lang.String r12 = r11.a()
        L_0x0101:
            java.lang.Object r0 = r5.f440d
            java.lang.String r0 = (java.lang.String) r0
            r11.d(r0, r12)
            goto L_0x0261
        L_0x010a:
            if (r3 != r0) goto L_0x020a
            if (r12 == 0) goto L_0x0263
            boolean r3 = r12.isEmpty()
            if (r3 == 0) goto L_0x0116
            goto L_0x0263
        L_0x0116:
            java.lang.String r2 = "'"
            com.google.api.services.drive.Drive r3 = r11.b()
            java.lang.String r6 = "downloaded"
            r11.f426c = r6
            java.lang.String r6 = "FUNCTION downloadDF()"
            android.util.Log.d(r4, r6)
            com.google.api.services.drive.Drive$Files r3 = r3.files()     // Catch:{ IOException -> 0x01fe }
            com.google.api.services.drive.Drive$Files$List r3 = r3.list()     // Catch:{ IOException -> 0x01fe }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x01fe }
            r6.<init>(r2)     // Catch:{ IOException -> 0x01fe }
            r6.append(r12)     // Catch:{ IOException -> 0x01fe }
            java.lang.String r12 = "' in parents and trashed = false"
            r6.append(r12)     // Catch:{ IOException -> 0x01fe }
            java.lang.String r12 = r6.toString()     // Catch:{ IOException -> 0x01fe }
            com.google.api.services.drive.Drive$Files$List r12 = r3.setQ(r12)     // Catch:{ IOException -> 0x01fe }
        L_0x0142:
            java.lang.Object r2 = r5.f441e     // Catch:{ IOException -> 0x01e8 }
            com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential r2 = (com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential) r2     // Catch:{ IOException -> 0x01e8 }
            java.lang.Object r3 = r5.f439c     // Catch:{ IOException -> 0x01e8 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ IOException -> 0x01e8 }
            r2.setSelectedAccountName(r3)     // Catch:{ IOException -> 0x01e8 }
            java.lang.Object r2 = r12.execute()     // Catch:{ IOException -> 0x01e8 }
            com.google.api.services.drive.model.FileList r2 = (com.google.api.services.drive.model.FileList) r2     // Catch:{ IOException -> 0x01e8 }
            java.util.List r3 = r2.getFiles()
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Files found: "
            r6.<init>(r7)
            java.util.List r7 = r2.getFiles()
            int r7 = r7.size()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.d(r4, r6)
            int r6 = r3.size()
            r11.f424a = r6
            java.util.Iterator r3 = r3.iterator()
            r6 = r1
        L_0x017d:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L_0x01cf
            java.lang.Object r7 = r3.next()
            com.google.api.services.drive.model.File r7 = (com.google.api.services.drive.model.File) r7
            java.lang.String r8 = r7.getId()
            java.lang.String r7 = r7.getName()
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream
            r9.<init>()
            com.google.api.services.drive.Drive r10 = r11.b()
            com.google.api.services.drive.Drive$Files r10 = r10.files()     // Catch:{ Exception -> 0x01b0 }
            com.google.api.services.drive.Drive$Files$Get r8 = r10.get(r8)     // Catch:{ Exception -> 0x01b0 }
            r8.executeMediaAndDownloadTo(r9)     // Catch:{ Exception -> 0x01b0 }
            java.lang.Object r8 = r5.f437a     // Catch:{ Exception -> 0x01b0 }
            C0.m r8 = (C0.m) r8     // Catch:{ Exception -> 0x01b0 }
            r8.V(r9, r7)     // Catch:{ Exception -> 0x01b0 }
            r9.close()     // Catch:{ Exception -> 0x01b0 }
            goto L_0x01c2
        L_0x01b0:
            r7 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Exception occured while Downloading"
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            android.util.Log.d(r4, r7)
        L_0x01c2:
            int r6 = r6 + r0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Integer[] r8 = new java.lang.Integer[r0]
            r8[r1] = r7
            r11.publishProgress(r8)
            goto L_0x017d
        L_0x01cf:
            java.lang.String r2 = r2.getNextPageToken()
            r12.setPageToken(r2)
            java.lang.String r2 = r12.getPageToken()
            if (r2 == 0) goto L_0x0261
            java.lang.String r2 = r12.getPageToken()
            int r2 = r2.length()
            if (r2 >= 0) goto L_0x0142
            goto L_0x0261
        L_0x01e8:
            r12 = move-exception
            r12.printStackTrace()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception occurred while execute "
            r0.<init>(r1)
        L_0x01f3:
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            android.util.Log.d(r4, r12)
            goto L_0x0261
        L_0x01fe:
            r12 = move-exception
            r12.printStackTrace()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception occurred while request"
            r0.<init>(r1)
            goto L_0x01f3
        L_0x020a:
            r0 = 3
            if (r3 != r0) goto L_0x025d
            if (r12 == 0) goto L_0x0263
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L_0x0216
            goto L_0x0263
        L_0x0216:
            com.google.api.services.drive.Drive r0 = r11.b()
            java.lang.String r2 = "FUNCTION removeFileDF()"
            android.util.Log.d(r4, r2)
            java.lang.Object r2 = r5.f440d
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r12 = r11.c(r2, r12, r1)
            if (r12 != 0) goto L_0x022f
            java.lang.String r12 = "File Remove Exception occurred and so cannot continue "
        L_0x022b:
            android.util.Log.d(r4, r12)
            goto L_0x0261
        L_0x022f:
            boolean r1 = r12.isEmpty()
            if (r1 != 0) goto L_0x0261
            com.google.api.services.drive.Drive$Files r0 = r0.files()     // Catch:{ IOException -> 0x0241 }
            com.google.api.services.drive.Drive$Files$Delete r0 = r0.delete(r12)     // Catch:{ IOException -> 0x0241 }
            r0.execute()     // Catch:{ IOException -> 0x0241 }
            goto L_0x0256
        L_0x0241:
            r0 = move-exception
            r0.printStackTrace()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "File Remove Exception: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.d(r4, r0)
        L_0x0256:
            java.lang.String r0 = "File Removed, File ID: "
            java.lang.String r12 = r0.concat(r12)
            goto L_0x022b
        L_0x025d:
            r12 = 5
            if (r3 != r12) goto L_0x0261
            goto L_0x0263
        L_0x0261:
            java.lang.String r2 = ""
        L_0x0263:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.G.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        if (this.f427d != 3) {
            ((ProgressDialog) this.f428e.f442f).dismiss();
        }
    }

    public final void onPreExecute() {
        if (this.f427d != 3) {
            H h2 = this.f428e;
            if (((ProgressDialog) h2.f442f) == null) {
                ProgressDialog progressDialog = new ProgressDialog((Context) h2.f438b, 0);
                h2.f442f = progressDialog;
                progressDialog.setMessage("Loading. Please wait...");
                ((ProgressDialog) h2.f442f).setIndeterminate(false);
                ((ProgressDialog) h2.f442f).setCancelable(false);
            }
            ((ProgressDialog) h2.f442f).show();
        }
    }

    public final void onProgressUpdate(Object[] objArr) {
        Integer[] numArr = (Integer[]) objArr;
        H h2 = this.f428e;
        ((ProgressDialog) h2.f442f).setMessage("Dont Close the window until finished\nUser: " + this.f425b + "\nPlease wait...\nFile " + this.f426c + ":" + numArr[0] + "/" + this.f424a);
        ((ProgressDialog) h2.f442f).setProgress(numArr[0].intValue());
    }
}
