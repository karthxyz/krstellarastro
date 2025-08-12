package V;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.j;

public final class i implements TextWatcher {

    /* renamed from: c  reason: collision with root package name */
    public final EditText f1808c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1809d = false;

    /* renamed from: f  reason: collision with root package name */
    public h f1810f;
    public boolean g = true;

    public i(EditText editText) {
        this.f1808c = editText;
    }

    public static void a(EditText editText, int i2) {
        int i3;
        if (i2 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            j a3 = j.a();
            if (editableText == null) {
                i3 = 0;
            } else {
                a3.getClass();
                i3 = editableText.length();
            }
            a3.f(editableText, 0, i3);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        EditText editText = this.f1808c;
        if (!editText.isInEditMode() && this.g) {
            if ((this.f1809d || j.f3097k != null) && i3 <= i4 && (charSequence instanceof Spannable)) {
                int b3 = j.a().b();
                if (b3 != 0) {
                    if (b3 == 1) {
                        j.a().f((Spannable) charSequence, i2, i4 + i2);
                        return;
                    } else if (b3 != 3) {
                        return;
                    }
                }
                j a3 = j.a();
                if (this.f1810f == null) {
                    this.f1810f = new h(editText);
                }
                a3.g(this.f1810f);
            }
        }
    }

    public final void afterTextChanged(Editable editable) {
    }

    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
