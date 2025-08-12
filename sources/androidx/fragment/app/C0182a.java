package androidx.fragment.app;

import X.d;
import android.util.Log;
import androidx.lifecycle.C0220n;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.a  reason: case insensitive filesystem */
public final class C0182a extends h0 implements V {

    /* renamed from: p  reason: collision with root package name */
    public final X f3228p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3229q;

    /* renamed from: r  reason: collision with root package name */
    public int f3230r;

    public C0182a(X x2) {
        x2.E();
        I i2 = x2.f3215u;
        if (i2 != null) {
            i2.f3159d.getClassLoader();
        }
        this.f3297a = new ArrayList();
        this.f3309o = false;
        this.f3230r = -1;
        this.f3228p = x2;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        X x2 = this.f3228p;
        if (x2.f3200d == null) {
            x2.f3200d = new ArrayList();
        }
        x2.f3200d.add(this);
        return true;
    }

    public final void c(int i2, Fragment fragment, String str, int i3) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            d.c(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 == null || str.equals(str3)) {
                fragment.mTag = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
        }
        if (i2 != 0) {
            if (i2 != -1) {
                int i4 = fragment.mFragmentId;
                if (i4 == 0 || i4 == i2) {
                    fragment.mFragmentId = i2;
                    fragment.mContainerId = i2;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i2);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        b(new g0(fragment, i3));
        fragment.mFragmentManager = this.f3228p;
    }

    public final void d(int i2) {
        if (this.g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i2);
            }
            ArrayList arrayList = this.f3297a;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                g0 g0Var = (g0) arrayList.get(i3);
                Fragment fragment = g0Var.f3286b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i2;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + g0Var.f3286b + " to " + g0Var.f3286b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final int e(boolean z2) {
        int i2;
        if (!this.f3229q) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new r0());
                g("  ", printWriter, true);
                printWriter.close();
            }
            this.f3229q = true;
            boolean z3 = this.g;
            X x2 = this.f3228p;
            if (z3) {
                i2 = x2.f3204i.getAndIncrement();
            } else {
                i2 = -1;
            }
            this.f3230r = i2;
            x2.v(this, z2);
            return this.f3230r;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void f() {
        if (!this.g) {
            this.f3228p.y(this, false);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public final void g(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3303h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3230r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3229q);
            if (this.f3302f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3302f));
            }
            if (!(this.f3298b == 0 && this.f3299c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3298b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3299c));
            }
            if (!(this.f3300d == 0 && this.f3301e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3300d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3301e));
            }
            if (!(this.f3304i == 0 && this.f3305j == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3304i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3305j);
            }
            if (!(this.f3306k == 0 && this.f3307l == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3306k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3307l);
            }
        }
        ArrayList arrayList = this.f3297a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                g0 g0Var = (g0) arrayList.get(i2);
                switch (g0Var.f3285a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + g0Var.f3285a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(g0Var.f3286b);
                if (z2) {
                    if (!(g0Var.f3288d == 0 && g0Var.f3289e == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(g0Var.f3288d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(g0Var.f3289e));
                    }
                    if (g0Var.f3290f != 0 || g0Var.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(g0Var.f3290f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(g0Var.g));
                    }
                }
            }
        }
    }

    public final C0182a h(Fragment fragment) {
        X x2 = fragment.mFragmentManager;
        if (x2 == null || x2 == this.f3228p) {
            b(new g0(fragment, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [androidx.fragment.app.g0, java.lang.Object] */
    public final C0182a i(Fragment fragment, C0220n nVar) {
        X x2 = fragment.mFragmentManager;
        X x3 = this.f3228p;
        if (x2 != x3) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + x3);
        } else if (nVar == C0220n.f3466d && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + nVar + " after the Fragment has been created");
        } else if (nVar != C0220n.f3465c) {
            ? obj = new Object();
            obj.f3285a = 10;
            obj.f3286b = fragment;
            obj.f3287c = false;
            obj.f3291h = fragment.mMaxState;
            obj.f3292i = nVar;
            b(obj);
            return this;
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + nVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(UserVerificationMethods.USER_VERIFY_PATTERN);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3230r >= 0) {
            sb.append(" #");
            sb.append(this.f3230r);
        }
        if (this.f3303h != null) {
            sb.append(" ");
            sb.append(this.f3303h);
        }
        sb.append("}");
        return sb.toString();
    }
}
