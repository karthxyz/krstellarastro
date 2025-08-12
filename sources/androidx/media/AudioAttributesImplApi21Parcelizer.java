package androidx.media;

import android.media.AudioAttributes;
import p0.C0386a;

public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(C0386a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f3488a = (AudioAttributes) aVar.g(audioAttributesImplApi21.f3488a, 1);
        audioAttributesImplApi21.f3489b = aVar.f(audioAttributesImplApi21.f3489b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, C0386a aVar) {
        aVar.getClass();
        aVar.k(audioAttributesImplApi21.f3488a, 1);
        aVar.j(audioAttributesImplApi21.f3489b, 2);
    }
}
