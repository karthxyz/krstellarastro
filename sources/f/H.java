package f;

import A.a;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class H implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final View f4743c;

    /* renamed from: d  reason: collision with root package name */
    public final String f4744d;

    /* renamed from: f  reason: collision with root package name */
    public Method f4745f;
    public Context g;

    public H(View view, String str) {
        this.f4743c = view;
        this.f4744d = str;
    }

    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f4745f == null) {
            View view2 = this.f4743c;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f4744d;
                if (context != null) {
                    try {
                        if (!context.isRestricted() && (method = context.getClass().getMethod(str2, new Class[]{View.class})) != null) {
                            this.f4745f = method;
                            this.g = context;
                            break;
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        context = null;
                    }
                } else {
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder t2 = a.t("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    t2.append(view2.getClass());
                    t2.append(str);
                    throw new IllegalStateException(t2.toString());
                }
            }
        }
        try {
            this.f4745f.invoke(this.g, new Object[]{view});
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
        } catch (InvocationTargetException e3) {
            throw new IllegalStateException("Could not execute method for android:onClick", e3);
        }
    }
}
