package f;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.C0198q;

public class G extends C0198q {
    public Dialog onCreateDialog(Bundle bundle) {
        return new F(getContext(), getTheme());
    }

    public void setupDialog(Dialog dialog, int i2) {
        if (dialog instanceof F) {
            F f2 = (F) dialog;
            if (!(i2 == 1 || i2 == 2)) {
                if (i2 == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            f2.supportRequestWindowFeature(1);
            return;
        }
        super.setupDialog(dialog, i2);
    }
}
