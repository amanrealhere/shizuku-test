package c20;

import b50.AbstractC1064d;
import g00.InterfaceC5009m;
import java.security.PrivateKey;
import java.security.spec.AlgorithmParameterSpec;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: renamed from: c20.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C1498j extends AbstractC1500l implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: g */
    public static final byte[] f6026g = new byte[0];

    /* JADX INFO: renamed from: e */
    public final PrivateKey f6027e;

    /* JADX INFO: renamed from: f */
    public final byte[] f6028f;

    static {
        C8783q c8783q = InterfaceC5009m.f23643x;
        C8783q c8783q2 = InterfaceC11575d.f44751a;
    }

    public C1498j(PrivateKey privateKey, byte[] bArr, byte[] bArr2) {
        super(null, bArr2, "");
        this.f6027e = privateKey;
        this.f6028f = AbstractC1064d.m2647h(bArr);
    }
}
