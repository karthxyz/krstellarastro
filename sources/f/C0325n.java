package f;

import B.b;
import B.p;
import D0.o;
import G.j;
import K1.C0512d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.B1;
import androidx.appcompat.widget.C0139z;
import androidx.appcompat.widget.w1;
import androidx.fragment.app.E;
import androidx.lifecycle.N;
import com.google.android.gms.drive.DriveFile;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import f1.g;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Objects;
import k.C0354a;
import k.C0355b;
import k.C0357d;
import k.C0362i;
import k.C0363j;
import t0.C0402G;
import z.i;

/* renamed from: f.n  reason: case insensitive filesystem */
public abstract class C0325n extends E implements C0326o {

    /* renamed from: c  reason: collision with root package name */
    public D f4878c;

    public C0325n() {
        getSavedStateRegistry().d("androidx:appcompat", new C0323l(this));
        addOnContextAvailableListener(new C0324m(this));
    }

    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        D d2 = (D) d();
        d2.y();
        ((ViewGroup) d2.f4701I.findViewById(16908290)).addView(view, layoutParams);
        d2.f4736u.a(d2.f4735t.getCallback());
    }

    public final void attachBaseContext(Context context) {
        Configuration configuration;
        D d2 = (D) d();
        d2.f4714W = true;
        int i2 = d2.f4718a0;
        if (i2 == -100) {
            i2 = s.f4880d;
        }
        int F = d2.F(context, i2);
        if (s.e(context)) {
            s.o(context);
        }
        j r2 = D.r(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(D.v(context, F, r2, (Configuration) null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof C0357d) {
            try {
                ((C0357d) context).a(D.v(context, F, r2, (Configuration) null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (D.f4693r0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f2 = configuration3.fontScale;
                    float f3 = configuration4.fontScale;
                    if (f2 != f3) {
                        configuration.fontScale = f3;
                    }
                    int i3 = configuration3.mcc;
                    int i4 = configuration4.mcc;
                    if (i3 != i4) {
                        configuration.mcc = i4;
                    }
                    int i5 = configuration3.mnc;
                    int i6 = configuration4.mnc;
                    if (i5 != i6) {
                        configuration.mnc = i6;
                    }
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 24) {
                        x.a(configuration3, configuration4, configuration);
                    } else if (!Objects.equals(configuration3.locale, configuration4.locale)) {
                        configuration.locale = configuration4.locale;
                    }
                    int i8 = configuration3.touchscreen;
                    int i9 = configuration4.touchscreen;
                    if (i8 != i9) {
                        configuration.touchscreen = i9;
                    }
                    int i10 = configuration3.keyboard;
                    int i11 = configuration4.keyboard;
                    if (i10 != i11) {
                        configuration.keyboard = i11;
                    }
                    int i12 = configuration3.keyboardHidden;
                    int i13 = configuration4.keyboardHidden;
                    if (i12 != i13) {
                        configuration.keyboardHidden = i13;
                    }
                    int i14 = configuration3.navigation;
                    int i15 = configuration4.navigation;
                    if (i14 != i15) {
                        configuration.navigation = i15;
                    }
                    int i16 = configuration3.navigationHidden;
                    int i17 = configuration4.navigationHidden;
                    if (i16 != i17) {
                        configuration.navigationHidden = i17;
                    }
                    int i18 = configuration3.orientation;
                    int i19 = configuration4.orientation;
                    if (i18 != i19) {
                        configuration.orientation = i19;
                    }
                    int i20 = configuration3.screenLayout & 15;
                    int i21 = configuration4.screenLayout & 15;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configuration3.screenLayout & 192;
                    int i23 = configuration4.screenLayout & 192;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configuration3.screenLayout & 48;
                    int i25 = configuration4.screenLayout & 48;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configuration3.screenLayout & ViewUtils.EDGE_TO_EDGE_FLAGS;
                    int i27 = configuration4.screenLayout & ViewUtils.EDGE_TO_EDGE_FLAGS;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    if (i7 >= 26) {
                        if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                            configuration.colorMode = configuration.colorMode | (configuration4.colorMode & 3);
                        }
                        if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                            configuration.colorMode = configuration.colorMode | (configuration4.colorMode & 12);
                        }
                    }
                    int i28 = configuration3.uiMode & 15;
                    int i29 = configuration4.uiMode & 15;
                    if (i28 != i29) {
                        configuration.uiMode |= i29;
                    }
                    int i30 = configuration3.uiMode & 48;
                    int i31 = configuration4.uiMode & 48;
                    if (i30 != i31) {
                        configuration.uiMode |= i31;
                    }
                    int i32 = configuration3.screenWidthDp;
                    int i33 = configuration4.screenWidthDp;
                    if (i32 != i33) {
                        configuration.screenWidthDp = i33;
                    }
                    int i34 = configuration3.screenHeightDp;
                    int i35 = configuration4.screenHeightDp;
                    if (i34 != i35) {
                        configuration.screenHeightDp = i35;
                    }
                    int i36 = configuration3.smallestScreenWidthDp;
                    int i37 = configuration4.smallestScreenWidthDp;
                    if (i36 != i37) {
                        configuration.smallestScreenWidthDp = i37;
                    }
                    int i38 = configuration3.densityDpi;
                    int i39 = configuration4.densityDpi;
                    if (i38 != i39) {
                        configuration.densityDpi = i39;
                    }
                }
            } else {
                configuration = null;
            }
            Configuration v2 = D.v(context, F, r2, configuration, true);
            C0357d dVar = new C0357d(context, R.style.Theme_AppCompat_Empty);
            dVar.a(v2);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = dVar.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        p.a(theme);
                    } else {
                        synchronized (b.f39e) {
                            if (!b.g) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", (Class[]) null);
                                    b.f40f = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e2) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                                }
                                b.g = true;
                            }
                            Method method = b.f40f;
                            if (method != null) {
                                try {
                                    method.invoke(theme, (Object[]) null);
                                } catch (IllegalAccessException | InvocationTargetException e3) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                                    b.f40f = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = dVar;
        }
        super.attachBaseContext(context);
    }

    public final void closeOptionsMenu() {
        ((D) d()).D();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    public final s d() {
        if (this.f4878c == null) {
            o oVar = s.f4879c;
            this.f4878c = new D(this, (Window) null, this, this);
        }
        return this.f4878c;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((D) d()).D();
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        N.h(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        g.e(decorView, "<this>");
        decorView.setTag(com.guruvashishta.brahmaved.R.id.view_tree_view_model_store_owner, this);
        C0402G.y(getWindow().getDecorView(), this);
        C0512d.C(getWindow().getDecorView(), this);
    }

    public final View findViewById(int i2) {
        D d2 = (D) d();
        d2.y();
        return d2.f4735t.findViewById(i2);
    }

    public final MenuInflater getMenuInflater() {
        Context context;
        D d2 = (D) d();
        if (d2.f4739x == null) {
            d2.D();
            Q q2 = d2.f4738w;
            if (q2 != null) {
                context = q2.b();
            } else {
                context = d2.f4734s;
            }
            d2.f4739x = new C0362i(context);
        }
        return d2.f4739x;
    }

    public final Resources getResources() {
        int i2 = B1.f2254a;
        return super.getResources();
    }

    public final void invalidateOptionsMenu() {
        d().d();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        D d2 = (D) d();
        if (d2.f4706N && d2.f4700H) {
            d2.D();
            Q q2 = d2.f4738w;
            if (q2 != null) {
                q2.e(q2.f4762a.getResources().getBoolean(com.guruvashishta.brahmaved.R.bool.abc_action_bar_embed_tabs));
            }
        }
        C0139z a3 = C0139z.a();
        Context context = d2.f4734s;
        synchronized (a3) {
            a3.f2561a.k(context);
        }
        d2.f4717Z = new Configuration(d2.f4734s.getResources().getConfiguration());
        d2.p(false, false);
    }

    public void onDestroy() {
        super.onDestroy();
        d().g();
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        D d2 = (D) d();
        d2.D();
        Q q2 = d2.f4738w;
        if (menuItem.getItemId() != 16908332 || q2 == null || (((w1) q2.f4766e).f2530b & 4) == 0) {
            return false;
        }
        Intent a3 = i.a(this);
        if (a3 == null) {
            return false;
        }
        if (shouldUpRecreateTask(a3)) {
            ArrayList arrayList = new ArrayList();
            Intent a4 = i.a(this);
            if (a4 == null) {
                a4 = i.a(this);
            }
            if (a4 != null) {
                ComponentName component = a4.getComponent();
                if (component == null) {
                    component = a4.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                while (true) {
                    try {
                        Intent b3 = i.b(this, component);
                        if (b3 == null) {
                            break;
                        }
                        arrayList.add(size, b3);
                        component = b3.getComponent();
                    } catch (PackageManager.NameNotFoundException e2) {
                        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                        throw new IllegalArgumentException(e2);
                    }
                }
                arrayList.add(a4);
            }
            if (!arrayList.isEmpty()) {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                if (!A.i.startActivities(this, intentArr, (Bundle) null)) {
                    Intent intent = new Intent(intentArr[intentArr.length - 1]);
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                    startActivity(intent);
                }
                try {
                    finishAffinity();
                    return true;
                } catch (IllegalStateException unused) {
                    finish();
                    return true;
                }
            } else {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
        } else {
            navigateUpTo(a3);
            return true;
        }
    }

    public final boolean onMenuOpened(int i2, Menu menu) {
        return super.onMenuOpened(i2, menu);
    }

    public final void onPanelClosed(int i2, Menu menu) {
        super.onPanelClosed(i2, menu);
    }

    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((D) d()).y();
    }

    public void onPostResume() {
        super.onPostResume();
        D d2 = (D) d();
        d2.D();
        Q q2 = d2.f4738w;
        if (q2 != null) {
            q2.f4779t = true;
        }
    }

    public final void onStart() {
        super.onStart();
        ((D) d()).p(true, false);
    }

    public final void onStop() {
        super.onStop();
        D d2 = (D) d();
        d2.D();
        Q q2 = d2.f4738w;
        if (q2 != null) {
            q2.f4779t = false;
            C0363j jVar = q2.f4778s;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    public final void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        d().n(charSequence);
    }

    public final C0355b onWindowStartingSupportActionMode(C0354a aVar) {
        return null;
    }

    public final void openOptionsMenu() {
        ((D) d()).D();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final void setContentView(int i2) {
        e();
        d().k(i2);
    }

    public final void setTheme(int i2) {
        super.setTheme(i2);
        ((D) d()).f4719b0 = i2;
    }

    public final void supportInvalidateOptionsMenu() {
        d().d();
    }

    public void setContentView(View view) {
        e();
        d().l(view);
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        d().m(view, layoutParams);
    }

    public final void onSupportActionModeFinished(C0355b bVar) {
    }

    public final void onSupportActionModeStarted(C0355b bVar) {
    }

    public final void onContentChanged() {
    }
}
