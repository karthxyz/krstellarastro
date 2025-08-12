package f;

import H0.L;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.guruvashishta.brahmaved.R;
import e.C0310a;
import java.lang.ref.WeakReference;

/* renamed from: f.i  reason: case insensitive filesystem */
public final class C0320i {

    /* renamed from: A  reason: collision with root package name */
    public NestedScrollView f4833A;

    /* renamed from: B  reason: collision with root package name */
    public int f4834B = 0;

    /* renamed from: C  reason: collision with root package name */
    public Drawable f4835C;

    /* renamed from: D  reason: collision with root package name */
    public ImageView f4836D;

    /* renamed from: E  reason: collision with root package name */
    public TextView f4837E;
    public TextView F;

    /* renamed from: G  reason: collision with root package name */
    public View f4838G;

    /* renamed from: H  reason: collision with root package name */
    public ListAdapter f4839H;

    /* renamed from: I  reason: collision with root package name */
    public int f4840I = -1;

    /* renamed from: J  reason: collision with root package name */
    public final int f4841J;

    /* renamed from: K  reason: collision with root package name */
    public final int f4842K;

    /* renamed from: L  reason: collision with root package name */
    public final int f4843L;

    /* renamed from: M  reason: collision with root package name */
    public final int f4844M;

    /* renamed from: N  reason: collision with root package name */
    public final int f4845N;

    /* renamed from: O  reason: collision with root package name */
    public final boolean f4846O;

    /* renamed from: P  reason: collision with root package name */
    public final C0318g f4847P;

    /* renamed from: Q  reason: collision with root package name */
    public final L f4848Q = new L(this, 4);

    /* renamed from: a  reason: collision with root package name */
    public final Context f4849a;

    /* renamed from: b  reason: collision with root package name */
    public final F f4850b;

    /* renamed from: c  reason: collision with root package name */
    public final Window f4851c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4852d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f4853e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f4854f;
    public AlertController$RecycleListView g;

    /* renamed from: h  reason: collision with root package name */
    public View f4855h;

    /* renamed from: i  reason: collision with root package name */
    public int f4856i;

    /* renamed from: j  reason: collision with root package name */
    public int f4857j;

    /* renamed from: k  reason: collision with root package name */
    public int f4858k;

    /* renamed from: l  reason: collision with root package name */
    public int f4859l;

    /* renamed from: m  reason: collision with root package name */
    public int f4860m;
    public boolean n = false;

    /* renamed from: o  reason: collision with root package name */
    public Button f4861o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f4862p;

    /* renamed from: q  reason: collision with root package name */
    public Message f4863q;

    /* renamed from: r  reason: collision with root package name */
    public Drawable f4864r;

    /* renamed from: s  reason: collision with root package name */
    public Button f4865s;

    /* renamed from: t  reason: collision with root package name */
    public CharSequence f4866t;

    /* renamed from: u  reason: collision with root package name */
    public Message f4867u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f4868v;

    /* renamed from: w  reason: collision with root package name */
    public Button f4869w;

    /* renamed from: x  reason: collision with root package name */
    public CharSequence f4870x;

    /* renamed from: y  reason: collision with root package name */
    public Message f4871y;

    /* renamed from: z  reason: collision with root package name */
    public Drawable f4872z;

    /* JADX WARNING: type inference failed for: r6v1, types: [android.os.Handler, f.g] */
    public C0320i(Context context, F f2, Window window) {
        this.f4849a = context;
        this.f4850b = f2;
        this.f4851c = window;
        ? handler = new Handler();
        handler.f4832a = new WeakReference(f2);
        this.f4847P = handler;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, C0310a.f4611e, R.attr.alertDialogStyle, 0);
        this.f4841J = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f4842K = obtainStyledAttributes.getResourceId(4, 0);
        this.f4843L = obtainStyledAttributes.getResourceId(5, 0);
        this.f4844M = obtainStyledAttributes.getResourceId(7, 0);
        this.f4845N = obtainStyledAttributes.getResourceId(3, 0);
        this.f4846O = obtainStyledAttributes.getBoolean(6, true);
        this.f4852d = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        f2.supportRequestWindowFeature(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i2, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Drawable drawable) {
        Message message;
        if (onClickListener != null) {
            message = this.f4847P.obtainMessage(i2, onClickListener);
        } else {
            message = null;
        }
        if (i2 == -3) {
            this.f4870x = charSequence;
            this.f4871y = message;
            this.f4872z = drawable;
        } else if (i2 == -2) {
            this.f4866t = charSequence;
            this.f4867u = message;
            this.f4868v = drawable;
        } else if (i2 == -1) {
            this.f4862p = charSequence;
            this.f4863q = message;
            this.f4864r = drawable;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }
}
