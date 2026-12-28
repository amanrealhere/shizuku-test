package h20;

import b50.AbstractC1064d;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: renamed from: h20.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5296m implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a */
    public final byte[] f24545a;

    /* JADX INFO: renamed from: b */
    public final byte[] f24546b;

    /* JADX INFO: renamed from: c */
    public final int f24547c;

    /* JADX INFO: renamed from: d */
    public final int f24548d;

    /* JADX INFO: renamed from: e */
    public final byte[] f24549e;

    /* JADX INFO: renamed from: f */
    public final boolean f24550f;

    public C5296m(byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, boolean z9) {
        if (bArr != null) {
            byte[] bArr4 = new byte[bArr.length];
            this.f24545a = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        } else {
            this.f24545a = null;
        }
        if (bArr2 != null) {
            byte[] bArr5 = new byte[bArr2.length];
            this.f24546b = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
        } else {
            this.f24546b = null;
        }
        this.f24547c = i11;
        this.f24548d = i12;
        this.f24549e = AbstractC1064d.m2647h(bArr3);
        this.f24550f = z9;
    }
}
