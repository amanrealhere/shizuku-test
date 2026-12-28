package c10;

import java.security.SecureRandom;
import p20.AbstractC8115e;

/* JADX INFO: renamed from: c10.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C1405z extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f5688b;

    /* JADX INFO: renamed from: c */
    public C1331a0 f5689c;

    public C1405z(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.f5688b = bArr;
        if (secureRandom == null) {
            throw new NullPointerException("'random' cannot be null");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
    }

    /* JADX INFO: renamed from: a */
    public final C1331a0 m3064a() {
        C1331a0 c1331a0;
        synchronized (this.f5688b) {
            try {
                if (this.f5689c == null) {
                    this.f5689c = new C1331a0(AbstractC8115e.m17246r(this.f5688b));
                }
                c1331a0 = this.f5689c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1331a0;
    }

    /* JADX INFO: renamed from: b */
    public final void m3065b(int i11, int i12, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[32];
        AbstractC8115e.m17244p(m3064a().f5468b, bArr4, 0);
        if (i11 == 0) {
            if (bArr != null) {
                throw new IllegalArgumentException("ctx");
            }
            AbstractC8115e.m17250v(this.f5688b, bArr4, null, (byte) 0, bArr2, i12, bArr3);
            return;
        }
        if (i11 == 1) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length > 255) {
                throw new IllegalArgumentException("ctx");
            }
            AbstractC8115e.m17250v(this.f5688b, bArr4, bArr, (byte) 0, bArr2, i12, bArr3);
            return;
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("algorithm");
        }
        if (bArr == null) {
            throw new NullPointerException("'ctx' cannot be null");
        }
        if (bArr.length > 255) {
            throw new IllegalArgumentException("ctx");
        }
        if (64 != i12) {
            throw new IllegalArgumentException("msgLen");
        }
        AbstractC8115e.m17250v(this.f5688b, bArr4, bArr, (byte) 1, bArr2, 64, bArr3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1405z(byte[] bArr) {
        this(bArr, 0);
        if (bArr.length != 32) {
            throw new IllegalArgumentException("'buf' must have length 32");
        }
    }

    public C1405z(byte[] bArr, int i11) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.f5688b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 32);
    }
}
