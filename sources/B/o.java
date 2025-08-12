package B;

import A0.g;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

public abstract class o {
    public static Handler getHandler(Handler handler) {
        if (handler == null) {
            return new Handler(Looper.getMainLooper());
        }
        return handler;
    }

    public final void callbackFailAsync(int i2, Handler handler) {
        getHandler(handler).post(new n(i2, 0, this));
    }

    public final void callbackSuccessAsync(Typeface typeface, Handler handler) {
        getHandler(handler).post(new g(1, this, typeface));
    }

    public abstract void onFontRetrievalFailed(int i2);

    public abstract void onFontRetrieved(Typeface typeface);
}
