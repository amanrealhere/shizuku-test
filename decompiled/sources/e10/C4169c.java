package e10;

import f10.InterfaceC4524c;
import java.security.SecureRandom;
import l00.C6485f0;
import p004a3.C0076d;
import p004a3.C0080h;
import x00.C11592b;

/* JADX INFO: renamed from: e10.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4169c extends SecureRandom {

    /* JADX INFO: renamed from: a */
    public final C0076d f21257a;

    /* JADX INFO: renamed from: b */
    public final boolean f21258b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4167a f21259c;

    /* JADX INFO: renamed from: d */
    public InterfaceC4524c f21260d;

    public C4169c(InterfaceC4167a interfaceC4167a, C0076d c0076d, boolean z9) {
        this.f21259c = interfaceC4167a;
        this.f21257a = c0076d;
        this.f21258b = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m11570a(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.f21260d == null) {
                    this.f21260d = this.f21257a.m221o(this.f21259c);
                }
                this.f21260d.mo11938b(bArr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.SecureRandom
    public final byte[] generateSeed(int i11) {
        byte[] bArr = new byte[i11];
        int i12 = i11 * 8;
        InterfaceC4167a interfaceC4167a = this.f21259c;
        if (i12 <= interfaceC4167a.mo11569c()) {
            System.arraycopy(interfaceC4167a.mo11568b(), 0, bArr, 0, i11);
            return bArr;
        }
        int iMo11569c = interfaceC4167a.mo11569c() / 8;
        for (int i13 = 0; i13 < i11; i13 += iMo11569c) {
            byte[] bArrMo11568b = interfaceC4167a.mo11568b();
            int i14 = i11 - i13;
            if (bArrMo11568b.length <= i14) {
                System.arraycopy(bArrMo11568b, 0, bArr, i13, bArrMo11568b.length);
            } else {
                System.arraycopy(bArrMo11568b, 0, bArr, i13, i14);
            }
        }
        return bArr;
    }

    @Override // java.security.SecureRandom
    public final String getAlgorithm() {
        C0076d c0076d = this.f21257a;
        switch (c0076d.f177a) {
            case 11:
                return "HMAC-DRBG-" + C0080h.m255r(((C11592b) c0076d.f178b).f44850a);
            default:
                return "HASH-DRBG-" + C0080h.m255r((C6485f0) c0076d.f178b);
        }
    }

    @Override // java.security.SecureRandom, java.util.Random
    public final void nextBytes(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.f21260d == null) {
                    this.f21260d = this.f21257a.m221o(this.f21259c);
                }
                if (this.f21260d.mo11937a(bArr, this.f21258b) < 0) {
                    this.f21260d.mo11938b(null);
                    this.f21260d.mo11937a(bArr, this.f21258b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.SecureRandom, java.util.Random
    public final void setSeed(long j11) {
        synchronized (this) {
        }
    }

    @Override // java.security.SecureRandom
    public final void setSeed(byte[] bArr) {
        synchronized (this) {
        }
    }
}
