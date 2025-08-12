package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;

public interface A {
    boolean collapseItemActionView(o oVar, q qVar);

    boolean expandItemActionView(o oVar, q qVar);

    boolean flagActionItems();

    int getId();

    void initForMenu(Context context, o oVar);

    void onCloseMenu(o oVar, boolean z2);

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(G g);

    void setCallback(z zVar);

    void updateMenuView(boolean z2);
}
