package p143f9;

import android.os.SystemClock;
import ca.C1615m;
import ca.InterfaceC1605c;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC1716a;
import p088d9.C3971a;
import p116e9.C4212d;
import p116e9.InterfaceC4211c;
import p172g9.C5098c;
import p172g9.C5104g;
import p172g9.C5105h;
import p172g9.C5106i;
import p172g9.C5122y;
import p419r9.HandlerC8928e;

/* JADX INFO: renamed from: f9.t */
/* JADX INFO: loaded from: classes.dex */
public final class C4687t implements InterfaceC1605c {

    /* JADX INFO: renamed from: a */
    public final C4671d f22918a;

    /* JADX INFO: renamed from: b */
    public final int f22919b;

    /* JADX INFO: renamed from: c */
    public final C4669b f22920c;

    /* JADX INFO: renamed from: d */
    public final long f22921d;

    /* JADX INFO: renamed from: e */
    public final long f22922e;

    public C4687t(C4671d c4671d, int i11, C4669b c4669b, long j11, long j12) {
        this.f22918a = c4671d;
        this.f22919b = i11;
        this.f22920c = c4669b;
        this.f22921d = j11;
        this.f22922e = j12;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    /* JADX INFO: renamed from: b */
    public static C5098c m12178b(C4682o c4682o, AbstractC1716a abstractC1716a, int i11) {
        C5122y c5122y = abstractC1716a.f6848u;
        C5098c c5098c = c5122y == null ? null : c5122y.f24049d;
        if (c5098c != null && c5098c.f23960b) {
            int[] iArr = c5098c.f23962d;
            int i12 = 0;
            if (iArr == null) {
                int[] iArr2 = c5098c.f23964f;
                if (iArr2 != null) {
                    while (i12 < iArr2.length) {
                        if (iArr2[i12] != i11) {
                            i12++;
                        }
                    }
                    if (c4682o.f22911r < c5098c.f23963e) {
                        return c5098c;
                    }
                } else if (c4682o.f22911r < c5098c.f23963e) {
                    return c5098c;
                }
            } else {
                while (i12 < iArr.length) {
                    if (iArr[i12] != i11) {
                        i12++;
                    } else if (c4682o.f22911r < c5098c.f23963e) {
                        return c5098c;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r10
      0x0086: PHI (r10v3 int) = (r10v0 int), (r10v2 int) binds: [B:38:0x0084, B:44:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // ca.InterfaceC1605c
    /* JADX INFO: renamed from: a */
    public final void mo267a(C1615m c1615m) {
        int i11;
        int i12;
        int i13;
        int i14;
        long j11;
        long j12;
        if (this.f22918a.m12119a()) {
            C5106i c5106i = (C5106i) C5105h.m12580b().f24004a;
            if (c5106i == null || c5106i.f24006b) {
                C4682o c4682o = (C4682o) this.f22918a.f22881j.get(this.f22920c);
                if (c4682o != null) {
                    InterfaceC4211c interfaceC4211c = c4682o.f22901h;
                    if (interfaceC4211c instanceof AbstractC1716a) {
                        AbstractC1716a abstractC1716a = (AbstractC1716a) interfaceC4211c;
                        int i15 = 0;
                        boolean z9 = this.f22921d > 0;
                        int i16 = abstractC1716a.f6843p;
                        int i17 = 100;
                        if (c5106i != null) {
                            z9 &= c5106i.f24007c;
                            int i18 = c5106i.f24008d;
                            int i19 = c5106i.f24009e;
                            i11 = c5106i.f24005a;
                            if (abstractC1716a.f6848u != null && !abstractC1716a.mo3597d()) {
                                C5098c c5098cM12178b = m12178b(c4682o, abstractC1716a, this.f22919b);
                                if (c5098cM12178b == null) {
                                    return;
                                }
                                boolean z11 = c5098cM12178b.f23961c && this.f22921d > 0;
                                i19 = c5098cM12178b.f23963e;
                                z9 = z11;
                            }
                            i13 = i18;
                            i12 = i19;
                        } else {
                            i11 = 0;
                            i12 = 100;
                            i13 = 5000;
                        }
                        C4671d c4671d = this.f22918a;
                        int iElapsedRealtime = -1;
                        if (c1615m.m3461f()) {
                            i14 = 0;
                        } else if (c1615m.f6548d) {
                            i14 = i17;
                            i15 = -1;
                        } else {
                            Exception excM3458c = c1615m.m3458c();
                            if (excM3458c instanceof C4212d) {
                                Status status = ((C4212d) excM3458c).f21326a;
                                i17 = status.f6823a;
                                C3971a c3971a = status.f6826d;
                                if (c3971a == null) {
                                    i14 = i17;
                                    i15 = -1;
                                } else {
                                    i15 = c3971a.f20681b;
                                    i14 = i17;
                                }
                            } else {
                                i14 = 101;
                                i15 = -1;
                            }
                        }
                        if (z9) {
                            long j13 = this.f22921d;
                            long j14 = this.f22922e;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j14);
                            j12 = jCurrentTimeMillis;
                            j11 = j13;
                        } else {
                            j11 = 0;
                            j12 = 0;
                        }
                        C4688u c4688u = new C4688u(new C5104g(this.f22919b, i14, i15, j11, j12, null, null, i16, iElapsedRealtime), i11, i13, i12);
                        HandlerC8928e handlerC8928e = c4671d.f22884m;
                        handlerC8928e.sendMessage(handlerC8928e.obtainMessage(18, c4688u));
                    }
                }
            }
        }
    }
}
