package f;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* renamed from: f.c  reason: case insensitive filesystem */
public final class C0314c extends CursorAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final int f4786a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4787b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f4788c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0320i f4789d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0317f f4790e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0314c(C0317f fVar, Context context, Cursor cursor, AlertController$RecycleListView alertController$RecycleListView, C0320i iVar) {
        super(context, cursor, false);
        this.f4790e = fVar;
        this.f4788c = alertController$RecycleListView;
        this.f4789d = iVar;
        Cursor cursor2 = getCursor();
        this.f4786a = cursor2.getColumnIndexOrThrow(fVar.f4805K);
        this.f4787b = cursor2.getColumnIndexOrThrow(fVar.f4806L);
    }

    public final void bindView(View view, Context context, Cursor cursor) {
        ((CheckedTextView) view.findViewById(16908308)).setText(cursor.getString(this.f4786a));
        int position = cursor.getPosition();
        int i2 = cursor.getInt(this.f4787b);
        boolean z2 = true;
        if (i2 != 1) {
            z2 = false;
        }
        this.f4788c.setItemChecked(position, z2);
    }

    public final View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f4790e.f4809b.inflate(this.f4789d.f4843L, viewGroup, false);
    }
}
