package J0;

import C.j;
import java.util.logging.Level;
import java.util.logging.Logger;

public class d {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f1654c = Logger.getLogger(d.class.getName());

    /* renamed from: d  reason: collision with root package name */
    public static final d f1655d = new d((d) null, new j((Object) null, 10));

    /* renamed from: a  reason: collision with root package name */
    public final j f1656a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1657b;

    public d(d dVar, j jVar) {
        int i2;
        this.f1656a = jVar;
        if (dVar == null) {
            i2 = 0;
        } else {
            i2 = dVar.f1657b + 1;
        }
        this.f1657b = i2;
        if (i2 == 1000) {
            f1654c.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", new Exception());
        }
    }
}
