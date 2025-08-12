package com.google.android.material.datepicker;

import android.view.View;
import android.widget.EditText;
import androidx.core.view.C;
import com.google.android.material.internal.ViewUtils;

public abstract /* synthetic */ class d {
    public static /* synthetic */ void a(EditText[] editTextArr, View view, boolean z2) {
        int length = editTextArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (!editTextArr[i2].hasFocus()) {
                i2++;
            } else {
                return;
            }
        }
        ViewUtils.hideKeyboard(view, false);
    }

    public static void c(EditText... editTextArr) {
        if (editTextArr.length != 0) {
            c cVar = new c(editTextArr);
            for (EditText onFocusChangeListener : editTextArr) {
                onFocusChangeListener.setOnFocusChangeListener(cVar);
            }
            EditText editText = editTextArr[0];
            editText.postDelayed(new C(2, editText), 100);
        }
    }
}
