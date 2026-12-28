package p522w9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p256k2.C6284b0;

/* JADX INFO: renamed from: w9.wc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11375wc {
    /* JADX INFO: renamed from: a */
    public static final long m20632a(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i11 + ", end: " + i12 + ']').toString());
        }
        if (i12 >= 0) {
            long j11 = (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) i11) << 32);
            int i13 = C6284b0.f27774c;
            return j11;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i11 + ", end: " + i12 + ']').toString());
    }
}
