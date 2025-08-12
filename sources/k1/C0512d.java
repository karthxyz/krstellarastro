package K1;

import C0.s;
import P.d;
import P.e;
import S1.c;
import U0.r;
import android.content.Context;
import android.os.Build;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.EdgeEffect;
import androidx.activity.y;
import androidx.core.view.C0166m0;
import androidx.recyclerview.widget.B;
import androidx.recyclerview.widget.V;
import androidx.recyclerview.widget.k0;
import com.google.android.gms.common.api.Api;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import d0.C0309e;
import e1.l;
import f1.g;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipException;
import o1.C0549d;
import o1.C0552g;
import o1.C0553h;
import o1.n;
import r.j;
import s.f;
import t0.C0413i;
import t0.C0414j;
import t0.x;
import y1.C0576a;

/* renamed from: K1.d  reason: case insensitive filesystem */
public abstract class C0512d implements C0166m0 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile s f6035a;

    public static final void A(Context context) {
        LinkedHashMap linkedHashMap;
        StringBuilder sb;
        g.e(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        g.d(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        if (databasePath.exists()) {
            x.e().a(u0.s.f5757a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            g.d(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            g.d(noBackupFilesDir, "context.noBackupFilesDir");
            File file = new File(noBackupFilesDir, "androidx.work.workdb");
            String[] strArr = u0.s.f5758b;
            int F = r.F(strArr.length);
            if (F < 16) {
                F = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(F);
            for (String str : strArr) {
                linkedHashMap2.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            if (linkedHashMap2.isEmpty()) {
                Map singletonMap = Collections.singletonMap(databasePath2, file);
                g.d(singletonMap, "singletonMap(pair.first, pair.second)");
                linkedHashMap = singletonMap;
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                linkedHashMap3.put(databasePath2, file);
                linkedHashMap = linkedHashMap3;
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        x.e().h(u0.s.f5757a, "Over-writing contents of " + file3);
                    }
                    if (file2.renameTo(file3)) {
                        sb = new StringBuilder("Migrated ");
                        sb.append(file2);
                        sb.append("to ");
                        sb.append(file3);
                    } else {
                        sb = new StringBuilder("Renaming ");
                        sb.append(file2);
                        sb.append(" to ");
                        sb.append(file3);
                        sb.append(" failed");
                    }
                    x.e().a(u0.s.f5757a, sb.toString());
                }
            }
        }
    }

    public static float B(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e.c(edgeEffect, f2, f3);
        }
        d.a(edgeEffect, f2, f3);
        return f2;
    }

    public static final void C(View view, y yVar) {
        g.e(view, "<this>");
        g.e(yVar, "onBackPressedDispatcherOwner");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, yVar);
    }

    public static final int F(int i2) {
        a.l(i2, "state");
        int d2 = f.d(i2);
        if (d2 == 0) {
            return 0;
        }
        if (d2 == 1) {
            return 1;
        }
        if (d2 == 2) {
            return 2;
        }
        if (d2 == 3) {
            return 3;
        }
        if (d2 == 4) {
            return 4;
        }
        if (d2 == 5) {
            return 5;
        }
        throw new RuntimeException();
    }

    public static final void G(Object obj) {
        if (obj instanceof T0.e) {
            throw ((T0.e) obj).f1771c;
        }
    }

    public static byte[] H(C0413i iVar) {
        g.e(iVar, "data");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                HashMap hashMap = iVar.f5478a;
                dataOutputStream.writeInt(hashMap.size());
                for (Map.Entry entry : hashMap.entrySet()) {
                    I(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() <= 10240) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C0.f.l(dataOutputStream, (Throwable) null);
                    g.d(byteArray, "{\n                ByteAr…          }\n            }");
                    return byteArray;
                }
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized".toString());
            } catch (Throwable th) {
                C0.f.l(dataOutputStream, th);
                throw th;
            }
        } catch (IOException e2) {
            x.e().d(C0414j.f5479a, "Error in Data#toByteArray: ", e2);
            return new byte[0];
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void I(java.io.DataOutputStream r16, java.lang.String r17, java.lang.Object r18) {
        /*
            r0 = r16
            r1 = r18
            r2 = 0
            if (r1 != 0) goto L_0x000c
            r0.writeByte(r2)
            goto L_0x01b8
        L_0x000c:
            boolean r3 = r1 instanceof java.lang.Boolean
            if (r3 == 0) goto L_0x001f
            r2 = 1
            r0.writeByte(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.writeBoolean(r1)
            goto L_0x01b8
        L_0x001f:
            boolean r3 = r1 instanceof java.lang.Byte
            if (r3 == 0) goto L_0x0032
            r2 = 2
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            byte r1 = r1.byteValue()
            r0.writeByte(r1)
            goto L_0x01b8
        L_0x0032:
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L_0x0045
            r2 = 3
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.writeInt(r1)
            goto L_0x01b8
        L_0x0045:
            boolean r3 = r1 instanceof java.lang.Long
            if (r3 == 0) goto L_0x0058
            r2 = 4
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            r0.writeLong(r1)
            goto L_0x01b8
        L_0x0058:
            boolean r3 = r1 instanceof java.lang.Float
            if (r3 == 0) goto L_0x006b
            r2 = 5
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.writeFloat(r1)
            goto L_0x01b8
        L_0x006b:
            boolean r3 = r1 instanceof java.lang.Double
            if (r3 == 0) goto L_0x007e
            r2 = 6
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            double r1 = r1.doubleValue()
            r0.writeDouble(r1)
            goto L_0x01b8
        L_0x007e:
            boolean r3 = r1 instanceof java.lang.String
            if (r3 == 0) goto L_0x008d
            r2 = 7
            r0.writeByte(r2)
            java.lang.String r1 = (java.lang.String) r1
            r0.writeUTF(r1)
            goto L_0x01b8
        L_0x008d:
            boolean r3 = r1 instanceof java.lang.Object[]
            java.lang.String r4 = "Unsupported value type "
            if (r3 == 0) goto L_0x0223
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Class r3 = r1.getClass()
            f1.d r3 = f1.l.a(r3)
            java.lang.Class<java.lang.Boolean[]> r5 = java.lang.Boolean[].class
            f1.d r5 = f1.l.a(r5)
            boolean r5 = f1.g.a(r3, r5)
            r6 = 14
            r7 = 13
            r8 = 12
            r9 = 11
            r10 = 10
            r11 = 9
            r12 = 8
            r13 = 0
            if (r5 == 0) goto L_0x00ba
            r3 = r12
            goto L_0x010d
        L_0x00ba:
            java.lang.Class<java.lang.Byte[]> r5 = java.lang.Byte[].class
            f1.d r5 = f1.l.a(r5)
            boolean r5 = f1.g.a(r3, r5)
            if (r5 == 0) goto L_0x00c8
            r3 = r11
            goto L_0x010d
        L_0x00c8:
            java.lang.Class<java.lang.Integer[]> r5 = java.lang.Integer[].class
            f1.d r5 = f1.l.a(r5)
            boolean r5 = f1.g.a(r3, r5)
            if (r5 == 0) goto L_0x00d6
            r3 = r10
            goto L_0x010d
        L_0x00d6:
            java.lang.Class<java.lang.Long[]> r5 = java.lang.Long[].class
            f1.d r5 = f1.l.a(r5)
            boolean r5 = f1.g.a(r3, r5)
            if (r5 == 0) goto L_0x00e4
            r3 = r9
            goto L_0x010d
        L_0x00e4:
            java.lang.Class<java.lang.Float[]> r5 = java.lang.Float[].class
            f1.d r5 = f1.l.a(r5)
            boolean r5 = f1.g.a(r3, r5)
            if (r5 == 0) goto L_0x00f2
            r3 = r8
            goto L_0x010d
        L_0x00f2:
            java.lang.Class<java.lang.Double[]> r5 = java.lang.Double[].class
            f1.d r5 = f1.l.a(r5)
            boolean r5 = f1.g.a(r3, r5)
            if (r5 == 0) goto L_0x0100
            r3 = r7
            goto L_0x010d
        L_0x0100:
            java.lang.Class<java.lang.String[]> r5 = java.lang.String[].class
            f1.d r5 = f1.l.a(r5)
            boolean r3 = f1.g.a(r3, r5)
            if (r3 == 0) goto L_0x01bc
            r3 = r6
        L_0x010d:
            r0.writeByte(r3)
            int r4 = r1.length
            r0.writeInt(r4)
            int r4 = r1.length
            r5 = r2
        L_0x0116:
            if (r5 >= r4) goto L_0x01b8
            r14 = r1[r5]
            if (r3 != r12) goto L_0x0131
            boolean r15 = r14 instanceof java.lang.Boolean
            if (r15 == 0) goto L_0x0123
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            goto L_0x0124
        L_0x0123:
            r14 = r13
        L_0x0124:
            if (r14 == 0) goto L_0x012b
            boolean r14 = r14.booleanValue()
            goto L_0x012c
        L_0x012b:
            r14 = r2
        L_0x012c:
            r0.writeBoolean(r14)
            goto L_0x01b4
        L_0x0131:
            if (r3 != r11) goto L_0x0148
            boolean r15 = r14 instanceof java.lang.Byte
            if (r15 == 0) goto L_0x013a
            java.lang.Byte r14 = (java.lang.Byte) r14
            goto L_0x013b
        L_0x013a:
            r14 = r13
        L_0x013b:
            if (r14 == 0) goto L_0x0142
            byte r14 = r14.byteValue()
            goto L_0x0143
        L_0x0142:
            r14 = r2
        L_0x0143:
            r0.writeByte(r14)
            goto L_0x01b4
        L_0x0148:
            if (r3 != r10) goto L_0x015f
            boolean r15 = r14 instanceof java.lang.Integer
            if (r15 == 0) goto L_0x0151
            java.lang.Integer r14 = (java.lang.Integer) r14
            goto L_0x0152
        L_0x0151:
            r14 = r13
        L_0x0152:
            if (r14 == 0) goto L_0x0159
            int r14 = r14.intValue()
            goto L_0x015a
        L_0x0159:
            r14 = r2
        L_0x015a:
            r0.writeInt(r14)
            goto L_0x01b4
        L_0x015f:
            if (r3 != r9) goto L_0x0176
            boolean r15 = r14 instanceof java.lang.Long
            if (r15 == 0) goto L_0x0168
            java.lang.Long r14 = (java.lang.Long) r14
            goto L_0x0169
        L_0x0168:
            r14 = r13
        L_0x0169:
            if (r14 == 0) goto L_0x0170
            long r14 = r14.longValue()
            goto L_0x0172
        L_0x0170:
            r14 = 0
        L_0x0172:
            r0.writeLong(r14)
            goto L_0x01b4
        L_0x0176:
            if (r3 != r8) goto L_0x018c
            boolean r15 = r14 instanceof java.lang.Float
            if (r15 == 0) goto L_0x017f
            java.lang.Float r14 = (java.lang.Float) r14
            goto L_0x0180
        L_0x017f:
            r14 = r13
        L_0x0180:
            if (r14 == 0) goto L_0x0187
            float r14 = r14.floatValue()
            goto L_0x0188
        L_0x0187:
            r14 = 0
        L_0x0188:
            r0.writeFloat(r14)
            goto L_0x01b4
        L_0x018c:
            if (r3 != r7) goto L_0x01a3
            boolean r15 = r14 instanceof java.lang.Double
            if (r15 == 0) goto L_0x0195
            java.lang.Double r14 = (java.lang.Double) r14
            goto L_0x0196
        L_0x0195:
            r14 = r13
        L_0x0196:
            if (r14 == 0) goto L_0x019d
            double r14 = r14.doubleValue()
            goto L_0x019f
        L_0x019d:
            r14 = 0
        L_0x019f:
            r0.writeDouble(r14)
            goto L_0x01b4
        L_0x01a3:
            if (r3 != r6) goto L_0x01b4
            boolean r15 = r14 instanceof java.lang.String
            if (r15 == 0) goto L_0x01ac
            java.lang.String r14 = (java.lang.String) r14
            goto L_0x01ad
        L_0x01ac:
            r14 = r13
        L_0x01ad:
            if (r14 != 0) goto L_0x01b1
            java.lang.String r14 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d"
        L_0x01b1:
            r0.writeUTF(r14)
        L_0x01b4:
            int r5 = r5 + 1
            goto L_0x0116
        L_0x01b8:
            r16.writeUTF(r17)
            return
        L_0x01bc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            java.lang.Class r1 = r1.getClass()
            f1.d r1 = f1.l.a(r1)
            java.lang.Class r1 = r1.f4907a
            java.lang.String r3 = "jClass"
            f1.g.e(r1, r3)
            boolean r3 = r1.isAnonymousClass()
            if (r3 != 0) goto L_0x0218
            boolean r3 = r1.isLocalClass()
            if (r3 != 0) goto L_0x0218
            boolean r3 = r1.isArray()
            java.util.HashMap r4 = f1.d.f4905c
            if (r3 == 0) goto L_0x0207
            java.lang.Class r1 = r1.getComponentType()
            boolean r3 = r1.isPrimitive()
            if (r3 == 0) goto L_0x0202
            java.lang.String r1 = r1.getName()
            java.lang.Object r1 = r4.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x0202
            java.lang.String r3 = "Array"
            java.lang.String r13 = r1.concat(r3)
        L_0x0202:
            if (r13 != 0) goto L_0x0218
            java.lang.String r13 = "kotlin.Array"
            goto L_0x0218
        L_0x0207:
            java.lang.String r3 = r1.getName()
            java.lang.Object r3 = r4.get(r3)
            r13 = r3
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L_0x0218
            java.lang.String r13 = r1.getCanonicalName()
        L_0x0218:
            r2.append(r13)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0223:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            java.lang.Class r1 = r18.getClass()
            f1.d r1 = f1.l.a(r1)
            java.lang.String r1 = r1.b()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.I(java.io.DataOutputStream, java.lang.String, java.lang.Object):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0054, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0055, code lost:
        C0.f.l(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0058, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final D0.k J(byte[] r7) {
        /*
            java.lang.String r0 = "bytes"
            f1.g.e(r7, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 0
            if (r0 < r1) goto L_0x0059
            int r0 = r7.length
            if (r0 != 0) goto L_0x0010
            goto L_0x0059
        L_0x0010:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r7)
            java.io.ObjectInputStream r7 = new java.io.ObjectInputStream     // Catch:{ all -> 0x004b }
            r7.<init>(r0)     // Catch:{ all -> 0x004b }
            int r1 = r7.readInt()     // Catch:{ all -> 0x002d }
            int[] r3 = new int[r1]     // Catch:{ all -> 0x002d }
            r4 = 0
            r5 = r4
        L_0x0022:
            if (r5 >= r1) goto L_0x002f
            int r6 = r7.readInt()     // Catch:{ all -> 0x002d }
            r3[r5] = r6     // Catch:{ all -> 0x002d }
            int r5 = r5 + 1
            goto L_0x0022
        L_0x002d:
            r1 = move-exception
            goto L_0x004d
        L_0x002f:
            int r1 = r7.readInt()     // Catch:{ all -> 0x002d }
            int[] r5 = new int[r1]     // Catch:{ all -> 0x002d }
        L_0x0035:
            if (r4 >= r1) goto L_0x0040
            int r6 = r7.readInt()     // Catch:{ all -> 0x002d }
            r5[r4] = r6     // Catch:{ all -> 0x002d }
            int r4 = r4 + 1
            goto L_0x0035
        L_0x0040:
            D0.k r1 = D0.l.c(r5, r3)     // Catch:{ all -> 0x002d }
            C0.f.l(r7, r2)     // Catch:{ all -> 0x004b }
            C0.f.l(r0, r2)
            return r1
        L_0x004b:
            r7 = move-exception
            goto L_0x0053
        L_0x004d:
            throw r1     // Catch:{ all -> 0x004e }
        L_0x004e:
            r2 = move-exception
            C0.f.l(r7, r1)     // Catch:{ all -> 0x004b }
            throw r2     // Catch:{ all -> 0x004b }
        L_0x0053:
            throw r7     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r1 = move-exception
            C0.f.l(r0, r7)
            throw r1
        L_0x0059:
            D0.k r7 = new D0.k
            r7.<init>(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.J(byte[]):D0.k");
    }

    public static C0549d b(int i2, int i3, int i4) {
        C0549d nVar;
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        if (i2 != -2) {
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 == Integer.MAX_VALUE) {
                        return new C0549d(Api.BaseClientBuilder.API_PRIORITY_OTHER, (l) null);
                    }
                    if (i3 == 1) {
                        return new C0549d(i2, (l) null);
                    }
                    return new n(i2, i3, (l) null);
                } else if (i3 == 1) {
                    nVar = new C0549d(0, (l) null);
                } else {
                    nVar = new n(1, i3, (l) null);
                }
            } else if (i3 == 1) {
                return new n(1, 2, (l) null);
            } else {
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
        } else if (i3 == 1) {
            C0553h.f6498m.getClass();
            nVar = new C0549d(C0552g.f6497b, (l) null);
        } else {
            nVar = new n(1, i3, (l) null);
        }
        return nVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0047, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        C0.f.l(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.LinkedHashSet c(byte[] r9) {
        /*
            java.lang.String r0 = "bytes"
            f1.g.e(r9, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            int r1 = r9.length
            if (r1 != 0) goto L_0x000e
            return r0
        L_0x000e:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r9)
            r9 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0044 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0044 }
            int r3 = r2.readInt()     // Catch:{ all -> 0x003c }
            r4 = 0
        L_0x001e:
            if (r4 >= r3) goto L_0x003e
            java.lang.String r5 = r2.readUTF()     // Catch:{ all -> 0x003c }
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ all -> 0x003c }
            boolean r6 = r2.readBoolean()     // Catch:{ all -> 0x003c }
            t0.c r7 = new t0.c     // Catch:{ all -> 0x003c }
            java.lang.String r8 = "uri"
            f1.g.d(r5, r8)     // Catch:{ all -> 0x003c }
            r7.<init>(r5, r6)     // Catch:{ all -> 0x003c }
            r0.add(r7)     // Catch:{ all -> 0x003c }
            int r4 = r4 + 1
            goto L_0x001e
        L_0x003c:
            r3 = move-exception
            goto L_0x0046
        L_0x003e:
            C0.f.l(r2, r9)     // Catch:{ IOException -> 0x0044 }
            goto L_0x004f
        L_0x0042:
            r9 = move-exception
            goto L_0x0053
        L_0x0044:
            r2 = move-exception
            goto L_0x004c
        L_0x0046:
            throw r3     // Catch:{ all -> 0x0047 }
        L_0x0047:
            r4 = move-exception
            C0.f.l(r2, r3)     // Catch:{ IOException -> 0x0044 }
            throw r4     // Catch:{ IOException -> 0x0044 }
        L_0x004c:
            r2.printStackTrace()     // Catch:{ all -> 0x0042 }
        L_0x004f:
            C0.f.l(r1, r9)
            return r0
        L_0x0053:
            throw r9     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r0 = move-exception
            C0.f.l(r1, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.c(byte[]):java.util.LinkedHashSet");
    }

    public static int d(k0 k0Var, B b3, View view, View view2, V v2, boolean z2) {
        if (v2.getChildCount() == 0 || k0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return Math.abs(v2.getPosition(view) - v2.getPosition(view2)) + 1;
        }
        return Math.min(b3.l(), b3.b(view2) - b3.e(view));
    }

    public static int e(k0 k0Var, B b3, View view, View view2, V v2, boolean z2, boolean z3) {
        if (v2.getChildCount() == 0 || k0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z3 ? Math.max(0, (k0Var.b() - Math.max(v2.getPosition(view), v2.getPosition(view2))) - 1) : Math.max(0, Math.min(v2.getPosition(view), v2.getPosition(view2)));
        if (!z2) {
            return max;
        }
        return Math.round((((float) max) * (((float) Math.abs(b3.b(view2) - b3.e(view))) / ((float) (Math.abs(v2.getPosition(view) - v2.getPosition(view2)) + 1)))) + ((float) (b3.k() - b3.e(view))));
    }

    public static int f(k0 k0Var, B b3, View view, View view2, V v2, boolean z2) {
        if (v2.getChildCount() == 0 || k0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return k0Var.b();
        }
        return (int) ((((float) (b3.b(view2) - b3.e(view))) / ((float) (Math.abs(v2.getPosition(view) - v2.getPosition(view2)) + 1))) * ((float) k0Var.b()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.emoji2.text.q g(android.content.Context r8) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L_0x000e
            androidx.emoji2.text.c r0 = new androidx.emoji2.text.c
            r1 = 9
            r0.<init>(r1)
            goto L_0x0015
        L_0x000e:
            T1.g r0 = new T1.g
            r1 = 9
            r0.<init>(r1)
        L_0x0015:
            android.content.pm.PackageManager r1 = r8.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            a.C0073a.g(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L_0x002e:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L_0x004a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L_0x002e
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L_0x002e
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L_0x002e
            goto L_0x004b
        L_0x004a:
            r4 = r5
        L_0x004b:
            if (r4 != 0) goto L_0x004f
        L_0x004d:
            r1 = r5
            goto L_0x007e
        L_0x004f:
            java.lang.String r2 = r4.authority     // Catch:{ NameNotFoundException -> 0x0077 }
            java.lang.String r4 = r4.packageName     // Catch:{ NameNotFoundException -> 0x0077 }
            android.content.pm.Signature[] r0 = r0.e(r1, r4)     // Catch:{ NameNotFoundException -> 0x0077 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ NameNotFoundException -> 0x0077 }
            r1.<init>()     // Catch:{ NameNotFoundException -> 0x0077 }
            int r6 = r0.length     // Catch:{ NameNotFoundException -> 0x0077 }
        L_0x005d:
            if (r3 >= r6) goto L_0x006b
            r7 = r0[r3]     // Catch:{ NameNotFoundException -> 0x0077 }
            byte[] r7 = r7.toByteArray()     // Catch:{ NameNotFoundException -> 0x0077 }
            r1.add(r7)     // Catch:{ NameNotFoundException -> 0x0077 }
            int r3 = r3 + 1
            goto L_0x005d
        L_0x006b:
            java.util.List r0 = java.util.Collections.singletonList(r1)     // Catch:{ NameNotFoundException -> 0x0077 }
            A0.o r1 = new A0.o     // Catch:{ NameNotFoundException -> 0x0077 }
            java.lang.String r3 = "emojicompat-emoji-font"
            r1.<init>((java.lang.String) r2, (java.lang.String) r4, (java.lang.String) r3, (java.util.List) r0)     // Catch:{ NameNotFoundException -> 0x0077 }
            goto L_0x007e
        L_0x0077:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L_0x004d
        L_0x007e:
            if (r1 != 0) goto L_0x0081
            goto L_0x008b
        L_0x0081:
            androidx.emoji2.text.q r5 = new androidx.emoji2.text.q
            androidx.emoji2.text.p r0 = new androidx.emoji2.text.p
            r0.<init>(r8, r1)
            r5.<init>(r0)
        L_0x008b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.g(android.content.Context):androidx.emoji2.text.q");
    }

    public static final T0.e h(Throwable th) {
        g.e(th, "exception");
        return new T0.e(th);
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.Object, d0.e] */
    public static C0309e j(RandomAccessFile randomAccessFile) {
        long length = randomAccessFile.length();
        long j2 = length - 22;
        long j3 = 0;
        if (j2 >= 0) {
            long j4 = length - 65558;
            if (j4 >= 0) {
                j3 = j4;
            }
            int reverseBytes = Integer.reverseBytes(101010256);
            do {
                randomAccessFile.seek(j2);
                if (randomAccessFile.readInt() == reverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    ? obj = new Object();
                    obj.f4604b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    obj.f4603a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    return obj;
                }
                j2--;
            } while (j2 >= j3);
            throw new ZipException("End Of Central Directory signature not found");
        }
        throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
    }

    public static final void k(DataInputStream dataInputStream) {
        short readShort = dataInputStream.readShort();
        if (readShort == -21521) {
            short readShort2 = dataInputStream.readShort();
            if (readShort2 != 1) {
                throw new IllegalStateException(A.a.n(readShort2, "Unsupported version number: ").toString());
            }
            return;
        }
        throw new IllegalStateException(A.a.n(readShort, "Magic number doesn't match: ").toString());
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Double[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Float[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Long[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.Integer[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Byte[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Boolean[], java.io.Serializable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.Serializable l(java.io.DataInputStream r5, byte r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L_0x0005
            goto L_0x0112
        L_0x0005:
            r1 = 1
            if (r6 != r1) goto L_0x0012
            boolean r5 = r5.readBoolean()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            goto L_0x0112
        L_0x0012:
            r1 = 2
            if (r6 != r1) goto L_0x001f
            byte r5 = r5.readByte()
            java.lang.Byte r0 = java.lang.Byte.valueOf(r5)
            goto L_0x0112
        L_0x001f:
            r1 = 3
            if (r6 != r1) goto L_0x002c
            int r5 = r5.readInt()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            goto L_0x0112
        L_0x002c:
            r1 = 4
            if (r6 != r1) goto L_0x0039
            long r5 = r5.readLong()
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            goto L_0x0112
        L_0x0039:
            r1 = 5
            if (r6 != r1) goto L_0x0046
            float r5 = r5.readFloat()
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            goto L_0x0112
        L_0x0046:
            r1 = 6
            if (r6 != r1) goto L_0x0053
            double r5 = r5.readDouble()
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
            goto L_0x0112
        L_0x0053:
            r1 = 7
            if (r6 != r1) goto L_0x005c
            java.lang.String r0 = r5.readUTF()
            goto L_0x0112
        L_0x005c:
            r1 = 8
            r2 = 0
            if (r6 != r1) goto L_0x0076
            int r6 = r5.readInt()
            java.lang.Boolean[] r0 = new java.lang.Boolean[r6]
        L_0x0067:
            if (r2 >= r6) goto L_0x0112
            boolean r1 = r5.readBoolean()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x0067
        L_0x0076:
            r1 = 9
            if (r6 != r1) goto L_0x008f
            int r6 = r5.readInt()
            java.lang.Byte[] r0 = new java.lang.Byte[r6]
        L_0x0080:
            if (r2 >= r6) goto L_0x0112
            byte r1 = r5.readByte()
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x0080
        L_0x008f:
            r1 = 10
            if (r6 != r1) goto L_0x00a8
            int r6 = r5.readInt()
            java.lang.Integer[] r0 = new java.lang.Integer[r6]
        L_0x0099:
            if (r2 >= r6) goto L_0x0112
            int r1 = r5.readInt()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x0099
        L_0x00a8:
            r1 = 11
            if (r6 != r1) goto L_0x00c1
            int r6 = r5.readInt()
            java.lang.Long[] r0 = new java.lang.Long[r6]
        L_0x00b2:
            if (r2 >= r6) goto L_0x0112
            long r3 = r5.readLong()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x00b2
        L_0x00c1:
            r1 = 12
            if (r6 != r1) goto L_0x00da
            int r6 = r5.readInt()
            java.lang.Float[] r0 = new java.lang.Float[r6]
        L_0x00cb:
            if (r2 >= r6) goto L_0x0112
            float r1 = r5.readFloat()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x00cb
        L_0x00da:
            r1 = 13
            if (r6 != r1) goto L_0x00f3
            int r6 = r5.readInt()
            java.lang.Double[] r0 = new java.lang.Double[r6]
        L_0x00e4:
            if (r2 >= r6) goto L_0x0112
            double r3 = r5.readDouble()
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x00e4
        L_0x00f3:
            r1 = 14
            if (r6 != r1) goto L_0x0113
            int r6 = r5.readInt()
            java.lang.String[] r1 = new java.lang.String[r6]
        L_0x00fd:
            if (r2 >= r6) goto L_0x0111
            java.lang.String r3 = r5.readUTF()
            java.lang.String r4 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d"
            boolean r4 = f1.g.a(r3, r4)
            if (r4 == 0) goto L_0x010c
            r3 = r0
        L_0x010c:
            r1[r2] = r3
            int r2 = r2 + 1
            goto L_0x00fd
        L_0x0111:
            r0 = r1
        L_0x0112:
            return r0
        L_0x0113:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unsupported type "
            java.lang.String r6 = A.a.n(r6, r0)
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.l(java.io.DataInputStream, byte):java.io.Serializable");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0076, code lost:
        r3 = r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int m(android.database.Cursor r13, java.lang.String r14) {
        /*
            java.lang.String r0 = "c"
            f1.g.e(r13, r0)
            int r0 = r13.getColumnIndex(r14)
            if (r0 < 0) goto L_0x000d
            goto L_0x008d
        L_0x000d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "`"
            r0.<init>(r1)
            r0.append(r14)
            r1 = 96
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r0 = r13.getColumnIndex(r0)
            if (r0 < 0) goto L_0x0028
            goto L_0x008d
        L_0x0028:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 25
            r3 = -1
            if (r0 <= r2) goto L_0x0030
            goto L_0x008c
        L_0x0030:
            int r0 = r14.length()
            if (r0 != 0) goto L_0x0037
            goto L_0x008c
        L_0x0037:
            java.lang.String[] r0 = r13.getColumnNames()
            java.lang.String r2 = "columnNames"
            f1.g.d(r0, r2)
            java.lang.String r2 = "."
            java.lang.String r4 = r2.concat(r14)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r2)
            r5.append(r14)
            r5.append(r1)
            java.lang.String r2 = r5.toString()
            int r5 = r0.length
            r6 = 0
            r7 = r6
            r8 = r7
        L_0x0059:
            if (r7 >= r5) goto L_0x008c
            r9 = r0[r7]
            int r10 = r8 + 1
            int r11 = r9.length()
            int r12 = r14.length()
            int r12 = r12 + 2
            if (r11 < r12) goto L_0x0088
            java.lang.String r11 = "suffix"
            f1.g.e(r4, r11)
            boolean r12 = r9.endsWith(r4)
            if (r12 == 0) goto L_0x0078
        L_0x0076:
            r3 = r8
            goto L_0x008c
        L_0x0078:
            char r12 = r9.charAt(r6)
            if (r12 != r1) goto L_0x0088
            f1.g.e(r2, r11)
            boolean r9 = r9.endsWith(r2)
            if (r9 == 0) goto L_0x0088
            goto L_0x0076
        L_0x0088:
            int r7 = r7 + 1
            r8 = r10
            goto L_0x0059
        L_0x008c:
            r0 = r3
        L_0x008d:
            if (r0 < 0) goto L_0x0090
            return r0
        L_0x0090:
            java.lang.String[] r13 = r13.getColumnNames()     // Catch:{ Exception -> 0x009e }
            java.lang.String r0 = "c.columnNames"
            f1.g.d(r13, r0)     // Catch:{ Exception -> 0x009e }
            java.lang.String r13 = U0.e.M(r13)     // Catch:{ Exception -> 0x009e }
            goto L_0x00a8
        L_0x009e:
            r13 = move-exception
            java.lang.String r0 = "RoomCursorUtil"
            java.lang.String r1 = "Cannot collect column names for debug purposes"
            android.util.Log.d(r0, r1, r13)
            java.lang.String r13 = "unknown"
        L_0x00a8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "column '"
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r14 = "' does not exist. Available columns: "
            r1.append(r14)
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.m(android.database.Cursor, java.lang.String):int");
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x002a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void n() {
        /*
            C0.s r0 = f6035a
            if (r0 != 0) goto L_0x0044
            java.lang.Class<K1.d> r0 = K1.C0512d.class
            monitor-enter(r0)
            C0.s r1 = f6035a     // Catch:{ all -> 0x0023 }
            if (r1 != 0) goto L_0x0040
            java.lang.Class<K1.d> r1 = K1.C0512d.class
            java.lang.String r2 = "/mozilla/public-suffix-list.txt"
            java.net.URL r1 = r1.getResource(r2)     // Catch:{ all -> 0x0023 }
            if (r1 == 0) goto L_0x002f
            java.io.InputStream r1 = r1.openStream()     // Catch:{ IOException -> 0x002a }
            C0.s r2 = z(r1)     // Catch:{ all -> 0x0025 }
            r1.close()     // Catch:{ IOException -> 0x002a }
            f6035a = r2     // Catch:{ IOException -> 0x002a }
            goto L_0x0040
        L_0x0023:
            r1 = move-exception
            goto L_0x0042
        L_0x0025:
            r2 = move-exception
            r1.close()     // Catch:{ IOException -> 0x002a }
            throw r2     // Catch:{ IOException -> 0x002a }
        L_0x002a:
            u1.e.c()     // Catch:{ all -> 0x0023 }
            r1 = 0
            throw r1     // Catch:{ all -> 0x0023 }
        L_0x002f:
            C0.s r1 = new C0.s     // Catch:{ all -> 0x0023 }
            java.lang.String r2 = "com"
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch:{ all -> 0x0023 }
            java.util.List r2 = java.util.Arrays.asList(r2)     // Catch:{ all -> 0x0023 }
            r1.<init>((java.util.List) r2)     // Catch:{ all -> 0x0023 }
            f6035a = r1     // Catch:{ all -> 0x0023 }
        L_0x0040:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            goto L_0x0044
        L_0x0042:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            throw r1
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.n():void");
    }

    public static float o(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e.b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, r.i] */
    /* JADX WARNING: type inference failed for: r1v0, types: [r.n, java.lang.Object] */
    public static r.l q(j jVar) {
        ? obj = new Object();
        obj.f5337c = new Object();
        r.l lVar = new r.l(obj);
        obj.f5336b = lVar;
        obj.f5335a = jVar.getClass();
        try {
            Object b3 = jVar.b(obj);
            if (b3 != null) {
                obj.f5335a = b3;
            }
        } catch (Exception e2) {
            lVar.f5341d.h(e2);
        }
        return lVar;
    }

    public static C0576a r(c cVar, C0576a aVar) {
        C0576a aVar2 = aVar;
        boolean z2 = aVar2.f6740c;
        S1.a aVar3 = (S1.a) cVar;
        int s2 = aVar3.s(aVar2.f6753w, "http.socket.timeout");
        boolean r2 = aVar3.r("http.connection.stalecheck", aVar2.g);
        int s3 = aVar3.s(aVar2.f6752v, "http.connection.timeout");
        boolean r3 = aVar3.r("http.protocol.expect-continue", aVar2.f6740c);
        boolean r4 = aVar3.r("http.protocol.handle-authentication", aVar2.f6748r);
        boolean r5 = aVar3.r("http.protocol.allow-circular-redirects", aVar2.f6746p);
        long j2 = (long) aVar2.f6751u;
        Object h2 = aVar3.h("http.conn-manager.timeout");
        if (h2 != null) {
            j2 = ((Long) h2).longValue();
        }
        int i2 = (int) j2;
        int s4 = aVar3.s(aVar2.f6747q, "http.protocol.max-redirects");
        boolean r6 = aVar3.r("http.protocol.handle-redirects", aVar2.f6744j);
        boolean z3 = !aVar3.r("http.protocol.reject-relative-redirect", !aVar2.f6745o);
        v1.g gVar = (v1.g) aVar3.h("http.route.default-proxy");
        if (gVar == null) {
            gVar = aVar2.f6741d;
        }
        v1.g gVar2 = gVar;
        InetAddress inetAddress = (InetAddress) aVar3.h("http.route.local-address");
        if (inetAddress == null) {
            inetAddress = aVar2.f6742f;
        }
        InetAddress inetAddress2 = inetAddress;
        Collection collection = (Collection) aVar3.h("http.auth.target-scheme-pref");
        if (collection == null) {
            collection = aVar2.f6749s;
        }
        Collection collection2 = collection;
        Collection collection3 = (Collection) aVar3.h("http.auth.proxy-scheme-pref");
        if (collection3 == null) {
            collection3 = aVar2.f6750t;
        }
        Collection collection4 = collection3;
        String str = (String) aVar3.h("http.protocol.cookie-policy");
        if (str == null) {
            str = aVar2.f6743i;
        }
        return new C0576a(r3, gVar2, inetAddress2, r2, str, r6, z3, r5, s4, r4, collection2, collection4, i2, s3, s2, aVar2.f6754x, aVar2.f6755y);
    }

    public static int s(int i2, int i3) {
        return (i2 * 37) + i3;
    }

    public static int t(int i2, Object obj) {
        int i3;
        if (obj != null) {
            i3 = obj.hashCode();
        } else {
            i3 = 0;
        }
        return s(i2, i3);
    }

    public static final int u(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(A.a.p("Could not convert ", i2, " to BackoffPolicy"));
    }

    public static final int v(int i2) {
        if (i2 == 0) {
            return 1;
        }
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                return 3;
            }
            i3 = 4;
            if (i2 != 3) {
                if (i2 == 4) {
                    return 5;
                }
                if (Build.VERSION.SDK_INT >= 30 && i2 == 5) {
                    return 6;
                }
                throw new IllegalArgumentException(A.a.p("Could not convert ", i2, " to NetworkType"));
            }
        }
        return i3;
    }

    public static final int w(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(A.a.p("Could not convert ", i2, " to OutOfQuotaPolicy"));
    }

    public static final int x(int i2) {
        if (i2 == 0) {
            return 1;
        }
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                return 3;
            }
            i3 = 4;
            if (i2 != 3) {
                if (i2 == 4) {
                    return 5;
                }
                if (i2 == 5) {
                    return 6;
                }
                throw new IllegalArgumentException(A.a.p("Could not convert ", i2, " to State"));
            }
        }
        return i3;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, C0.s] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0013 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static C0.s z(java.io.InputStream r8) {
        /*
            java.io.InputStreamReader r0 = new java.io.InputStreamReader
            java.nio.charset.Charset r1 = v1.b.f6729a
            r0.<init>(r8, r1)
            java.util.ArrayList r8 = new java.util.ArrayList
            r1 = 2
            r8.<init>(r1)
            java.io.BufferedReader r1 = new java.io.BufferedReader
            r1.<init>(r0)
            r0 = 0
        L_0x0013:
            r2 = r0
            r3 = r2
            r4 = r3
        L_0x0016:
            java.lang.String r5 = r1.readLine()
            if (r5 == 0) goto L_0x0092
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L_0x0023
            goto L_0x0016
        L_0x0023:
            java.lang.String r6 = "//"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L_0x005e
            if (r2 != 0) goto L_0x0043
            java.lang.String r6 = "===BEGIN ICANN DOMAINS==="
            boolean r6 = r5.contains(r6)
            if (r6 == 0) goto L_0x0038
            K1.a r2 = K1.C0509a.f6027d
            goto L_0x0016
        L_0x0038:
            java.lang.String r6 = "===BEGIN PRIVATE DOMAINS==="
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L_0x0016
            K1.a r2 = K1.C0509a.f6028f
            goto L_0x0016
        L_0x0043:
            java.lang.String r6 = "===END ICANN DOMAINS==="
            boolean r6 = r5.contains(r6)
            if (r6 != 0) goto L_0x0053
            java.lang.String r6 = "===END PRIVATE DOMAINS==="
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L_0x0016
        L_0x0053:
            if (r3 == 0) goto L_0x0013
            K1.c r5 = new K1.c
            r5.<init>(r2, r3, r4)
            r8.add(r5)
            goto L_0x0013
        L_0x005e:
            if (r2 != 0) goto L_0x0061
            goto L_0x0016
        L_0x0061:
            java.lang.String r6 = "."
            boolean r6 = r5.startsWith(r6)
            r7 = 1
            if (r6 == 0) goto L_0x006e
            java.lang.String r5 = r5.substring(r7)
        L_0x006e:
            java.lang.String r6 = "!"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L_0x007a
            java.lang.String r5 = r5.substring(r7)
        L_0x007a:
            if (r6 == 0) goto L_0x0087
            if (r4 != 0) goto L_0x0083
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x0083:
            r4.add(r5)
            goto L_0x0016
        L_0x0087:
            if (r3 != 0) goto L_0x008e
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x008e:
            r3.add(r5)
            goto L_0x0016
        L_0x0092:
            C0.s r0 = new C0.s
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            r0.f189a = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            r0.f190b = r1
            java.util.Iterator r8 = r8.iterator()
        L_0x00a9:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x00ed
            java.lang.Object r1 = r8.next()
            K1.c r1 = (K1.C0511c) r1
            K1.a r2 = r1.f6032a
            java.util.List r3 = r1.f6033b
            java.util.Iterator r3 = r3.iterator()
        L_0x00bd:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00d1
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.f189a
            java.util.concurrent.ConcurrentHashMap r5 = (java.util.concurrent.ConcurrentHashMap) r5
            r5.put(r4, r2)
            goto L_0x00bd
        L_0x00d1:
            java.util.List r1 = r1.f6034c
            if (r1 == 0) goto L_0x00a9
            java.util.Iterator r1 = r1.iterator()
        L_0x00d9:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x00a9
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.f190b
            java.util.concurrent.ConcurrentHashMap r4 = (java.util.concurrent.ConcurrentHashMap) r4
            r4.put(r3, r2)
            goto L_0x00d9
        L_0x00ed:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0512d.z(java.io.InputStream):C0.s");
    }

    public abstract void D(boolean z2);

    public abstract void E(boolean z2);

    public abstract TransformationMethod K(TransformationMethod transformationMethod);

    public abstract InputFilter[] p(InputFilter[] inputFilterArr);

    public abstract boolean y();

    public void a() {
    }

    public void onAnimationCancel() {
    }
}
