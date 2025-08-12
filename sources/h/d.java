package H;

import A.a;
import A0.o;
import B.b;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.google.api.client.http.HttpStatusCodes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final b f304a = new b(0);

    /* JADX WARNING: type inference failed for: r9v0, types: [H.j[], android.database.Cursor] */
    public static i a(Context context, o oVar) {
        ? r9;
        c cVar;
        int i2;
        int i3;
        Uri withAppendedId;
        int i4;
        boolean z2;
        Context context2 = context;
        o oVar2 = oVar;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) oVar2.f24b;
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (resolveContentProvider != null) {
            String str2 = resolveContentProvider.packageName;
            String str3 = (String) oVar2.f25c;
            if (str2.equals(str3)) {
                Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature byteArray : signatureArr) {
                    arrayList.add(byteArray.toByteArray());
                }
                b bVar = f304a;
                Collections.sort(arrayList, bVar);
                List list = (List) oVar2.f27e;
                if (list == null) {
                    list = b.h(resources, 0);
                }
                int i5 = 0;
                loop1:
                while (true) {
                    r9 = 0;
                    if (i5 >= list.size()) {
                        resolveContentProvider = r9;
                        break;
                    }
                    ArrayList arrayList2 = new ArrayList((Collection) list.get(i5));
                    Collections.sort(arrayList2, bVar);
                    if (arrayList.size() == arrayList2.size()) {
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            if (Arrays.equals((byte[]) arrayList.get(i6), (byte[]) arrayList2.get(i6))) {
                                i6++;
                            }
                        }
                        break loop1;
                    }
                    i5++;
                }
                if (resolveContentProvider == null) {
                    return new i(1, r9);
                }
                String str4 = resolveContentProvider.authority;
                ArrayList arrayList3 = new ArrayList();
                Uri build = new Uri.Builder().scheme("content").authority(str4).build();
                Uri build2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
                if (Build.VERSION.SDK_INT < 24) {
                    cVar = new c(context2, build, 0);
                } else {
                    cVar = new c(context2, build, 1);
                }
                try {
                    Cursor b3 = cVar.b(build, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, new String[]{(String) oVar2.f26d});
                    if (b3 != null && b3.getCount() > 0) {
                        int columnIndex = b3.getColumnIndex("result_code");
                        arrayList3 = new ArrayList();
                        int columnIndex2 = b3.getColumnIndex("_id");
                        int columnIndex3 = b3.getColumnIndex("file_id");
                        int columnIndex4 = b3.getColumnIndex("font_ttc_index");
                        int columnIndex5 = b3.getColumnIndex("font_weight");
                        int columnIndex6 = b3.getColumnIndex("font_italic");
                        while (b3.moveToNext()) {
                            if (columnIndex != -1) {
                                i2 = b3.getInt(columnIndex);
                            } else {
                                i2 = 0;
                            }
                            if (columnIndex4 != -1) {
                                i3 = b3.getInt(columnIndex4);
                            } else {
                                i3 = 0;
                            }
                            if (columnIndex3 == -1) {
                                withAppendedId = ContentUris.withAppendedId(build, b3.getLong(columnIndex2));
                            } else {
                                withAppendedId = ContentUris.withAppendedId(build2, b3.getLong(columnIndex3));
                            }
                            Uri uri = withAppendedId;
                            if (columnIndex5 != -1) {
                                i4 = b3.getInt(columnIndex5);
                            } else {
                                i4 = HttpStatusCodes.STATUS_CODE_BAD_REQUEST;
                            }
                            int i7 = i4;
                            if (columnIndex6 == -1 || b3.getInt(columnIndex6) != 1) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            arrayList3.add(new j(uri, i3, i7, z2, i2));
                        }
                    }
                    if (b3 != null) {
                        b3.close();
                    }
                    cVar.a();
                    return new i(0, (j[]) arrayList3.toArray(new j[0]));
                } catch (Throwable th) {
                    if (r9 != 0) {
                        r9.close();
                    }
                    cVar.a();
                    throw th;
                }
            } else {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str3);
            }
        } else {
            throw new PackageManager.NameNotFoundException(a.r("No package found for authority: ", str));
        }
    }
}
