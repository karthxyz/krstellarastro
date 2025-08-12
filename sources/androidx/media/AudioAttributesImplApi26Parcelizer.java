package androidx.media;

import android.media.AudioAttributes;
import p0.C0386a;

public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(C0386a aVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f3488a = (AudioAttributes) aVar.g(audioAttributesImplApi26.f3488a, 1);
        audioAttributesImplApi26.f3489b = aVar.f(audioAttributesImplApi26.f3489b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, C0386a aVar) {
        aVar.getClass();
        aVar.k(audioAttributesImplApi26.f3488a, 1);
        aVar.j(audioAttributesImplApi26.f3489b, 2);
    }
}
