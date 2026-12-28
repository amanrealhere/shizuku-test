package p206i0;

import android.os.Trace;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p003a2.C0024e1;
import p003a2.InterfaceC0018c1;
import p004a3.C0076d;
import p023b0.C0960d;
import p080d1.C3705k;
import p180h0.C5209i;
import p180h0.C5218r;
import p494v2.C10640a;
import p600z.C12956w;

/* JADX INFO: renamed from: i0.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5567l0 implements InterfaceC5545a0 {

    /* JADX INFO: renamed from: H */
    public C3705k f25477H;

    /* JADX INFO: renamed from: L */
    public boolean f25478L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C0076d f25479M;

    /* JADX INFO: renamed from: a */
    public final int f25480a;

    /* JADX INFO: renamed from: b */
    public final long f25481b;

    /* JADX INFO: renamed from: c */
    public final C5569m0 f25482c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0018c1 f25483d;

    /* JADX INFO: renamed from: e */
    public boolean f25484e;

    /* JADX INFO: renamed from: f */
    public boolean f25485f;

    /* JADX INFO: renamed from: s */
    public boolean f25486s;

    public C5567l0(C0076d c0076d, int i11, long j11, C5569m0 c5569m0) {
        this.f25479M = c0076d;
        this.f25480a = i11;
        this.f25481b = j11;
        this.f25482c = c5569m0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13093a(C5544a c5544a) {
        C3705k c3705k;
        if (m13094c()) {
            Object objM12673b = ((C5209i) ((C5577r) this.f25479M.f178b).f25509b.invoke()).m12673b(this.f25480a);
            InterfaceC0018c1 interfaceC0018c1 = this.f25483d;
            C5569m0 c5569m0 = this.f25482c;
            if (interfaceC0018c1 == null) {
                long jM22483c = (objM12673b == null || c5569m0.f25492a.m22482b(objM12673b) < 0) ? c5569m0.f25494c : c5569m0.f25492a.m22483c(objM12673b);
                long jM13088a = c5544a.m13088a();
                if ((!this.f25478L || jM13088a <= 0) && jM22483c >= jM13088a) {
                    return true;
                }
                long jNanoTime = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:compose");
                try {
                    m13095d();
                    Trace.endSection();
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    if (objM12673b != null) {
                        C12956w c12956w = c5569m0.f25492a;
                        int iM22482b = c12956w.m22482b(objM12673b);
                        c5569m0.f25492a.m22485e(C5569m0.m13099a(c5569m0, jNanoTime2, iM22482b >= 0 ? c12956w.f47917c[iM22482b] : 0L), objM12673b);
                    }
                    c5569m0.f25494c = C5569m0.m13099a(c5569m0, jNanoTime2, c5569m0.f25494c);
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            if (!this.f25478L) {
                if (!this.f25486s) {
                    if (c5544a.m13088a() <= 0) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        InterfaceC0018c1 interfaceC0018c2 = this.f25483d;
                        if (interfaceC0018c2 == null) {
                            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
                        }
                        C6415t c6415t = new C6415t();
                        interfaceC0018c2.mo67c(new C0960d(23, c6415t));
                        List list = (List) c6415t.f28155a;
                        if (list != null) {
                            c3705k = new C3705k();
                            c3705k.f19839e = this;
                            c3705k.f19837c = list;
                            c3705k.f19838d = new List[list.size()];
                            if (list.isEmpty()) {
                                throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                            }
                        } else {
                            c3705k = null;
                        }
                        this.f25477H = c3705k;
                        this.f25486s = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                C3705k c3705k2 = this.f25477H;
                if (c3705k2 != null) {
                    List[] listArr = (List[]) c3705k2.f19838d;
                    int i11 = c3705k2.f19835a;
                    List list2 = (List) c3705k2.f19837c;
                    if (i11 < list2.size()) {
                        if (((C5567l0) c3705k2.f19839e).f25485f) {
                            throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:nested");
                        while (c3705k2.f19835a < list2.size()) {
                            try {
                                if (listArr[c3705k2.f19835a] == null) {
                                    if (c5544a.m13088a() <= 0) {
                                        Trace.endSection();
                                        return true;
                                    }
                                    int i12 = c3705k2.f19835a;
                                    C5547b0 c5547b0 = (C5547b0) list2.get(i12);
                                    C5218r c5218r = c5547b0.f25431a;
                                    C5585z c5585z = new C5585z(c5547b0);
                                    c5218r.invoke(c5585z);
                                    listArr[i12] = c5585z.f25534a;
                                }
                                List list3 = listArr[c3705k2.f19835a];
                                AbstractC6405j.m14275c(list3);
                                while (c3705k2.f19836b < list3.size()) {
                                    if (((C5567l0) list3.get(c3705k2.f19836b)).m13093a(c5544a)) {
                                        Trace.endSection();
                                        return true;
                                    }
                                    c3705k2.f19836b++;
                                }
                                c3705k2.f19836b = 0;
                                c3705k2.f19835a++;
                            } catch (Throwable th4) {
                                Trace.endSection();
                                throw th4;
                            }
                        }
                        Trace.endSection();
                    }
                }
            }
            if (!this.f25484e) {
                long j11 = this.f25481b;
                int i13 = (int) (3 & j11);
                int i14 = (((i13 & 2) >> 1) * 3) + ((i13 & 1) << 1);
                if ((((int) (j11 >> 33)) & ((1 << (i14 + 13)) - 1)) - 1 != 0) {
                    if ((((1 << (18 - i14)) - 1) & ((int) (j11 >> (i14 + 46)))) - 1 != 0) {
                        long jM22483c2 = (objM12673b == null || c5569m0.f25493b.m22482b(objM12673b) < 0) ? c5569m0.f25495d : c5569m0.f25493b.m22483c(objM12673b);
                        long jM13088a2 = c5544a.m13088a();
                        if ((!this.f25478L || jM13088a2 <= 0) && jM22483c2 >= jM13088a2) {
                            return true;
                        }
                        long jNanoTime3 = System.nanoTime();
                        Trace.beginSection("compose:lazy:prefetch:measure");
                        try {
                            m13096e(j11);
                            Trace.endSection();
                            long jNanoTime4 = System.nanoTime() - jNanoTime3;
                            if (objM12673b != null) {
                                C12956w c12956w2 = c5569m0.f25493b;
                                int iM22482b2 = c12956w2.m22482b(objM12673b);
                                c5569m0.f25493b.m22485e(C5569m0.m13099a(c5569m0, jNanoTime4, iM22482b2 >= 0 ? c12956w2.f47917c[iM22482b2] : 0L), objM12673b);
                            }
                            c5569m0.f25495d = C5569m0.m13099a(c5569m0, jNanoTime4, c5569m0.f25495d);
                            return false;
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p206i0.InterfaceC5545a0
    /* JADX INFO: renamed from: b */
    public final void mo13089b() {
        this.f25478L = true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13094c() {
        if (this.f25485f) {
            return false;
        }
        int iM12674c = ((C5209i) ((C5577r) this.f25479M.f178b).f25509b.invoke()).m12674c();
        int i11 = this.f25480a;
        return i11 >= 0 && i11 < iM12674c;
    }

    @Override // p206i0.InterfaceC5545a0
    public final void cancel() {
        if (this.f25485f) {
            return;
        }
        this.f25485f = true;
        InterfaceC0018c1 interfaceC0018c1 = this.f25483d;
        if (interfaceC0018c1 != null) {
            interfaceC0018c1.dispose();
        }
        this.f25483d = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m13095d() {
        if (!m13094c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
        }
        if (this.f25483d != null) {
            throw new IllegalArgumentException("Request was already composed!");
        }
        C0076d c0076d = this.f25479M;
        C5209i c5209i = (C5209i) ((C5577r) c0076d.f178b).f25509b.invoke();
        int i11 = this.f25480a;
        Object objM12675d = c5209i.m12675d(i11);
        this.f25483d = ((C0024e1) c0076d.f179c).m79a().m76g(objM12675d, ((C5577r) c0076d.f178b).m13100a(i11, objM12675d, c5209i.m12673b(i11)));
    }

    /* JADX INFO: renamed from: e */
    public final void m13096e(long j11) {
        if (this.f25485f) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.f25484e) {
            throw new IllegalArgumentException("Request was already measured!");
        }
        this.f25484e = true;
        InterfaceC0018c1 interfaceC0018c1 = this.f25483d;
        if (interfaceC0018c1 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
        }
        int iMo65a = interfaceC0018c1.mo65a();
        for (int i11 = 0; i11 < iMo65a; i11++) {
            interfaceC0018c1.mo66b(i11, j11);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HandleAndRequestImpl { index = ");
        sb2.append(this.f25480a);
        sb2.append(", constraints = ");
        sb2.append((Object) C10640a.m19968k(this.f25481b));
        sb2.append(", isComposed = ");
        sb2.append(this.f25483d != null);
        sb2.append(", isMeasured = ");
        sb2.append(this.f25484e);
        sb2.append(", isCanceled = ");
        sb2.append(this.f25485f);
        sb2.append(" }");
        return sb2.toString();
    }
}
