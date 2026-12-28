package cz;

import dz.C4090m;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p598yy.AbstractC12899a;

/* JADX INFO: renamed from: cz.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3602k extends AbstractC12899a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19478e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19479f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f19480g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3602k(int i11, Object obj, Object obj2, String str) {
        super(str, true);
        this.f19478e = i11;
        this.f19479f = obj;
        this.f19480g = obj2;
    }

    @Override // p598yy.AbstractC12899a
    /* JADX INFO: renamed from: a */
    public final long mo10841a() {
        long jM10834a;
        int i11;
        C3586a0[] c3586a0Arr;
        switch (this.f19478e) {
            case 0:
                C3610s c3610s = (C3610s) this.f19479f;
                c3610s.f19511a.mo10840a(c3610s, (C3596f0) ((C6415t) this.f19480g).f28155a);
                return -1L;
            case 1:
                try {
                    ((C3610s) this.f19479f).f19511a.mo10839b((C3586a0) this.f19480g);
                    break;
                } catch (IOException e2) {
                    C4090m c4090m = C4090m.f20986a;
                    C4090m c4090m2 = C4090m.f20986a;
                    String str = "Http2Connection.Listener failure for " + ((C3610s) this.f19479f).f19513c;
                    c4090m2.getClass();
                    C4090m.m11530g(4, str, e2);
                    try {
                        ((C3586a0) this.f19480g).m10805c(EnumC3589c.PROTOCOL_ERROR, e2);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                C3604m c3604m = (C3604m) this.f19479f;
                C3596f0 c3596f0 = (C3596f0) this.f19480g;
                C6415t c6415t = new C6415t();
                C3610s c3610s2 = (C3610s) c3604m.f19486c;
                synchronized (c3610s2.f19524o2) {
                    try {
                        synchronized (c3610s2) {
                            try {
                                C3596f0 c3596f1 = c3610s2.f19518i2;
                                C3596f0 c3596f2 = new C3596f0();
                                c3596f2.m10835b(c3596f1);
                                c3596f2.m10835b(c3596f0);
                                c6415t.f28155a = c3596f2;
                                jM10834a = ((long) c3596f2.m10834a()) - ((long) c3596f1.m10834a());
                                i11 = 0;
                                c3586a0Arr = (jM10834a == 0 || c3610s2.f19512b.isEmpty()) ? null : (C3586a0[]) c3610s2.f19512b.values().toArray(new C3586a0[0]);
                                C3596f0 c3596f3 = (C3596f0) c6415t.f28155a;
                                AbstractC6405j.m14278f(c3596f3, "<set-?>");
                                c3610s2.f19518i2 = c3596f3;
                                c3610s2.f19505M.m22386c(new C3602k(i11, c3610s2, c6415t, c3610s2.f19513c + " onSettings"), 0L);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        try {
                            c3610s2.f19524o2.m10813a((C3596f0) c6415t.f28155a);
                        } catch (IOException e11) {
                            c3610s2.m10843d(e11);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                if (c3586a0Arr != null) {
                    int length = c3586a0Arr.length;
                    while (i11 < length) {
                        C3586a0 c3586a0 = c3586a0Arr[i11];
                        synchronized (c3586a0) {
                            c3586a0.f19422f += jM10834a;
                            if (jM10834a > 0) {
                                c3586a0.notifyAll();
                            }
                            break;
                        }
                        i11++;
                    }
                }
                return -1L;
        }
    }
}
