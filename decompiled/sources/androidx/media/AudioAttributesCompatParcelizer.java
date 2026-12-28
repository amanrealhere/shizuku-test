package androidx.media;

import p317n6.AbstractC7492b;
import p317n6.InterfaceC7494d;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC7492b abstractC7492b) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        InterfaceC7494d interfaceC7494dM16041g = audioAttributesCompat.f2234a;
        if (abstractC7492b.mo16039e(1)) {
            interfaceC7494dM16041g = abstractC7492b.m16041g();
        }
        audioAttributesCompat.f2234a = (AudioAttributesImpl) interfaceC7494dM16041g;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC7492b abstractC7492b) {
        abstractC7492b.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f2234a;
        abstractC7492b.mo16042h(1);
        abstractC7492b.m16044j(audioAttributesImpl);
    }
}
