package androidx.media;

import android.util.SparseIntArray;
import p317n6.InterfaceC7494d;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompat implements InterfaceC7494d {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f2233b = 0;

    /* JADX INFO: renamed from: a */
    public AudioAttributesImpl f2234a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f2234a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f2234a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f2234a);
    }

    public final int hashCode() {
        return this.f2234a.hashCode();
    }

    public final String toString() {
        return this.f2234a.toString();
    }
}
