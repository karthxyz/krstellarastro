package z1;

import a.C0073a;
import com.google.common.net.HttpHeaders;
import v1.c;
import v1.i;

public abstract class e extends g implements i {
    private v1.e entity;

    public Object clone() {
        e eVar = (e) super.clone();
        v1.e eVar2 = this.entity;
        if (eVar2 != null) {
            eVar.entity = (v1.e) C0073a.h(eVar2);
        }
        return eVar;
    }

    public boolean expectContinue() {
        c firstHeader = getFirstHeader(HttpHeaders.EXPECT);
        if (firstHeader == null || !"100-continue".equalsIgnoreCase(firstHeader.getValue())) {
            return false;
        }
        return true;
    }

    public v1.e getEntity() {
        return this.entity;
    }

    public void setEntity(v1.e eVar) {
        this.entity = eVar;
    }
}
