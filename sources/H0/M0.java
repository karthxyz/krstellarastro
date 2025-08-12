package H0;

import android.database.Cursor;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.UserList;
import com.guruvashishta.brahmaved.searchPlace;
import java.util.ArrayList;

public final class M0 implements TextWatcher {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f511c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f512d;

    public /* synthetic */ M0(Object obj, int i2) {
        this.f511c = i2;
        this.f512d = obj;
    }

    public final void afterTextChanged(Editable editable) {
        int i2 = this.f511c;
    }

    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.f511c;
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        String str;
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        String string;
        Object obj = this.f512d;
        switch (this.f511c) {
            case 0:
                ((S0) obj).f(charSequence.toString() + "%");
                return;
            case 1:
                String charSequence2 = charSequence.toString();
                int i5 = UserList.f4539i;
                UserList userList = (UserList) obj;
                userList.g(userList.f(charSequence2));
                return;
            default:
                searchPlace searchplace = (searchPlace) obj;
                if (searchplace.g) {
                    int i6 = 3;
                    if (charSequence.toString().length() > 3) {
                        String str2 = charSequence.toString() + "%";
                        Cursor e2 = C0015f.e("globalplaces", new String[]{"id", "place", "district", "state", "country", "longitude", "latitude", "gmt", "dst"}, "place", str2);
                        Cursor e3 = C0015f.e("globalplaces", new String[]{"id", "place", "district", "state", "country", "longitude", "latitude", "gmt", "dst"}, "country", str2);
                        Cursor e4 = C0015f.e("globalplaces", new String[]{"id", "place", "district", "state", "country", "longitude", "latitude", "gmt", "dst"}, "state", str2);
                        Cursor e5 = C0015f.e("globalplaces", new String[]{"id", "place", "district", "state", "country", "longitude", "latitude", "gmt", "dst"}, "district", str2);
                        ArrayList arrayList = new ArrayList();
                        searchplace.f4558o = new ArrayList();
                        int i7 = 4;
                        int i8 = 2;
                        if (e2.getCount() > 0) {
                            while (true) {
                                if (e2.getString(1) != null || !e2.getString(1).equals("")) {
                                    sb3 = new StringBuilder();
                                    sb3.append(e2.getString(1));
                                    sb3.append(", ");
                                    string = e2.getString(i8);
                                } else {
                                    sb3 = new StringBuilder();
                                    string = e2.getString(1);
                                }
                                sb3.append(string);
                                sb3.append(", ");
                                sb3.append(e2.getString(i6));
                                sb3.append(", ");
                                sb3.append(e2.getString(i7));
                                String sb4 = sb3.toString();
                                arrayList.add(sb4);
                                searchplace.f4558o.add(e2.getString(0) + "%" + e2.getString(1) + "%" + e2.getString(5) + "%" + e2.getString(6) + "%" + e2.getString(7) + "%" + e2.getString(8) + "%" + sb4);
                                if (e2.moveToNext()) {
                                    i6 = 3;
                                    i7 = 4;
                                    i8 = 2;
                                }
                            }
                        }
                        e2.close();
                        if (e3.getCount() > 0) {
                            do {
                                if (e3.getString(2) != null || !e3.getString(2).equals("")) {
                                    sb2 = new StringBuilder();
                                    sb2.append(e3.getString(1));
                                    sb2.append(", ");
                                    sb2.append(e3.getString(2));
                                } else {
                                    sb2 = new StringBuilder();
                                    sb2.append(e3.getString(1));
                                }
                                sb2.append(", ");
                                sb2.append(e3.getString(3));
                                sb2.append(", ");
                                sb2.append(e3.getString(4));
                                String sb5 = sb2.toString();
                                arrayList.add(sb5);
                                searchplace.f4558o.add(e3.getString(0) + "%" + e3.getString(1) + "%" + e3.getString(5) + "%" + e3.getString(6) + "%" + e3.getString(7) + "%" + e3.getString(8) + "%" + sb5);
                            } while (e3.moveToNext());
                        }
                        e3.close();
                        if (e4.getCount() > 0) {
                            do {
                                if (e4.getString(2) != null || !e4.getString(2).equals("")) {
                                    sb = new StringBuilder();
                                    sb.append(e4.getString(1));
                                    sb.append(", ");
                                    sb.append(e4.getString(2));
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(e4.getString(1));
                                }
                                sb.append(", ");
                                sb.append(e4.getString(3));
                                sb.append(", ");
                                sb.append(e4.getString(4));
                                String sb6 = sb.toString();
                                arrayList.add(sb6);
                                searchplace.f4558o.add(e4.getString(0) + "%" + e4.getString(1) + "%" + e4.getString(5) + "%" + e4.getString(6) + "%" + e4.getString(7) + "%" + e4.getString(8) + "%" + sb6);
                            } while (e4.moveToNext());
                        }
                        e4.close();
                        if (e5.getCount() > 0) {
                            do {
                                if (e5.getString(2) != null || !e5.getString(2).equals("")) {
                                    str = e5.getString(1) + ", " + e5.getString(2) + ", " + e5.getString(3) + ", " + e5.getString(4);
                                    arrayList.add(str);
                                } else {
                                    str = e5.getString(1) + ", " + e5.getString(3) + ", " + e5.getString(4);
                                    arrayList.add(str);
                                }
                                searchplace.f4558o.add(e5.getString(0) + "%" + e5.getString(1) + "%" + e5.getString(5) + "%" + e5.getString(6) + "%" + e5.getString(7) + "%" + e5.getString(8) + "%" + str);
                            } while (e5.moveToNext());
                        }
                        e5.close();
                        searchplace.f4557j = arrayList;
                        searchplace.f4559p.setAdapter(new ArrayAdapter(searchplace, R.layout.listview, R.id.textitems, searchplace.f4557j));
                        return;
                    }
                }
                searchplace.g();
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(CharSequence charSequence, int i2, int i3, int i4) {
    }

    private final void e(CharSequence charSequence, int i2, int i3, int i4) {
    }

    private final void f(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
