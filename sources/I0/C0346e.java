package i0;

import C0.f;
import U0.o;
import V0.b;
import V0.e;
import V0.h;
import android.database.Cursor;
import f1.g;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import l0.c;

/* renamed from: i0.e  reason: case insensitive filesystem */
public final class C0346e {

    /* renamed from: a  reason: collision with root package name */
    public final String f5097a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f5098b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f5099c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f5100d;

    public C0346e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        this.f5097a = str;
        this.f5098b = map;
        this.f5099c = abstractSet;
        this.f5100d = abstractSet2;
    }

    /* JADX INFO: finally extract failed */
    public static final C0346e a(c cVar, String str) {
        Throwable th;
        Map map;
        Throwable th2;
        List list;
        Throwable th3;
        h hVar;
        boolean z2;
        Throwable th4;
        int i2;
        String str2;
        int i3;
        int i4;
        C0345d dVar;
        Throwable th5;
        String str3;
        boolean z3;
        c cVar2 = cVar;
        String str4 = str;
        StringBuilder sb = new StringBuilder("PRAGMA table_info(`");
        sb.append(str4);
        String str5 = "`)";
        sb.append(str5);
        Cursor p2 = cVar2.p(sb.toString());
        try {
            String str6 = "name";
            if (p2.getColumnCount() <= 0) {
                map = o.f1788c;
                f.l(p2, (Throwable) null);
            } else {
                int columnIndex = p2.getColumnIndex(str6);
                int columnIndex2 = p2.getColumnIndex("type");
                int columnIndex3 = p2.getColumnIndex("notnull");
                int columnIndex4 = p2.getColumnIndex("pk");
                int columnIndex5 = p2.getColumnIndex("dflt_value");
                e eVar = new e();
                while (p2.moveToNext()) {
                    String string = p2.getString(columnIndex);
                    String string2 = p2.getString(columnIndex2);
                    if (p2.getInt(columnIndex3) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i5 = p2.getInt(columnIndex4);
                    String string3 = p2.getString(columnIndex5);
                    g.d(string, str6);
                    g.d(string2, "type");
                    eVar.put(string, new C0342a(string, i5, string2, string3, 2, z3));
                    columnIndex = columnIndex;
                }
                eVar.b();
                eVar.f1835t = true;
                f.l(p2, (Throwable) null);
                map = eVar;
            }
            Cursor p3 = cVar2.p("PRAGMA foreign_key_list(`" + str4 + str5);
            try {
                int columnIndex6 = p3.getColumnIndex("id");
                int columnIndex7 = p3.getColumnIndex("seq");
                int columnIndex8 = p3.getColumnIndex("table");
                int columnIndex9 = p3.getColumnIndex("on_delete");
                int columnIndex10 = p3.getColumnIndex("on_update");
                int columnIndex11 = p3.getColumnIndex("id");
                int columnIndex12 = p3.getColumnIndex("seq");
                int columnIndex13 = p3.getColumnIndex("from");
                int columnIndex14 = p3.getColumnIndex("to");
                b bVar = new b();
                while (p3.moveToNext()) {
                    String str7 = str6;
                    int i6 = p3.getInt(columnIndex11);
                    int i7 = columnIndex11;
                    int i8 = p3.getInt(columnIndex12);
                    int i9 = columnIndex12;
                    String string4 = p3.getString(columnIndex13);
                    int i10 = columnIndex13;
                    g.d(string4, "cursor.getString(fromColumnIndex)");
                    String string5 = p3.getString(columnIndex14);
                    g.d(string5, "cursor.getString(toColumnIndex)");
                    bVar.add(new C0344c(string4, i6, i8, string5));
                    map = map;
                    str6 = str7;
                    columnIndex11 = i7;
                    columnIndex12 = i9;
                    columnIndex13 = i10;
                    columnIndex14 = columnIndex14;
                }
                Map map2 = map;
                String str8 = str6;
                android.support.v4.media.session.b.a(bVar);
                if (bVar.a() <= 1) {
                    list = U0.f.Q(bVar);
                } else {
                    Object[] array = bVar.toArray(new Comparable[0]);
                    Comparable[] comparableArr = (Comparable[]) array;
                    if (comparableArr.length > 1) {
                        Arrays.sort(comparableArr);
                    }
                    list = U0.e.E(array);
                }
                p3.moveToPosition(-1);
                h hVar2 = new h();
                while (p3.moveToNext()) {
                    if (p3.getInt(columnIndex7) == 0) {
                        int i11 = p3.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object next : list) {
                            List list2 = list;
                            if (((C0344c) next).f5090c == i11) {
                                arrayList3.add(next);
                            }
                            list = list2;
                        }
                        List list3 = list;
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            C0344c cVar3 = (C0344c) it.next();
                            arrayList.add(cVar3.f5092f);
                            arrayList2.add(cVar3.g);
                        }
                        String string6 = p3.getString(columnIndex8);
                        g.d(string6, "cursor.getString(tableColumnIndex)");
                        String string7 = p3.getString(columnIndex9);
                        g.d(string7, "cursor.getString(onDeleteColumnIndex)");
                        String string8 = p3.getString(columnIndex10);
                        g.d(string8, "cursor.getString(onUpdateColumnIndex)");
                        hVar2.add(new C0343b(string6, string7, string8, arrayList, arrayList2));
                        columnIndex6 = columnIndex6;
                        list = list3;
                    }
                }
                f.f(hVar2);
                f.l(p3, (Throwable) null);
                Cursor p4 = cVar2.p("PRAGMA index_list(`" + str4 + str5);
                String str9 = str8;
                try {
                    int columnIndex15 = p4.getColumnIndex(str9);
                    int columnIndex16 = p4.getColumnIndex("origin");
                    int columnIndex17 = p4.getColumnIndex("unique");
                    if (columnIndex15 != -1 && columnIndex16 != -1 && columnIndex17 != -1) {
                        hVar = new h();
                        while (true) {
                            if (!p4.moveToNext()) {
                                f.f(hVar);
                                f.l(p4, (Throwable) null);
                                break;
                            } else if (g.a("c", p4.getString(columnIndex16))) {
                                String string9 = p4.getString(columnIndex15);
                                if (p4.getInt(columnIndex17) == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                g.d(string9, str9);
                                Cursor p5 = cVar2.p("PRAGMA index_xinfo(`" + string9 + str5);
                                try {
                                    int columnIndex18 = p5.getColumnIndex("seqno");
                                    int columnIndex19 = p5.getColumnIndex("cid");
                                    int columnIndex20 = p5.getColumnIndex(str9);
                                    int columnIndex21 = p5.getColumnIndex("desc");
                                    String str10 = str9;
                                    if (columnIndex18 == -1 || columnIndex19 == -1 || columnIndex20 == -1 || columnIndex21 == -1) {
                                        i4 = columnIndex15;
                                        i3 = columnIndex16;
                                        str2 = str5;
                                        i2 = columnIndex17;
                                        th5 = null;
                                        f.l(p5, (Throwable) null);
                                        dVar = null;
                                    } else {
                                        TreeMap treeMap = new TreeMap();
                                        i4 = columnIndex15;
                                        TreeMap treeMap2 = new TreeMap();
                                        while (p5.moveToNext()) {
                                            if (p5.getInt(columnIndex19) >= 0) {
                                                int i12 = p5.getInt(columnIndex18);
                                                int i13 = columnIndex16;
                                                String string10 = p5.getString(columnIndex20);
                                                if (p5.getInt(columnIndex21) > 0) {
                                                    str3 = "DESC";
                                                } else {
                                                    str3 = "ASC";
                                                }
                                                int i14 = columnIndex21;
                                                String str11 = str3;
                                                String str12 = str5;
                                                Integer valueOf = Integer.valueOf(i12);
                                                g.d(string10, "columnName");
                                                treeMap.put(valueOf, string10);
                                                treeMap2.put(Integer.valueOf(i12), str11);
                                                columnIndex16 = i13;
                                                str5 = str12;
                                                columnIndex21 = i14;
                                                columnIndex17 = columnIndex17;
                                            }
                                        }
                                        i3 = columnIndex16;
                                        str2 = str5;
                                        i2 = columnIndex17;
                                        Collection values = treeMap.values();
                                        g.d(values, "columnsMap.values");
                                        List Q2 = U0.f.Q(values);
                                        Collection values2 = treeMap2.values();
                                        g.d(values2, "ordersMap.values");
                                        dVar = new C0345d(string9, z2, Q2, U0.f.Q(values2));
                                        f.l(p5, (Throwable) null);
                                        th5 = null;
                                    }
                                    if (dVar == null) {
                                        f.l(p4, th5);
                                        hVar = null;
                                        break;
                                    }
                                    hVar.add(dVar);
                                    cVar2 = cVar;
                                    str9 = str10;
                                    columnIndex15 = i4;
                                    columnIndex16 = i3;
                                    str5 = str2;
                                    columnIndex17 = i2;
                                } catch (Throwable th6) {
                                    Throwable th7 = th6;
                                    f.l(p5, th4);
                                    throw th7;
                                }
                            }
                        }
                    } else {
                        f.l(p4, (Throwable) null);
                        hVar = null;
                    }
                    return new C0346e(str4, map2, hVar2, hVar);
                } catch (Throwable th8) {
                    Throwable th9 = th8;
                    f.l(p4, th3);
                    throw th9;
                }
            } catch (Throwable th10) {
                Throwable th11 = th10;
                f.l(p3, th2);
                throw th11;
            }
        } catch (Throwable th12) {
            Throwable th13 = th12;
            f.l(p2, th);
            throw th13;
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0346e)) {
            return false;
        }
        C0346e eVar = (C0346e) obj;
        if (!g.a(this.f5097a, eVar.f5097a) || !g.a(this.f5098b, eVar.f5098b) || !g.a(this.f5099c, eVar.f5099c)) {
            return false;
        }
        Set set2 = this.f5100d;
        if (set2 == null || (set = eVar.f5100d) == null) {
            return true;
        }
        return g.a(set2, set);
    }

    public final int hashCode() {
        int hashCode = this.f5098b.hashCode();
        return this.f5099c.hashCode() + ((hashCode + (this.f5097a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f5097a + "', columns=" + this.f5098b + ", foreignKeys=" + this.f5099c + ", indices=" + this.f5100d + '}';
    }
}
