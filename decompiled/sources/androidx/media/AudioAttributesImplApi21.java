package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public AudioAttributes f2235a;

    /* JADX INFO: renamed from: b */
    public int f2236b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f2235a.equals(((AudioAttributesImplApi21) obj).f2235a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2235a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f2235a;
    }
}
