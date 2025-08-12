package H0;

import P.k;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import androidx.activity.result.a;
import androidx.activity.result.i;
import androidx.appcompat.widget.C0114m;
import androidx.appcompat.widget.Y;
import androidx.fragment.app.C0183b;
import androidx.fragment.app.C0184c;
import androidx.fragment.app.U;
import androidx.fragment.app.Z;
import androidx.fragment.app.c0;
import androidx.recyclerview.widget.C0259y;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w0;
import androidx.versionedparcelable.ParcelImpl;
import b.C0288d;

/* renamed from: H0.v1  reason: case insensitive filesystem */
public final class C0064v1 implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1150a;

    public /* synthetic */ C0064v1(int i2) {
        this.f1150a = i2;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.view.View$BaseSavedState, java.lang.Object, P.k] */
    /* JADX WARNING: type inference failed for: r0v11, types: [androidx.appcompat.widget.m, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v12, types: [android.view.View$BaseSavedState, java.lang.Object, androidx.appcompat.widget.Y] */
    /* JADX WARNING: type inference failed for: r0v15, types: [androidx.fragment.app.U, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v14, types: [java.lang.Object, androidx.fragment.app.Z] */
    /* JADX WARNING: type inference failed for: r0v30, types: [androidx.recyclerview.widget.y, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v31, types: [androidx.recyclerview.widget.v0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v32, types: [androidx.recyclerview.widget.w0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v25, types: [b.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v36, types: [b.a, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0201  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r14) {
        /*
            r13 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            int r3 = r13.f1150a
            switch(r3) {
                case 0: goto L_0x0221;
                case 1: goto L_0x0215;
                case 2: goto L_0x020f;
                case 3: goto L_0x01ac;
                case 4: goto L_0x01a6;
                case 5: goto L_0x0198;
                case 6: goto L_0x0192;
                case 7: goto L_0x0164;
                case 8: goto L_0x0158;
                case 9: goto L_0x0148;
                case 10: goto L_0x0142;
                case 11: goto L_0x013c;
                case 12: goto L_0x012a;
                case 13: goto L_0x00dc;
                case 14: goto L_0x00d6;
                case 15: goto L_0x00ba;
                case 16: goto L_0x0091;
                case 17: goto L_0x0035;
                case 18: goto L_0x000e;
                default: goto L_0x0008;
            }
        L_0x0008:
            androidx.versionedparcelable.ParcelImpl r0 = new androidx.versionedparcelable.ParcelImpl
            r0.<init>(r14)
            return r0
        L_0x000e:
            b.d r1 = new b.d
            r1.<init>()
            android.os.IBinder r14 = r14.readStrongBinder()
            int r2 = b.C0287c.f4085e
            if (r14 != 0) goto L_0x001c
            goto L_0x0032
        L_0x001c:
            java.lang.String r0 = b.C0286b.f4084a
            android.os.IInterface r0 = r14.queryLocalInterface(r0)
            if (r0 == 0) goto L_0x002b
            boolean r2 = r0 instanceof b.C0286b
            if (r2 == 0) goto L_0x002b
            b.b r0 = (b.C0286b) r0
            goto L_0x0032
        L_0x002b:
            b.a r0 = new b.a
            r0.<init>()
            r0.f4083d = r14
        L_0x0032:
            r1.f4087c = r0
            return r1
        L_0x0035:
            androidx.recyclerview.widget.w0 r0 = new androidx.recyclerview.widget.w0
            r0.<init>()
            int r3 = r14.readInt()
            r0.f3743c = r3
            int r3 = r14.readInt()
            r0.f3744d = r3
            int r3 = r14.readInt()
            r0.f3745f = r3
            if (r3 <= 0) goto L_0x0055
            int[] r3 = new int[r3]
            r0.g = r3
            r14.readIntArray(r3)
        L_0x0055:
            int r3 = r14.readInt()
            r0.f3746i = r3
            if (r3 <= 0) goto L_0x0064
            int[] r3 = new int[r3]
            r0.f3747j = r3
            r14.readIntArray(r3)
        L_0x0064:
            int r3 = r14.readInt()
            if (r3 != r1) goto L_0x006c
            r3 = r1
            goto L_0x006d
        L_0x006c:
            r3 = r2
        L_0x006d:
            r0.f3749p = r3
            int r3 = r14.readInt()
            if (r3 != r1) goto L_0x0077
            r3 = r1
            goto L_0x0078
        L_0x0077:
            r3 = r2
        L_0x0078:
            r0.f3750q = r3
            int r3 = r14.readInt()
            if (r3 != r1) goto L_0x0081
            goto L_0x0082
        L_0x0081:
            r1 = r2
        L_0x0082:
            r0.f3751r = r1
            java.lang.Class<androidx.recyclerview.widget.v0> r1 = androidx.recyclerview.widget.v0.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.util.ArrayList r14 = r14.readArrayList(r1)
            r0.f3748o = r14
            return r0
        L_0x0091:
            androidx.recyclerview.widget.v0 r0 = new androidx.recyclerview.widget.v0
            r0.<init>()
            int r3 = r14.readInt()
            r0.f3736c = r3
            int r3 = r14.readInt()
            r0.f3737d = r3
            int r3 = r14.readInt()
            if (r3 != r1) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r1 = r2
        L_0x00aa:
            r0.g = r1
            int r1 = r14.readInt()
            if (r1 <= 0) goto L_0x00b9
            int[] r1 = new int[r1]
            r0.f3738f = r1
            r14.readIntArray(r1)
        L_0x00b9:
            return r0
        L_0x00ba:
            androidx.recyclerview.widget.y r0 = new androidx.recyclerview.widget.y
            r0.<init>()
            int r3 = r14.readInt()
            r0.f3769c = r3
            int r3 = r14.readInt()
            r0.f3770d = r3
            int r14 = r14.readInt()
            if (r14 != r1) goto L_0x00d2
            goto L_0x00d3
        L_0x00d2:
            r1 = r2
        L_0x00d3:
            r0.f3771f = r1
            return r0
        L_0x00d6:
            androidx.fragment.app.c0 r0 = new androidx.fragment.app.c0
            r0.<init>((android.os.Parcel) r14)
            return r0
        L_0x00dc:
            androidx.fragment.app.Z r1 = new androidx.fragment.app.Z
            r1.<init>()
            r1.f3224i = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3225j = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3226o = r0
            java.util.ArrayList r0 = r14.createStringArrayList()
            r1.f3221c = r0
            java.util.ArrayList r0 = r14.createStringArrayList()
            r1.f3222d = r0
            android.os.Parcelable$Creator<androidx.fragment.app.b> r0 = androidx.fragment.app.C0183b.CREATOR
            java.lang.Object[] r0 = r14.createTypedArray(r0)
            androidx.fragment.app.b[] r0 = (androidx.fragment.app.C0183b[]) r0
            r1.f3223f = r0
            int r0 = r14.readInt()
            r1.g = r0
            java.lang.String r0 = r14.readString()
            r1.f3224i = r0
            java.util.ArrayList r0 = r14.createStringArrayList()
            r1.f3225j = r0
            android.os.Parcelable$Creator<androidx.fragment.app.c> r0 = androidx.fragment.app.C0184c.CREATOR
            java.util.ArrayList r0 = r14.createTypedArrayList(r0)
            r1.f3226o = r0
            android.os.Parcelable$Creator<androidx.fragment.app.U> r0 = androidx.fragment.app.U.CREATOR
            java.util.ArrayList r14 = r14.createTypedArrayList(r0)
            r1.f3227p = r14
            return r1
        L_0x012a:
            androidx.fragment.app.U r0 = new androidx.fragment.app.U
            r0.<init>()
            java.lang.String r1 = r14.readString()
            r0.f3179c = r1
            int r14 = r14.readInt()
            r0.f3180d = r14
            return r0
        L_0x013c:
            androidx.fragment.app.c r0 = new androidx.fragment.app.c
            r0.<init>(r14)
            return r0
        L_0x0142:
            androidx.fragment.app.b r0 = new androidx.fragment.app.b
            r0.<init>((android.os.Parcel) r14)
            return r0
        L_0x0148:
            androidx.appcompat.widget.Y r0 = new androidx.appcompat.widget.Y
            r0.<init>(r14)
            byte r14 = r14.readByte()
            if (r14 == 0) goto L_0x0154
            goto L_0x0155
        L_0x0154:
            r1 = r2
        L_0x0155:
            r0.f2376c = r1
            return r0
        L_0x0158:
            androidx.appcompat.widget.m r0 = new androidx.appcompat.widget.m
            r0.<init>()
            int r14 = r14.readInt()
            r0.f2449c = r14
            return r0
        L_0x0164:
            java.lang.String r0 = "inParcel"
            f1.g.e(r14, r0)
            androidx.activity.result.i r0 = new androidx.activity.result.i
            java.lang.Class<android.content.IntentSender> r1 = android.content.IntentSender.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r14.readParcelable(r1)
            f1.g.b(r1)
            android.content.IntentSender r1 = (android.content.IntentSender) r1
            java.lang.Class<android.content.Intent> r2 = android.content.Intent.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r2 = r14.readParcelable(r2)
            android.content.Intent r2 = (android.content.Intent) r2
            int r3 = r14.readInt()
            int r14 = r14.readInt()
            r0.<init>(r1, r2, r3, r14)
            return r0
        L_0x0192:
            androidx.activity.result.a r0 = new androidx.activity.result.a
            r0.<init>(r14)
            return r0
        L_0x0198:
            android.support.v4.media.RatingCompat r0 = new android.support.v4.media.RatingCompat
            int r1 = r14.readInt()
            float r14 = r14.readFloat()
            r0.<init>(r1, r14)
            return r0
        L_0x01a6:
            android.support.v4.media.MediaMetadataCompat r0 = new android.support.v4.media.MediaMetadataCompat
            r0.<init>(r14)
            return r0
        L_0x01ac:
            android.os.Parcelable$Creator r1 = android.media.MediaDescription.CREATOR
            java.lang.Object r14 = r1.createFromParcel(r14)
            if (r14 == 0) goto L_0x020e
            android.media.MediaDescription r14 = (android.media.MediaDescription) r14
            java.lang.String r2 = android.support.v4.media.a.g(r14)
            java.lang.CharSequence r3 = android.support.v4.media.a.i(r14)
            java.lang.CharSequence r4 = android.support.v4.media.a.h(r14)
            java.lang.CharSequence r5 = android.support.v4.media.a.c(r14)
            android.graphics.Bitmap r6 = android.support.v4.media.a.e(r14)
            android.net.Uri r7 = android.support.v4.media.a.f(r14)
            android.os.Bundle r1 = android.support.v4.media.a.d(r14)
            if (r1 == 0) goto L_0x01d8
            android.os.Bundle r1 = android.support.v4.media.session.b.F(r1)
        L_0x01d8:
            java.lang.String r8 = "android.support.v4.media.description.MEDIA_URI"
            if (r1 == 0) goto L_0x01e3
            android.os.Parcelable r9 = r1.getParcelable(r8)
            android.net.Uri r9 = (android.net.Uri) r9
            goto L_0x01e4
        L_0x01e3:
            r9 = r0
        L_0x01e4:
            if (r9 == 0) goto L_0x01fd
            java.lang.String r10 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r11 = r1.containsKey(r10)
            if (r11 == 0) goto L_0x01f7
            int r11 = r1.size()
            r12 = 2
            if (r11 != r12) goto L_0x01f7
            r8 = r0
            goto L_0x01fe
        L_0x01f7:
            r1.remove(r8)
            r1.remove(r10)
        L_0x01fd:
            r8 = r1
        L_0x01fe:
            if (r9 == 0) goto L_0x0201
            goto L_0x0206
        L_0x0201:
            android.net.Uri r0 = android.support.v4.media.b.a(r14)
            r9 = r0
        L_0x0206:
            android.support.v4.media.MediaDescriptionCompat r0 = new android.support.v4.media.MediaDescriptionCompat
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.f1891q = r14
        L_0x020e:
            return r0
        L_0x020f:
            android.support.v4.media.MediaBrowserCompat$MediaItem r0 = new android.support.v4.media.MediaBrowserCompat$MediaItem
            r0.<init>(r14)
            return r0
        L_0x0215:
            P.k r0 = new P.k
            r0.<init>(r14)
            int r14 = r14.readInt()
            r0.f1759c = r14
            return r0
        L_0x0221:
            H0.w1 r0 = new H0.w1
            r0.<init>(r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0064v1.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final Object[] newArray(int i2) {
        switch (this.f1150a) {
            case 0:
                return new w1[i2];
            case 1:
                return new k[i2];
            case 2:
                return new MediaBrowserCompat$MediaItem[i2];
            case 3:
                return new MediaDescriptionCompat[i2];
            case 4:
                return new MediaMetadataCompat[i2];
            case 5:
                return new RatingCompat[i2];
            case 6:
                return new a[i2];
            case 7:
                return new i[i2];
            case 8:
                return new C0114m[i2];
            case 9:
                return new Y[i2];
            case 10:
                return new C0183b[i2];
            case 11:
                return new C0184c[i2];
            case 12:
                return new U[i2];
            case 13:
                return new Z[i2];
            case 14:
                return new c0[i2];
            case 15:
                return new C0259y[i2];
            case 16:
                return new v0[i2];
            case 17:
                return new w0[i2];
            case 18:
                return new C0288d[i2];
            default:
                return new ParcelImpl[i2];
        }
    }
}
