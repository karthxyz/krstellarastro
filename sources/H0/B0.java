package H0;

import C0.m;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;

public class B0 extends Fragment implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public m f349c;

    /* renamed from: d  reason: collision with root package name */
    public A0 f350d;

    /* renamed from: f  reason: collision with root package name */
    public EditText f351f;

    public final void onClick(View view) {
        String str = this.f350d.f343m;
        if (str != null && !str.isEmpty()) {
            this.f350d.f342l = this.f351f.getText().toString();
            Bundle bundle = new Bundle();
            bundle.putString("name", this.f350d.n);
            bundle.putInt("day", this.f350d.f332a);
            bundle.putInt("month", this.f350d.f333b);
            bundle.putInt("year", this.f350d.f334c);
            bundle.putInt("hour", this.f350d.f335d);
            bundle.putInt("minute", this.f350d.f336e);
            bundle.putInt("second", this.f350d.f337f);
            bundle.putString("placeofbirth", this.f350d.f344o);
            bundle.putDouble("longitude", this.f350d.g);
            bundle.putDouble("latitude", this.f350d.f338h);
            bundle.putDouble("timezone", this.f350d.f339i);
            bundle.putDouble("dst", this.f350d.f340j);
            bundle.putString("gender", this.f350d.f345p);
            bundle.putString("events", this.f350d.f341k);
            bundle.putString("notes", this.f350d.f342l);
            this.f349c.y(bundle, this.f350d.f343m);
            Toast.makeText(getContext(), "Saving notes complete !!!", 0).show();
        }
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [H0.A0, java.lang.Object] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f349c = new m(getContext());
        ? obj = new Object();
        this.f350d = obj;
        obj.f332a = getArguments().getInt("day");
        this.f350d.f333b = getArguments().getInt("month");
        this.f350d.f334c = getArguments().getInt("year");
        this.f350d.f335d = getArguments().getInt("hour");
        this.f350d.f336e = getArguments().getInt("minute");
        this.f350d.f337f = getArguments().getInt("second");
        this.f350d.g = getArguments().getDouble("placeLongitude");
        this.f350d.f338h = getArguments().getDouble("placeLatitude");
        this.f350d.f339i = getArguments().getDouble("timezone");
        this.f350d.f340j = getArguments().getDouble("dst");
        this.f350d.f341k = getArguments().getString("events");
        this.f350d.f342l = getArguments().getString("notes");
        this.f350d.f343m = getArguments().getString("filename");
        this.f350d.n = getArguments().getString("name");
        this.f350d.f344o = getArguments().getString("placeofbirth");
        this.f350d.f345p = getArguments().getString("gender");
        View inflate = layoutInflater.inflate(R.layout.notepad, (ViewGroup) null);
        this.f351f = (EditText) inflate.findViewById(R.id.notepad);
        inflate.findViewById(R.id.save).setOnClickListener(this);
        String str = this.f350d.f343m;
        if (str != null && !str.isEmpty()) {
            this.f351f.setText(this.f350d.f342l);
        }
        return inflate;
    }
}
