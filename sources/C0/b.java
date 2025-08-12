package C0;

import A.a;
import D0.k;
import K1.C0512d;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import f1.g;
import g0.t;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Set;
import l0.j;
import s.f;
import t0.C0407c;
import t0.C0408d;
import t0.C0413i;

public final class b extends t {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f121d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(WorkDatabase workDatabase, int i2) {
        super(workDatabase);
        this.f121d = i2;
        g.e(workDatabase, "database");
    }

    public final String e() {
        switch (this.f121d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    /* JADX INFO: finally extract failed */
    public final void g(j jVar, Object obj) {
        int i2;
        int i3;
        byte[] bArr;
        byte[] bArr2;
        Throwable th;
        Throwable th2;
        Throwable th3;
        int[] iArr;
        int[] iArr2;
        Throwable th4;
        j jVar2 = jVar;
        int i4 = 4;
        switch (this.f121d) {
            case 0:
                a aVar = (a) obj;
                jVar2.c(1, aVar.f119a);
                jVar2.c(2, aVar.f120b);
                return;
            case 1:
                d dVar = (d) obj;
                jVar2.c(1, dVar.f124a);
                Long l2 = dVar.f125b;
                if (l2 == null) {
                    jVar2.h(2);
                    return;
                } else {
                    jVar2.i(2, l2.longValue());
                    return;
                }
            case 2:
                g gVar = (g) obj;
                jVar2.c(1, gVar.f133a);
                jVar2.i(2, (long) gVar.f134b);
                jVar2.i(3, (long) gVar.f135c);
                return;
            case 3:
                k kVar = (k) obj;
                kVar.getClass();
                jVar2.c(1, (String) null);
                kVar.getClass();
                jVar2.c(2, (String) null);
                return;
            case 4:
                a.x(obj);
                throw null;
            case 5:
                o oVar = (o) obj;
                jVar2.c(1, oVar.f151a);
                jVar2.i(2, (long) C0512d.F(oVar.f152b));
                jVar2.c(3, oVar.f153c);
                jVar2.c(4, oVar.f154d);
                C0413i iVar = C0413i.f5477b;
                jVar2.k(5, C0512d.H(oVar.f155e));
                jVar2.k(6, C0512d.H(oVar.f156f));
                jVar2.i(7, oVar.g);
                jVar2.i(8, oVar.f157h);
                jVar2.i(9, oVar.f158i);
                jVar2.i(10, (long) oVar.f160k);
                int i5 = oVar.f161l;
                com.google.common.math.a.l(i5, "backoffPolicy");
                int d2 = f.d(i5);
                if (d2 == 0) {
                    i2 = 0;
                } else if (d2 == 1) {
                    i2 = 1;
                } else {
                    throw new RuntimeException();
                }
                jVar2.i(11, (long) i2);
                jVar2.i(12, oVar.f162m);
                jVar2.i(13, oVar.n);
                jVar2.i(14, oVar.f163o);
                jVar2.i(15, oVar.f164p);
                jVar2.i(16, oVar.f165q ? 1 : 0);
                int i6 = oVar.f166r;
                com.google.common.math.a.l(i6, "policy");
                int d3 = f.d(i6);
                if (d3 == 0) {
                    i3 = 0;
                } else if (d3 == 1) {
                    i3 = 1;
                } else {
                    throw new RuntimeException();
                }
                jVar2.i(17, (long) i3);
                jVar2.i(18, (long) oVar.f167s);
                jVar2.i(19, (long) oVar.f168t);
                jVar2.i(20, oVar.f169u);
                jVar2.i(21, (long) oVar.f170v);
                jVar2.i(22, (long) oVar.f171w);
                String str = oVar.f172x;
                if (str == null) {
                    jVar2.h(23);
                } else {
                    jVar2.c(23, str);
                }
                C0408d dVar2 = oVar.f159j;
                int i7 = dVar2.f5463a;
                com.google.common.math.a.l(i7, "networkType");
                int d4 = f.d(i7);
                if (d4 == 0) {
                    i4 = 0;
                } else if (d4 == 1) {
                    i4 = 1;
                } else if (d4 == 2) {
                    i4 = 2;
                } else if (d4 == 3) {
                    i4 = 3;
                } else if (d4 != 4) {
                    if (Build.VERSION.SDK_INT < 30 || i7 != 6) {
                        throw new IllegalArgumentException("Could not convert " + com.google.common.math.a.t(i7) + " to int");
                    }
                    i4 = 5;
                }
                jVar2.i(24, (long) i4);
                k kVar2 = dVar2.f5464b;
                g.e(kVar2, "requestCompat");
                int i8 = Build.VERSION.SDK_INT;
                if (i8 < 28) {
                    bArr = new byte[0];
                } else {
                    NetworkRequest networkRequest = (NetworkRequest) kVar2.f206a;
                    if (networkRequest == null) {
                        bArr = new byte[0];
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            if (i8 >= 31) {
                                try {
                                    iArr = networkRequest.getTransportTypes();
                                    g.d(iArr, "request.transportTypes");
                                } catch (Throwable th5) {
                                    Throwable th6 = th5;
                                    f.l(objectOutputStream, th4);
                                    throw th6;
                                }
                            } else {
                                int[] iArr3 = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
                                ArrayList arrayList = new ArrayList();
                                for (int i9 = 0; i9 < 10; i9++) {
                                    int i10 = iArr3[i9];
                                    if (networkRequest.hasTransport(i10)) {
                                        arrayList.add(Integer.valueOf(i10));
                                    }
                                }
                                iArr = U0.f.P(arrayList);
                            }
                            if (Build.VERSION.SDK_INT >= 31) {
                                iArr2 = networkRequest.getCapabilities();
                                g.d(iArr2, "request.capabilities");
                            } else {
                                int[] iArr4 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
                                ArrayList arrayList2 = new ArrayList();
                                for (int i11 = 0; i11 < 30; i11++) {
                                    int i12 = iArr4[i11];
                                    if (networkRequest.hasCapability(i12)) {
                                        arrayList2.add(Integer.valueOf(i12));
                                    }
                                }
                                iArr2 = U0.f.P(arrayList2);
                            }
                            objectOutputStream.writeInt(iArr.length);
                            for (int writeInt : iArr) {
                                objectOutputStream.writeInt(writeInt);
                            }
                            objectOutputStream.writeInt(iArr2.length);
                            for (int writeInt2 : iArr2) {
                                objectOutputStream.writeInt(writeInt2);
                            }
                            f.l(objectOutputStream, (Throwable) null);
                            f.l(byteArrayOutputStream, (Throwable) null);
                            bArr = byteArrayOutputStream.toByteArray();
                            g.d(bArr, "outputStream.toByteArray()");
                        } catch (Throwable th7) {
                            Throwable th8 = th7;
                            f.l(byteArrayOutputStream, th3);
                            throw th8;
                        }
                    }
                }
                jVar2.k(25, bArr);
                jVar2.i(26, dVar2.f5465c ? 1 : 0);
                jVar2.i(27, dVar2.f5466d ? 1 : 0);
                jVar2.i(28, dVar2.f5467e ? 1 : 0);
                jVar2.i(29, dVar2.f5468f ? 1 : 0);
                jVar2.i(30, dVar2.g);
                jVar2.i(31, dVar2.f5469h);
                Set<C0407c> set = dVar2.f5470i;
                g.e(set, "triggers");
                if (set.isEmpty()) {
                    bArr2 = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream2);
                        try {
                            objectOutputStream2.writeInt(set.size());
                            for (C0407c cVar : set) {
                                objectOutputStream2.writeUTF(cVar.f5460a.toString());
                                objectOutputStream2.writeBoolean(cVar.f5461b);
                            }
                            f.l(objectOutputStream2, (Throwable) null);
                            f.l(byteArrayOutputStream2, (Throwable) null);
                            bArr2 = byteArrayOutputStream2.toByteArray();
                            g.d(bArr2, "outputStream.toByteArray()");
                        } catch (Throwable th9) {
                            Throwable th10 = th9;
                            f.l(objectOutputStream2, th2);
                            throw th10;
                        }
                    } catch (Throwable th11) {
                        Throwable th12 = th11;
                        f.l(byteArrayOutputStream2, th);
                        throw th12;
                    }
                }
                jVar2.k(32, bArr2);
                return;
            default:
                r rVar = (r) obj;
                jVar2.c(1, rVar.f187a);
                jVar2.c(2, rVar.f188b);
                return;
        }
    }

    public final void h(Object obj) {
        j a3 = a();
        try {
            g(a3, obj);
            a3.a();
        } finally {
            f(a3);
        }
    }
}
