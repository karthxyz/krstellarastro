package V;

import T1.g;
import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import android.widget.TextView;
import androidx.emoji2.text.f;
import androidx.emoji2.text.j;
import java.nio.ByteBuffer;

public final class b extends InputConnectionWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f1795a;

    /* renamed from: b  reason: collision with root package name */
    public final g f1796b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        int i2;
        g gVar = new g(3);
        this.f1795a = editText;
        this.f1796b = gVar;
        if (j.f3097k != null) {
            j a3 = j.a();
            if (a3.b() == 1 && editorInfo != null) {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                f fVar = a3.f3102e;
                fVar.getClass();
                Bundle bundle = editorInfo.extras;
                U.b bVar = (U.b) fVar.f3095c.f137c;
                int a4 = bVar.a(4);
                if (a4 != 0) {
                    i2 = ((ByteBuffer) bVar.f1780d).getInt(a4 + bVar.f1777a);
                } else {
                    i2 = 0;
                }
                bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i2);
                Bundle bundle2 = editorInfo.extras;
                fVar.f3093a.getClass();
                bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
            }
        }
    }

    public final boolean deleteSurroundingText(int i2, int i3) {
        Editable editableText = this.f1795a.getEditableText();
        this.f1796b.getClass();
        if (g.f(this, editableText, i2, i3, false) || super.deleteSurroundingText(i2, i3)) {
            return true;
        }
        return false;
    }

    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        Editable editableText = this.f1795a.getEditableText();
        this.f1796b.getClass();
        if (g.f(this, editableText, i2, i3, true) || super.deleteSurroundingTextInCodePoints(i2, i3)) {
            return true;
        }
        return false;
    }
}
