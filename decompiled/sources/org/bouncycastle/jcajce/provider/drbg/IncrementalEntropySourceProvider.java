package org.bouncycastle.jcajce.provider.drbg;

import e10.InterfaceC4167a;
import e10.InterfaceC4168b;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
class IncrementalEntropySourceProvider implements InterfaceC4168b {

    /* JADX INFO: renamed from: a */
    public final SecureRandom f33457a;

    public IncrementalEntropySourceProvider(SecureRandom secureRandom) {
        this.f33457a = secureRandom;
    }

    @Override // e10.InterfaceC4168b
    public final InterfaceC4167a get(int i11) {
        return new IncrementalEntropySource(this, i11) { // from class: org.bouncycastle.jcajce.provider.drbg.IncrementalEntropySourceProvider.1

            /* JADX INFO: renamed from: a */
            public final int f33458a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f33459b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ IncrementalEntropySourceProvider f33460c;

            {
                this.f33459b = i11;
                this.f33460c = this;
                this.f33458a = (i11 + 7) / 8;
            }

            @Override // org.bouncycastle.jcajce.provider.drbg.IncrementalEntropySource
            /* JADX INFO: renamed from: a */
            public final byte[] mo16823a(long j11) throws InterruptedException {
                int i12;
                SecureRandom secureRandom = this.f33460c.f33457a;
                int i13 = this.f33458a;
                byte[] bArr = new byte[i13];
                int i14 = 0;
                while (true) {
                    i12 = i13 / 8;
                    if (i14 >= i12) {
                        break;
                    }
                    if (j11 != 0) {
                        Thread.sleep(j11);
                    }
                    byte[] bArrGenerateSeed = secureRandom.generateSeed(8);
                    System.arraycopy(bArrGenerateSeed, 0, bArr, i14 * 8, bArrGenerateSeed.length);
                    i14++;
                }
                int i15 = i13 - (i12 * 8);
                if (i15 != 0) {
                    if (j11 != 0) {
                        Thread.sleep(j11);
                    }
                    byte[] bArrGenerateSeed2 = secureRandom.generateSeed(i15);
                    System.arraycopy(bArrGenerateSeed2, 0, bArr, i13 - bArrGenerateSeed2.length, bArrGenerateSeed2.length);
                }
                return bArr;
            }

            @Override // e10.InterfaceC4167a
            /* JADX INFO: renamed from: b */
            public final byte[] mo11568b() {
                try {
                    return mo16823a(0L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("initial entropy fetch interrupted");
                }
            }

            @Override // e10.InterfaceC4167a
            /* JADX INFO: renamed from: c */
            public final int mo11569c() {
                return this.f33459b;
            }
        };
    }
}
