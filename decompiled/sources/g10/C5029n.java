package g10;

import b50.AbstractC1064d;
import c10.C1380q1;
import c10.C1386s1;
import c10.C1389t1;
import i10.AbstractC5603e;
import java.security.SecureRandom;

/* JADX INFO: renamed from: g10.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5029n {

    /* JADX INFO: renamed from: j */
    public static final byte[] f23726j = {0, 0};

    /* JADX INFO: renamed from: a */
    public byte[] f23727a;

    /* JADX INFO: renamed from: b */
    public byte[] f23728b;

    /* JADX INFO: renamed from: c */
    public C1389t1 f23729c;

    /* JADX INFO: renamed from: d */
    public C1386s1 f23730d;

    /* JADX INFO: renamed from: e */
    public SecureRandom f23731e;

    /* JADX INFO: renamed from: f */
    public byte[] f23732f;

    /* JADX INFO: renamed from: g */
    public byte[] f23733g;

    /* JADX INFO: renamed from: h */
    public byte[] f23734h;

    /* JADX INFO: renamed from: i */
    public byte[] f23735i;

    /* JADX INFO: renamed from: a */
    public final byte[] m12473a(byte[] bArr) {
        SecureRandom secureRandom = this.f23731e;
        if (secureRandom != null) {
            secureRandom.nextBytes(this.f23728b);
        } else {
            byte[] bArrM2647h = AbstractC1064d.m2647h(this.f23730d.f5649d.f5638b);
            byte[] bArr2 = this.f23728b;
            System.arraycopy(bArrM2647h, 0, bArr2, 0, bArr2.length);
        }
        return AbstractC5603e.m13118h((C1380q1) this.f23730d.f220b, this.f23734h, this.f23735i, this.f23732f, this.f23733g, this.f23727a, bArr, this.f23728b);
    }
}
