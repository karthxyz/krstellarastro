package androidx.appcompat.widget;

import C.j;
import C0.s;
import V.b;
import V.e;
import V.h;
import V.i;
import a.C0073a;
import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import e.C0310a;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class C {

    /* renamed from: a  reason: collision with root package name */
    public final EditText f2258a;

    /* renamed from: b  reason: collision with root package name */
    public final j f2259b;

    public C(EditText editText) {
        this.f2258a = editText;
        this.f2259b = new j(editText);
    }

    public final KeyListener a(KeyListener keyListener) {
        if (!(!(keyListener instanceof NumberKeyListener))) {
            return keyListener;
        }
        ((s) this.f2259b.f101d).getClass();
        if (keyListener instanceof e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        return new e(keyListener);
    }

    /* JADX INFO: finally extract failed */
    public final void b(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.f2258a.getContext().obtainStyledAttributes(attributeSet, C0310a.f4614i, i2, 0);
        try {
            boolean z2 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z2 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            d(z2);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final b c(InputConnection inputConnection, EditorInfo editorInfo) {
        j jVar = this.f2259b;
        if (inputConnection == null) {
            jVar.getClass();
            inputConnection = null;
        } else {
            s sVar = (s) jVar.f101d;
            sVar.getClass();
            if (!(inputConnection instanceof b)) {
                inputConnection = new b((EditText) sVar.f189a, inputConnection, editorInfo);
            }
        }
        return (b) inputConnection;
    }

    public final void d(boolean z2) {
        i iVar = (i) ((s) this.f2259b.f101d).f190b;
        if (iVar.g != z2) {
            if (iVar.f1810f != null) {
                androidx.emoji2.text.j a3 = androidx.emoji2.text.j.a();
                h hVar = iVar.f1810f;
                a3.getClass();
                C0073a.g(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a3.f3098a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a3.f3099b.remove(hVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            iVar.g = z2;
            if (z2) {
                i.a(iVar.f1808c, androidx.emoji2.text.j.a().b());
            }
        }
    }
}
