package sr;

import com.google.protobuf.EnumC1814f0;
import java.io.IOException;
import p142f8.C4652l;
import p227iz.C5906g;
import p403qr.C8626f1;
import p430rr.AbstractC8979b;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: sr.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C9508z {

    /* JADX INFO: renamed from: b */
    public final int f39100b;

    /* JADX INFO: renamed from: c */
    public int f39101c;

    /* JADX INFO: renamed from: d */
    public int f39102d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9507y f39103e;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C8626f1 f39105g;

    /* JADX INFO: renamed from: a */
    public final C5906g f39099a = new C5906g();

    /* JADX INFO: renamed from: f */
    public boolean f39104f = false;

    public C9508z(C8626f1 c8626f1, int i11, int i12, InterfaceC9507y interfaceC9507y) {
        this.f39105g = c8626f1;
        this.f39100b = i11;
        this.f39101c = i12;
        this.f39103e = interfaceC9507y;
    }

    /* JADX INFO: renamed from: a */
    public final int m18667a(int i11) {
        if (i11 <= 0 || EnumC1814f0.EDITION_MAX_VALUE - i11 >= this.f39101c) {
            int i12 = this.f39101c + i11;
            this.f39101c = i12;
            return i12;
        }
        throw new IllegalArgumentException("Window size overflow for stream: " + this.f39100b);
    }

    /* JADX INFO: renamed from: b */
    public final void m18668b(int i11, C5906g c5906g, boolean z9) {
        do {
            int iMin = Math.min(i11, ((C9486d) this.f39105g.f36355c).f38958b.f38941a.f40542d);
            int i12 = -iMin;
            ((C9508z) this.f39105g.f36356d).m18667a(i12);
            m18667a(i12);
            try {
                boolean z11 = false;
                ((C9486d) this.f39105g.f36355c).m18631d(c5906g.f26512b == ((long) iMin) && z9, this.f39100b, c5906g, iMin);
                AbstractC8979b abstractC8979b = (AbstractC8979b) this.f39103e;
                synchronized (abstractC8979b.f37317b) {
                    AbstractC12580pf.m22117n("onStreamAllocated was not called, but it seems the stream is active", abstractC8979b.f37321f);
                    int i13 = abstractC8979b.f37320e;
                    int i14 = abstractC8979b.f37323h;
                    boolean z12 = i13 < i14;
                    int i15 = i13 - iMin;
                    abstractC8979b.f37320e = i15;
                    boolean z13 = i15 < i14;
                    if (!z12 && z13) {
                        z11 = true;
                    }
                }
                if (z11) {
                    abstractC8979b.m18261f();
                }
                i11 -= iMin;
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } while (i11 > 0);
    }

    /* JADX INFO: renamed from: c */
    public final void m18669c(int i11, C4652l c4652l) {
        int i12 = this.f39101c;
        C8626f1 c8626f1 = this.f39105g;
        int iMin = Math.min(i11, Math.min(i12, ((C9508z) c8626f1.f36356d).f39101c));
        int i13 = 0;
        while (true) {
            C5906g c5906g = this.f39099a;
            long j11 = c5906g.f26512b;
            if (j11 <= 0 || iMin <= 0) {
                return;
            }
            if (iMin >= j11) {
                int i14 = (int) j11;
                i13 += i14;
                m18668b(i14, c5906g, this.f39104f);
            } else {
                i13 += iMin;
                m18668b(iMin, c5906g, false);
            }
            c4652l.f22831b++;
            iMin = Math.min(i11 - i13, Math.min(this.f39101c, ((C9508z) c8626f1.f36356d).f39101c));
        }
    }
}
