package c10;

import h00.C5236f;
import java.security.SecureRandom;

/* JADX INFO: renamed from: c10.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C1351h extends C5236f {

    /* JADX INFO: renamed from: c */
    public final C1357j f5527c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1351h(C1357j c1357j, SecureRandom secureRandom) {
        int i11 = c1357j.f5539f;
        super(i11 == 0 ? c1357j.f5535b.bitLength() : i11, secureRandom);
        this.f5527c = c1357j;
    }
}
