package c20;

import b50.AbstractC1064d;
import java.security.spec.KeySpec;

/* JADX INFO: renamed from: c20.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C1507s implements KeySpec {

    /* JADX INFO: renamed from: a */
    public final byte[] f6056a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6057b;

    /* JADX INFO: renamed from: c */
    public final C1506r f6058c;

    /* JADX INFO: renamed from: d */
    public final boolean f6059d;

    public C1507s(C1506r c1506r, byte[] bArr) {
        if (bArr.length != 64) {
            throw new IllegalArgumentException("incorrect length for seed");
        }
        this.f6059d = true;
        this.f6058c = c1506r;
        this.f6056a = AbstractC1064d.m2647h(bArr);
        this.f6057b = null;
    }

    public C1507s(C1506r c1506r, byte[] bArr, byte[] bArr2) {
        this.f6059d = false;
        this.f6058c = c1506r;
        this.f6056a = AbstractC1064d.m2647h(bArr);
        this.f6057b = AbstractC1064d.m2647h(bArr2);
    }
}
