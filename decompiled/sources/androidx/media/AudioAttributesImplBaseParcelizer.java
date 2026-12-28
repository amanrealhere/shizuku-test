package androidx.media;

import p317n6.AbstractC7492b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC7492b abstractC7492b) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f2237a = abstractC7492b.m16040f(audioAttributesImplBase.f2237a, 1);
        audioAttributesImplBase.f2238b = abstractC7492b.m16040f(audioAttributesImplBase.f2238b, 2);
        audioAttributesImplBase.f2239c = abstractC7492b.m16040f(audioAttributesImplBase.f2239c, 3);
        audioAttributesImplBase.f2240d = abstractC7492b.m16040f(audioAttributesImplBase.f2240d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC7492b abstractC7492b) {
        abstractC7492b.getClass();
        abstractC7492b.m16043i(audioAttributesImplBase.f2237a, 1);
        abstractC7492b.m16043i(audioAttributesImplBase.f2238b, 2);
        abstractC7492b.m16043i(audioAttributesImplBase.f2239c, 3);
        abstractC7492b.m16043i(audioAttributesImplBase.f2240d, 4);
    }
}
