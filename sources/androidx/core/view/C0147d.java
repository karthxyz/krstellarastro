package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import com.google.common.math.a;
import java.util.Locale;

/* renamed from: androidx.core.view.d  reason: case insensitive filesystem */
public final class C0147d implements C0145c, C0149e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2922c = 0;

    /* renamed from: d  reason: collision with root package name */
    public ClipData f2923d;

    /* renamed from: f  reason: collision with root package name */
    public int f2924f;
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public Uri f2925i;

    /* renamed from: j  reason: collision with root package name */
    public Bundle f2926j;

    public /* synthetic */ C0147d() {
    }

    public ClipData b() {
        return this.f2923d;
    }

    public C0151f build() {
        return new C0151f(new C0147d(this));
    }

    public int h() {
        return this.g;
    }

    public ContentInfo j() {
        return null;
    }

    public void l(Uri uri) {
        this.f2925i = uri;
    }

    public int m() {
        return this.f2924f;
    }

    public void q(int i2) {
        this.g = i2;
    }

    public void setExtras(Bundle bundle) {
        this.f2926j = bundle;
    }

    public String toString() {
        String str;
        String str2;
        String str3;
        switch (this.f2922c) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.f2923d.getDescription());
                sb.append(", source=");
                int i2 = this.f2924f;
                if (i2 == 0) {
                    str = "SOURCE_APP";
                } else if (i2 == 1) {
                    str = "SOURCE_CLIPBOARD";
                } else if (i2 == 2) {
                    str = "SOURCE_INPUT_METHOD";
                } else if (i2 == 3) {
                    str = "SOURCE_DRAG_AND_DROP";
                } else if (i2 == 4) {
                    str = "SOURCE_AUTOFILL";
                } else if (i2 != 5) {
                    str = String.valueOf(i2);
                } else {
                    str = "SOURCE_PROCESS_TEXT";
                }
                sb.append(str);
                sb.append(", flags=");
                int i3 = this.g;
                if ((i3 & 1) != 0) {
                    str2 = "FLAG_CONVERT_TO_PLAIN_TEXT";
                } else {
                    str2 = String.valueOf(i3);
                }
                sb.append(str2);
                String str4 = "";
                Uri uri = this.f2925i;
                if (uri == null) {
                    str3 = str4;
                } else {
                    str3 = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str3);
                if (this.f2926j != null) {
                    str4 = ", hasExtras";
                }
                return a.j(sb, str4, "}");
            default:
                return super.toString();
        }
    }

    public C0147d(C0147d dVar) {
        ClipData clipData = dVar.f2923d;
        clipData.getClass();
        this.f2923d = clipData;
        int i2 = dVar.f2924f;
        if (i2 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        } else if (i2 <= 5) {
            this.f2924f = i2;
            int i3 = dVar.g;
            if ((i3 & 1) == i3) {
                this.g = i3;
                this.f2925i = dVar.f2925i;
                this.f2926j = dVar.f2926j;
                return;
            }
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i3) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        } else {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
    }
}
