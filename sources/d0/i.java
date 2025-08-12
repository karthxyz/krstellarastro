package D0;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextPaint;

public abstract /* synthetic */ class i {
    public static /* synthetic */ PrecomputedText.Params.Builder h(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    public static /* bridge */ /* synthetic */ boolean w(Spannable spannable) {
        return spannable instanceof PrecomputedText;
    }
}
