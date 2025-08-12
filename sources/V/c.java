package V;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.emoji2.text.h;
import androidx.emoji2.text.j;
import java.lang.ref.WeakReference;

public final class c extends h {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f1797a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f1798b;

    public c(TextView textView, d dVar) {
        this.f1797a = new WeakReference(textView);
        this.f1798b = new WeakReference(dVar);
    }

    public final void b() {
        InputFilter[] filters;
        int i2;
        TextView textView = (TextView) this.f1797a.get();
        InputFilter inputFilter = (InputFilter) this.f1798b.get();
        if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
            int i3 = 0;
            while (i3 < filters.length) {
                if (filters[i3] != inputFilter) {
                    i3++;
                } else if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    j a3 = j.a();
                    if (text == null) {
                        i2 = 0;
                    } else {
                        a3.getClass();
                        i2 = text.length();
                    }
                    CharSequence f2 = a3.f(text, 0, i2);
                    if (text != f2) {
                        int selectionStart = Selection.getSelectionStart(f2);
                        int selectionEnd = Selection.getSelectionEnd(f2);
                        textView.setText(f2);
                        if (f2 instanceof Spannable) {
                            Spannable spannable = (Spannable) f2;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
