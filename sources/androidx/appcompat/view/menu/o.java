package androidx.appcompat.view.menu;

import A.i;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.C0152f0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class o implements Menu {
    private static final String ACTION_VIEW_STATES_KEY = "android:menu:actionviewstates";
    private static final String EXPANDED_ACTION_VIEW_ID = "android:menu:expandedactionview";
    private static final String PRESENTER_KEY = "android:menu:presenters";
    private static final String TAG = "MenuBuilder";
    private static final int[] sCategoryToOrder = {1, 4, 5, 3, 2, 0};
    private ArrayList<q> mActionItems;
    private m mCallback;
    private final Context mContext;
    private ContextMenu.ContextMenuInfo mCurrentMenuInfo;
    private int mDefaultShowAsAction = 0;
    private q mExpandedItem;
    private boolean mGroupDividerEnabled = false;
    Drawable mHeaderIcon;
    CharSequence mHeaderTitle;
    View mHeaderView;
    private boolean mIsActionItemsStale;
    private boolean mIsClosing = false;
    private boolean mIsVisibleItemsStale;
    private ArrayList<q> mItems;
    private boolean mItemsChangedWhileDispatchPrevented = false;
    private ArrayList<q> mNonActionItems;
    private boolean mOptionalIconsVisible = false;
    private boolean mOverrideVisibleItems;
    private CopyOnWriteArrayList<WeakReference<A>> mPresenters = new CopyOnWriteArrayList<>();
    private boolean mPreventDispatchingItemsChanged = false;
    private boolean mQwertyMode;
    private final Resources mResources;
    private boolean mShortcutsVisible;
    private boolean mStructureChangedWhileDispatchPrevented = false;
    private ArrayList<q> mTempShortcutItemList = new ArrayList<>();
    private ArrayList<q> mVisibleItems;

    public o(Context context) {
        this.mContext = context;
        this.mResources = context.getResources();
        this.mItems = new ArrayList<>();
        this.mVisibleItems = new ArrayList<>();
        this.mIsVisibleItemsStale = true;
        this.mActionItems = new ArrayList<>();
        this.mNonActionItems = new ArrayList<>();
        this.mIsActionItemsStale = true;
        c(true);
    }

    public final void a(int i2, boolean z2) {
        if (i2 >= 0 && i2 < this.mItems.size()) {
            this.mItems.remove(i2);
            if (z2) {
                onItemsChanged(true);
            }
        }
    }

    public MenuItem add(int i2) {
        return addInternal(0, 0, 0, this.mResources.getString(i2));
    }

    public int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        int i6;
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i5 & 1) == 0) {
            removeGroup(i2);
        }
        for (int i7 = 0; i7 < size; i7++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i7);
            int i8 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i8 < 0 ? intent : intentArr[i8]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i2, i3, i4, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i6 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i6] = intent3;
            }
        }
        return size;
    }

    public MenuItem addInternal(int i2, int i3, int i4, CharSequence charSequence) {
        int i5;
        int i6 = (-65536 & i4) >> 16;
        if (i6 >= 0) {
            int[] iArr = sCategoryToOrder;
            if (i6 < iArr.length) {
                int i7 = (iArr[i6] << 16) | (65535 & i4);
                q qVar = new q(this, i2, i3, i4, i7, charSequence, this.mDefaultShowAsAction);
                ContextMenu.ContextMenuInfo contextMenuInfo = this.mCurrentMenuInfo;
                if (contextMenuInfo != null) {
                    qVar.f2127D = contextMenuInfo;
                }
                ArrayList<q> arrayList = this.mItems;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size < 0) {
                        i5 = 0;
                        break;
                    } else if (arrayList.get(size).f2131d <= i7) {
                        i5 = size + 1;
                        break;
                    } else {
                        size--;
                    }
                }
                arrayList.add(i5, qVar);
                onItemsChanged(true);
                return qVar;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    public void addMenuPresenter(A a3) {
        addMenuPresenter(a3, this.mContext);
    }

    public SubMenu addSubMenu(int i2) {
        return addSubMenu(0, 0, 0, (CharSequence) this.mResources.getString(i2));
    }

    public final void b(int i2, CharSequence charSequence, int i3, Drawable drawable, View view) {
        Resources resources = getResources();
        if (view != null) {
            this.mHeaderView = view;
            this.mHeaderTitle = null;
            this.mHeaderIcon = null;
        } else {
            if (i2 > 0) {
                this.mHeaderTitle = resources.getText(i2);
            } else if (charSequence != null) {
                this.mHeaderTitle = charSequence;
            }
            if (i3 > 0) {
                this.mHeaderIcon = i.getDrawable(getContext(), i3);
            } else if (drawable != null) {
                this.mHeaderIcon = drawable;
            }
            this.mHeaderView = null;
        }
        onItemsChanged(false);
    }

    public final void c(boolean z2) {
        boolean z3;
        if (z2) {
            z3 = true;
            if (this.mResources.getConfiguration().keyboard != 1) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(this.mContext);
                Context context = this.mContext;
                Method method = C0152f0.f2928a;
                if (Build.VERSION.SDK_INT < 28) {
                    Resources resources = context.getResources();
                }
            }
        }
        z3 = false;
        this.mShortcutsVisible = z3;
    }

    public void changeMenuMode() {
        m mVar = this.mCallback;
        if (mVar != null) {
            mVar.onMenuModeChange(this);
        }
    }

    public void clear() {
        q qVar = this.mExpandedItem;
        if (qVar != null) {
            collapseItemActionView(qVar);
        }
        this.mItems.clear();
        onItemsChanged(true);
    }

    public void clearAll() {
        this.mPreventDispatchingItemsChanged = true;
        clear();
        clearHeader();
        this.mPresenters.clear();
        this.mPreventDispatchingItemsChanged = false;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
        onItemsChanged(true);
    }

    public void clearHeader() {
        this.mHeaderIcon = null;
        this.mHeaderTitle = null;
        this.mHeaderView = null;
        onItemsChanged(false);
    }

    public void close() {
        close(true);
    }

    public boolean collapseItemActionView(q qVar) {
        boolean z2 = false;
        if (!this.mPresenters.isEmpty() && this.mExpandedItem == qVar) {
            stopDispatchingItemsChanged();
            Iterator<WeakReference<A>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference next = it.next();
                A a3 = (A) next.get();
                if (a3 == null) {
                    this.mPresenters.remove(next);
                } else {
                    z2 = a3.collapseItemActionView(this, qVar);
                    if (z2) {
                        break;
                    }
                }
            }
            startDispatchingItemsChanged();
            if (z2) {
                this.mExpandedItem = null;
            }
        }
        return z2;
    }

    public boolean dispatchMenuItemSelected(o oVar, MenuItem menuItem) {
        m mVar = this.mCallback;
        return mVar != null && mVar.onMenuItemSelected(oVar, menuItem);
    }

    public boolean expandItemActionView(q qVar) {
        boolean z2 = false;
        if (this.mPresenters.isEmpty()) {
            return false;
        }
        stopDispatchingItemsChanged();
        Iterator<WeakReference<A>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference next = it.next();
            A a3 = (A) next.get();
            if (a3 == null) {
                this.mPresenters.remove(next);
            } else {
                z2 = a3.expandItemActionView(this, qVar);
                if (z2) {
                    break;
                }
            }
        }
        startDispatchingItemsChanged();
        if (z2) {
            this.mExpandedItem = qVar;
        }
        return z2;
    }

    public int findGroupIndex(int i2) {
        return findGroupIndex(i2, 0);
    }

    public MenuItem findItem(int i2) {
        MenuItem findItem;
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = this.mItems.get(i3);
            if (qVar.f2128a == i2) {
                return qVar;
            }
            if (qVar.hasSubMenu() && (findItem = qVar.f2140o.findItem(i2)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public int findItemIndex(int i2) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.mItems.get(i3).f2128a == i2) {
                return i3;
            }
        }
        return -1;
    }

    public q findItemWithShortcutForKey(int i2, KeyEvent keyEvent) {
        char c3;
        ArrayList<q> arrayList = this.mTempShortcutItemList;
        arrayList.clear();
        findItemsWithShortcutForKey(arrayList, i2, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean isQwertyMode = isQwertyMode();
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = arrayList.get(i3);
            if (isQwertyMode) {
                c3 = qVar.f2136j;
            } else {
                c3 = qVar.f2134h;
            }
            char[] cArr = keyData.meta;
            if ((c3 == cArr[0] && (metaState & 2) == 0) || ((c3 == cArr[2] && (metaState & 2) != 0) || (isQwertyMode && c3 == 8 && i2 == 67))) {
                return qVar;
            }
        }
        return null;
    }

    public void findItemsWithShortcutForKey(List<q> list, int i2, KeyEvent keyEvent) {
        char c3;
        int i3;
        boolean isQwertyMode = isQwertyMode();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i2 == 67) {
            int size = this.mItems.size();
            for (int i4 = 0; i4 < size; i4++) {
                q qVar = this.mItems.get(i4);
                if (qVar.hasSubMenu()) {
                    qVar.f2140o.findItemsWithShortcutForKey(list, i2, keyEvent);
                }
                if (isQwertyMode) {
                    c3 = qVar.f2136j;
                } else {
                    c3 = qVar.f2134h;
                }
                if (isQwertyMode) {
                    i3 = qVar.f2137k;
                } else {
                    i3 = qVar.f2135i;
                }
                if ((modifiers & 69647) == (i3 & 69647) && c3 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c3 == cArr[0] || c3 == cArr[2] || (isQwertyMode && c3 == 8 && i2 == 67)) && qVar.isEnabled()) {
                        list.add(qVar);
                    }
                }
            }
        }
    }

    public void flagActionItems() {
        ArrayList<q> visibleItems = getVisibleItems();
        if (this.mIsActionItemsStale) {
            Iterator<WeakReference<A>> it = this.mPresenters.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                WeakReference next = it.next();
                A a3 = (A) next.get();
                if (a3 == null) {
                    this.mPresenters.remove(next);
                } else {
                    z2 |= a3.flagActionItems();
                }
            }
            if (z2) {
                this.mActionItems.clear();
                this.mNonActionItems.clear();
                int size = visibleItems.size();
                for (int i2 = 0; i2 < size; i2++) {
                    q qVar = visibleItems.get(i2);
                    (qVar.f() ? this.mActionItems : this.mNonActionItems).add(qVar);
                }
            } else {
                this.mActionItems.clear();
                this.mNonActionItems.clear();
                this.mNonActionItems.addAll(getVisibleItems());
            }
            this.mIsActionItemsStale = false;
        }
    }

    public ArrayList<q> getActionItems() {
        flagActionItems();
        return this.mActionItems;
    }

    public String getActionViewStatesKey() {
        return ACTION_VIEW_STATES_KEY;
    }

    public Context getContext() {
        return this.mContext;
    }

    public q getExpandedItem() {
        return this.mExpandedItem;
    }

    public Drawable getHeaderIcon() {
        return this.mHeaderIcon;
    }

    public CharSequence getHeaderTitle() {
        return this.mHeaderTitle;
    }

    public View getHeaderView() {
        return this.mHeaderView;
    }

    public MenuItem getItem(int i2) {
        return this.mItems.get(i2);
    }

    public ArrayList<q> getNonActionItems() {
        flagActionItems();
        return this.mNonActionItems;
    }

    public boolean getOptionalIconsVisible() {
        return this.mOptionalIconsVisible;
    }

    public Resources getResources() {
        return this.mResources;
    }

    public o getRootMenu() {
        return this;
    }

    public ArrayList<q> getVisibleItems() {
        if (!this.mIsVisibleItemsStale) {
            return this.mVisibleItems;
        }
        this.mVisibleItems.clear();
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            q qVar = this.mItems.get(i2);
            if (qVar.isVisible()) {
                this.mVisibleItems.add(qVar);
            }
        }
        this.mIsVisibleItemsStale = false;
        this.mIsActionItemsStale = true;
        return this.mVisibleItems;
    }

    public boolean hasVisibleItems() {
        if (this.mOverrideVisibleItems) {
            return true;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.mItems.get(i2).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public boolean isDispatchingItemsChanged() {
        return !this.mPreventDispatchingItemsChanged;
    }

    public boolean isGroupDividerEnabled() {
        return this.mGroupDividerEnabled;
    }

    public boolean isQwertyMode() {
        return this.mQwertyMode;
    }

    public boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return findItemWithShortcutForKey(i2, keyEvent) != null;
    }

    public boolean isShortcutsVisible() {
        return this.mShortcutsVisible;
    }

    public void onItemActionRequestChanged(q qVar) {
        this.mIsActionItemsStale = true;
        onItemsChanged(true);
    }

    public void onItemVisibleChanged(q qVar) {
        this.mIsVisibleItemsStale = true;
        onItemsChanged(true);
    }

    public void onItemsChanged(boolean z2) {
        if (!this.mPreventDispatchingItemsChanged) {
            if (z2) {
                this.mIsVisibleItemsStale = true;
                this.mIsActionItemsStale = true;
            }
            if (!this.mPresenters.isEmpty()) {
                stopDispatchingItemsChanged();
                Iterator<WeakReference<A>> it = this.mPresenters.iterator();
                while (it.hasNext()) {
                    WeakReference next = it.next();
                    A a3 = (A) next.get();
                    if (a3 == null) {
                        this.mPresenters.remove(next);
                    } else {
                        a3.updateMenuView(z2);
                    }
                }
                startDispatchingItemsChanged();
                return;
            }
            return;
        }
        this.mItemsChangedWhileDispatchPrevented = true;
        if (z2) {
            this.mStructureChangedWhileDispatchPrevented = true;
        }
    }

    public boolean performIdentifierAction(int i2, int i3) {
        return performItemAction(findItem(i2), i3);
    }

    public boolean performItemAction(MenuItem menuItem, int i2) {
        return performItemAction(menuItem, (A) null, i2);
    }

    public boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        q findItemWithShortcutForKey = findItemWithShortcutForKey(i2, keyEvent);
        boolean performItemAction = findItemWithShortcutForKey != null ? performItemAction(findItemWithShortcutForKey, i3) : false;
        if ((i3 & 2) != 0) {
            close(true);
        }
        return performItemAction;
    }

    public void removeGroup(int i2) {
        int findGroupIndex = findGroupIndex(i2);
        if (findGroupIndex >= 0) {
            int size = this.mItems.size() - findGroupIndex;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= size || this.mItems.get(findGroupIndex).f2129b != i2) {
                    onItemsChanged(true);
                } else {
                    a(findGroupIndex, false);
                    i3 = i4;
                }
            }
            onItemsChanged(true);
        }
    }

    public void removeItem(int i2) {
        a(findItemIndex(i2), true);
    }

    public void removeItemAt(int i2) {
        a(i2, true);
    }

    public void removeMenuPresenter(A a3) {
        Iterator<WeakReference<A>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference next = it.next();
            A a4 = (A) next.get();
            if (a4 == null || a4 == a3) {
                this.mPresenters.remove(next);
            }
        }
    }

    public void restoreActionViewStates(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(getActionViewStatesKey());
            int size = size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = getItem(i2);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((G) item.getSubMenu()).restoreActionViewStates(bundle);
                }
            }
            int i3 = bundle.getInt(EXPANDED_ACTION_VIEW_ID);
            if (i3 > 0 && (findItem = findItem(i3)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public void restorePresenterStates(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(PRESENTER_KEY);
        if (sparseParcelableArray != null && !this.mPresenters.isEmpty()) {
            Iterator<WeakReference<A>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference next = it.next();
                A a3 = (A) next.get();
                if (a3 == null) {
                    this.mPresenters.remove(next);
                } else {
                    int id = a3.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        a3.onRestoreInstanceState(parcelable);
                    }
                }
            }
        }
    }

    public void saveActionViewStates(Bundle bundle) {
        int size = size();
        SparseArray sparseArray = null;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = getItem(i2);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt(EXPANDED_ACTION_VIEW_ID, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((G) item.getSubMenu()).saveActionViewStates(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(getActionViewStatesKey(), sparseArray);
        }
    }

    public void savePresenterStates(Bundle bundle) {
        Parcelable onSaveInstanceState;
        if (!this.mPresenters.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            Iterator<WeakReference<A>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference next = it.next();
                A a3 = (A) next.get();
                if (a3 == null) {
                    this.mPresenters.remove(next);
                } else {
                    int id = a3.getId();
                    if (id > 0 && (onSaveInstanceState = a3.onSaveInstanceState()) != null) {
                        sparseArray.put(id, onSaveInstanceState);
                    }
                }
            }
            bundle.putSparseParcelableArray(PRESENTER_KEY, sparseArray);
        }
    }

    public void setCallback(m mVar) {
        this.mCallback = mVar;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.mCurrentMenuInfo = contextMenuInfo;
    }

    public o setDefaultShowAsAction(int i2) {
        this.mDefaultShowAsAction = i2;
        return this;
    }

    public void setExclusiveItemChecked(MenuItem menuItem) {
        boolean z2;
        int i2;
        int groupId = menuItem.getGroupId();
        int size = this.mItems.size();
        stopDispatchingItemsChanged();
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = this.mItems.get(i3);
            if (qVar.f2129b == groupId && (qVar.f2149x & 4) != 0 && qVar.isCheckable()) {
                if (qVar == menuItem) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i4 = qVar.f2149x;
                int i5 = i4 & -3;
                if (z2) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
                int i6 = i2 | i5;
                qVar.f2149x = i6;
                if (i4 != i6) {
                    qVar.n.onItemsChanged(false);
                }
            }
        }
        startDispatchingItemsChanged();
    }

    public void setGroupCheckable(int i2, boolean z2, boolean z3) {
        int size = this.mItems.size();
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = this.mItems.get(i3);
            if (qVar.f2129b == i2) {
                qVar.g(z3);
                qVar.setCheckable(z2);
            }
        }
    }

    public void setGroupDividerEnabled(boolean z2) {
        this.mGroupDividerEnabled = z2;
    }

    public void setGroupEnabled(int i2, boolean z2) {
        int size = this.mItems.size();
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = this.mItems.get(i3);
            if (qVar.f2129b == i2) {
                qVar.setEnabled(z2);
            }
        }
    }

    public void setGroupVisible(int i2, boolean z2) {
        int i3;
        int size = this.mItems.size();
        boolean z3 = false;
        for (int i4 = 0; i4 < size; i4++) {
            q qVar = this.mItems.get(i4);
            if (qVar.f2129b == i2) {
                int i5 = qVar.f2149x;
                int i6 = i5 & -9;
                if (z2) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                int i7 = i6 | i3;
                qVar.f2149x = i7;
                if (i5 != i7) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            onItemsChanged(true);
        }
    }

    public o setHeaderIconInt(int i2) {
        b(0, (CharSequence) null, i2, (Drawable) null, (View) null);
        return this;
    }

    public o setHeaderTitleInt(int i2) {
        b(i2, (CharSequence) null, 0, (Drawable) null, (View) null);
        return this;
    }

    public o setHeaderViewInt(View view) {
        b(0, (CharSequence) null, 0, (Drawable) null, view);
        return this;
    }

    public void setOptionalIconsVisible(boolean z2) {
        this.mOptionalIconsVisible = z2;
    }

    public void setOverrideVisibleItems(boolean z2) {
        this.mOverrideVisibleItems = z2;
    }

    public void setQwertyMode(boolean z2) {
        this.mQwertyMode = z2;
        onItemsChanged(false);
    }

    public void setShortcutsVisible(boolean z2) {
        if (this.mShortcutsVisible != z2) {
            c(z2);
            onItemsChanged(false);
        }
    }

    public int size() {
        return this.mItems.size();
    }

    public void startDispatchingItemsChanged() {
        this.mPreventDispatchingItemsChanged = false;
        if (this.mItemsChangedWhileDispatchPrevented) {
            this.mItemsChangedWhileDispatchPrevented = false;
            onItemsChanged(this.mStructureChangedWhileDispatchPrevented);
        }
    }

    public void stopDispatchingItemsChanged() {
        if (!this.mPreventDispatchingItemsChanged) {
            this.mPreventDispatchingItemsChanged = true;
            this.mItemsChangedWhileDispatchPrevented = false;
            this.mStructureChangedWhileDispatchPrevented = false;
        }
    }

    public MenuItem add(int i2, int i3, int i4, int i5) {
        return addInternal(i2, i3, i4, this.mResources.getString(i5));
    }

    public void addMenuPresenter(A a3, Context context) {
        this.mPresenters.add(new WeakReference(a3));
        a3.initForMenu(context, this);
        this.mIsActionItemsStale = true;
    }

    public SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return addSubMenu(i2, i3, i4, (CharSequence) this.mResources.getString(i5));
    }

    public final void close(boolean z2) {
        if (!this.mIsClosing) {
            this.mIsClosing = true;
            Iterator<WeakReference<A>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference next = it.next();
                A a3 = (A) next.get();
                if (a3 == null) {
                    this.mPresenters.remove(next);
                } else {
                    a3.onCloseMenu(this, z2);
                }
            }
            this.mIsClosing = false;
        }
    }

    public int findGroupIndex(int i2, int i3) {
        int size = size();
        if (i3 < 0) {
            i3 = 0;
        }
        while (i3 < size) {
            if (this.mItems.get(i3).f2129b == i2) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0061, code lost:
        if (r1 != false) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0073, code lost:
        if ((r9 & 1) == 0) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00d8, code lost:
        if (r1 == false) goto L_0x0063;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0068  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean performItemAction(android.view.MenuItem r7, androidx.appcompat.view.menu.A r8, int r9) {
        /*
            r6 = this;
            androidx.appcompat.view.menu.q r7 = (androidx.appcompat.view.menu.q) r7
            r0 = 0
            if (r7 == 0) goto L_0x00dc
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto L_0x000d
            goto L_0x00dc
        L_0x000d:
            android.view.MenuItem$OnMenuItemClickListener r1 = r7.f2141p
            r2 = 1
            if (r1 == 0) goto L_0x001a
            boolean r1 = r1.onMenuItemClick(r7)
            if (r1 == 0) goto L_0x001a
        L_0x0018:
            r1 = r2
            goto L_0x0047
        L_0x001a:
            androidx.appcompat.view.menu.o r1 = r7.n
            boolean r3 = r1.dispatchMenuItemSelected(r1, r7)
            if (r3 == 0) goto L_0x0023
            goto L_0x0018
        L_0x0023:
            android.content.Intent r3 = r7.g
            if (r3 == 0) goto L_0x0039
            android.content.Context r1 = r1.getContext()     // Catch:{ ActivityNotFoundException -> 0x0031 }
            android.content.Intent r3 = r7.g     // Catch:{ ActivityNotFoundException -> 0x0031 }
            r1.startActivity(r3)     // Catch:{ ActivityNotFoundException -> 0x0031 }
            goto L_0x0018
        L_0x0031:
            r1 = move-exception
            java.lang.String r3 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r3, r4, r1)
        L_0x0039:
            androidx.appcompat.view.menu.r r1 = r7.f2124A
            if (r1 == 0) goto L_0x0046
            android.view.ActionProvider r1 = r1.f2153b
            boolean r1 = r1.onPerformDefaultAction()
            if (r1 == 0) goto L_0x0046
            goto L_0x0018
        L_0x0046:
            r1 = r0
        L_0x0047:
            androidx.appcompat.view.menu.r r3 = r7.f2124A
            if (r3 == 0) goto L_0x0055
            android.view.ActionProvider r4 = r3.f2153b
            boolean r4 = r4.hasSubMenu()
            if (r4 == 0) goto L_0x0055
            r4 = r2
            goto L_0x0056
        L_0x0055:
            r4 = r0
        L_0x0056:
            boolean r5 = r7.e()
            if (r5 == 0) goto L_0x0068
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto L_0x00db
        L_0x0063:
            r6.close(r2)
            goto L_0x00db
        L_0x0068:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L_0x0076
            if (r4 == 0) goto L_0x0071
            goto L_0x0076
        L_0x0071:
            r7 = r9 & 1
            if (r7 != 0) goto L_0x00db
            goto L_0x0063
        L_0x0076:
            r9 = r9 & 4
            if (r9 != 0) goto L_0x007d
            r6.close(r0)
        L_0x007d:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L_0x0093
            androidx.appcompat.view.menu.G r9 = new androidx.appcompat.view.menu.G
            android.content.Context r5 = r6.getContext()
            r9.<init>(r5, r6, r7)
            r7.f2140o = r9
            java.lang.CharSequence r5 = r7.f2132e
            r9.setHeaderTitle((java.lang.CharSequence) r5)
        L_0x0093:
            androidx.appcompat.view.menu.G r7 = r7.f2140o
            if (r4 == 0) goto L_0x00a1
            androidx.appcompat.view.menu.v r9 = r3.f2154c
            r9.getClass()
            android.view.ActionProvider r9 = r3.f2153b
            r9.onPrepareSubMenu(r7)
        L_0x00a1:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.A>> r9 = r6.mPresenters
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L_0x00aa
            goto L_0x00d7
        L_0x00aa:
            if (r8 == 0) goto L_0x00b0
            boolean r0 = r8.onSubMenuSelected(r7)
        L_0x00b0:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.A>> r8 = r6.mPresenters
            java.util.Iterator r8 = r8.iterator()
        L_0x00b6:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00d7
            java.lang.Object r9 = r8.next()
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            java.lang.Object r3 = r9.get()
            androidx.appcompat.view.menu.A r3 = (androidx.appcompat.view.menu.A) r3
            if (r3 != 0) goto L_0x00d0
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.A>> r3 = r6.mPresenters
            r3.remove(r9)
            goto L_0x00b6
        L_0x00d0:
            if (r0 != 0) goto L_0x00b6
            boolean r0 = r3.onSubMenuSelected(r7)
            goto L_0x00b6
        L_0x00d7:
            r1 = r1 | r0
            if (r1 != 0) goto L_0x00db
            goto L_0x0063
        L_0x00db:
            return r1
        L_0x00dc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.o.performItemAction(android.view.MenuItem, androidx.appcompat.view.menu.A, int):boolean");
    }

    public o setHeaderIconInt(Drawable drawable) {
        b(0, (CharSequence) null, 0, drawable, (View) null);
        return this;
    }

    public o setHeaderTitleInt(CharSequence charSequence) {
        b(0, charSequence, 0, (Drawable) null, (View) null);
        return this;
    }

    public MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return addInternal(i2, i3, i4, charSequence);
    }

    public SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        q qVar = (q) addInternal(i2, i3, i4, charSequence);
        G g = new G(this.mContext, this, qVar);
        qVar.f2140o = g;
        g.setHeaderTitle(qVar.f2132e);
        return g;
    }

    public MenuItem add(CharSequence charSequence) {
        return addInternal(0, 0, 0, charSequence);
    }

    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }
}
