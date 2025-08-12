package V;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.j;

public final class d implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f1799a;

    /* renamed from: b  reason: collision with root package name */
    public c f1800b;

    public d(TextView textView) {
        this.f1799a = textView;
    }

    public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        TextView textView = this.f1799a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int b3 = j.a().b();
        if (b3 != 0) {
            if (b3 != 1) {
                if (b3 != 3) {
                    return charSequence;
                }
            } else if ((i5 == 0 && i4 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                return charSequence;
            } else {
                if (!(i2 == 0 && i3 == charSequence.length())) {
                    charSequence = charSequence.subSequence(i2, i3);
                }
                return j.a().f(charSequence, 0, charSequence.length());
            }
        }
        j a3 = j.a();
        if (this.f1800b == null) {
            this.f1800b = new c(textView, this);
        }
        a3.g(this.f1800b);
        return charSequence;
    }
}
