package c20;

import b50.AbstractC1064d;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: renamed from: c20.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C1501m implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a */
    public final int f6035a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6036b;

    public C1501m(int i11, byte[] bArr) {
        if ((i11 & 7) != 0) {
            throw new IllegalArgumentException("macSizeInBits must be a multiple of 8");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("macSizeInBits must be positive");
        }
        this.f6035a = i11;
        this.f6036b = bArr == null ? new byte[0] : AbstractC1064d.m2647h(bArr);
    }
}
