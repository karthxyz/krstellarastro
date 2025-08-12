package androidx.media;

import p0.C0386a;

public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(C0386a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Object obj = audioAttributesCompat.f3487a;
        if (aVar.e(1)) {
            obj = aVar.h();
        }
        audioAttributesCompat.f3487a = (AudioAttributesImpl) obj;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, C0386a aVar) {
        aVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f3487a;
        aVar.i(1);
        aVar.l(audioAttributesImpl);
    }
}
