package H0;

import C0.m;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.util.Log;
import android.widget.Toast;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.UserList;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

public final class x1 implements DialogInterface.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1181c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ UserList f1182d;

    public /* synthetic */ x1(UserList userList, int i2) {
        this.f1181c = i2;
        this.f1182d = userList;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f1181c) {
            case 0:
                dialogInterface.cancel();
                Toast.makeText(this.f1182d, "Backup action cancelled", 0).show();
                return;
            case 1:
                UserList userList = this.f1182d;
                ArrayList W2 = userList.f4541f.W();
                File file = new File(userList.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "Brahmaved");
                File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Brahmaved Horoscopes");
                if (file2.exists() || file2.mkdirs()) {
                    if (W2.size() > 0) {
                        Iterator it = W2.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            m mVar = userList.f4541f;
                            StringBuilder sb = new StringBuilder();
                            sb.append(file);
                            String str2 = File.separator;
                            mVar.getClass();
                            m.h(a.j(sb, str2, str), file2 + str2 + str, (InputStream) null);
                        }
                        Toast.makeText(userList, "Backup Complete", 0).show();
                    }
                    dialogInterface.dismiss();
                    return;
                }
                Log.d("DC", "Copy Directory Not Created");
                return;
            case 2:
                dialogInterface.cancel();
                Toast.makeText(this.f1182d, "Restore action cancelled", 0).show();
                return;
            default:
                dialogInterface.dismiss();
                UserList userList2 = this.f1182d;
                StorageManager storageManager = (StorageManager) userList2.getSystemService("storage");
                if (Build.VERSION.SDK_INT >= 29) {
                    Intent c3 = storageManager.getPrimaryStorageVolume().createOpenDocumentTreeIntent();
                    c3.addFlags(195);
                    userList2.startActivityForResult(c3, 5);
                } else {
                    File file3 = new File(userList2.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "Brahmaved");
                    File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Brahmaved Horoscopes");
                    if (file3.exists() || file3.mkdirs()) {
                        userList2.f4541f.getClass();
                        ArrayList X2 = m.X();
                        if (X2 != null && X2.size() > 0) {
                            Iterator it2 = X2.iterator();
                            while (it2.hasNext()) {
                                String str3 = (String) it2.next();
                                m mVar2 = userList2.f4541f;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(file4);
                                String str4 = File.separator;
                                mVar2.getClass();
                                m.h(a.j(sb2, str4, str3), file3 + str4 + str3, (InputStream) null);
                            }
                        }
                        Toast.makeText(userList2, "Restored all horoscopes", 0).show();
                    } else {
                        Log.d("DC", "Copy Directory Not Created");
                        return;
                    }
                }
                userList2.recreate();
                return;
        }
    }
}
