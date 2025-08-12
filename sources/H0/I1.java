package H0;

import C0.m;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.Tabs;
import com.guruvashishta.brahmaved.choice;

public final class I1 implements DialogInterface.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f480c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Bundle f481d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ choice f482f;

    public I1(choice choice, View view, Bundle bundle) {
        this.f482f = choice;
        this.f480c = view;
        this.f481d = bundle;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        String str;
        EditText editText = (EditText) this.f480c.findViewById(R.id.et);
        choice choice = this.f482f;
        choice.f4549q.getClass();
        choice.f4549q.getClass();
        choice.f4549q.getClass();
        choice.f4549q.getClass();
        choice.f4549q.getClass();
        choice.f4549q.getClass();
        boolean isEmpty = editText.getText().toString().isEmpty();
        Bundle bundle = this.f481d;
        if (!isEmpty) {
            str = editText.getText().toString() + "_timechart_000000.brahmaved";
            bundle.putString("name", editText.getText().toString());
        } else {
            str = "timechart_000000.brahmaved";
        }
        bundle.putString("filename", new m((Context) choice).y(bundle, str));
        dialogInterface.cancel();
        Intent intent = new Intent(choice, Tabs.class);
        intent.putExtras(bundle);
        choice.startActivity(intent);
    }
}
