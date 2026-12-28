package c10;

import h00.C5236f;
import java.security.SecureRandom;

/* JADX INFO: renamed from: c10.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1340d0 extends C5236f {

    /* JADX INFO: renamed from: c */
    public final C1346f0 f5510c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1340d0(SecureRandom secureRandom, C1346f0 c1346f0) {
        int i11 = c1346f0.f5520c;
        super(i11 == 0 ? c1346f0.f5519b.bitLength() : i11, secureRandom);
        this.f5510c = c1346f0;
    }
}
