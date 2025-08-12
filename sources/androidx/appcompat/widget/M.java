package androidx.appcompat.widget;

import C.j;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.C0144b0;
import androidx.core.view.C0147d;

public abstract class M {
    /* JADX INFO: finally extract failed */
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        j jVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                jVar = new j(clipData, 3);
            } else {
                C0147d dVar = new C0147d();
                dVar.f2923d = clipData;
                dVar.f2924f = 3;
                jVar = dVar;
            }
            C0144b0.k(textView, jVar.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        j jVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            jVar = new j(clipData, 3);
        } else {
            C0147d dVar = new C0147d();
            dVar.f2923d = clipData;
            dVar.f2924f = 3;
            jVar = dVar;
        }
        C0144b0.k(view, jVar.build());
        return true;
    }
}
