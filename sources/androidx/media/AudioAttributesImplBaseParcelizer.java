package androidx.media;

import p0.C0386a;

public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(C0386a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3490a = aVar.f(audioAttributesImplBase.f3490a, 1);
        audioAttributesImplBase.f3491b = aVar.f(audioAttributesImplBase.f3491b, 2);
        audioAttributesImplBase.f3492c = aVar.f(audioAttributesImplBase.f3492c, 3);
        audioAttributesImplBase.f3493d = aVar.f(audioAttributesImplBase.f3493d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, C0386a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f3490a, 1);
        aVar.j(audioAttributesImplBase.f3491b, 2);
        aVar.j(audioAttributesImplBase.f3492c, 3);
        aVar.j(audioAttributesImplBase.f3493d, 4);
    }
}
