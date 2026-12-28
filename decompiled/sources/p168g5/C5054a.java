package p168g5;

import android.media.AudioAttributes;
import java.util.Objects;

/* JADX INFO: renamed from: g5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5054a {

    /* JADX INFO: renamed from: a */
    public final AudioAttributes f23783a;

    public C5054a(AudioAttributes audioAttributes, int i11) {
        this.f23783a = audioAttributes;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5054a) {
            return Objects.equals(this.f23783a, ((C5054a) obj).f23783a);
        }
        return false;
    }

    public final int hashCode() {
        AudioAttributes audioAttributes = this.f23783a;
        audioAttributes.getClass();
        return audioAttributes.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f23783a;
    }
}
