package c10;

import java.security.SecureRandom;
import p20.AbstractC8115e;

/* JADX INFO: renamed from: c10.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1334b0 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f5475b;

    /* JADX INFO: renamed from: c */
    public C1337c0 f5476c;

    public C1334b0(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[57];
        this.f5475b = bArr;
        if (secureRandom == null) {
            throw new NullPointerException("'random' cannot be null");
        }
        if (bArr.length != 57) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
    }

    /* JADX INFO: renamed from: a */
    public final C1337c0 m3044a() {
        C1337c0 c1337c0;
        synchronized (this.f5475b) {
            try {
                if (this.f5476c == null) {
                    this.f5476c = new C1337c0(AbstractC8115e.m17245q(this.f5475b));
                }
                c1337c0 = this.f5476c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1337c0;
    }

    /* JADX INFO: renamed from: b */
    public final void m3045b(int i11, int i12, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[57];
        AbstractC8115e.m17243o(m3044a().f5485b, bArr4, 0);
        byte[] bArr5 = this.f5475b;
        if (i11 == 0) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length > 255) {
                throw new IllegalArgumentException("ctx");
            }
            AbstractC8115e.m17251w(bArr5, bArr4, bArr, (byte) 0, bArr2, i12, bArr3);
            return;
        }
        if (i11 != 1) {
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
        AbstractC8115e.m17251w(bArr5, bArr4, bArr, (byte) 1, bArr2, 64, bArr3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1334b0(byte[] bArr) {
        super(true);
        if (bArr.length != 57) {
            throw new IllegalArgumentException("'buf' must have length 57");
        }
        byte[] bArr2 = new byte[57];
        this.f5475b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 57);
    }
}
