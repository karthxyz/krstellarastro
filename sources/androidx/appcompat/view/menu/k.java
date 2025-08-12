package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import com.google.android.gms.drive.MetadataChangeSet;
import f.C0321j;
import f.C0322k;

public final class k implements A, AdapterView.OnItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public Context f2110c;

    /* renamed from: d  reason: collision with root package name */
    public LayoutInflater f2111d;

    /* renamed from: f  reason: collision with root package name */
    public o f2112f;
    public ExpandedMenuView g;

    /* renamed from: i  reason: collision with root package name */
    public z f2113i;

    /* renamed from: j  reason: collision with root package name */
    public j f2114j;

    public k(Context context) {
        this.f2110c = context;
        this.f2111d = LayoutInflater.from(context);
    }

    public final boolean collapseItemActionView(o oVar, q qVar) {
        return false;
    }

    public final boolean expandItemActionView(o oVar, q qVar) {
        return false;
    }

    public final boolean flagActionItems() {
        return false;
    }

    public final int getId() {
        return 0;
    }

    public final void initForMenu(Context context, o oVar) {
        if (this.f2110c != null) {
            this.f2110c = context;
            if (this.f2111d == null) {
                this.f2111d = LayoutInflater.from(context);
            }
        }
        this.f2112f = oVar;
        j jVar = this.f2114j;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    public final void onCloseMenu(o oVar, boolean z2) {
        z zVar = this.f2113i;
        if (zVar != null) {
            zVar.onCloseMenu(oVar, z2);
        }
    }

    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        this.f2112f.performItemAction(this.f2114j.getItem(i2), this, 0);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        SparseArray sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.g.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public final Parcelable onSaveInstanceState() {
        if (this.g == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray sparseArray = new SparseArray();
        ExpandedMenuView expandedMenuView = this.g;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnKeyListener, androidx.appcompat.view.menu.z, androidx.appcompat.view.menu.p, java.lang.Object, android.content.DialogInterface$OnDismissListener] */
    public final boolean onSubMenuSelected(G g2) {
        if (!g2.hasVisibleItems()) {
            return false;
        }
        ? obj = new Object();
        obj.f2121c = g2;
        C0321j jVar = new C0321j(g2.getContext());
        k kVar = new k(jVar.getContext());
        obj.f2123f = kVar;
        kVar.f2113i = obj;
        g2.addMenuPresenter(kVar);
        k kVar2 = obj.f2123f;
        if (kVar2.f2114j == null) {
            kVar2.f2114j = new j(kVar2);
        }
        jVar.setAdapter(kVar2.f2114j, obj);
        View headerView = g2.getHeaderView();
        if (headerView != null) {
            jVar.setCustomTitle(headerView);
        } else {
            jVar.setIcon(g2.getHeaderIcon());
            jVar.setTitle(g2.getHeaderTitle());
        }
        jVar.setOnKeyListener(obj);
        C0322k create = jVar.create();
        obj.f2122d = create;
        create.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.f2122d.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES;
        obj.f2122d.show();
        z zVar = this.f2113i;
        if (zVar == null) {
            return true;
        }
        zVar.c(g2);
        return true;
    }

    public final void setCallback(z zVar) {
        this.f2113i = zVar;
    }

    public final void updateMenuView(boolean z2) {
        j jVar = this.f2114j;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }
}
