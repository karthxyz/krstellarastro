package androidx.activity;

import K1.C0512d;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.C0227v;
import androidx.lifecycle.N;
import f1.g;
import j0.C0351d;
import j0.C0352e;
import j0.C0353f;
import t0.C0402G;

public class n extends Dialog implements C0225t, y, C0353f {
    private C0227v _lifecycleRegistry;
    private final x onBackPressedDispatcher = new x(new d(this, 2));
    private final C0352e savedStateRegistryController = new C0352e(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(Context context, int i2) {
        super(context, i2);
        g.e(context, "context");
    }

    public static void a(n nVar) {
        g.e(nVar, "this$0");
        super.onBackPressed();
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g.e(view, "view");
        initializeViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    public final C0227v b() {
        C0227v vVar = this._lifecycleRegistry;
        if (vVar != null) {
            return vVar;
        }
        C0227v vVar2 = new C0227v(this);
        this._lifecycleRegistry = vVar2;
        return vVar2;
    }

    public C0221o getLifecycle() {
        return b();
    }

    public final x getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    public C0351d getSavedStateRegistry() {
        return this.savedStateRegistryController.f5116b;
    }

    public void initializeViewTreeOwners() {
        Window window = getWindow();
        g.b(window);
        View decorView = window.getDecorView();
        g.d(decorView, "window!!.decorView");
        N.h(decorView, this);
        Window window2 = getWindow();
        g.b(window2);
        View decorView2 = window2.getDecorView();
        g.d(decorView2, "window!!.decorView");
        C0512d.C(decorView2, this);
        Window window3 = getWindow();
        g.b(window3);
        View decorView3 = window3.getDecorView();
        g.d(decorView3, "window!!.decorView");
        C0402G.y(decorView3, this);
    }

    public void onBackPressed() {
        this.onBackPressedDispatcher.b();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            x xVar = this.onBackPressedDispatcher;
            OnBackInvokedDispatcher e2 = getOnBackInvokedDispatcher();
            g.d(e2, "onBackInvokedDispatcher");
            xVar.getClass();
            xVar.f2003e = e2;
            xVar.c(xVar.g);
        }
        this.savedStateRegistryController.b(bundle);
        b().e(C0219m.ON_CREATE);
    }

    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        g.d(onSaveInstanceState, "super.onSaveInstanceState()");
        this.savedStateRegistryController.c(onSaveInstanceState);
        return onSaveInstanceState;
    }

    public void onStart() {
        super.onStart();
        b().e(C0219m.ON_RESUME);
    }

    public void onStop() {
        b().e(C0219m.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    public void setContentView(int i2) {
        initializeViewTreeOwners();
        super.setContentView(i2);
    }

    public void setContentView(View view) {
        g.e(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g.e(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view, layoutParams);
    }
}
