package androidx.appcompat.widget;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import f.C0321j;
import f.C0322k;

public final class T implements Z, DialogInterface.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public C0322k f2354c;

    /* renamed from: d  reason: collision with root package name */
    public ListAdapter f2355d;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f2356f;
    public final /* synthetic */ C0086a0 g;

    public T(C0086a0 a0Var) {
        this.g = a0Var;
    }

    public final boolean a() {
        C0322k kVar = this.f2354c;
        if (kVar != null) {
            return kVar.isShowing();
        }
        return false;
    }

    public final int b() {
        return 0;
    }

    public final void dismiss() {
        C0322k kVar = this.f2354c;
        if (kVar != null) {
            kVar.dismiss();
            this.f2354c = null;
        }
    }

    public final Drawable e() {
        return null;
    }

    public final void g(CharSequence charSequence) {
        this.f2356f = charSequence;
    }

    public final void h(int i2) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    public final void i(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    public final void j(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    public final void k(int i2, int i3) {
        if (this.f2355d != null) {
            C0086a0 a0Var = this.g;
            C0321j jVar = new C0321j(a0Var.getPopupContext());
            CharSequence charSequence = this.f2356f;
            if (charSequence != null) {
                jVar.setTitle(charSequence);
            }
            jVar.setSingleChoiceItems(this.f2355d, a0Var.getSelectedItemPosition(), (DialogInterface.OnClickListener) this);
            C0322k create = jVar.create();
            this.f2354c = create;
            AlertController$RecycleListView alertController$RecycleListView = create.f4874c.g;
            alertController$RecycleListView.setTextDirection(i2);
            alertController$RecycleListView.setTextAlignment(i3);
            this.f2354c.show();
        }
    }

    public final int l() {
        return 0;
    }

    public final CharSequence m() {
        return this.f2356f;
    }

    public final void n(ListAdapter listAdapter) {
        this.f2355d = listAdapter;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        C0086a0 a0Var = this.g;
        a0Var.setSelection(i2);
        if (a0Var.getOnItemClickListener() != null) {
            a0Var.performItemClick((View) null, i2, this.f2355d.getItemId(i2));
        }
        dismiss();
    }

    public final void setBackgroundDrawable(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }
}
