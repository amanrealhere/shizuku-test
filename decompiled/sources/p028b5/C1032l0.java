package p028b5;

import java.util.Locale;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1032l0 {

    /* JADX INFO: renamed from: c */
    public static final C1032l0 f4532c = new C1032l0(1.0f);

    /* JADX INFO: renamed from: d */
    public static final String f4533d;

    /* JADX INFO: renamed from: e */
    public static final String f4534e;

    /* JADX INFO: renamed from: a */
    public final float f4535a;

    /* JADX INFO: renamed from: b */
    public final float f4536b;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4533d = Integer.toString(0, 36);
        f4534e = Integer.toString(1, 36);
    }

    public C1032l0(float f11) {
        this(f11, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1032l0.class == obj.getClass()) {
            C1032l0 c1032l0 = (C1032l0) obj;
            if (this.f4535a == c1032l0.f4535a && this.f4536b == c1032l0.f4536b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f4536b) + ((Float.floatToRawIntBits(this.f4535a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f4535a), Float.valueOf(this.f4536b)};
        int i11 = AbstractC3933g.f20530a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public C1032l0(float f11, float f12) {
        AbstractC3927a.m11352c(f11 > 0.0f);
        AbstractC3927a.m11352c(f12 > 0.0f);
        this.f4535a = f11;
        this.f4536b = f12;
        Math.round(f11 * 1000.0f);
    }
}
