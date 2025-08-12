package h1;

import f1.g;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public final class a extends g1.a {
    public final Random c() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        g.d(current, "current()");
        return current;
    }
}
