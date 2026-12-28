package androidx.media;

import android.media.AudioAttributes;
import android.os.Parcelable;
import p317n6.AbstractC7492b;
import p317n6.C7493c;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AbstractC7492b abstractC7492b) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        Parcelable parcelable = audioAttributesImplApi26.f2235a;
        if (abstractC7492b.mo16039e(1)) {
            parcelable = ((C7493c) abstractC7492b).f31341e.readParcelable(C7493c.class.getClassLoader());
        }
        audioAttributesImplApi26.f2235a = (AudioAttributes) parcelable;
        audioAttributesImplApi26.f2236b = abstractC7492b.m16040f(audioAttributesImplApi26.f2236b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC7492b abstractC7492b) {
        abstractC7492b.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi26.f2235a;
        abstractC7492b.mo16042h(1);
        ((C7493c) abstractC7492b).f31341e.writeParcelable(audioAttributes, 0);
        abstractC7492b.m16043i(audioAttributesImplApi26.f2236b, 2);
    }
}
